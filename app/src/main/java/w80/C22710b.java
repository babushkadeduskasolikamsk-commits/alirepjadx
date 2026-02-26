package w80;

import com.yandex.pay.PaymentSessionKey;
import com.yandex.pay.base.core.models.config.BaseConfig;
import dagger.internal.InterfaceC13997c;
import f70.C14451a;
import ia0.InterfaceC15348a;

/* renamed from: w80.b */
/* loaded from: classes4.dex */
public final class C22710b implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f67478a;

    /* renamed from: b */
    public final InterfaceC15348a f67479b;

    /* renamed from: c */
    public final InterfaceC15348a f67480c;

    public C22710b(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f67478a = interfaceC15348a;
        this.f67479b = interfaceC15348a2;
        this.f67480c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C22710b m72310a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C22710b(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static C22709a m72311c(PaymentSessionKey paymentSessionKey, BaseConfig baseConfig, C14451a c14451a) {
        return new C22709a(paymentSessionKey, baseConfig, c14451a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C22709a get() {
        return m72311c((PaymentSessionKey) this.f67478a.get(), (BaseConfig) this.f67479b.get(), (C14451a) this.f67480c.get());
    }
}
