package com.ai.assistance.operit.util

import android.content.Context
import java.io.File
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest

/**
 * DevCodex X：STT 模型运行时下载器。
 *
 * 模型文件不再打包进 APK（构建时跳过 syncSttModelAssets），
 * 首次使用语音功能时按 assets/stt-model-assets.properties 清单下载到
 * filesDir/stt-models/<targetPath>，带大小 + SHA-256 校验与重试。
 */
object SttModelDownloader {
    private const val TAG = "SttModelDownloader"

    /** 打进 APK 的下载清单（构建时由 config/stt-model-assets.properties 改名而来） */
    const val MANIFEST_ASSET = "stt-model-assets.properties"

    /** 模型下载根目录（filesDir 下） */
    const val MODEL_ROOT_DIR = "stt-models"

    data class SttAsset(
        val targetPath: String,
        val sourceUrl: String,
        val expectedBytes: Long,
        val expectedSha256: String,
    )

    /** 模型是否为运行时下载模式（清单存在于 assets 即启用） */
    fun isRuntimeDownloadMode(context: Context): Boolean =
        try {
            context.assets.open(MANIFEST_ASSET).close()
            true
        } catch (_: Exception) {
            false
        }

    /**
     * 确保清单内全部模型文件就位。已就位的跳过；缺失/损坏的重新下载。
     * @throws IOException 下载或校验失败（调用方应提示用户检查网络后重试）
     */
    @Synchronized
    fun ensureAllModels(context: Context) {
        val assets = readManifest(context)
        if (assets.isEmpty()) return

        val root = File(context.filesDir, MODEL_ROOT_DIR)
        root.mkdirs()

        assets.forEachIndexed { index, asset ->
            val dest = File(root, asset.targetPath)
            if (verify(dest, asset)) {
                AppLogger.d(TAG, "STT model already present (${index + 1}/${assets.size}): ${asset.targetPath}")
                return@forEachIndexed
            }
            AppLogger.i(TAG, "Downloading STT model (${index + 1}/${assets.size}): ${asset.targetPath}")
            downloadWithRetry(asset, dest)
            if (!verify(dest, asset)) {
                throw IOException("STT model verification failed: ${asset.targetPath}")
            }
        }
        AppLogger.i(TAG, "All STT models ready at ${root.absolutePath}")
    }

    /** 已下载模型文件（未 ensure 或未就位时返回 null） */
    fun localModelFile(context: Context, assetPath: String): File? {
        val f = File(File(context.filesDir, MODEL_ROOT_DIR), assetPath)
        return if (f.isFile) f else null
    }

    private fun readManifest(context: Context): List<SttAsset> {
        val text =
            try {
                context.assets.open(MANIFEST_ASSET).bufferedReader().use { it.readText() }
            } catch (_: Exception) {
                return emptyList()
            }
        return text.lineSequence()
            .map { it.trim() }
            .filter { it.isNotEmpty() && !it.startsWith("#") }
            .mapNotNull { line ->
                val parts = line.split("|")
                if (parts.size < 4) return@mapNotNull null
                val target = parts[0]
                if (target.startsWith("/") || target.contains("..")) return@mapNotNull null
                SttAsset(
                    targetPath = target,
                    sourceUrl = parts[1],
                    expectedBytes = parts[2].toLongOrNull() ?: return@mapNotNull null,
                    expectedSha256 = parts[3].trim().lowercase(),
                )
            }
            .toList()
    }

    private fun verify(file: File, asset: SttAsset): Boolean {
        if (!file.isFile || file.length() != asset.expectedBytes) return false
        return sha256(file) == asset.expectedSha256
    }

    private fun downloadWithRetry(asset: SttAsset, dest: File, maxAttempts: Int = 3) {
        dest.parentFile?.mkdirs()
        var lastError: Exception? = null
        repeat(maxAttempts) { attempt ->
            try {
                downloadOnce(asset, dest)
                return
            } catch (e: Exception) {
                lastError = e
                AppLogger.w(TAG, "STT model download attempt ${attempt + 1} failed: ${e.message}")
            }
        }
        throw IOException("STT model download failed after $maxAttempts attempts: ${asset.targetPath}", lastError)
    }

    private fun downloadOnce(asset: SttAsset, dest: File) {
        val tmp = File(dest.parentFile, dest.name + ".tmp")
        if (tmp.exists()) tmp.delete()

        var connection: HttpURLConnection? = null
        try {
            connection = (URL(asset.sourceUrl).openConnection() as HttpURLConnection).apply {
                connectTimeout = 15_000
                readTimeout = 60_000
                instanceFollowRedirects = true
                setRequestProperty("User-Agent", "DevCodexX/1.0")
            }
            if (connection.responseCode !in 200..299) {
                throw IOException("HTTP ${connection.responseCode} for ${asset.sourceUrl}")
            }
            connection.inputStream.use { input ->
                tmp.outputStream().use { output -> input.copyTo(output) }
            }
            if (!tmp.renameTo(dest)) {
                tmp.copyTo(dest, overwrite = true)
                tmp.delete()
            }
        } finally {
            connection?.disconnect()
            if (tmp.exists()) tmp.delete()
        }
    }

    private fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(8192)
            while (true) {
                val read = input.read(buffer)
                if (read < 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }
}
