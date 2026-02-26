package com.yandex.pay.internal.strategy.chrome.presentation;

import androidx.view.C2155j0;
import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.domain.usecases.CreateRedirectIdUseCase;
import com.yandex.pay.domain.usecases.PollPaymentUrlMetaInfoUseCase;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.c */
/* loaded from: classes4.dex */
public final class C13765c {

    /* renamed from: a */
    public final InterfaceC15348a f41048a;

    /* renamed from: b */
    public final InterfaceC15348a f41049b;

    /* renamed from: c */
    public final InterfaceC15348a f41050c;

    public C13765c(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f41048a = interfaceC15348a;
        this.f41049b = interfaceC15348a2;
        this.f41050c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13765c m48974a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13765c(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static ChromeTabActivityViewModel m48975c(C2155j0 c2155j0, CreateRedirectIdUseCase createRedirectIdUseCase, PollPaymentUrlMetaInfoUseCase pollPaymentUrlMetaInfoUseCase, Metrica metrica) {
        return new ChromeTabActivityViewModel(c2155j0, createRedirectIdUseCase, pollPaymentUrlMetaInfoUseCase, metrica);
    }

    /* renamed from: b */
    public ChromeTabActivityViewModel m48976b(C2155j0 c2155j0) {
        return m48975c(c2155j0, (CreateRedirectIdUseCase) this.f41048a.get(), (PollPaymentUrlMetaInfoUseCase) this.f41049b.get(), (Metrica) this.f41050c.get());
    }
}
