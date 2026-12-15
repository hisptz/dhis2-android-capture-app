package org.dhis2.mobile.omrocr.di

import org.dhis2.mobile.omrocr.data.D2DataValueStore
import org.dhis2.mobile.omrocr.data.D2OmrIdStore
import org.dhis2.mobile.omrocr.data.FormSectionsRepositoryImpl
import org.dhis2.mobile.omrocr.data.OmrTargetsCheckerImpl
import org.dhis2.mobile.omrocr.data.OpenCvFormImageProcessor
import org.dhis2.mobile.omrocr.data.ScannedValuesRepositoryImpl
import org.dhis2.mobile.omrocr.domain.FormImageProcessor
import org.dhis2.mobile.omrocr.domain.FormSectionsRepository
import org.dhis2.mobile.omrocr.domain.OmrIdStore
import org.dhis2.mobile.omrocr.domain.OmrTargetsChecker
import org.dhis2.mobile.omrocr.domain.ScannedValuesRepository
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val formScanPlatformModule: Module =
    module {
        factory<FormImageProcessor> { OpenCvFormImageProcessor() }
        factory<FormSectionsRepository> { FormSectionsRepositoryImpl(d2 = get(), dispatcher = get()) }
        factory<OmrTargetsChecker> { OmrTargetsCheckerImpl(d2 = get(), dispatcher = get()) }
        factory<OmrIdStore> { D2OmrIdStore(d2 = get(), dispatcher = get()) }
        factory<ScannedValuesRepository> {
            ScannedValuesRepositoryImpl(store = D2DataValueStore(d2 = get()), domainErrorMapper = get(), dispatcher = get())
        }
    }
