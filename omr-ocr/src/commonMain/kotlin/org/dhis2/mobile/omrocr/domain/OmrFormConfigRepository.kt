package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet

interface OmrFormConfigRepository {
    /** The printed sections to photograph, or null when the data set isn't read from paper. */
    suspend fun scanPages(dataSetUid: String): List<FormSection>?

    /** Where the counts of a data set read from paper are saved, or null when it isn't read from paper. */
    suspend fun idSetFor(dataSetUid: String): Dhis2IdSet?

    suspend fun configFor(
        dataSetUid: String,
        sectionUid: String?,
    ): OmrFormConfig?
}
