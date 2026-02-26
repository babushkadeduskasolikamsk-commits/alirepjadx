package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.C12290b;
import ia0.InterfaceC15348a;
import j50.InterfaceC17436a;
import k50.C17678a;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;
import l40.InterfaceC18858g;

/* renamed from: com.google.firebase.sessions.settings.e */
/* loaded from: classes5.dex */
public final class C12330e implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37076a;

    /* renamed from: b */
    public final InterfaceC15348a f37077b;

    /* renamed from: c */
    public final InterfaceC15348a f37078c;

    /* renamed from: d */
    public final InterfaceC15348a f37079d;

    /* renamed from: e */
    public final InterfaceC15348a f37080e;

    public C12330e(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f37076a = interfaceC15348a;
        this.f37077b = interfaceC15348a2;
        this.f37078c = interfaceC15348a3;
        this.f37079d = interfaceC15348a4;
        this.f37080e = interfaceC15348a5;
    }

    /* renamed from: a */
    public static C12330e m44530a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        return new C12330e(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5);
    }

    /* renamed from: c */
    public static RemoteSettings m44531c(CoroutineContext coroutineContext, InterfaceC18858g interfaceC18858g, C12290b c12290b, InterfaceC12326a interfaceC12326a, InterfaceC17436a interfaceC17436a) {
        return new RemoteSettings(coroutineContext, interfaceC18858g, c12290b, interfaceC12326a, interfaceC17436a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteSettings get() {
        return m44531c((CoroutineContext) this.f37076a.get(), (InterfaceC18858g) this.f37077b.get(), (C12290b) this.f37078c.get(), (InterfaceC12326a) this.f37079d.get(), C17678a.m57599a(this.f37080e));
    }
}
