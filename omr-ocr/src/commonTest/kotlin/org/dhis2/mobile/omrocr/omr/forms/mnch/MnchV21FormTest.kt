package org.dhis2.mobile.omrocr.omr.forms.mnch

import kotlin.test.Test
import kotlin.test.assertEquals

class MnchV21FormTest {
    @Test
    fun `the MNCH sheet has its five tally sections in print order`() {
        assertEquals(listOf("B", "C", "D", "E", "F"), MNCH_V21_FORM.sections.map { it.id })
    }

    @Test
    fun `every printed MNCH value has a cell`() {
        assertEquals(
            mapOf("B" to 18, "C" to 32, "D" to 15, "E" to 44, "F" to 19),
            MNCH_V21_FORM.sections.associate { it.id to it.cells.size },
        )
    }

    @Test
    fun `every printed MNCH bubble is read`() {
        assertEquals(
            mapOf("B" to 365, "C" to 337, "D" to 332, "E" to 208, "F" to 287),
            MNCH_V21_FORM.sections.associate { it.id to it.bubbleCount },
        )
    }
}
