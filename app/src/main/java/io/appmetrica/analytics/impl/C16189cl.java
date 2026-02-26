package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.StartupParamsItem;
import io.appmetrica.analytics.StartupParamsItemStatus;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* renamed from: io.appmetrica.analytics.impl.cl */
/* loaded from: classes6.dex */
public final class C16189cl {

    /* renamed from: a */
    public final C16239el f47493a = new C16239el();

    /* renamed from: a */
    public final StartupParamsItem m54678a(IdentifiersResult identifiersResult) {
        String str = identifiersResult.f48947id;
        C16239el c16239el = this.f47493a;
        IdentifierStatus identifierStatus = identifiersResult.status;
        c16239el.getClass();
        int i11 = AbstractC16214dl.f47548a[identifierStatus.ordinal()];
        return new StartupParamsItem(str, i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? i11 != 5 ? StartupParamsItemStatus.UNKNOWN_ERROR : StartupParamsItemStatus.FEATURE_DISABLED : StartupParamsItemStatus.NETWORK_ERROR : StartupParamsItemStatus.INVALID_VALUE_FROM_PROVIDER : StartupParamsItemStatus.PROVIDER_UNAVAILABLE : StartupParamsItemStatus.OK, identifiersResult.errorExplanation);
    }
}
