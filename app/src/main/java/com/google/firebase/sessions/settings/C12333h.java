package com.google.firebase.sessions.settings;

import androidx.datastore.core.InterfaceC1757f;
import ia0.InterfaceC15348a;
import k50.InterfaceC17679b;

/* renamed from: com.google.firebase.sessions.settings.h */
/* loaded from: classes5.dex */
public final class C12333h implements InterfaceC17679b {

    /* renamed from: a */
    public final InterfaceC15348a f37088a;

    public C12333h(InterfaceC15348a interfaceC15348a) {
        this.f37088a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C12333h m44541a(InterfaceC15348a interfaceC15348a) {
        return new C12333h(interfaceC15348a);
    }

    /* renamed from: c */
    public static SettingsCache m44542c(InterfaceC1757f interfaceC1757f) {
        return new SettingsCache(interfaceC1757f);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SettingsCache get() {
        return m44542c((InterfaceC1757f) this.f37088a.get());
    }
}
