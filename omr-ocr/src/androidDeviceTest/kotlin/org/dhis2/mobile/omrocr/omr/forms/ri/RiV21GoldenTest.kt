package org.dhis2.mobile.omrocr.omr.forms.ri

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.dhis2.mobile.omrocr.data.OpenCv
import org.dhis2.mobile.omrocr.omr.GoldenCrops
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import org.junit.runner.RunWith

/**
 * The 60 tally photos of the 10 RI sample sheets, cropped as the app does and shrunk to 600 px wide.
 * The recorded decisions have 34 counted bubbles to check (orange rings) in 11 photos, and the app
 * must take exactly the same decision for every bubble.
 */
@RunWith(AndroidJUnit4::class)
class RiV21GoldenTest {
    @Test
    fun everySamplePhotoIsReadAsOnPaperAndAsTheMeasurementReaderReadsIt() {
        val summary = GoldenCrops(RI_V21_FORM, "golden/ri").read()
        val problems = summary.problems.joinToString("\n")

        assertEquals(60, summary.photos)
        assertEquals(problems, 0, summary.refused)
        assertEquals(problems, 0, summary.wrongValues)
        assertEquals(1300, summary.values)
        assertEquals(problems, 0, summary.bubbleMismatches)
        assertEquals(summary.referenceOrangeRings, summary.orangeRings)
        assertTrue("Far more orange rings than measured means the reader changed: $summary", summary.orangeRings <= MAX_ORANGE_RINGS)
    }

    private companion object {
        const val MAX_ORANGE_RINGS = 60

        @BeforeClass
        @JvmStatic
        fun loadOpenCv() {
            assertTrue(OpenCv.isLoaded)
        }
    }
}
