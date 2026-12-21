package com.yuangunn.nursetodo.lock

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * 할 일 화면 위로 밀어 잠금 해제: 기준(120)은 끈 거리 + 떼는 빠르기로 더 갔을 거리(project).
 * Robolectric 은 잠금이 없어 풀리면 바로 finish 됩니다. 에뮬레이터는 프레임이 느려 빠르기가 0 으로 잡혀 여기서 봅니다.
 */
@RunWith(RobolectricTestRunner::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [35], qualifiers = "w411dp-h891dp-xxhdpi")
class UnlockSwipeTest {
    @get:Rule
    val rule = createAndroidComposeRule<QuickAddActivity>()

    // 시계 줄 오른쪽 빈 자리에서 위로
    private fun swipeUp(dp: Int, millis: Long, holdMillis: Long = 0) = rule.onRoot().performTouchInput {
        val start = Offset(width * 0.85f, height * 0.12f)
        down(start)
        val steps = (millis / 10).toInt().coerceAtLeast(1)
        repeat(steps) {
            advanceEventTime(10)
            moveBy(Offset(0f, -dp.dp.toPx() / steps))
        }
        if (holdMillis > 0) {
            advanceEventTime(holdMillis)
            moveBy(Offset.Zero)
        }
        up()
    }

    @Test
    fun shortFlickUnlocks() {
        swipeUp(60, millis = 80)
        rule.waitForIdle()
        assertTrue(rule.activity.isFinishing)
    }

    @Test
    fun shortDragHeldThenReleasedStays() {
        swipeUp(60, millis = 300, holdMillis = 300)
        rule.waitForIdle()
        assertFalse(rule.activity.isFinishing)
    }

    @Test
    fun longSlowDragUnlocks() {
        swipeUp(140, millis = 600, holdMillis = 300)
        rule.waitForIdle()
        assertTrue(rule.activity.isFinishing)
    }

    @Test
    fun pushedUpThenPulledBackStays() {
        rule.onRoot().performTouchInput {
            val start = Offset(width * 0.85f, height * 0.12f)
            down(start)
            repeat(20) {
                advanceEventTime(10)
                moveBy(Offset(0f, -10.dp.toPx()))
            }
            repeat(20) {
                advanceEventTime(10)
                moveBy(Offset(0f, 9.dp.toPx()))
            }
            up()
        }
        rule.waitForIdle()
        assertFalse(rule.activity.isFinishing)
    }
}
