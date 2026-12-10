package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.domain.ScannedValuesRepository
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.SaveScannedValuesSummary
import org.dhis2.mobile.omrocr.model.ScannedDataValue

class UnsupportedScannedValuesRepository : ScannedValuesRepository {
    override suspend fun notEditableReason(parameters: FormScanParameters): Result<NotEditableReason?> = unsupported()

    override suspend fun countChanges(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<Int> = unsupported()

    override suspend fun saveValues(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<SaveScannedValuesSummary> = unsupported()

    private fun <T> unsupported(): Result<T> =
        Result.failure(UnsupportedOperationException("Saving scanned values is not available on desktop"))
}
