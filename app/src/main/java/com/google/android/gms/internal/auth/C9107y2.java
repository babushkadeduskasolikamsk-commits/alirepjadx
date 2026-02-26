package com.google.android.gms.internal.auth;

import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.android.gms.internal.auth.y2 */
/* loaded from: classes5.dex */
public final class C9107y2 {

    /* renamed from: c */
    public static final C9107y2 f28763c = new C9107y2();

    /* renamed from: b */
    public final ConcurrentMap f28765b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC8989c3 f28764a = new C9030j2();

    /* renamed from: a */
    public static C9107y2 m34605a() {
        return f28763c;
    }

    /* renamed from: b */
    public final InterfaceC8983b3 m34606b(Class cls) {
        AbstractC9101x1.m34597f(cls, "messageType");
        InterfaceC8983b3 interfaceC8983b3 = (InterfaceC8983b3) this.f28765b.get(cls);
        if (interfaceC8983b3 != null) {
            return interfaceC8983b3;
        }
        InterfaceC8983b3 interfaceC8983b3Mo34400a = this.f28764a.mo34400a(cls);
        AbstractC9101x1.m34597f(cls, "messageType");
        AbstractC9101x1.m34597f(interfaceC8983b3Mo34400a, "schema");
        InterfaceC8983b3 interfaceC8983b32 = (InterfaceC8983b3) this.f28765b.putIfAbsent(cls, interfaceC8983b3Mo34400a);
        return interfaceC8983b32 == null ? interfaceC8983b3Mo34400a : interfaceC8983b32;
    }
}
