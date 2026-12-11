package org.dhis2.mobile.omrocr.omr.forms.mnch

import org.dhis2.mobile.omrocr.omr.model.OmrForm

internal val MNCH_V21_FORM =
    OmrForm(
        id = "mnch-v2.1",
        name = "FARID MNCH Smart Tally Sheet v2.1",
        sections = MnchV21Layout.SECTIONS,
        idSets = MnchV21Dhis2Ids.ALL,
    )
