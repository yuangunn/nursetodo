package com.yuangunn.nursetodo.ui

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.test.junit4.createComposeRule
import com.yuangunn.nursetodo.data.Settings
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** 강조색 8개 × 라이트·다크 테마의 글자 대비(WCAG 2.x, 작은 글자 4.5:1). */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ThemeContrastTest {
    @get:Rule
    val rule = createComposeRule()

    private fun ratio(a: Color, b: Color): Double {
        val (hi, lo) = listOf(a.luminance(), b.luminance()).sortedDescending()
        return (hi + 0.05) / (lo + 0.05)
    }

    @Test
    fun textPairsReach4_5() {
        val schemes = mutableListOf<Pair<String, ColorScheme>>()
        rule.setContent {
            for (theme in 1..2) for (accent in AccentLight.indices) {
                NurseTodoTheme(Settings(accent = accent, theme = theme)) {
                    schemes += "${if (theme == 1) "라이트" else "다크"} ${AccentNames[accent]}" to MaterialTheme.colorScheme
                }
            }
        }
        rule.waitForIdle()
        val fails = schemes.distinctBy { it.first }.flatMap { (name, c) ->
            listOf(
                "강조색 글자 / 바탕" to ratio(c.primary, c.background),
                // 라이트 설정 화면 바탕·계산기·포켓북 칸
                "강조색 글자 / 회색 칸" to ratio(c.primary, c.surfaceContainer),
                "스낵바 되돌리기" to ratio(c.inversePrimary, c.inverseSurface),
                "스낵바 글자" to ratio(c.inverseOnSurface, c.inverseSurface),
                "흐린 글자 / 회색 칸" to ratio(c.onSurfaceVariant, c.surfaceContainer),
            ).filter { it.second < 4.5 }.map { "$name ${it.first} ${"%.2f".format(it.second)}" }
        }
        assertTrue(fails.joinToString("\n"), schemes.size >= 16 && fails.isEmpty())
    }
}
