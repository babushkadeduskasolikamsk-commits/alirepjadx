package com.google.firebase.sessions;

import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.e0 */
/* loaded from: classes5.dex */
public final class C12297e0 implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37019a;

    /* renamed from: b */
    public final InterfaceC15348a f37020b;

    public C12297e0(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f37019a = interfaceC15348a;
        this.f37020b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C12297e0 m44448a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C12297e0(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static C12295d0 m44449c(InterfaceC12309k0 interfaceC12309k0, InterfaceC12313m0 interfaceC12313m0) {
        return new C12295d0(interfaceC12309k0, interfaceC12313m0);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12295d0 get() {
        return m44449c((InterfaceC12309k0) this.f37019a.get(), (InterfaceC12313m0) this.f37020b.get());
    }
}
