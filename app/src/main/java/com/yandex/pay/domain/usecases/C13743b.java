package com.yandex.pay.domain.usecases;

import com.yandex.pay.data.network.pay.PayApi;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.domain.usecases.b */
/* loaded from: classes4.dex */
public final class C13743b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f41000a;

    public C13743b(InterfaceC15348a interfaceC15348a) {
        this.f41000a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C13743b m48886a(InterfaceC15348a interfaceC15348a) {
        return new C13743b(interfaceC15348a);
    }

    /* renamed from: c */
    public static CreateRedirectIdUseCase m48887c(PayApi payApi) {
        return new CreateRedirectIdUseCase(payApi);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public CreateRedirectIdUseCase get() {
        return m48887c((PayApi) this.f41000a.get());
    }
}
