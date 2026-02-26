package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.identifiers.AdvertisingIdsHolder;
import io.appmetrica.analytics.internal.IdentifiersResult;
import java.util.HashMap;
import java.util.concurrent.ExecutionException;

/* renamed from: io.appmetrica.analytics.impl.q4 */
/* loaded from: classes6.dex */
public final class C16522q4 {

    /* renamed from: a */
    public final C15803Ml f48373a;

    /* renamed from: b */
    public final C15972U f48374b;

    /* renamed from: c */
    public final Context f48375c;

    public C16522q4(C15803Ml c15803Ml, C15972U c15972u, Context context) {
        this.f48373a = c15803Ml;
        this.f48374b = c15972u;
        this.f48375c = context;
    }

    /* renamed from: a */
    public final C16497p4 m55248a(HashMap map) throws ExecutionException, InterruptedException {
        C16539ql c16539qlM54069e = this.f48373a.m54069e();
        C15972U c15972u = this.f48374b;
        Context context = this.f48375c;
        c15972u.getClass();
        AdvertisingIdsHolder advertisingIdsHolderMo54304a = c15972u.mo54304a(context, new C16631ud());
        return new C16497p4(C16497p4.m55218a(c16539qlM54069e.f48419d), C16497p4.m55218a(c16539qlM54069e.f48416a), C16497p4.m55218a(c16539qlM54069e.f48417b), C16497p4.m55218a(c16539qlM54069e.f48425j), C16497p4.m55218a(c16539qlM54069e.f48424i), C16497p4.m55218a(AbstractC16055Xa.m54430a(AbstractC15899Ql.m54161a(c16539qlM54069e.f48426k))), C16497p4.m55218a(AbstractC16055Xa.m54430a(map)), new IdentifiersResult(advertisingIdsHolderMo54304a.getGoogle().mAdTrackingInfo == null ? null : advertisingIdsHolderMo54304a.getGoogle().mAdTrackingInfo.advId, advertisingIdsHolderMo54304a.getGoogle().mStatus, advertisingIdsHolderMo54304a.getGoogle().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderMo54304a.getHuawei().mAdTrackingInfo == null ? null : advertisingIdsHolderMo54304a.getHuawei().mAdTrackingInfo.advId, advertisingIdsHolderMo54304a.getHuawei().mStatus, advertisingIdsHolderMo54304a.getHuawei().mErrorExplanation), new IdentifiersResult(advertisingIdsHolderMo54304a.getYandex().mAdTrackingInfo == null ? null : advertisingIdsHolderMo54304a.getYandex().mAdTrackingInfo.advId, advertisingIdsHolderMo54304a.getYandex().mStatus, advertisingIdsHolderMo54304a.getYandex().mErrorExplanation), C16497p4.m55218a(AbstractC16055Xa.m54431a(c16539qlM54069e.f48423h)), AbstractC15682Hm.m53874a(), c16539qlM54069e.f48430o + c16539qlM54069e.f48413A.f46608a, C16497p4.m55216a(c16539qlM54069e.f48429n.f45957f));
    }
}
