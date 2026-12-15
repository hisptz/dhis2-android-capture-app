package org.dhis2.mobile.omrocr.ui.camera

import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin
import kotlin.test.Test
import kotlin.test.assertNull
import kotlin.test.assertTrue

class RectangleAspectTest {
    private val imageWidth = 1920
    private val imageHeight = 2560
    private val focal = 0.75 * imageHeight

    @Test
    fun `a rectangle photographed straight on keeps its aspect`() {
        val aspect = rectangleAspect(400.0 to 700.0, 1537.0 to 700.0, 1537.0 to 1700.0, 400.0 to 1700.0, imageWidth, imageHeight)

        assertClose(1.137, aspect)
    }

    @Test
    fun `a rectangle photographed tilted gets its own aspect back, not the photo's`() {
        listOf(20.0 to 0.0, -20.0 to 0.0, 0.0 to 20.0, 15.0 to 15.0).forEach { (aroundX, aroundY) ->
            val corners = photographedCorners(width = 1137.0, height = 1000.0, aroundX, aroundY)

            assertClose(1.137, rectangleAspect(corners[0], corners[1], corners[2], corners[3], imageWidth, imageHeight))
        }
    }

    @Test
    fun `corners on one line have no aspect`() {
        assertNull(rectangleAspect(0.0 to 0.0, 100.0 to 0.0, 200.0 to 0.0, 300.0 to 0.0, imageWidth, imageHeight))
    }

    /** The paper rectangle tilted by the given degrees around its centre and seen by a camera at [focal]. */
    private fun photographedCorners(
        width: Double,
        height: Double,
        aroundX: Double,
        aroundY: Double,
    ): List<Pair<Double, Double>> {
        val a = aroundX * PI / 180
        val b = aroundY * PI / 180
        return listOf(-1.0 to -1.0, 1.0 to -1.0, 1.0 to 1.0, -1.0 to 1.0).map { (sx, sy) ->
            val x = sx * width / 2
            val y = sy * height / 2
            val turnedX = x * cos(b)
            val turnedZ = -x * sin(b)
            val finalY = y * cos(a) - turnedZ * sin(a)
            val finalZ = y * sin(a) + turnedZ * cos(a) + focal
            (focal * turnedX / finalZ + imageWidth / 2) to (focal * finalY / finalZ + imageHeight / 2)
        }
    }

    private fun assertClose(
        expected: Double,
        actual: Double?,
    ) {
        assertTrue(actual != null && abs(actual - expected) < 0.005, "Expected about $expected but was $actual")
    }
}
