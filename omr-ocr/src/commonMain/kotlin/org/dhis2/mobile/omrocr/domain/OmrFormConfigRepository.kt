package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.OmrFormConfig

interface OmrFormConfigRepository {
    /** The printed sections to photograph, or null when the data set isn't read from paper. */
    fun scanPages(dataSetUid: String): List<FormSection>?

    fun configFor(
        dataSetUid: String,
        sectionUid: String?,
    ): OmrFormConfig?
}
