package org.dhis2.mobile.omrocr.domain

import org.dhis2.mobile.commons.domain.UseCase

class CountScannedValueChanges(
    private val repository: ScannedValuesRepository,
) : UseCase<SaveScannedValues.Input, Int> {
    override suspend fun invoke(input: SaveScannedValues.Input): Result<Int> = repository.countChanges(input.parameters, input.values)
}
