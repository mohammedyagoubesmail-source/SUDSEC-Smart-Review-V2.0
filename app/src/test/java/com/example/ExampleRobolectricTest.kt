package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.math.PI
import kotlin.math.sqrt

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("BioMedTechAcademy-SUD", appName)
  }

  @Test
  fun `verify simple harmonic motion pendulum period calculation`() {
    // T = 2π √(L / g) where L = 0.993 m, g = 9.80 m/s^2
    val length = 0.993
    val g = 9.80
    val period = 2 * PI * sqrt(length / g)
    assertEquals(2.0, period, 0.01)
  }

  @Test
  fun `verify ohms law current calculation`() {
    // I = V / R where V = 12V, R = 50 Ohms
    val v = 12.0
    val r = 50.0
    val i = v / r
    assertEquals(0.24, i, 0.001)
  }
}
