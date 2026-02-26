package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.billinginterface.internal.BillingInfo;
import io.appmetrica.analytics.billinginterface.internal.ProductType;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;

/* renamed from: io.appmetrica.analytics.impl.z2 */
/* loaded from: classes6.dex */
public final class C16745z2 implements ProtobufConverter {

    /* renamed from: a */
    public final C16371k3 f48920a;

    public C16745z2() {
        this(new C16371k3());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15512B2 fromModel(@NonNull C16720y2 c16720y2) {
        C15512B2 c15512b2 = new C15512B2();
        c15512b2.f45908a = new C15487A2[c16720y2.f48883a.size()];
        int i11 = 0;
        for (BillingInfo billingInfo : c16720y2.f48883a) {
            C15487A2[] c15487a2Arr = c15512b2.f45908a;
            this.f48920a.getClass();
            c15487a2Arr[i11] = C16371k3.m55036a(billingInfo);
            i11++;
        }
        c15512b2.f45909b = c16720y2.f48884b;
        return c15512b2;
    }

    public C16745z2(C16371k3 c16371k3) {
        this.f48920a = c16371k3;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16720y2 toModel(@NonNull C15512B2 c15512b2) {
        ProductType productType;
        ArrayList arrayList = new ArrayList(c15512b2.f45908a.length);
        for (C15487A2 c15487a2 : c15512b2.f45908a) {
            this.f48920a.getClass();
            int i11 = c15487a2.f45858a;
            if (i11 == 2) {
                productType = ProductType.INAPP;
            } else if (i11 != 3) {
                productType = ProductType.UNKNOWN;
            } else {
                productType = ProductType.SUBS;
            }
            arrayList.add(new BillingInfo(productType, c15487a2.f45859b, c15487a2.f45860c, c15487a2.f45861d, c15487a2.f45862e));
        }
        return new C16720y2(arrayList, c15512b2.f45909b);
    }
}
