package org.dhis2.mobile.omrocr.data

import org.dhis2.mobile.omrocr.domain.OmrTargetProblem
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.omr.model.Dhis2IdSet

class UncheckedOmrTargetsChecker : OmrTargetsChecker {
    override suspend fun problems(idSet: Dhis2IdSet): List<OmrTargetProblem> = emptyList()
}
