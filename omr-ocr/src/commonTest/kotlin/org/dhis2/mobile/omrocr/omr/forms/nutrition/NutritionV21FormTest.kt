package org.dhis2.mobile.omrocr.omr.forms.nutrition

import kotlin.test.Test
import kotlin.test.assertEquals

class NutritionV21FormTest {
    @Test
    fun `the Nutrition sheet has its three tally sections in print order`() {
        assertEquals(listOf("B", "C", "D"), NUTRITION_V21_FORM.sections.map { it.id })
    }

    @Test
    fun `every printed Nutrition value has a cell`() {
        assertEquals(mapOf("B" to 20, "C" to 40, "D" to 40), NUTRITION_V21_FORM.sections.associate { it.id to it.cells.size })
    }

    @Test
    fun `every printed Nutrition bubble is read`() {
        assertEquals(mapOf("B" to 252, "C" to 280, "D" to 280), NUTRITION_V21_FORM.sections.associate { it.id to it.bubbleCount })
    }
}
