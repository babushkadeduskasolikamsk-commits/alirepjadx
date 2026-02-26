package com.google.firebase.sessions;

import com.google.firebase.C12096f;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import ia0.InterfaceC15348a;
import k50.AbstractC17681d;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.k */
/* loaded from: classes5.dex */
public final class C12308k implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37038a;

    public C12308k(InterfaceC15348a interfaceC15348a) {
        this.f37038a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12290b m44470a(C12096f c12096f) {
        return (C12290b) AbstractC17681d.m57606d(FirebaseSessionsComponent.MainModule.f36881a.m44338a(c12096f));
    }

    /* renamed from: b */
    public static C12308k m44471b(InterfaceC15348a interfaceC15348a) {
        return new C12308k(interfaceC15348a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C12290b get() {
        return m44470a((C12096f) this.f37038a.get());
    }
}
