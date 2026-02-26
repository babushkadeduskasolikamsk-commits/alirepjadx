package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.AdTrackingInfoResult;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.coreapi.internal.identifiers.IdentifierStatus;
import java.util.concurrent.Callable;

/* renamed from: io.appmetrica.analytics.impl.K */
/* loaded from: classes6.dex */
public final class CallableC15733K implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C15972U f46369a;

    public CallableC15733K(C15972U c15972u) {
        this.f46369a = c15972u;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C15972U c15972u = this.f46369a;
        AdTrackingInfoResult adTrackingInfoResultM54300a = C15972U.m54300a(c15972u, c15972u.f46910k);
        C15972U c15972u2 = this.f46369a;
        AdTrackingInfoResult adTrackingInfoResultM54301b = C15972U.m54301b(c15972u2, c15972u2.f46910k);
        C15972U c15972u3 = this.f46369a;
        c15972u.f46912m = new AdvertisingIdsHolder(adTrackingInfoResultM54300a, adTrackingInfoResultM54301b, c15972u3.f46906g.mo54001a(c15972u3.f46902c) ? c15972u3.f46909j.mo53759a(c15972u3.f46910k, new C16631ud()) : new AdTrackingInfoResult(null, IdentifierStatus.UNKNOWN, "identifiers collecting is forbidden for unknown reason"));
        return null;
    }
}
