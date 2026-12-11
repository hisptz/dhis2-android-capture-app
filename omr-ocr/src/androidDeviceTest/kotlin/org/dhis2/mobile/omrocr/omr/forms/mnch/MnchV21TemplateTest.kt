package org.dhis2.mobile.omrocr.omr.forms.mnch

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.dhis2.mobile.omrocr.data.OpenCv
import org.dhis2.mobile.omrocr.omr.GoldenCrops
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import org.junit.runner.RunWith

/** Template renders (upright and upside down) and real photo crops of every section must read as shaded. */
@RunWith(AndroidJUnit4::class)
class MnchV21TemplateTest {
    @Test
    fun everyTemplateSectionIsReadAsShaded() {
        val summary = GoldenCrops(MNCH_V21_FORM, "golden/mnch").read()
        val problems = summary.problems.joinToString("\n")

        assertEquals(17, summary.photos)
        assertEquals(problems, 0, summary.refused)
        assertEquals(447, summary.values)
        assertEquals(problems, 0, summary.wrongValues)
        assertEquals(problems, 0, summary.wrongWithWhiteCentres)
        assertEquals(problems, 0, summary.wrongInPencil)
    }

    private companion object {
        @BeforeClass
        @JvmStatic
        fun loadOpenCv() {
            assertTrue(OpenCv.isLoaded)
        }
    }
}
