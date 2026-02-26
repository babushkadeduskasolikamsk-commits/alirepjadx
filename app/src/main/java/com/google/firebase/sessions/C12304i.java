package com.google.firebase.sessions;

import ia0.InterfaceC15348a;
import k40.InterfaceC17676b;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.i */
/* loaded from: classes5.dex */
public final class C12304i implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37033a;

    public C12304i(InterfaceC15348a interfaceC15348a) {
        this.f37033a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12304i m44463a(InterfaceC15348a interfaceC15348a) {
        return new C12304i(interfaceC15348a);
    }

    /* renamed from: c */
    public static C12300g m44464c(InterfaceC17676b interfaceC17676b) {
        return new C12300g(interfaceC17676b);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12300g get() {
        return m44464c((InterfaceC17676b) this.f37033a.get());
    }
}
