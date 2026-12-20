package io.github.pathrinarayanan.curvedbottombar

import org.junit.Assert.assertEquals
import org.junit.Test

class BallPositionTest {

    @Test
    fun `ball sits in the middle of the first slot`() {
        assertEquals(50f, ballCenterX(totalWidth = 400f, itemCount = 4, selectedIndex = 0), 0.001f)
    }

    @Test
    fun `ball moves one slot per index`() {
        assertEquals(150f, ballCenterX(400f, 4, 1), 0.001f)
        assertEquals(350f, ballCenterX(400f, 4, 3), 0.001f)
    }

    @Test
    fun `single item is centred`() {
        assertEquals(180f, ballCenterX(360f, 1, 0), 0.001f)
    }

    @Test
    fun `out of range index is clamped to the bar`() {
        assertEquals(350f, ballCenterX(400f, 4, 9), 0.001f)
        assertEquals(50f, ballCenterX(400f, 4, -2), 0.001f)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `empty items are rejected`() {
        ballCenterX(400f, 0, 0)
    }
}
