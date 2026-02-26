package com.yandex.pay.domain.usecases;

import com.yandex.pay.data.network.pay.PayApi;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.domain.usecases.d */
/* loaded from: classes4.dex */
public final class C13745d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f41003a;

    public C13745d(InterfaceC15348a interfaceC15348a) {
        this.f41003a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C13745d m48892a(InterfaceC15348a interfaceC15348a) {
        return new C13745d(interfaceC15348a);
    }

    /* renamed from: c */
    public static PollPaymentUrlMetaInfoUseCase m48893c(PayApi payApi) {
        return new PollPaymentUrlMetaInfoUseCase(payApi);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PollPaymentUrlMetaInfoUseCase get() {
        return m48893c((PayApi) this.f41003a.get());
    }
}
