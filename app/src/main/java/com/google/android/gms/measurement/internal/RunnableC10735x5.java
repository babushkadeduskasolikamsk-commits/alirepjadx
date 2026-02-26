package com.google.android.gms.measurement.internal;

import d00.AbstractC13910m;
import java.util.Map;

/* renamed from: com.google.android.gms.measurement.internal.x5 */
/* loaded from: classes.dex */
public final class RunnableC10735x5 implements Runnable {

    /* renamed from: a */
    public final InterfaceC10719w5 f32435a;

    /* renamed from: b */
    public final int f32436b;

    /* renamed from: c */
    public final Throwable f32437c;

    /* renamed from: d */
    public final byte[] f32438d;

    /* renamed from: e */
    public final String f32439e;

    /* renamed from: f */
    public final Map f32440f;

    public /* synthetic */ RunnableC10735x5(String str, InterfaceC10719w5 interfaceC10719w5, int i11, Throwable th2, byte[] bArr, Map map, byte[] bArr2) {
        AbstractC13910m.m49335l(interfaceC10719w5);
        this.f32435a = interfaceC10719w5;
        this.f32436b = i11;
        this.f32437c = th2;
        this.f32438d = bArr;
        this.f32439e = str;
        this.f32440f = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32435a.mo36938a(this.f32439e, this.f32436b, this.f32437c, this.f32438d, this.f32440f);
    }
}
