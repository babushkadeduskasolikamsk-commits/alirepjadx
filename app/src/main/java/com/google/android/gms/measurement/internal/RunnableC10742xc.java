package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.xc */
/* loaded from: classes5.dex */
public final class RunnableC10742xc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f32462a;

    /* renamed from: b */
    public final /* synthetic */ C10471gd f32463b;

    public RunnableC10742xc(C10471gd c10471gd, long j11) {
        this.f32462a = j11;
        Objects.requireNonNull(c10471gd);
        this.f32463b = c10471gd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32463b.m36960r(this.f32462a);
    }
}
