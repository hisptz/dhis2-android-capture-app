package org.dhis2.mobile.omrocr.model

enum class NotEditableReason {
    NO_WRITE_ACCESS,
    PERIOD_CLOSED,
    NOT_AVAILABLE,
}

class DataSetNotEditableException(
    val reason: NotEditableReason,
) : Exception("The data set can't be edited: $reason")
