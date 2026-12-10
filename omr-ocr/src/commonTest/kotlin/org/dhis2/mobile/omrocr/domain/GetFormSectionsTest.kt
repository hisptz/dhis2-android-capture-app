package org.dhis2.mobile.omrocr.domain

import kotlinx.coroutines.test.runTest
import org.dhis2.mobile.omrocr.model.FormSection
import org.dhis2.mobile.omrocr.ui.viewmodel.FakeConfigRepository
import org.dhis2.mobile.omrocr.ui.viewmodel.FakeSectionsRepository
import kotlin.test.Test
import kotlin.test.assertEquals

class GetFormSectionsTest {
    private val sectionsRepository = FakeSectionsRepository()
    private val configRepository = FakeConfigRepository()
    private val getFormSections = GetFormSections(repository = sectionsRepository, configRepository = configRepository)

    private val dhis2Section = FormSection(uid = "dhis2Section", displayName = "Immunisation")
    private val printedSection = FormSection(uid = "omr:B", displayName = "B - Children vaccinated")

    @Test
    fun `a data set read from paper shows its printed sections`() =
        runTest {
            sectionsRepository.sections = listOf(dhis2Section)
            configRepository.pages = listOf(printedSection)

            assertEquals(listOf(printedSection), getFormSections("dataSet").getOrThrow())
        }

    @Test
    fun `any other data set shows its DHIS2 sections`() =
        runTest {
            sectionsRepository.sections = listOf(dhis2Section)

            assertEquals(listOf(dhis2Section), getFormSections("dataSet").getOrThrow())
        }
}
