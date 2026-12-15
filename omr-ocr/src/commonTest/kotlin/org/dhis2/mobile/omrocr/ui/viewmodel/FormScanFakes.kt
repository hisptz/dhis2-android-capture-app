package org.dhis2.mobile.omrocr.ui.viewmodel

import androidx.compose.ui.graphics.ImageBitmap
import org.dhis2.mobile.omrocr.domain.FormImageProcessor
import org.dhis2.mobile.omrocr.domain.FormSectionsRepository
import org.dhis2.mobile.omrocr.domain.OmrFormConfigRepository
import org.dhis2.mobile.omrocr.domain.OmrTargetProblem
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.domain.ScannedValuesRepository
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.FormScanResult
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.model.SaveScannedValuesSummary
import org.dhis2.mobile.omrocr.model.ScannedDataValue
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet

class FakeFormImageProcessor : FormImageProcessor {
    val results = ArrayDeque<FormScanResult>()
    var failure: Exception? = null

    override suspend fun process(
        image: ImageBitmap,
        config: OmrFormConfig,
    ): FormScanResult {
        failure?.let { throw it }
        return results.removeFirst()
    }
}

class FakeConfigRepository : OmrFormConfigRepository {
    var hasConfig = true
    var pages: List<FormSection>? = null
    var idSet: Dhis2IdSet? = null

    override suspend fun scanPages(dataSetUid: String): List<FormSection>? = pages

    override suspend fun idSetFor(dataSetUid: String): Dhis2IdSet? = idSet

    override suspend fun configFor(
        dataSetUid: String,
        sectionUid: String?,
    ): OmrFormConfig? =
        if (hasConfig) {
            OmrFormConfig(dataSetUid = dataSetUid, sectionUid = sectionUid, fields = emptyList())
        } else {
            null
        }
}

class FakeSectionsRepository : FormSectionsRepository {
    var sections: List<FormSection> = emptyList()
    var failure: Exception? = null

    override suspend fun sections(dataSetUid: String): List<FormSection> {
        failure?.let { throw it }
        return sections
    }
}

class FakeScannedValuesRepository : ScannedValuesRepository {
    val savedRequests = mutableListOf<Pair<FormScanParameters, List<ScannedDataValue>>>()
    val countRequests = mutableListOf<List<ScannedDataValue>>()
    var failure: Exception? = null
    var notEditableReason: NotEditableReason? = null
    var changes = 0
    var failedCount = 0

    override suspend fun notEditableReason(parameters: FormScanParameters): Result<NotEditableReason?> = Result.success(notEditableReason)

    override suspend fun countChanges(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<Int> {
        countRequests.add(values)
        return Result.success(changes)
    }

    override suspend fun saveValues(
        parameters: FormScanParameters,
        values: List<ScannedDataValue>,
    ): Result<SaveScannedValuesSummary> {
        savedRequests.add(parameters to values)
        return failure?.let { Result.failure(it) }
            ?: Result.success(SaveScannedValuesSummary(savedCount = values.size - failedCount, failedCount = failedCount))
    }
}

class FakeTargetsChecker : OmrTargetsChecker {
    var problems: List<OmrTargetProblem> = emptyList()
    var failure: Exception? = null
    val checked = mutableListOf<Dhis2IdSet>()

    override suspend fun problems(idSet: Dhis2IdSet): List<OmrTargetProblem> {
        checked.add(idSet)
        failure?.let { throw it }
        return problems
    }
}
