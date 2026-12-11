package org.dhis2.mobile.omrocr.omr.reader

import org.dhis2.mobile.omrocr.omr.forms.mnch.MnchV21Layout
import org.dhis2.mobile.omrocr.omr.forms.nutrition.NutritionV21Layout
import org.dhis2.mobile.omrocr.omr.forms.ri.RiV21Layout
import org.dhis2.mobile.omrocr.omr.model.BubbleSpec
import org.dhis2.mobile.omrocr.omr.model.PaperSection
import kotlin.math.roundToInt
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class TallyBubbleReaderTest {
    private val sectionB = RiV21Layout.SECTION_B
    private val reader = TallyBubbleReader(BubbleSpec.RI_V21)

    @Test
    fun `the RI bands have the measured sizes`() {
        assertEquals(listOf(253, 132, 140, 172), reader.bandSizes)
    }

    @Test
    fun `percentile interpolates linearly like NumPy`() {
        assertEquals(9.1, TallyBubbleReader.percentile(IntArray(10) { it + 1 }, 90.0), 1e-9)
    }

    @Test
    fun `the image percentile from a histogram equals the sorted percentile`() {
        val random = Random(7)
        val image = GrayImage(354, 346, IntArray(354 * 346) { random.nextInt(256) })

        assertEquals(
            TallyBubbleReader.percentile(image.pixels.copyOf(), 90.0),
            TallyBubbleReader.imagePercentile90(image),
        )
    }

    @Test
    fun `an empty printed bubble is not counted and is sure`() {
        val read = reader.read(SyntheticSection(sectionB).image(), sectionB)

        read.bubbles.forEach { bubble ->
            assertEquals(0.0, bubble.score, 0.01)
            assertFalse(bubble.counted)
            assertFalse(bubble.unsure)
            assertFalse(bubble.far)
        }
        assertTrue(read.cells.all { it.count == 0 && !it.toCheck })
        assertFalse(read.upsideDown)
    }

    @Test
    fun `a bubble shaded with gray 60 is counted and sure`() {
        val read = reader.read(SyntheticSection(sectionB).shade(cellIndex = 0, count = 1).image(), sectionB)

        val bubble = read.bubbles.first()
        assertTrue(bubble.counted)
        assertFalse(bubble.unsure)
        assertEquals(1, read.cells.first().count)
    }

    @Test
    fun `each cell counts the shaded bubbles on all its rows`() {
        val image =
            SyntheticSection(sectionB)
                .shade(cellIndex = 0, count = 3)
                .shade(cellIndex = 3, count = 30)
                .shade(cellIndex = 5, count = 12)
                .image()

        val read = reader.read(image, sectionB)

        assertEquals(listOf(3, 0, 0, 30, 0, 12), read.cells.map { it.count })
        assertEquals(sectionB.cells, read.cells.map { it.cell })
        assertEquals(0, read.uncertainMarkCount)
    }

    @Test
    fun `a mark a few pixels off the layout position is still counted`() {
        val read = reader.read(SyntheticSection(sectionB).shade(cellIndex = 0, count = 1, shiftX = 3).image(), sectionB)

        assertTrue(read.bubbles.first().counted)
    }

    @Test
    fun `a bubble with a small mark in the middle is counted but marked unsure`() {
        val read = reader.read(SyntheticSection(sectionB).shade(cellIndex = 0, count = 1, radius = 4.0).image(), sectionB)

        val bubble = read.bubbles.first()
        assertTrue(bubble.counted)
        assertTrue(bubble.unsure)
        assertTrue(bubble.toCheck)
        assertTrue(read.cells.first().toCheck)
        assertEquals(1, read.uncertainMarkCount)
    }

    @Test
    fun `a bubble with an even smaller mark is not counted and not shown to check`() {
        val read = reader.read(SyntheticSection(sectionB).shade(cellIndex = 0, count = 1, radius = 3.0).image(), sectionB)

        val bubble = read.bubbles.first()
        assertFalse(bubble.counted)
        assertTrue(bubble.unsure)
        assertFalse(bubble.toCheck)
        assertFalse(read.cells.first().toCheck)
        assertEquals(0, read.uncertainMarkCount)
    }

    @Test
    fun `a bubble shaded in a hurry with a white middle is counted and sure`() {
        val read = reader.read(SyntheticSection(sectionB).shade(cellIndex = 0, count = 3, hollow = 5.0).image(), sectionB)

        assertEquals(3, read.cells.first().count)
        assertEquals(0, read.uncertainMarkCount)
    }

    @Test
    fun `a bubble shaded in pencil is counted like one in pen`() {
        val read =
            reader.read(
                SyntheticSection(sectionB).shade(cellIndex = 0, count = 4, level = SyntheticSection.PENCIL).image(),
                sectionB,
            )

        assertEquals(4, read.cells.first().count)
        assertEquals(0, read.uncertainMarkCount)
    }

    @Test
    fun `a faint number printed inside an empty bubble is not a mark`() {
        val read = reader.read(SyntheticSection(sectionB).printNumbers(cellIndex = 0).image(), sectionB)

        assertEquals(0, read.cells.first().count)
        assertTrue(read.bubbles.none { it.unsure })
    }

    @Test
    fun `a dotted gray row is not a mark and does not hide one`() {
        val read =
            reader.read(
                SyntheticSection(sectionB).dottedRow(cellIndex = 0).shade(cellIndex = 0, count = 2).image(),
                sectionB,
            )

        assertEquals(2, read.cells.first().count)
        assertTrue(read.bubbles.none { it.unsure })
    }

    @Test
    fun `a photo taken upside down is turned back and gives the same counts`() {
        val upright = SyntheticSection(sectionB).shade(cellIndex = 0, count = 3).shade(cellIndex = 3, count = 7).image()

        val read = reader.read(upright.rotated180(), sectionB)

        assertTrue(read.upsideDown)
        assertEquals(listOf(3, 0, 0, 7, 0, 0), read.cells.map { it.count })
    }

    @Test
    fun `a photo without a readable title is refused`() {
        val failure =
            assertFailsWith<SectionNotReadableException> {
                reader.read(SyntheticSection(sectionB, drawTitle = false).image(), sectionB)
            }

        assertEquals(RefusalReason.ORIENTATION_UNCLEAR, failure.reason)
    }

    @Test
    fun `the rings tell which way up a lopsided section is, even without a readable title`() {
        val section = MnchV21Layout.SECTION_B
        val upright = SyntheticSection(section, drawTitle = false).shade(cellIndex = 0, count = 4).shade(cellIndex = 17, count = 30).image()

        val straight = reader.read(upright, section)
        val turned = reader.read(upright.rotated180(), section)

        assertFalse(straight.upsideDown)
        assertTrue(turned.upsideDown)
        assertEquals(straight.cells.map { it.count }, turned.cells.map { it.count })
        assertEquals(30, turned.cells.last().count)
    }

    @Test
    fun `a section whose rings look the same turned around still needs its title`() {
        val section = NutritionV21Layout.SECTION_C

        val failure =
            assertFailsWith<SectionNotReadableException> {
                reader.read(SyntheticSection(section, drawTitle = false).image(), section)
            }

        assertEquals(RefusalReason.ORIENTATION_UNCLEAR, failure.reason)
    }

    @Test
    fun `a cell whose rows hold different bubbles counts across all of them`() {
        val section = MnchV21Layout.SECTION_D
        val iycf = section.cells.indexOfFirst { it.key == "D | IYCF counselling" }

        val read = reader.read(SyntheticSection(section).shade(cellIndex = iycf, count = 27).image(), section)

        assertEquals(52, section.cells[iycf].let { cell -> cell.rowColumnGroups.sumOf { section.columnGroups[it].size } })
        assertEquals(27, read.cells[iycf].count)
        assertEquals(27, read.cells.sumOf { it.count })
    }

    @Test
    fun `a photo whose rings are away from the layout is refused`() {
        val failure =
            assertFailsWith<SectionNotReadableException> {
                reader.read(SyntheticSection(sectionB, ringShiftX = 6).image(), sectionB)
            }

        assertEquals(RefusalReason.NOT_ALIGNED, failure.reason)
    }

    @Test
    fun `a crop with another section's shape is refused`() {
        reader.checkShape(1180, 740, sectionB)
        RiV21Layout.SECTIONS.filter { it.id != "B" && it.id != "F" }.forEach { other ->
            val failure = assertFailsWith<SectionNotReadableException> { reader.checkShape(1180, 740, other) }
            assertEquals(RefusalReason.WRONG_SHAPE, failure.reason)
        }
    }

    @Test
    fun `a sideways crop of a wide section is refused by its shape`() {
        listOf(RiV21Layout.SECTION_B, RiV21Layout.SECTION_F).forEach { section ->
            val failure = assertFailsWith<SectionNotReadableException> { reader.checkShape(section.workHeight, section.workWidth, section) }
            assertEquals(RefusalReason.WRONG_SHAPE, failure.reason)
        }
    }

    @Test
    fun `another bubble spec scaled with its bubble gives the same decisions`() {
        val bigSpec =
            with(BubbleSpec.RI_V21) {
                copy(
                    inkRadius = inkRadius * SCALE,
                    ringFrom = ringFrom * SCALE,
                    ringUntil = ringUntil * SCALE,
                    outsideFrom = outsideFrom * SCALE,
                    outsideUntil = outsideUntil * SCALE,
                    paperFrom = paperFrom * SCALE,
                    paperTo = paperTo * SCALE,
                    blurSigma = blurSigma * SCALE,
                    ringReach = (ringReach * SCALE).roundToInt(),
                    overlayRadius = overlayRadius * SCALE,
                )
            }
        val bigSection: PaperSection =
            sectionB.copy(
                bubbles = bigSpec,
                workWidth = (sectionB.workWidth * SCALE).roundToInt(),
                workHeight = (sectionB.workHeight * SCALE).roundToInt(),
            )
        val shading: SyntheticSection.() -> SyntheticSection = { shade(cellIndex = 0, count = 3).shade(cellIndex = 4, count = 21) }

        val small = reader.read(SyntheticSection(sectionB).shading().image(), sectionB)
        val big = TallyBubbleReader(bigSpec).read(SyntheticSection(bigSection, scale = SCALE).shading().image(), bigSection)

        assertEquals(small.cells.map { it.count }, big.cells.map { it.count })
        assertEquals(small.bubbles.map { it.counted to it.unsure }, big.bubbles.map { it.counted to it.unsure })
    }

    @Test
    fun `a reader built for one bubble spec refuses a section printed with another`() {
        val other = sectionB.copy(bubbles = BubbleSpec.RI_V21.copy(countedMin = 0.5))

        assertFailsWith<IllegalArgumentException> { reader.read(SyntheticSection(other).image(), other) }
    }

    private companion object {
        const val SCALE = 1.5
    }
}
