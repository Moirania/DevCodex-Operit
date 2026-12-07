package com.ai.assistance.operit.ui.common.markdown

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color

/**
 * DevCodex X 代码块配色主题（9 套，light + dark 双模式）
 *
 * 色值移植自 DevCodex 旧版（github/dracula/onedark/solar/monokai/nord/gruvbox/vscode/highcontrast）。
 * 通过 [codexCodeTheme] 全局状态驱动 EnhancedCodeBlock 实时换色。
 */
data class CodeBlockPalette(
    val background: Color,
    val text: Color,
    val keyword: Color,
    val string: Color,
    val number: Color,
    val comment: Color,
    val type: Color,
    val function: Color,
)

object CodexCodeThemes {
    val ids = listOf(
        "github", "dracula", "onedark", "solar", "monokai",
        "nord", "gruvbox", "vscode", "highcontrast",
    )

    val labels =
        mapOf(
            "github" to "GitHub",
            "dracula" to "Dracula",
            "onedark" to "One Dark",
            "solar" to "Solarized",
            "monokai" to "Monokai",
            "nord" to "Nord",
            "gruvbox" to "Gruvbox",
            "vscode" to "VSCode",
            "highcontrast" to "高对比",
        )

    private val githubDark =
        CodeBlockPalette(
            background = Color(0xFF161B22),
            text = Color(0xFFC9D1D9),
            keyword = Color(0xFFC792EA),
            string = Color(0xFFC3E88D),
            number = Color(0xFFF78C6C),
            comment = Color(0xFF7C8495),
            type = Color(0xFFFFCB6B),
            function = Color(0xFF82AAFF),
        )

    private val githubLight =
        CodeBlockPalette(
            background = Color(0xFFF6F8FA),
            text = Color(0xFF1F2328),
            keyword = Color(0xFFCF222E),
            string = Color(0xFF0A3069),
            number = Color(0xFF0550AE),
            comment = Color(0xFF6E7781),
            type = Color(0xFF953800),
            function = Color(0xFF8250DF),
        )

    fun darkPalette(theme: String): CodeBlockPalette =
        when (theme) {
            "dracula" -> githubDark.copy(
                background = Color(0xFF282A36), text = Color(0xFFF8F8F2),
                keyword = Color(0xFFFF79C6), string = Color(0xFFF1FA8C), number = Color(0xFFBD93F9),
                comment = Color(0xFF6272A4), type = Color(0xFFFFB86C), function = Color(0xFF8BE9FD),
            )
            "onedark" -> githubDark.copy(
                background = Color(0xFF282C34), text = Color(0xFFABB2BF),
                keyword = Color(0xFFC678DD), string = Color(0xFF98C379), number = Color(0xFFD19A66),
                comment = Color(0xFF5C6370), type = Color(0xFFE5C07B), function = Color(0xFF61AFEF),
            )
            "solar" -> githubDark.copy(
                background = Color(0xFF002B36), text = Color(0xFF839496),
                keyword = Color(0xFF859900), string = Color(0xFF2AA198), number = Color(0xFFD33682),
                comment = Color(0xFF586E75), type = Color(0xFFB58900), function = Color(0xFF268BD2),
            )
            "monokai" -> githubDark.copy(
                background = Color(0xFF272822), text = Color(0xFFF8F8F2),
                keyword = Color(0xFFF92672), string = Color(0xFFE6DB74), number = Color(0xFFAE81FF),
                comment = Color(0xFF75715E), type = Color(0xFF66D9EF), function = Color(0xFFA6E22E),
            )
            "nord" -> githubDark.copy(
                background = Color(0xFF2E3440), text = Color(0xFFD8DEE9),
                keyword = Color(0xFF81A1C1), string = Color(0xFFA3BE8C), number = Color(0xFFB48EAD),
                comment = Color(0xFF616E88), type = Color(0xFF8FBCBB), function = Color(0xFF88C0D0),
            )
            "gruvbox" -> githubDark.copy(
                background = Color(0xFF282828), text = Color(0xFFEBDBB2),
                keyword = Color(0xFFFB4934), string = Color(0xFFB8BB26), number = Color(0xFFD3869B),
                comment = Color(0xFF928374), type = Color(0xFFFABD2F), function = Color(0xFF83A598),
            )
            "vscode" -> githubDark.copy(
                background = Color(0xFF1E1E1E), text = Color(0xFFD4D4D4),
                keyword = Color(0xFF569CD6), string = Color(0xFFCE9178), number = Color(0xFFB5CEA8),
                comment = Color(0xFF6A9955), type = Color(0xFF4EC9B0), function = Color(0xFFDCDCAA),
            )
            "highcontrast" -> githubDark.copy(
                background = Color(0xFF000000), text = Color(0xFFFFFFFF),
                keyword = Color(0xFFFF6600), string = Color(0xFF33FF33), number = Color(0xFF33CCFF),
                comment = Color(0xFF999999), type = Color(0xFFFFFF00), function = Color(0xFFCC66FF),
            )
            else -> githubDark
        }

