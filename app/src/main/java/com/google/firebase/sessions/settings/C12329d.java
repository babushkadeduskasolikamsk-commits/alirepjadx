package com.google.firebase.sessions.settings;

import com.google.firebase.sessions.C12290b;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;

/* renamed from: com.google.firebase.sessions.settings.d */
/* loaded from: classes5.dex */
public final class C12329d implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37074a;

    /* renamed from: b */
    public final InterfaceC15348a f37075b;

    public C12329d(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f37074a = interfaceC15348a;
        this.f37075b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C12329d m44527a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C12329d(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static RemoteSettingsFetcher m44528c(C12290b c12290b, CoroutineContext coroutineContext) {
        return new RemoteSettingsFetcher(c12290b, coroutineContext);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RemoteSettingsFetcher get() {
        return m44528c((C12290b) this.f37074a.get(), (CoroutineContext) this.f37075b.get());
    }
}
