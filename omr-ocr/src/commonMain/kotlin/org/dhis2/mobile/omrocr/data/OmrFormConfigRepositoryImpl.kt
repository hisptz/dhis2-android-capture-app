package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.domain.OmrFormConfigRepository
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.OmrField
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.omr.forms.FormForDataSet
import org.dhis2.mobile.omrocr.omr.forms.OmrForms
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import org.dhis2.mobile.omrocr.omr.model.PaperSection

internal class HardCodedOmrFormConfigRepository(
    private val forms: List<OmrForm> = OmrForms.ALL,
) : OmrFormConfigRepository {
    override fun scanPages(dataSetUid: String): List<FormSection>? =
        OmrForms.find(dataSetUid, forms)?.form?.sections?.map { section ->
            FormSection(uid = section.pageUid, displayName = section.title)
        }

    override fun idSetFor(dataSetUid: String): Dhis2IdSet? = OmrForms.find(dataSetUid, forms)?.idSet

    override fun configFor(
        dataSetUid: String,
        sectionUid: String?,
    ): OmrFormConfig? {
        val registered =
            OmrForms.find(dataSetUid, forms)
                ?: return OmrFormConfig(dataSetUid = dataSetUid, sectionUid = sectionUid, fields = emptyList())
        val section = registered.form.sections.firstOrNull { it.pageUid == sectionUid } ?: return null
        return OmrFormConfig(
            dataSetUid = dataSetUid,
            sectionUid = sectionUid,
            fields = registered.fieldsOf(section),
            paperSection = section,
        )
    }

    private fun FormForDataSet.fieldsOf(section: PaperSection): List<OmrField> =
        section.cells.map { cell ->
            val target =
                checkNotNull(idSet.targets[cell.key]) { "${idSet.name} has no DHIS2 ids for '${cell.key}'" }
            OmrField(
                cellKey = cell.key,
                dataElementUid = target.dataElementUid,
                categoryOptionComboUid = target.categoryOptionComboUid,
            )
        }

    private val PaperSection.pageUid get() = "$PAGE_UID_PREFIX$id"

    private companion object {
        const val PAGE_UID_PREFIX = "omr:"
    }
}
