package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withContext
import org.dhis2.mobile.commons.coroutine.Dispatcher
import org.dhis2.mobile.commons.error.DomainErrorMapper
import org.dhis2.mobile.commons.error.withDomainErrors
import org.dhis2.mobile.omrocr.domain.ScannedValueWrite
import org.dhis2.mobile.omrocr.domain.ScannedValuesRepository
import org.dhis2.mobile.omrocr.model.DataSetNotEditableException
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.SaveScannedValuesSummary
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import timber.log.Timber

private const val OMR_COMMENT_PREFIX = "OMR: "

/**
 * Saves scanned values straight into the device's DHIS2 database. Values are written one by one,
 * without a transaction: a value that fails is logged and counted, and saving again is safe because
 * every write is idempotent.
 */
internal class ScannedValuesRepositoryImpl(
    private val store: DataValueStore,
    private val domainErrorMapper: DomainErrorMapper,
    private val dispatcher: Dispatcher,
) : ScannedValuesRepository {
    override suspend fun notEditableReason(parameters: FormScanParameters): Result<NotEditableReason?> =
        runOnStore { store.notEditableReason(parameters) }

    override suspend fun countChanges(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<Int> =
        runOnStore {
            values.count { scanned ->
                val stored = store.storedValue(parameters, scanned.dataElementUid, scanned.categoryOptionComboUid)
                stored != null && writeFor(scanned).changes(stored)
            }
        }

    override suspend fun saveValues(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<SaveScannedValuesSummary> =
        runOnStore {
            store.notEditableReason(parameters)?.let { throw DataSetNotEditableException(it) }
            var savedCount = 0
            var removedCount = 0
            var failedCount = 0
            values.forEach { scanned ->
                try {
                    when (saveValue(parameters, scanned)) {
                        SaveOutcome.SAVED -> savedCount++
                        SaveOutcome.REMOVED -> removedCount++
                        SaveOutcome.UNCHANGED -> Unit
                    }
                } catch (e: CancellationException) {
                    throw e
                } catch (e: Exception) {
                    failedCount++
                    Timber.w(
                        e,
                        "OMR value not saved: '%s' (data element %s, category option combo %s) = '%s'",
                        scanned.cellKey,
                        scanned.dataElementUid,
                        scanned.categoryOptionComboUid,
                        scanned.value,
                    )
                }
            }
            SaveScannedValuesSummary(savedCount = savedCount, removedCount = removedCount, failedCount = failedCount)
        }

    private fun saveValue(
        parameters: FormScanParameters,
        scanned: ScannedDataValue,
    ): SaveOutcome =
        when (val write = writeFor(scanned)) {
            is ScannedValueWrite.Set -> {
                val value = store.validate(scanned.dataElementUid, write.value)
                store.set(
                    parameters = parameters,
                    dataElementUid = scanned.dataElementUid,
                    categoryOptionComboUid = scanned.categoryOptionComboUid,
                    value = value,
                    comment = "$OMR_COMMENT_PREFIX$value",
                )
                SaveOutcome.SAVED
            }
            ScannedValueWrite.Clear -> {
                if (store.storedValue(parameters, scanned.dataElementUid, scanned.categoryOptionComboUid) == null) {
                    SaveOutcome.UNCHANGED
                } else {
                    store.delete(parameters, scanned.dataElementUid, scanned.categoryOptionComboUid)
                    SaveOutcome.REMOVED
                }
            }
        }

    private fun writeFor(scanned: ScannedDataValue) =
        ScannedValueWrite.of(scanned.value, zeroIsSignificant = store.zeroIsSignificant(scanned.dataElementUid))

    private suspend fun <T> runOnStore(block: () -> T): Result<T> =
        try {
            withContext(dispatcher.io) {
                domainErrorMapper.withDomainErrors { Result.success(block()) }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }

    private enum class SaveOutcome { SAVED, REMOVED, UNCHANGED }
}
