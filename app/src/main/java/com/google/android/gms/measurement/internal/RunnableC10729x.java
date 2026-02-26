package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.x */
/* loaded from: classes5.dex */
public final class RunnableC10729x implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f32311a;

    /* renamed from: b */
    public final /* synthetic */ long f32312b;

    /* renamed from: c */
    public final /* synthetic */ C10731x1 f32313c;

    public RunnableC10729x(C10731x1 c10731x1, String str, long j11) {
        this.f32311a = str;
        this.f32312b = j11;
        Objects.requireNonNull(c10731x1);
        this.f32313c = c10731x1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32313c.m37684m(this.f32311a, this.f32312b);
    }
}
