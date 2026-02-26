package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.measurement.tb */
/* loaded from: classes5.dex */
public final class C9544tb {

    /* renamed from: c */
    public static final C9544tb f29327c = new C9544tb();

    /* renamed from: b */
    public final ConcurrentMap f29329b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC9609xb f29328a = new C9273db();

    /* renamed from: a */
    public static C9544tb m35607a() {
        return f29327c;
    }

    /* renamed from: b */
    public final InterfaceC9593wb m35608b(Class cls) {
        AbstractC9576va.m35841a(cls, "messageType");
        ConcurrentMap concurrentMap = this.f29329b;
        InterfaceC9593wb interfaceC9593wbMo34871a = (InterfaceC9593wb) concurrentMap.get(cls);
        if (interfaceC9593wbMo34871a == null) {
            interfaceC9593wbMo34871a = this.f29328a.mo34871a(cls);
            AbstractC9576va.m35841a(cls, "messageType");
            InterfaceC9593wb interfaceC9593wb = (InterfaceC9593wb) concurrentMap.putIfAbsent(cls, interfaceC9593wbMo34871a);
            if (interfaceC9593wb != null) {
                return interfaceC9593wb;
            }
        }
        return interfaceC9593wbMo34871a;
    }
}
