package org.dhis2.mobile.omrocr.data

import android.graphics.Bitmap
import android.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.graphics.createBitmap
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.runBlocking
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.omr.forms.ri.RiV21Layout
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import org.dhis2.mobile.omrocr.omr.reader.RefusalReason
import org.dhis2.mobile.omrocr.omr.reader.SectionNotReadableException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.opencv.android.Utils
import kotlin.math.roundToInt

@RunWith(AndroidJUnit4::class)
class OpenCvFormImageProcessorTest {
    private val processor = OpenCvFormImageProcessor()
    private val configs = OmrFormConfigRepositoryImpl()

    @Before
    fun loadOpenCv() {
        assertTrue(OpenCv.isLoaded)
    }

    @Test
    fun readsEveryCellOfASectionWithItsIdsZerosIncluded() =
        runBlocking {
            val config = riConfig("omr:B")

            val result = processor.process(photo(RiV21Layout.SECTION_B, mapOf(0 to 3, 3 to 30)), config)

            assertEquals(listOf("3", "0", "0", "30", "0", "0"), result.values.map { it.value })
            assertEquals(config.fields.map { it.cellKey }, result.values.map { it.cellKey })
            assertEquals(
                config.fields.map { it.dataElementUid to it.categoryOptionComboUid },
                result.values.map {
                    it.dataElementUid to
                        it.categoryOptionComboUid
                },
            )
            assertEquals(0, result.uncertainMarkCount)
            assertTrue(result.values.none { it.toCheck })
        }

    @Test
    fun ringsACountedBubbleInGreenOnTheScaledPreview() =
        runBlocking {
            val section = RiV21Layout.SECTION_B
            val result = processor.process(photo(section, mapOf(0 to 1)), riConfig("omr:B"))
            val preview = result.previewImage.asAndroidBitmap()

            assertEquals(1180, preview.width)
            assertEquals((1180.0 / section.aspect).roundToInt().toDouble(), preview.height.toDouble(), 2.0)
            val radius = (section.bubbles.overlayRadius * preview.width / section.workWidth).roundToInt()
            val counted = preview.pixelAt(section.columnGroups[0][0] + radius.toDouble() / preview.width, section.cells[0].rowsY[0])
            val empty = preview.pixelAt(section.columnGroups[0][1] + radius.toDouble() / preview.width, section.cells[0].rowsY[0])
            assertTrue("Counted bubble ring should be green", Color.green(counted) > 120 && Color.red(counted) < 80)
            assertEquals("Empty bubble has no ring", Color.red(empty), Color.green(empty))
        }

    @Test
    fun refusesAPhotoOfAnotherSection() =
        runBlocking {
            try {
                processor.process(photo(RiV21Layout.SECTION_B), riConfig("omr:C"))
                fail("Expected the photo to be refused")
            } catch (e: SectionNotReadableException) {
                assertEquals(RefusalReason.WRONG_SHAPE, e.reason)
            }
        }

    @Test
    fun readsNothingWithoutAPaperSection() =
        runBlocking {
            val config = OmrFormConfig(dataSetUid = "dataSet", sectionUid = "section", fields = emptyList())

            val result = processor.process(photo(RiV21Layout.SECTION_B, mapOf(0 to 3)), config)

            assertTrue(result.values.isEmpty())
            assertEquals(0, result.uncertainMarkCount)
        }

    private suspend fun riConfig(page: String): OmrFormConfig = checkNotNull(configs.configFor(RI_DATA_SET, page))

    private fun photo(
        section: PaperSection,
        shaded: Map<Int, Int> = emptyMap(),
    ): ImageBitmap {
        val crop = SyntheticCrop.draw(section, shaded)
        try {
            val bitmap = createBitmap(crop.cols(), crop.rows(), Bitmap.Config.ARGB_8888)
            Utils.matToBitmap(crop, bitmap)
            return bitmap.asImageBitmap()
        } finally {
            crop.release()
        }
    }

    private fun Bitmap.pixelAt(
        fx: Double,
        fy: Double,
    ): Int = getPixel((fx * width).roundToInt(), (fy * height).roundToInt())

    private companion object {
        const val RI_DATA_SET = "D8b6NdpAPFv"
    }
}
