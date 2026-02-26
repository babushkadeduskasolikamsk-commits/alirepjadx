package com.google.firebase.sessions;

import androidx.datastore.core.InterfaceC1757f;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;
import kotlin.coroutines.CoroutineContext;

/* renamed from: com.google.firebase.sessions.x */
/* loaded from: classes5.dex */
public final class C12339x implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37100a;

    /* renamed from: b */
    public final InterfaceC15348a f37101b;

    public C12339x(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f37100a = interfaceC15348a;
        this.f37101b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C12339x m44557a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C12339x(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static SessionDatastoreImpl m44558c(CoroutineContext coroutineContext, InterfaceC1757f interfaceC1757f) {
        return new SessionDatastoreImpl(coroutineContext, interfaceC1757f);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionDatastoreImpl get() {
        return m44558c((CoroutineContext) this.f37100a.get(), (InterfaceC1757f) this.f37101b.get());
    }
}
