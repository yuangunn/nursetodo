package com.yuangunn.nursetodo.lock

import android.app.Application
import android.content.Intent
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** 잠금화면 시계는 기다리기(delay)가 아니라 시스템 방송으로 새로 읽습니다. 시각이 흘러도 방송 전엔 그대로, TIME_TICK 이 오면 바로 지금 시각. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class NowTickTest {
    @get:Rule
    val rule = createComposeRule()

    @Test
    fun timeTickRefreshes() {
        var now = 0L
        rule.setContent { now = rememberNow().value }
        rule.waitForIdle()
        val before = now
        Thread.sleep(20)
        rule.waitForIdle()
        assertEquals(before, now)
        ApplicationProvider.getApplicationContext<Application>().sendBroadcast(Intent(Intent.ACTION_TIME_TICK))
        rule.waitForIdle()
        assertTrue("TIME_TICK 뒤 ${now - before}ms", now - before >= 20)
    }
}
