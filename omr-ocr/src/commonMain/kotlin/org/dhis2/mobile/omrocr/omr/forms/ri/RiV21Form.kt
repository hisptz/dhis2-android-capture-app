package org.dhis2.mobile.omrocr.omr.forms.ri

import org.dhis2.mobile.omrocr.omr.model.OmrForm

internal val RI_V21_FORM =
    OmrForm(
        id = "ri-v2.1",
        name = "FARID RI Smart Tally Sheet v2.1",
        sections = RiV21Layout.SECTIONS,
        idSets = RiV21Dhis2Ids.ALL,
    )
