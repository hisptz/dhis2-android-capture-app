package org.dhis2.mobile.omrocr.data

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.dhis2.mobile.omrocr.omr.model.OmrForm

@Serializable
private data class StoredIdSet(
    val dataSetUid: String,
    val targets: Map<String, StoredTarget>,
)

@Serializable
private data class StoredTarget(
    val dataElement: String,
    val categoryOptionCombo: String,
)

private val storedJson = Json { ignoreUnknownKeys = true }
private val UID = Regex("^[a-zA-Z][a-zA-Z0-9]{10}$")

/** The id set in a data store [entry] for [form]; null unless it maps exactly the form's cells to valid, distinct uids. */
internal fun parseStoredIdSet(
    entry: String,
    form: OmrForm,
): Dhis2IdSet? {
    val stored =
        try {
            storedJson.decodeFromString<StoredIdSet>(entry)
        } catch (e: IllegalArgumentException) {
            return null
        }
    val targets = stored.targets.mapValues { (_, it) -> Dhis2Target(it.dataElement, it.categoryOptionCombo) }
    val cellKeys = form.sections.flatMap { section -> section.cells.map { it.key } }.toSet()
    val valid =
        UID.matches(stored.dataSetUid) &&
            targets.keys == cellKeys &&
            targets.values.all { UID.matches(it.dataElementUid) && UID.matches(it.categoryOptionComboUid) } &&
            targets.values.toSet().size == targets.size
    return if (valid) Dhis2IdSet(name = "${form.name} (data store)", dataSetUid = stored.dataSetUid, targets = targets) else null
}
