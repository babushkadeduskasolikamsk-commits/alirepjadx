package com.google.firebase.sessions.settings;

import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.settings.g */
/* loaded from: classes5.dex */
public final class C12332g implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37086a;

    /* renamed from: b */
    public final InterfaceC15348a f37087b;

    public C12332g(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f37086a = interfaceC15348a;
        this.f37087b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C12332g m44538a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C12332g(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static SessionsSettings m44539c(InterfaceC12334i interfaceC12334i, InterfaceC12334i interfaceC12334i2) {
        return new SessionsSettings(interfaceC12334i, interfaceC12334i2);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionsSettings get() {
        return m44539c((InterfaceC12334i) this.f37086a.get(), (InterfaceC12334i) this.f37087b.get());
    }
}
