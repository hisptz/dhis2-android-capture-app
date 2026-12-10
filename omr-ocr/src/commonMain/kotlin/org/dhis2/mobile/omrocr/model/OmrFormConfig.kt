package org.dhis2.mobile.omrocr.model

import org.dhis2.mobile.omrocr.omr.model.PaperSection

/**
 * What to read on one photographed page and which data value each printed cell belongs to.
 *
 * [paperSection] is null when the page has no registered paper layout: the photo is then only kept
 * as a preview and no value is read.
 */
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
