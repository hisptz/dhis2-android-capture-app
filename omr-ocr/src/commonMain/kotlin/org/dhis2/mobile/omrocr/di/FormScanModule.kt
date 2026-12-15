package org.dhis2.mobile.omrocr.di

import org.dhis2.mobile.omrocr.data.OmrFormConfigRepositoryImpl
import org.dhis2.mobile.omrocr.domain.CountScannedValueChanges
import org.dhis2.mobile.omrocr.domain.GetFormSections
import org.dhis2.mobile.omrocr.domain.GetNotEditableReason
import org.dhis2.mobile.omrocr.domain.OmrFormConfigRepository
import org.dhis2.mobile.omrocr.domain.ReadScannedForm
import org.dhis2.mobile.omrocr.domain.SaveScannedValues
import org.dhis2.mobile.omrocr.ui.viewmodel.FormScanViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

internal expect val formScanPlatformModule: Module

val formScanModule =
    module {
        includes(formScanPlatformModule)

        factory<OmrFormConfigRepository> { OmrFormConfigRepositoryImpl(idStore = getOrNull(), targetsChecker = get()) }
        factory { GetFormSections(repository = get(), configRepository = get(), targetsChecker = get()) }
        factory { ReadScannedForm(configRepository = get(), formImageProcessor = get()) }
        factory { SaveScannedValues(repository = get()) }
        factory { CountScannedValueChanges(repository = get()) }
        factory { GetNotEditableReason(repository = get()) }

        viewModel { params ->
            FormScanViewModel(
                parameters = params.get(),
                getFormSections = get(),
                readScannedForm = get(),
                saveScannedValues = get(),
                countScannedValueChanges = get(),
                getNotEditableReason = get(),
            )
        }
    }
