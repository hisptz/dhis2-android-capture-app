package org.dhis2.mobile.omrocr.model

import org.dhis2.mobile.omrocr.omr.model.PaperSection

/** What to read on one page and where each cell is saved; no [paperSection] means preview only. */
data class OmrFormConfig(
    val dataSetUid: String,
    val sectionUid: String?,
    val fields: List<OmrField>,
    val paperSection: PaperSection? = null,
)

data class OmrField(
    val cellKey: String,
    val dataElementUid: String,
    val categoryOptionComboUid: String,
)
