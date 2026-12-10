package org.dhis2.mobile.omrocr.domain

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ScannedValueWriteTest {
    @Test
    fun `a count above zero is written`() {
        assertEquals(ScannedValueWrite.Set("3"), ScannedValueWrite.of("3", zeroIsSignificant = false))
    }

    @Test
    fun `a zero clears the stored value when zero is not significant`() {
        assertEquals(ScannedValueWrite.Clear, ScannedValueWrite.of("0", zeroIsSignificant = false))
    }

    @Test
    fun `a zero is written when zero is significant`() {
        assertEquals(ScannedValueWrite.Set("0"), ScannedValueWrite.of("0", zeroIsSignificant = true))
    }

    @Test
    fun `writing a different number changes the stored value`() {
        assertTrue(ScannedValueWrite.Set("3").changes("5"))
        assertTrue(ScannedValueWrite.Set("3").changes(null))
    }

    @Test
    fun `writing the same number does not change the stored value`() {
        assertFalse(ScannedValueWrite.Set("3").changes("3"))
        assertFalse(ScannedValueWrite.Set("3").changes("3.0"))
    }

    @Test
    fun `clearing changes only a value that is stored`() {
        assertTrue(ScannedValueWrite.Clear.changes("2"))
        assertFalse(ScannedValueWrite.Clear.changes(null))
    }
}
