package org.dhis2.mobile.omrocr.omr.forms.ri

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.dhis2.mobile.omrocr.data.OpenCv
import org.dhis2.mobile.omrocr.omr.GoldenCrops
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import org.junit.runner.RunWith

/** 63 app-cropped RI photos (59 sample sheets, 4 phone photos, one with a worn corner square) must read as on paper. */
@RunWith(AndroidJUnit4::class)
class RiV21GoldenTest {
    @Test
    fun everySamplePhotoIsReadAsOnPaper() {
        val summary = GoldenCrops(RI_V21_FORM, "golden/ri").read()
        val problems = summary.problems.joinToString("\n")

        assertEquals(63, summary.photos)
        assertEquals(problems, 0, summary.refused)
        assertEquals(1386, summary.values)
        assertEquals(problems, 0, summary.wrongValues)
        assertEquals(problems, 0, summary.wrongWithWhiteCentres)
        assertEquals(problems, 0, summary.wrongInPencil)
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
