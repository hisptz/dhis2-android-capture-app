package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason

/** The few blocking SDK calls saving scanned values needs, for one data set instance. */
internal interface DataValueStore {
    fun notEditableReason(parameters: FormScanParameters): NotEditableReason?

    fun zeroIsSignificant(dataElementUid: String): Boolean

    /** [value] as it is stored for this data element; throws when the value isn't valid for it. */
    fun validate(
        dataElementUid: String,
        value: String,
    ): String

    /** The stored value, or null when there is none or it is deleted. */
    fun storedValue(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
    ): String?

    fun set(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
        value: String,
        comment: String,
    )

    fun delete(
        parameters: FormScanParameters,
        dataElementUid: String,
        categoryOptionComboUid: String,
    )
}
