package com.yandex.pay.core.mvi.components;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import q70.InterfaceC20393a;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.core.mvi.components.b */
/* loaded from: classes4.dex */
public final class C13491b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40173a;

    /* renamed from: b */
    public final InterfaceC15348a f40174b;

    public C13491b(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f40173a = interfaceC15348a;
        this.f40174b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C13491b m48002a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C13491b(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static C13490a m48003c(InterfaceC20394b interfaceC20394b, InterfaceC20393a interfaceC20393a) {
        return new C13490a(interfaceC20394b, interfaceC20393a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13490a get() {
        return m48003c((InterfaceC20394b) this.f40173a.get(), (InterfaceC20393a) this.f40174b.get());
    }
}
