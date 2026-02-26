package com.google.firebase.sessions;

import com.google.firebase.C12096f;
import com.google.firebase.sessions.settings.SessionsSettings;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;

/* renamed from: com.google.firebase.sessions.s */
/* loaded from: classes5.dex */
public final class C12320s implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37046a;

    /* renamed from: b */
    public final InterfaceC15348a f37047b;

    /* renamed from: c */
    public final InterfaceC15348a f37048c;

    /* renamed from: d */
    public final InterfaceC15348a f37049d;

    public C12320s(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        this.f37046a = interfaceC15348a;
        this.f37047b = interfaceC15348a2;
        this.f37048c = interfaceC15348a3;
        this.f37049d = interfaceC15348a4;
    }

    /* renamed from: a */
    public static C12320s m44489a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        return new C12320s(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4);
    }

    /* renamed from: c */
    public static FirebaseSessions m44490c(C12096f c12096f, SessionsSettings sessionsSettings, CoroutineContext coroutineContext, InterfaceC12301g0 interfaceC12301g0) {
        return new FirebaseSessions(c12096f, sessionsSettings, coroutineContext, interfaceC12301g0);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FirebaseSessions get() {
        return m44490c((C12096f) this.f37046a.get(), (SessionsSettings) this.f37047b.get(), (CoroutineContext) this.f37048c.get(), (InterfaceC12301g0) this.f37049d.get());
    }
}
