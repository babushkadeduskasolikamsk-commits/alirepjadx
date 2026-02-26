package com.yandex.pay.core.network.interceptor;

import android.content.Context;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: com.yandex.pay.core.network.interceptor.e */
/* loaded from: classes4.dex */
public final class C13535e implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40191a;

    public C13535e(InterfaceC15348a interfaceC15348a) {
        this.f40191a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C13535e m48046a(InterfaceC15348a interfaceC15348a) {
        return new C13535e(interfaceC15348a);
    }

    /* renamed from: c */
    public static C13534d m48047c(Context context) {
        return new C13534d(context);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C13534d get() {
        return m48047c((Context) this.f40191a.get());
    }
}
