package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfo;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;

/* renamed from: io.appmetrica.analytics.impl.H */
/* loaded from: classes6.dex */
public final class C15659H implements InterfaceC15584E {

    /* renamed from: a */
    public final InterfaceC15584E f46164a;

    public C15659H(@NonNull InterfaceC15584E interfaceC15584E) {
        this.f46164a = interfaceC15584E;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15584E
    @NonNull
    /* renamed from: a */
    public final AdTrackingInfoResult mo53758a(@NonNull Context context) {
        return m53838a(new C15609F(this, context));
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15584E
    @NonNull
    /* renamed from: a */
    public final AdTrackingInfoResult mo53759a(@NonNull Context context, @NonNull InterfaceC16211di interfaceC16211di) {
        return m53838a(new C15634G(this, context, interfaceC16211di));
    }

    /* renamed from: a */
    public static AdTrackingInfoResult m53838a(Provider provider) {
        AdTrackingInfoResult adTrackingInfoResult = (AdTrackingInfoResult) provider.get();
        AdTrackingInfo adTrackingInfo = adTrackingInfoResult.mAdTrackingInfo;
        return (adTrackingInfo == null || !"00000000-0000-0000-0000-000000000000".equals(adTrackingInfo.advId)) ? adTrackingInfoResult : new AdTrackingInfoResult(null, IdentifierStatus.INVALID_ADV_ID, "AdvId is invalid: 00000000-0000-0000-0000-000000000000");
    }
}
