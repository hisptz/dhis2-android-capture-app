package org.dhis2.mobile.omrocr.omr.forms.ri

import kotlin.test.Test
import kotlin.test.assertEquals

class RiV21FormTest {
    @Test
    fun `the RI sheet has its six tally sections in print order`() {
        assertEquals(listOf("B", "C", "D", "E", "F", "G"), RI_V21_FORM.sections.map { it.id })
    }

    @Test
    fun `every printed RI value has a cell`() {
        assertEquals(130, RI_V21_FORM.sections.sumOf { it.cells.size })
        assertEquals(
            mapOf("B" to 6, "C" to 30, "D" to 30, "E" to 30, "F" to 26, "G" to 8),
            RI_V21_FORM.sections.associate { it.id to it.cells.size },
        )
    }

    @Test
    fun `every printed RI bubble is read`() {
        assertEquals(
            mapOf("B" to 180, "C" to 300, "D" to 300, "E" to 300, "F" to 260, "G" to 96),
            RI_V21_FORM.sections.associate { it.id to it.bubbleCount },
        )
    }

    @Test
    fun `the RI ids are saved to one data set`() {
        assertEquals(listOf("D8b6NdpAPFv"), RI_V21_FORM.idSets.map { it.dataSetUid })
    }
}
