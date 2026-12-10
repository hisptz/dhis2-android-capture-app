package org.dhis2.mobile.omrocr.domain

/**
 * What saving a scanned value does to the stored one. A scan makes the stored values match the
 * paper: a count is written, and an empty cell clears the stored value unless zero is significant
 * for its data element (DHIS2 doesn't store zeros that aren't).
 */
sealed interface ScannedValueWrite {
    data class Set(
        val value: String,
    ) : ScannedValueWrite

    data object Clear : ScannedValueWrite

    /** Whether this write changes [stored], the value saved now (null when there is none). */
    fun changes(stored: String?): Boolean =
        when (this) {
            is Set -> stored == null || !sameNumber(stored, value)
            Clear -> stored != null
        }

    companion object {
        fun of(
            value: String,
            zeroIsSignificant: Boolean,
        ): ScannedValueWrite = if (value.toDoubleOrNull() == 0.0 && !zeroIsSignificant) Clear else Set(value)

        private fun sameNumber(
            a: String,
            b: String,
        ): Boolean {
            val x = a.toDoubleOrNull()
            val y = b.toDoubleOrNull()
            return if (x != null && y != null) x == y else a == b
        }
    }
}
