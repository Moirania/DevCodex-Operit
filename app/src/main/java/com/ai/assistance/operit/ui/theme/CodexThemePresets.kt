package com.ai.assistance.operit.ui.theme

import androidx.compose.ui.graphics.Color

/**
 * DevCodex X 预设主题（16 套）
 *
 * 色值移植自 DevCodex 旧版（部分源自 rikkahub / MChat，遵循其开源许可）。
 * 通过 Operit 既有的 custom color 管线（primary/secondary 双色驱动全套配色生成）生效，
 * 深浅双模式由 ThemeColorSchemeResolver 自动派生。
 */
data class CodexThemePreset(
    val id: String,
    val name: String,
    val primaryArgb: Int,
    val secondaryArgb: Int,
) {
    val primaryColor: Color get() = Color(primaryArgb)
    val secondaryColor: Color get() = Color(secondaryArgb)
}

val CodexThemePresets: List<CodexThemePreset> =
    listOf(
        CodexThemePreset("operitpaper", "纸感·Codex", 0xFF8B4513.toInt(), 0xFF75593F.toInt()),
        CodexThemePreset("sakura", "樱花", 0xFF8E4955.toInt(), 0xFF76565A.toInt()),
        CodexThemePreset("ocean", "海洋", 0xFF116682.toInt(), 0xFF4D616C.toInt()),
        CodexThemePreset("spring", "新绿", 0xFF4C662B.toInt(), 0xFF586249.toInt()),
        CodexThemePreset("autumn", "秋暮", 0xFF735C0C.toInt(), 0xFF695D3F.toInt()),
        CodexThemePreset("black", "墨岩", 0xFF606060.toInt(), 0xFF424242.toInt()),
        CodexThemePreset("minimal", "极简", 0xFF2563EB.toInt(), 0xFF565A61.toInt()),
        CodexThemePreset("claude", "Claude", 0xFFC96442.toInt(), 0xFF6F675C.toInt()),
        CodexThemePreset("miyou", "米柚橙", 0xFFFF7E00.toInt(), 0xFFFF7E00.toInt()),
        CodexThemePreset("purewhite", "纯白", 0xFF000000.toInt(), 0xFF000000.toInt()),
        CodexThemePreset("greenclassic", "经典绿", 0xFF006E2A.toInt(), 0xFF006E2A.toInt()),
        CodexThemePreset("purple", "经典紫", 0xFF6650A4.toInt(), 0xFF6650A4.toInt()),
        CodexThemePreset("miku", "初音绿", 0xFF39C5BB.toInt(), 0xFF39C5BB.toInt()),
        CodexThemePreset("teto", "重音红", 0xFFD93A49.toInt(), 0xFFD93A49.toInt()),
        CodexThemePreset("deepblue", "深空蓝", 0xFF0B57D0.toInt(), 0xFF0B57D0.toInt()),
        CodexThemePreset("silence", "静默绿", 0xFF5EA0AA.toInt(), 0xFF5EA0AA.toInt()),
    )
