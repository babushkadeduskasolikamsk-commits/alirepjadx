package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.Callable;

/* renamed from: io.appmetrica.analytics.impl.L */
/* loaded from: classes6.dex */
public final class CallableC15757L implements Callable {

    /* renamed from: a */
    public final /* synthetic */ Context f46417a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC16211di f46418b;

    /* renamed from: c */
    public final /* synthetic */ C15972U f46419c;

    public CallableC15757L(C15972U c15972u, Context context, InterfaceC16211di interfaceC16211di) {
        this.f46419c = c15972u;
        this.f46417a = context;
        this.f46418b = interfaceC16211di;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        AdvertisingIdsHolder advertisingIdsHolder = this.f46419c.f46912m;
        C15972U c15972u = this.f46419c;
        AdTrackingInfoResult adTrackingInfoResultM54300a = C15972U.m54300a(c15972u, this.f46417a);
        AdTrackingInfoResult google = advertisingIdsHolder.getGoogle();
        IdentifierStatus identifierStatus = adTrackingInfoResultM54300a.mStatus;
        IdentifierStatus identifierStatus2 = IdentifierStatus.OK;
        if (identifierStatus != identifierStatus2) {
            adTrackingInfoResultM54300a = new AdTrackingInfoResult(google.mAdTrackingInfo, identifierStatus, adTrackingInfoResultM54300a.mErrorExplanation);
        }
        AdTrackingInfoResult adTrackingInfoResultM54301b = C15972U.m54301b(this.f46419c, this.f46417a);
        AdTrackingInfoResult huawei = advertisingIdsHolder.getHuawei();
        IdentifierStatus identifierStatus3 = adTrackingInfoResultM54301b.mStatus;
        if (identifierStatus3 != identifierStatus2) {
            adTrackingInfoResultM54301b = new AdTrackingInfoResult(huawei.mAdTrackingInfo, identifierStatus3, adTrackingInfoResultM54301b.mErrorExplanation);
        }
        C15972U c15972u2 = this.f46419c;
        AdTrackingInfoResult adTrackingInfoResultMo53759a = c15972u2.f46906g.mo54001a(c15972u2.f46902c) ? c15972u2.f46909j.mo53759a(this.f46417a, this.f46418b) : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason");
        AdTrackingInfoResult yandex = advertisingIdsHolder.getYandex();
        IdentifierStatus identifierStatus4 = adTrackingInfoResultMo53759a.mStatus;
        if (identifierStatus4 != identifierStatus2) {
            adTrackingInfoResultMo53759a = new AdTrackingInfoResult(yandex.mAdTrackingInfo, identifierStatus4, adTrackingInfoResultMo53759a.mErrorExplanation);
        }
        c15972u.f46912m = new AdvertisingIdsHolder(adTrackingInfoResultM54300a, adTrackingInfoResultM54301b, adTrackingInfoResultMo53759a);
        return null;
    }
}
