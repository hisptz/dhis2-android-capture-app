package org.dhis2.mobile.omrocr.domain

import kotlinx.coroutines.CancellationException
import org.dhis2.mobile.commons.domain.UseCase
import org.dhis2.mobile.omrocr.model.FormSection

/** The scan tiles: the form's printed sections once its ids are checked, else the data set's sections. */
class GetFormSections(
    private val repository: FormSectionsRepository,
    private val configRepository: OmrFormConfigRepository,
    private val targetsChecker: OmrTargetsChecker,
) : UseCase<String, List<FormSection>> {
    override suspend fun invoke(input: String): Result<List<FormSection>> =
        try {
            val pages = configRepository.scanPages(input)
            if (pages == null) {
                Result.success(repository.sections(input))
            } else {
                checkTargets(input)
                Result.success(pages)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }

    private suspend fun checkTargets(dataSetUid: String) {
        val problems =
            try {
                targetsChecker.problems(checkNotNull(configRepository.idSetFor(dataSetUid)))
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                throw ScanSetupException(problems = emptyList(), cause = e)
            }
        if (problems.isNotEmpty()) throw ScanSetupException(problems)
    }
}
