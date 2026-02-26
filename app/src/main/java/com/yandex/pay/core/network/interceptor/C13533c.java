package com.yandex.pay.core.network.interceptor;

import dagger.internal.InterfaceC13997c;
import f70.C14451a;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.core.network.interceptor.c */
/* loaded from: classes4.dex */
public final class C13533c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40188a;

    public C13533c(InterfaceC15348a interfaceC15348a) {
        this.f40188a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C13533c m48043a(InterfaceC15348a interfaceC15348a) {
        return new C13533c(interfaceC15348a);
    }

    /* renamed from: c */
    public static C13532b m48044c(C14451a c14451a) {
        return new C13532b(c14451a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13532b get() {
        return m48044c((C14451a) this.f40188a.get());
    }
}
