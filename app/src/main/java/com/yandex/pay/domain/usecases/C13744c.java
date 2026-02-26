package com.yandex.pay.domain.usecases;

import com.yandex.pay.C13777n;
import com.yandex.pay.data.network.mobpayment.MobilePaymentApiImpl;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.domain.usecases.c */
/* loaded from: classes4.dex */
public final class C13744c implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f41001a;

    /* renamed from: b */
    public final InterfaceC15348a f41002b;

    public C13744c(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        this.f41001a = interfaceC15348a;
        this.f41002b = interfaceC15348a2;
    }

    /* renamed from: a */
    public static C13744c m48889a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        return new C13744c(interfaceC15348a, interfaceC15348a2);
    }

    /* renamed from: c */
    public static GetRedirectionConfigUseCase m48890c(MobilePaymentApiImpl mobilePaymentApiImpl, C13777n c13777n) {
        return new GetRedirectionConfigUseCase(mobilePaymentApiImpl, c13777n);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public GetRedirectionConfigUseCase get() {
        return m48890c((MobilePaymentApiImpl) this.f41001a.get(), (C13777n) this.f41002b.get());
    }
}
