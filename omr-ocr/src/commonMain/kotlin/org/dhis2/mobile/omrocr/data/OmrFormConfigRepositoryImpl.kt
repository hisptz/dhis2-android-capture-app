package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.CancellationException
import org.dhis2.mobile.omrocr.domain.OmrFormConfigRepository
import org.dhis2.mobile.omrocr.domain.OmrIdStore
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.domain.omrIdStoreKey
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.model.OmrField
import org.dhis2.mobile.omrocr.model.OmrFormConfig
import org.dhis2.mobile.omrocr.omr.forms.FormForDataSet
import org.dhis2.mobile.omrocr.omr.forms.OmrForms
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import org.dhis2.mobile.omrocr.omr.model.PaperSection

/** Built-in layouts with each form's ids from the server data store when they are valid, else the built-in ids. */
internal class OmrFormConfigRepositoryImpl(
    private val forms: List<OmrForm> = OmrForms.ALL,
    private val idStore: OmrIdStore? = null,
    private val targetsChecker: OmrTargetsChecker? = null,
) : OmrFormConfigRepository {
    private val storedIdSets = mutableMapOf<String, Dhis2IdSet?>()

    override suspend fun scanPages(dataSetUid: String): List<FormSection>? =
        find(dataSetUid)?.form?.sections?.map { section ->
            FormSection(uid = section.pageUid, displayName = section.title)
        }

    override suspend fun idSetFor(dataSetUid: String): Dhis2IdSet? = find(dataSetUid)?.idSet

    override suspend fun configFor(
        dataSetUid: String,
        sectionUid: String?,
    ): OmrFormConfig? {
        val registered =
            find(dataSetUid)
                ?: return OmrFormConfig(dataSetUid = dataSetUid, sectionUid = sectionUid, fields = emptyList())
        val section = registered.form.sections.firstOrNull { it.pageUid == sectionUid } ?: return null
        return OmrFormConfig(
            dataSetUid = dataSetUid,
            sectionUid = sectionUid,
            fields = registered.fieldsOf(section),
            paperSection = section,
        )
    }

    private suspend fun find(dataSetUid: String): FormForDataSet? =
        forms.firstNotNullOfOrNull { form ->
            val idSet =
                storedIdSet(form)?.takeIf { it.dataSetUid == dataSetUid }
                    ?: form.idSets.firstOrNull { it.dataSetUid == dataSetUid }
            idSet?.let { FormForDataSet(form, it) }
        }

    private suspend fun storedIdSet(form: OmrForm): Dhis2IdSet? {
        if (form.id !in storedIdSets) storedIdSets[form.id] = loadStoredIdSet(form)
        return storedIdSets[form.id]
    }

    private suspend fun loadStoredIdSet(form: OmrForm): Dhis2IdSet? =
        try {
            val idSet = idStore?.entry(omrIdStoreKey(form.id))?.let { parseStoredIdSet(it, form) }
            idSet?.takeIf { targetsChecker?.problems(it).isNullOrEmpty() }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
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
