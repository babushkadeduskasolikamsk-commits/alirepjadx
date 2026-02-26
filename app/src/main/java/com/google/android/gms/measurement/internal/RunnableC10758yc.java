package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.yc */
/* loaded from: classes5.dex */
public final class RunnableC10758yc implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f32501a;

    /* renamed from: b */
    public final /* synthetic */ C10471gd f32502b;

    public RunnableC10758yc(C10471gd c10471gd, long j11) {
        this.f32501a = j11;
        Objects.requireNonNull(c10471gd);
        this.f32502b = c10471gd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32502b.m36961s(this.f32501a);
    }
}
