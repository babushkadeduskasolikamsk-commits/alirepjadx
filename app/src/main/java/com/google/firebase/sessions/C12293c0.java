package com.google.firebase.sessions;

import com.google.firebase.C12096f;
import com.google.firebase.sessions.settings.SessionsSettings;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;
import l40.InterfaceC18858g;

/* renamed from: com.google.firebase.sessions.c0 */
/* loaded from: classes5.dex */
public final class C12293c0 implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f36977a;

    /* renamed from: b */
    public final InterfaceC15348a f36978b;

    /* renamed from: c */
    public final InterfaceC15348a f36979c;

    /* renamed from: d */
    public final InterfaceC15348a f36980d;

    /* renamed from: e */
    public final InterfaceC15348a f36981e;

    public C12293c0(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f36977a = interfaceC15348a;
        this.f36978b = interfaceC15348a2;
        this.f36979c = interfaceC15348a3;
        this.f36980d = interfaceC15348a4;
        this.f36981e = interfaceC15348a5;
    }

    /* renamed from: a */
    public static C12293c0 m44430a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        return new C12293c0(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5);
    }

    /* renamed from: c */
    public static SessionFirelogPublisherImpl m44431c(C12096f c12096f, InterfaceC18858g interfaceC18858g, SessionsSettings sessionsSettings, InterfaceC12302h interfaceC12302h, CoroutineContext coroutineContext) {
        return new SessionFirelogPublisherImpl(c12096f, interfaceC18858g, sessionsSettings, interfaceC12302h, coroutineContext);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionFirelogPublisherImpl get() {
        return m44431c((C12096f) this.f36977a.get(), (InterfaceC18858g) this.f36978b.get(), (SessionsSettings) this.f36979c.get(), (InterfaceC12302h) this.f36980d.get(), (CoroutineContext) this.f36981e.get());
    }
}
