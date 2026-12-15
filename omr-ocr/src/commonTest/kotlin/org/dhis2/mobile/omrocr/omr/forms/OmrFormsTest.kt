package org.dhis2.mobile.omrocr.omr.forms

import org.dhis2.mobile.omrocr.omr.forms.ri.RI_V21_FORM
import org.dhis2.mobile.omrocr.omr.model.Dhis2Target
import org.dhis2.mobile.omrocr.omr.model.OmrForm
import kotlin.math.abs
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

class OmrFormsTest {
    @Test
    fun `every registered form passes the registry checks`() {
        val problems = registryProblems(OmrForms.ALL)

        assertTrue(problems.isEmpty(), problems.joinToString("\n"))
    }

    @Test
    fun `finds the form and id set of a registered data set`() {
        val idSet = RI_V21_FORM.idSets.first()

        val found = OmrForms.find(idSet.dataSetUid)

        assertEquals(FormForDataSet(RI_V21_FORM, idSet), found)
    }

    @Test
    fun `finds nothing for a data set that is not read from paper`() {
        assertNull(OmrForms.find("aaaaaaaaaaa"))
    }

    @Test
    fun `an invalid uid is reported`() {
        val broken = RI_V21_FORM.withTargets { it + (it.keys.first() to Dhis2Target("not a uid", "IM4zxmpQ2jy")) }

        assertTrue(registryProblems(listOf(broken)).any { "invalid uid" in it })
    }

    @Test
    fun `a missing target is reported`() {
        val broken = RI_V21_FORM.withTargets { it - it.keys.first() }

        assertTrue(registryProblems(listOf(broken)).any { "has no target" in it })
    }

    @Test
    fun `a target for a key that is not printed is reported`() {
        val broken = RI_V21_FORM.withTargets { it + ("B | Not on paper" to it.values.first()) }

        assertTrue(registryProblems(listOf(broken)).any { "not in the layout" in it })
    }

    @Test
    fun `two keys saved to the same data value are reported`() {
        val broken = RI_V21_FORM.withTargets { targets -> targets.mapValues { targets.values.first() } }

        assertTrue(registryProblems(listOf(broken)).any { "share" in it })
    }

    @Test
    fun `two forms saving to the same data set are reported`() {
        val copy = RI_V21_FORM.copy(id = "copy")

        assertTrue(registryProblems(listOf(RI_V21_FORM, copy)).any { "more than one id set" in it })
    }

    @Test
    fun `a cell key without its section prefix is reported`() {
        val section = RI_V21_FORM.sections.first()
        val cells = section.cells.mapIndexed { i, cell -> if (i == 0) cell.copy(key = "Z | Wrong") else cell }
        val broken = RI_V21_FORM.copy(sections = listOf(section.copy(cells = cells)) + RI_V21_FORM.sections.drop(1))

        assertTrue(registryProblems(listOf(broken)).any { "does not start with" in it })
    }

    @Test
    fun `a position outside the crop is reported`() {
        val section = RI_V21_FORM.sections.first()
        val broken = RI_V21_FORM.copy(sections = listOf(section.copy(columnGroups = listOf(listOf(1.2)) + section.columnGroups.drop(1))))

        assertTrue(registryProblems(listOf(broken)).any { "outside the crop" in it })
    }

    private fun OmrForm.withTargets(change: (Map<String, Dhis2Target>) -> Map<String, Dhis2Target>) =
        copy(idSets = idSets.map { it.copy(targets = change(it.targets)) })

    private fun registryProblems(forms: List<OmrForm>): List<String> {
        val problems = mutableListOf<String>()
        forms
            .flatMap { form -> form.idSets.map { it.dataSetUid } }
            .groupingBy { it }
            .eachCount()
            .filterValues { it > 1 }
            .forEach { (uid, _) -> problems += "Data set $uid has more than one id set" }
        forms.forEach { form -> problems += formProblems(form) }
        return problems
    }

    private fun formProblems(form: OmrForm): List<String> {
        val problems = mutableListOf<String>()
        val name = form.id
        form.sections
            .groupingBy { it.id }
            .eachCount()
            .filterValues { it > 1 }
            .forEach { (id, _) -> problems += "$name: section $id appears more than once" }
        val keys = form.sections.flatMap { section -> section.cells.map { it.key } }
        keys
            .groupingBy { it }
            .eachCount()
            .filterValues { it > 1 }
            .forEach { (key, _) -> problems += "$name: cell key '$key' appears more than once" }

        form.sections.forEach { section ->
            val prefix = "${section.id} | "
            section.cells.filterNot { it.key.startsWith(prefix) }.forEach {
                problems += "$name: cell key '${it.key}' does not start with '$prefix'"
            }
            section.cells.filterNot { cell -> cell.rowColumnGroups.all { it in section.columnGroups.indices } }.forEach {
                problems += "$name: cell '${it.key}' uses a column group that does not exist"
            }
            section.cells.filter { it.rowColumnGroups.size != it.rowsY.size }.forEach {
                problems += "$name: cell '${it.key}' has a column group count that does not match its rows"
            }
            val fractions =
                section.columnGroups.flatten() + section.cells.flatMap { it.rowsY } +
                    with(section.titleBox) { listOf(left, right, top, bottom) }
            if (fractions.any { it <= 0.0 || it >= 1.0 }) {
                problems += "$name: section ${section.id} has a position outside the crop"
            }
            if (section.workWidth <= 0 || section.workHeight <= 0) {
                problems += "$name: section ${section.id} has no work size"
            } else if (abs(section.workWidth.toDouble() / section.workHeight / section.aspect - 1) > ASPECT_MATCH) {
                problems += "$name: section ${section.id} work size does not match its aspect"
            }
        }

        form.idSets.forEach { idSet ->
            val set = "$name/${idSet.name}"
            if (!UID.matches(idSet.dataSetUid)) problems += "$set: invalid uid ${idSet.dataSetUid}"
            (keys - idSet.targets.keys).forEach { problems += "$set: cell '$it' has no target" }
            (idSet.targets.keys - keys.toSet()).forEach { problems += "$set: target '$it' is not in the layout" }
            idSet.targets.forEach { (key, target) ->
                listOf(target.dataElementUid, target.categoryOptionComboUid).filterNot { UID.matches(it) }.forEach {
                    problems += "$set: '$key' has an invalid uid '$it'"
                }
            }
            idSet.targets.entries
                .groupBy({ it.value }, { it.key })
                .filterValues { it.size > 1 }
                .forEach { (target, sharing) -> problems += "$set: $sharing share $target" }
        }
        return problems
    }

    private companion object {
        val UID = Regex("^[a-zA-Z][a-zA-Z0-9]{10}$")
        const val ASPECT_MATCH = 0.01
    }
}
