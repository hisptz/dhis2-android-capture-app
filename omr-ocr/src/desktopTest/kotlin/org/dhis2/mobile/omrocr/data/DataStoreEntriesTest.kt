package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.omr.forms.OmrForms
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class DataStoreEntriesTest {
    @Test
    fun `each form's data store entry file holds exactly its built-in ids`() {
        OmrForms.ALL.forEach { form ->
            val stored = assertNotNull(parseStoredIdSet(File("datastore/${form.id}.json").readText(), form), "datastore/${form.id}.json")
            val builtIn = form.idSets.single()

            assertEquals(builtIn.dataSetUid, stored.dataSetUid)
            assertEquals(builtIn.targets, stored.targets)
        }
    }
}
