package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ya */
/* loaded from: classes5.dex */
public final class RunnableC10756ya implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10724wa f32491a;

    /* renamed from: b */
    public final /* synthetic */ C10724wa f32492b;

    /* renamed from: c */
    public final /* synthetic */ long f32493c;

    /* renamed from: d */
    public final /* synthetic */ boolean f32494d;

    /* renamed from: e */
    public final /* synthetic */ C10437eb f32495e;

    public RunnableC10756ya(C10437eb c10437eb, C10724wa c10724wa, C10724wa c10724wa2, long j11, boolean z11) {
        this.f32491a = c10724wa;
        this.f32492b = c10724wa2;
        this.f32493c = j11;
        this.f32494d = z11;
        Objects.requireNonNull(c10437eb);
        this.f32495e = c10437eb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32495e.m36909B(this.f32491a, this.f32492b, this.f32493c, this.f32494d, null);
    }
}
