package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.xa */
/* loaded from: classes5.dex */
public final class RunnableC10740xa implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ Bundle f32452a;

    /* renamed from: b */
    public final /* synthetic */ C10724wa f32453b;

    /* renamed from: c */
    public final /* synthetic */ C10724wa f32454c;

    /* renamed from: d */
    public final /* synthetic */ long f32455d;

    /* renamed from: e */
    public final /* synthetic */ C10437eb f32456e;

    public RunnableC10740xa(C10437eb c10437eb, Bundle bundle, C10724wa c10724wa, C10724wa c10724wa2, long j11) {
        this.f32452a = bundle;
        this.f32453b = c10724wa;
        this.f32454c = c10724wa2;
        this.f32455d = j11;
        Objects.requireNonNull(c10437eb);
        this.f32456e = c10437eb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f32456e.m36908A(this.f32452a, this.f32453b, this.f32454c, this.f32455d);
    }
}
