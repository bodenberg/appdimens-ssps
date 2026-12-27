package com.example.app

import android.app.Application
import android.content.ComponentName
import androidx.activity.ComponentActivity
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.unit.sp
import androidx.test.core.app.ApplicationProvider
import com.appdimens.ssps.compose.sem
import com.appdimens.ssps.compose.ssp
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.ExternalResource
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

/** In Compose, ssp applies the user's font scale once and sem does not apply it. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "sw360dp-w360dp-h740dp-port-mdpi", fontScale = 1.5f)
class ComposeFontScaleTest {
    /** The empty activity that the Compose rule opens is only in the manifest of the debug build. */
    @get:Rule(order = 0)
    val activity = object : ExternalResource() {
        override fun before() {
            val app = ApplicationProvider.getApplicationContext<Application>()
            shadowOf(app.packageManager).addActivityIfNotPresent(ComponentName(app, ComponentActivity::class.java))
        }
    }

    @get:Rule(order = 1)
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
