package com.google.protobuf;

import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.protobuf.v0 */
/* loaded from: classes.dex */
public final class C12580v0 {

    /* renamed from: c */
    public static final C12580v0 f37719c = new C12580v0();

    /* renamed from: b */
    public final ConcurrentMap f37721b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC12588z0 f37720a = new C12541e0();

    /* renamed from: a */
    public static C12580v0 m45716a() {
        return f37719c;
    }

    /* renamed from: b */
    public InterfaceC12586y0 m45717b(Class cls, InterfaceC12586y0 interfaceC12586y0) {
        AbstractC12579v.m45708b(cls, "messageType");
        AbstractC12579v.m45708b(interfaceC12586y0, "schema");
        return (InterfaceC12586y0) this.f37721b.putIfAbsent(cls, interfaceC12586y0);
    }

    /* renamed from: c */
    public InterfaceC12586y0 m45718c(Class cls) {
        InterfaceC12586y0 interfaceC12586y0M45717b;
        AbstractC12579v.m45708b(cls, "messageType");
        InterfaceC12586y0 interfaceC12586y0Mo45360a = (InterfaceC12586y0) this.f37721b.get(cls);
        return (interfaceC12586y0Mo45360a != null || (interfaceC12586y0M45717b = m45717b(cls, (interfaceC12586y0Mo45360a = this.f37720a.mo45360a(cls)))) == null) ? interfaceC12586y0Mo45360a : interfaceC12586y0M45717b;
    }

    /* renamed from: d */
    public InterfaceC12586y0 m45719d(Object obj) {
        return m45718c(obj.getClass());
    }
}
