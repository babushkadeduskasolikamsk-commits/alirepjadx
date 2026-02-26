package com.yandex.pay.data.metrica;

import android.content.Context;
import com.yandex.pay.base.api.MerchantData;
import dagger.internal.InterfaceC13997c;
import f70.C14451a;
import ia0.InterfaceC15348a;
import o60.InterfaceC19580c;
import o60.InterfaceC19581d;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.data.metrica.a */
/* loaded from: classes4.dex */
public final class C13715a implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f40920a;

    /* renamed from: b */
    public final InterfaceC15348a f40921b;

    /* renamed from: c */
    public final InterfaceC15348a f40922c;

    /* renamed from: d */
    public final InterfaceC15348a f40923d;

    /* renamed from: e */
    public final InterfaceC15348a f40924e;

    /* renamed from: f */
    public final InterfaceC15348a f40925f;

    public C13715a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6) {
        this.f40920a = interfaceC15348a;
        this.f40921b = interfaceC15348a2;
        this.f40922c = interfaceC15348a3;
        this.f40923d = interfaceC15348a4;
        this.f40924e = interfaceC15348a5;
        this.f40925f = interfaceC15348a6;
    }

    /* renamed from: a */
    public static C13715a m48774a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6) {
        return new C13715a(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5, interfaceC15348a6);
    }

    /* renamed from: c */
    public static MetricaImpl m48775c(Context context, MerchantData merchantData, InterfaceC19580c interfaceC19580c, C14451a c14451a, InterfaceC19581d interfaceC19581d, InterfaceC20394b interfaceC20394b) {
        return new MetricaImpl(context, merchantData, interfaceC19580c, c14451a, interfaceC19581d, interfaceC20394b);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public MetricaImpl get() {
        return m48775c((Context) this.f40920a.get(), (MerchantData) this.f40921b.get(), (InterfaceC19580c) this.f40922c.get(), (C14451a) this.f40923d.get(), (InterfaceC19581d) this.f40924e.get(), (InterfaceC20394b) this.f40925f.get());
    }
}
