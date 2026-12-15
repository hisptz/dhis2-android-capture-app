package org.dhis2.mobile.omrocr.omr.model

data class Dhis2Target(
    val dataElementUid: String,
    val categoryOptionComboUid: String,
)

/** Where a form's counts are saved for one data set: each cell key's DHIS2 ids. */
data class Dhis2IdSet(
    val name: String,
    val dataSetUid: String,
    val targets: Map<String, Dhis2Target>,
)
