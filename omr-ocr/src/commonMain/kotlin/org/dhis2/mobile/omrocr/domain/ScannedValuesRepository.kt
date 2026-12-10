package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.SaveScannedValuesSummary
import org.dhis2.mobile.omrocr.model.ScannedDataValue

interface ScannedValuesRepository {
    /** Why values can't be entered for this data set instance, or null when they can. */
    suspend fun notEditableReason(parameters: FormScanParameters): Result<NotEditableReason?>

    /** How many values already stored for this data set instance saving [values] would change or clear. */
    suspend fun countChanges(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<Int>

    /**
     * Makes the stored values match [values]. Fails with
     * [org.dhis2.mobile.omrocr.model.DataSetNotEditableException] when nothing may be saved.
     */
    suspend fun saveValues(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<SaveScannedValuesSummary>
}
