package com.google.crypto.tink.shaded.protobuf;

import java.util.concurrent.ConcurrentMap;
import p315j$.util.concurrent.ConcurrentHashMap;

/* renamed from: com.google.crypto.tink.shaded.protobuf.t0 */
/* loaded from: classes.dex */
public final class C11904t0 {

    /* renamed from: c */
    public static final C11904t0 f36003c = new C11904t0();

    /* renamed from: b */
    public final ConcurrentMap f36005b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC11914y0 f36004a = new C11865c0();

    /* renamed from: a */
    public static C11904t0 m42818a() {
        return f36003c;
    }

    /* renamed from: b */
    public InterfaceC11912x0 m42819b(Class cls, InterfaceC11912x0 interfaceC11912x0) {
        AbstractC11909w.m42833b(cls, "messageType");
        AbstractC11909w.m42833b(interfaceC11912x0, "schema");
        return (InterfaceC11912x0) this.f36005b.putIfAbsent(cls, interfaceC11912x0);
    }

    /* renamed from: c */
    public InterfaceC11912x0 m42820c(Class cls) {
        InterfaceC11912x0 interfaceC11912x0M42819b;
        AbstractC11909w.m42833b(cls, "messageType");
        InterfaceC11912x0 interfaceC11912x0Mo42342a = (InterfaceC11912x0) this.f36005b.get(cls);
        return (interfaceC11912x0Mo42342a != null || (interfaceC11912x0M42819b = m42819b(cls, (interfaceC11912x0Mo42342a = this.f36004a.mo42342a(cls)))) == null) ? interfaceC11912x0Mo42342a : interfaceC11912x0M42819b;
    }

    /* renamed from: d */
    public InterfaceC11912x0 m42821d(Object obj) {
        return m42820c(obj.getClass());
    }
}
