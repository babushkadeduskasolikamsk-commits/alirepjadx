package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.k3 */
/* loaded from: classes6.dex */
public final class C16371k3 implements ProtobufConverter {
    /* renamed from: a */
    public static C15487A2 m55036a(BillingInfo billingInfo) {
        C15487A2 c15487a2 = new C15487A2();
        int i11 = AbstractC16346j3.f47945a[billingInfo.type.ordinal()];
        c15487a2.f45858a = i11 != 1 ? i11 != 2 ? 1 : 3 : 2;
        c15487a2.f45859b = billingInfo.productId;
        c15487a2.f45860c = billingInfo.purchaseToken;
        c15487a2.f45861d = billingInfo.purchaseTime;
        c15487a2.f45862e = billingInfo.sendTime;
        return c15487a2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final /* bridge */ /* synthetic */ Object fromModel(Object obj) {
        return m55036a((BillingInfo) obj);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        C15487A2 c15487a2 = (C15487A2) obj;
        int i11 = c15487a2.f45858a;
        return new BillingInfo(i11 != 2 ? i11 != 3 ? ProductType.UNKNOWN : ProductType.SUBS : ProductType.INAPP, c15487a2.f45859b, c15487a2.f45860c, c15487a2.f45861d, c15487a2.f45862e);
    }
}
