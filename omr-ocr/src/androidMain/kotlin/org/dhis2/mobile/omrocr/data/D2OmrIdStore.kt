package org.dhis2.mobile.omrocr.data

import kotlinx.coroutines.withContext
import org.dhis2.mobile.commons.coroutine.Dispatcher
import org.dhis2.mobile.omrocr.domain.OMR_ID_STORE_NAMESPACE
import org.dhis2.mobile.omrocr.domain.OmrIdStore
import org.hisp.dhis.android.core.D2

/** Reads the [OMR_ID_STORE_NAMESPACE] entries the SDK downloaded with the metadata. */
internal class D2OmrIdStore(
    private val d2: D2,
    private val dispatcher: Dispatcher,
) : OmrIdStore {
    override suspend fun entry(formId: String): String? =
        withContext(dispatcher.io) {
            d2
                .dataStoreModule()
                .dataStore()
                .value(OMR_ID_STORE_NAMESPACE, formId)
                .blockingGet()
                ?.value()
        }
}
