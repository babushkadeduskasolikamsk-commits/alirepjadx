package com.yandex.pay.data.network.pay;

import com.yandex.pay.core.network.models.environment.Environment;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import l70.InterfaceC18884a;
import okhttp3.C19769x;

/* renamed from: com.yandex.pay.data.network.pay.d */
/* loaded from: classes4.dex */
public final class C13726d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40950a;

    /* renamed from: b */
    public final InterfaceC15348a f40951b;

    /* renamed from: c */
    public final InterfaceC15348a f40952c;

    public C13726d(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        this.f40950a = interfaceC15348a;
        this.f40951b = interfaceC15348a2;
        this.f40952c = interfaceC15348a3;
    }

    /* renamed from: a */
    public static C13726d m48811a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3) {
        return new C13726d(interfaceC15348a, interfaceC15348a2, interfaceC15348a3);
    }

    /* renamed from: c */
    public static PayApi m48812c(Environment environment, InterfaceC18884a interfaceC18884a, C19769x c19769x) {
        return new PayApi(environment, interfaceC18884a, c19769x);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public PayApi get() {
        return m48812c((Environment) this.f40950a.get(), (InterfaceC18884a) this.f40951b.get(), (C19769x) this.f40952c.get());
    }
}
