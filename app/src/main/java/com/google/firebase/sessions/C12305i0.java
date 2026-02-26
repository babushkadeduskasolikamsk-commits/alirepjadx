package com.google.firebase.sessions;

import android.content.Context;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.i0 */
/* loaded from: classes5.dex */
public final class C12305i0 implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37034a;

    public C12305i0(InterfaceC15348a interfaceC15348a) {
        this.f37034a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12305i0 m44466a(InterfaceC15348a interfaceC15348a) {
        return new C12305i0(interfaceC15348a);
    }

    /* renamed from: c */
    public static C12303h0 m44467c(Context context) {
        return new C12303h0(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12303h0 get() {
        return m44467c((Context) this.f37034a.get());
    }
}