    fun lightPalette(theme: String): CodeBlockPalette =
        when (theme) {
            "dracula" -> githubLight.copy(
                background = Color(0xFFFDF6F3), text = Color(0xFF44475A),
                keyword = Color(0xFF7C3AED), string = Color(0xFFB8860B), number = Color(0xFF8250DF),
                comment = Color(0xFF9497AE), type = Color(0xFFB45309), function = Color(0xFF2563EB),
            )
            "onedark" -> githubLight.copy(
                background = Color(0xFFFAFAFA), text = Color(0xFF383A42),
                keyword = Color(0xFFA626A4), string = Color(0xFF50A14F), number = Color(0xFF986801),
                comment = Color(0xFFA0A1A7), type = Color(0xFFC18401), function = Color(0xFF4078F2),
            )
            "solar" -> githubLight.copy(
                background = Color(0xFFFDF6E3), text = Color(0xFF657B83),
                keyword = Color(0xFF859900), string = Color(0xFF2AA198), number = Color(0xFFD33682),
                comment = Color(0xFF93A1A1), type = Color(0xFFB58900), function = Color(0xFF268BD2),
            )
            "monokai" -> githubLight.copy(
                background = Color(0xFFFAFAF2), text = Color(0xFF3B3A35),
                keyword = Color(0xFFF92672), string = Color(0xFF497D14), number = Color(0xFF7A3EC8),
                comment = Color(0xFF9E987F), type = Color(0xFF0F7D8C), function = Color(0xFF669911),
            )
            "nord" -> githubLight.copy(
                background = Color(0xFFF2F4F8), text = Color(0xFF2E3440),
                keyword = Color(0xFF5E81AC), string = Color(0xFF7EA15C), number = Color(0xFF9C6B96),
                comment = Color(0xFF7B88A1), type = Color(0xFF4C7A89), function = Color(0xFF4078F2),
            )
            "gruvbox" -> githubLight.copy(
                background = Color(0xFFFBF1C7), text = Color(0xFF3C3836),
                keyword = Color(0xFF9D0006), string = Color(0xFF797403), number = Color(0xFF8F3F71),
                comment = Color(0xFF928374), type = Color(0xFFB57614), function = Color(0xFF427B58),
            )
            "vscode" -> githubLight.copy(
                background = Color(0xFFF8F8F8), text = Color(0xFF333333),
                keyword = Color(0xFF0000FF), string = Color(0xFFA31515), number = Color(0xFF098658),
                comment = Color(0xFF008000), type = Color(0xFF267F99), function = Color(0xFF795E26),
            )
            "highcontrast" -> githubLight.copy(
                background = Color(0xFFFFFFFF), text = Color(0xFF000000),
                keyword = Color(0xFF0000C0), string = Color(0xFF8A0014), number = Color(0xFF005A5A),
                comment = Color(0xFF5A5A5A), type = Color(0xFF00477A), function = Color(0xFF6A006A),
            )
            else -> githubLight
        }
}

/** 全局代码主题状态（持久化由偏好层负责，UI 直接读写此值触发重组） */
var codexCodeTheme: String by mutableStateOf("github")
