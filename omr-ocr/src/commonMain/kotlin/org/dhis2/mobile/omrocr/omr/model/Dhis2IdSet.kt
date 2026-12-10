package org.dhis2.mobile.omrocr.omr.model

data class Dhis2Target(
    val dataElementUid: String,
    val categoryOptionComboUid: String,
)

/**
 * Where the counts of one printed form are saved, for one DHIS2 data set.
 *
 * [targets] maps each cell key of the form's layout to its DHIS2 ids. [name] is only used in logs.
 */
data class Dhis2IdSet(
    val name: String,
    val dataSetUid: String,
    val targets: Map<String, Dhis2Target>,
)
