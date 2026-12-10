package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.commons.domain.UseCase
import org.dhis2.mobile.omrocr.model.FormScanParameters
import org.dhis2.mobile.omrocr.model.NotEditableReason

class GetNotEditableReason(
    private val repository: ScannedValuesRepository,
) : UseCase<FormScanParameters, NotEditableReason?> {
    override suspend fun invoke(input: FormScanParameters): Result<NotEditableReason?> = repository.notEditableReason(input)
}
