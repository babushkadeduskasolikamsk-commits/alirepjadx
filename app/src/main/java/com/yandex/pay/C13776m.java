package com.yandex.pay;

import com.yandex.pay.domain.usecases.GetRedirectionConfigUseCase;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.m */
/* loaded from: classes4.dex */
public final class C13776m implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f41072a;

    /* renamed from: b */
    public final InterfaceC15348a f41073b;

    public C13776m(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f41072a = interfaceC15348a;
        this.f41073b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C13776m m48986a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C13776m(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static RedirectionConfigImpl m48987c(InterfaceC20394b interfaceC20394b, GetRedirectionConfigUseCase getRedirectionConfigUseCase) {
        return new RedirectionConfigImpl(interfaceC20394b, getRedirectionConfigUseCase);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public RedirectionConfigImpl get() {
        return m48987c((InterfaceC20394b) this.f41072a.get(), (GetRedirectionConfigUseCase) this.f41073b.get());
    }
}
