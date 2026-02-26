package com.google.firebase.sessions.settings;

import android.content.Context;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.settings.c */
/* loaded from: classes5.dex */
public final class C12328c implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37073a;

    public C12328c(InterfaceC15348a interfaceC15348a) {
        this.f37073a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12328c m44524a(InterfaceC15348a interfaceC15348a) {
        return new C12328c(interfaceC15348a);
    }

    /* renamed from: c */
    public static C12327b m44525c(Context context) {
        return new C12327b(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12327b get() {
        return m44525c((Context) this.f37073a.get());
    }
}
