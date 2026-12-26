package com.example.app

import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.sp
import com.appdimens.ssps.compose.sem
import com.appdimens.ssps.compose.ssp
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** In Compose, ssp applies the user's font scale once and sem does not apply it. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "sw360dp-w360dp-h740dp-port-mdpi", fontScale = 1.5f)
class ComposeFontScaleTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun sizesOnScreen() {
        var ssp = 0f
        var sem = 0f
        var system = 0f
        compose.setContent {
            with(LocalDensity.current) {
                ssp = 16.ssp.toPx()
                sem = 16.sem.toPx()
                system = 19.2f.sp.toPx()
            }
        }
        compose.waitForIdle()
        assertEquals(system, ssp, 0.05f)
        assertEquals(16 * 1.2f, sem, 0.05f)
    }
}
