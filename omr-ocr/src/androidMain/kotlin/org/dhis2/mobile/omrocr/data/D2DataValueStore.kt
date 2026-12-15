package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason
import org.hisp.dhis.android.core.D2
import org.hisp.dhis.android.core.dataset.DataSetEditableStatus
import org.hisp.dhis.android.core.dataset.DataSetNonEditableReason
import org.hisp.dhis.android.core.datavalue.DataValueObjectRepository

internal class D2DataValueStore(
    private val d2: D2,
) : DataValueStore {
    override fun notEditableReason(parameters: FormScanParameters): NotEditableReason? =
        when (
            val status =
                d2.dataSetModule().dataSetInstanceService().blockingGetEditableStatus(
                    parameters.dataSetUid,
                    parameters.periodId,
                    parameters.organisationUnitUid,
                    parameters.attributeOptionComboUid,
                )
        ) {
            DataSetEditableStatus.Editable -> null
            is DataSetEditableStatus.NonEditable ->
                when (status.reason) {
                    DataSetNonEditableReason.NO_DATASET_DATA_WRITE_ACCESS -> NotEditableReason.NO_WRITE_ACCESS
                    DataSetNonEditableReason.CLOSED,
                    DataSetNonEditableReason.EXPIRED,
                    DataSetNonEditableReason.PERIOD_NOT_IN_DATA_INPUT_PERIODS,
                    -> NotEditableReason.PERIOD_CLOSED
                    else -> NotEditableReason.NOT_AVAILABLE
                }
        }

    override fun zeroIsSignificant(dataElementUid: String): Boolean = dataElement(dataElementUid)?.zeroIsSignificant() == true

    override fun validate(
        dataElementUid: String,
        value: String,
    ): String {
        require(value.isNotBlank()) { "Blank value for data element $dataElementUid" }
        return dataElement(dataElementUid)
            ?.valueType()
            ?.validator
            ?.validate(value)
            ?.getOrThrow() ?: value
    }

    override fun storedValue(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
    ): String? =
        dataValue(parameters, dataElementUid, categoryOptionComboUid)
            .blockingGet()
            ?.takeUnless { it.deleted() == true }
            ?.value()

    override fun set(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
        value: String,
        comment: String,
    ) {
        dataValue(parameters, dataElementUid, categoryOptionComboUid).apply {
            blockingSet(value)
            setComment(comment)
        }
    }

    override fun delete(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
    ) {
        dataValue(parameters, dataElementUid, categoryOptionComboUid).blockingDeleteIfExist()
    }

    private fun dataElement(uid: String) =
        d2
            .dataElementModule()
            .dataElements()
            .uid(uid)
            .blockingGet()

    private fun dataValue(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
    ): DataValueObjectRepository =
        d2
            .dataValueModule()
            .dataValues()
            .value(
                period = parameters.periodId,
                organisationUnit = parameters.organisationUnitUid,
                dataElement = dataElementUid,
                categoryOptionCombo = categoryOptionComboUid,
                attributeOptionCombo = parameters.attributeOptionComboUid,
                sourceDataSet = parameters.dataSetUid,
            )
}
