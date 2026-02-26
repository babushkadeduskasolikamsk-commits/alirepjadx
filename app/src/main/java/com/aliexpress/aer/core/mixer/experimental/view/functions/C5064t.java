package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.framework.inject.traffic.TrafficService;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;
import p548r9.AbstractC20694c;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.t */
/* loaded from: classes.dex */
public final class C5064t implements InterfaceC8684c {

    /* renamed from: a */
    public final String f17821a = "trackAffiliateProductDetailAndStore";

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        String strM60492c;
        String strM60492c2;
        String strM60492c3;
        TrafficService trafficService;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j != null && (strM60492c = c18800j.m60492c()) != null) {
            InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
            C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
            if (c18800j2 != null && (strM60492c2 = c18800j2.m60492c()) != null) {
                InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
                C18800j c18800j3 = interfaceC18801kM32886e3 instanceof C18800j ? (C18800j) interfaceC18801kM32886e3 : null;
                if (c18800j3 != null && (strM60492c3 = c18800j3.m60492c()) != null && (trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class)) != null) {
                    trafficService.trackStoreAndProduct(strM60492c3, strM60492c, strM60492c2);
                }
            }
        }
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17821a;
    }
}
