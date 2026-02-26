package com.yandex.pay.data.network.mobpayment;

import com.yandex.pay.core.network.models.environment.Environment;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import l70.InterfaceC18884a;
import okhttp3.C19769x;

/* renamed from: com.yandex.pay.data.network.mobpayment.a */
/* loaded from: classes4.dex */
public final class C13718a implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40930a;

    /* renamed from: b */
    public final InterfaceC15348a f40931b;

    /* renamed from: c */
    public final InterfaceC15348a f40932c;

    public C13718a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f40930a = interfaceC15348a;
        this.f40931b = interfaceC15348a2;
        this.f40932c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13718a m48782a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13718a(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static MobilePaymentApiImpl m48783c(Environment environment, InterfaceC18884a interfaceC18884a, C19769x c19769x) {
        return new MobilePaymentApiImpl(environment, interfaceC18884a, c19769x);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MobilePaymentApiImpl get() {
        return m48783c((Environment) this.f40930a.get(), (InterfaceC18884a) this.f40931b.get(), (C19769x) this.f40932c.get());
    }
}
