package org.dhis2.mobile.omrocr.omr.forms.nutrition

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.dhis2.mobile.omrocr.data.OpenCv
import org.dhis2.mobile.omrocr.omr.GoldenCrops
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import org.junit.runner.RunWith

/** Each section rendered from the template PDF and shaded, upright and upside down; replace with real photos when they come. */
@RunWith(AndroidJUnit4::class)
class NutritionV21TemplateTest {
    @Test
    fun everyTemplateSectionIsReadAsShaded() {
        val summary = GoldenCrops(NUTRITION_V21_FORM, "golden/nutrition").read()
        val problems = summary.problems.joinToString("\n")

        assertEquals(6, summary.photos)
        assertEquals(problems, 0, summary.refused)
        assertEquals(200, summary.values)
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
