package com.yandex.pay;

import com.yandex.pay.core.network.metrica.Metrica;
import com.yandex.pay.data.network.pay.PayApi;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.f */
/* loaded from: classes4.dex */
public final class C13749f implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f41009a;

    /* renamed from: b */
    public final InterfaceC15348a f41010b;

    /* renamed from: c */
    public final InterfaceC15348a f41011c;

    public C13749f(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f41009a = interfaceC15348a;
        this.f41010b = interfaceC15348a2;
        this.f41011c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13749f m48900a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13749f(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static PayContractEventsReporter m48901c(PayApi payApi, Metrica metrica, InterfaceC20394b interfaceC20394b) {
        return new PayContractEventsReporter(payApi, metrica, interfaceC20394b);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PayContractEventsReporter get() {
        return m48901c((PayApi) this.f41009a.get(), (Metrica) this.f41010b.get(), (InterfaceC20394b) this.f41011c.get());
    }
}
