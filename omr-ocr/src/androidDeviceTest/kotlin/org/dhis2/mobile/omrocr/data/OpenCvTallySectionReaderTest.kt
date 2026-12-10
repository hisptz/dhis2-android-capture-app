package org.dhis2.mobile.omrocr.data

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.dhis2.mobile.omrocr.omr.forms.ri.RiV21Layout
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.RefusalReason
import org.dhis2.mobile.omrocr.omr.reader.SectionNotReadableException
import org.junit.After
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.opencv.core.Core
import org.opencv.core.CvType
import org.opencv.core.Mat
import org.opencv.core.Point
import org.opencv.core.Scalar
import org.opencv.imgproc.Imgproc
import kotlin.math.roundToInt

@RunWith(AndroidJUnit4::class)
class OpenCvTallySectionReaderTest {
    private val mats = mutableListOf<Mat>()

    @Before
    fun loadOpenCv() {
        assertTrue(OpenCv.isLoaded)
    }

    @After
    fun releaseMats() {
        mats.forEach { it.release() }
    }

    @Test
    fun readsACropLargerThanTheWorkSizeWithoutChangingIt() {
        val section = RiV21Layout.SECTION_B
        val crop = drawCrop(section, shaded = mapOf(0 to 3, 3 to 30, 5 to 12))
        val before = crop.bytes()

        val read = OpenCvTallySectionReader.read(crop, section)

        assertEquals(listOf(3, 0, 0, 30, 0, 12), read.cells.map { it.count })
        assertFalse(read.upsideDown)
        assertEquals(0, read.uncertainMarkCount)
        assertArrayEquals(before, crop.bytes())
    }

    @Test
    fun readsACropPhotographedUpsideDown() {
        val section = RiV21Layout.SECTION_C
        val crop = drawCrop(section, shaded = mapOf(0 to 4, 7 to 10))
        Core.rotate(crop, crop, Core.ROTATE_180)

        val read = OpenCvTallySectionReader.read(crop, section)

        assertTrue(read.upsideDown)
        assertEquals(4, read.cells[0].count)
        assertEquals(10, read.cells[7].count)
        assertEquals(14, read.cells.sumOf { it.count })
    }

    @Test
    fun refusesACropOfAnotherShape() {
        val crop = drawCrop(RiV21Layout.SECTION_B)

        assertRefused(setOf(RefusalReason.WRONG_SHAPE)) { OpenCvTallySectionReader.read(crop, RiV21Layout.SECTION_C) }
    }

    @Test
    fun refusesASidewaysCrop() {
        RiV21Layout.SECTIONS.forEach { section ->
            val crop = drawCrop(section, shaded = mapOf(0 to 5))
            val sideways = Mat().also { mats += it }
            Core.rotate(crop, sideways, Core.ROTATE_90_CLOCKWISE)

            val expected =
                if (section.id in setOf("B", "F")) {
                    setOf(RefusalReason.WRONG_SHAPE)
                } else {
                    setOf(RefusalReason.NOT_ALIGNED, RefusalReason.ORIENTATION_UNCLEAR)
                }
            assertRefused(expected) { OpenCvTallySectionReader.read(sideways, section) }
        }
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsAColourCrop() {
        val colour = Mat(740, 1180, CvType.CV_8UC4, Scalar(255.0, 255.0, 255.0, 255.0)).also { mats += it }

        OpenCvTallySectionReader.read(colour, RiV21Layout.SECTION_B)
    }

    private fun assertRefused(
        reasons: Set<RefusalReason>,
        block: () -> Unit,
    ) {
        try {
            block()
            fail("Expected the crop to be refused")
        } catch (e: SectionNotReadableException) {
            assertTrue("Refused for ${e.reason}, expected one of $reasons", e.reason in reasons)
        }
    }

    /** A clean printed section at [CROP_SCALE] times its work size, with the first bubbles of some cells shaded. */
    private fun drawCrop(
        section: PaperSection,
        shaded: Map<Int, Int> = emptyMap(),
    ): Mat {
        val width = section.workWidth * CROP_SCALE
        val height = section.workHeight * CROP_SCALE
        val crop = Mat(height, width, CvType.CV_8UC1, Scalar(PAPER)).also { mats += it }
        with(section.titleBox) {
            Imgproc.rectangle(
                crop,
                Point(left * width, top * height),
                Point(right * width, bottom * height),
                Scalar(INK),
                -1,
            )
        }
        section.cells.forEachIndexed { index, cell ->
            val centres =
                cell.rowsY.flatMap { fy ->
                    section.columnGroups[cell.columnGroup].map { fx ->
                        Point((fx * width).roundToInt().toDouble(), (fy * height).roundToInt().toDouble())
                    }
                }
            centres.forEach { Imgproc.circle(crop, it, RING_RADIUS * CROP_SCALE, Scalar(INK), RING_WIDTH * CROP_SCALE) }
            centres.take(shaded[index] ?: 0).forEach {
                Imgproc.circle(crop, it, FILL_RADIUS * CROP_SCALE, Scalar(SHADE), -1)
            }
        }
        return crop
    }

    private fun Mat.bytes(): ByteArray = ByteArray(cols() * rows()).also { get(0, 0, it) }

    private companion object {
        const val CROP_SCALE = 2
        const val RING_RADIUS = 11
        const val RING_WIDTH = 2
        const val FILL_RADIUS = 9
        const val PAPER = 255.0
        const val INK = 0.0
        const val SHADE = 60.0
    }
}
