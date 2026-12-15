package org.dhis2.mobile.omrocr.omr.forms.nutrition

import org.dhis2.mobile.omrocr.omr.model.OmrForm

internal val NUTRITION_V21_FORM =
    OmrForm(
        id = "nutrition-v2.1",
        name = "FARID Nutrition Smart Tally Sheet v2.1",
        sections = NutritionV21Layout.SECTIONS,
        idSets = NutritionV21Dhis2Ids.ALL,
    )
