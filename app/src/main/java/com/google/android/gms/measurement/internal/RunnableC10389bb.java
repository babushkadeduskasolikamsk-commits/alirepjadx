package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.bb */
/* loaded from: classes5.dex */
public final class RunnableC10389bb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ C10724wa f31507a;

    /* renamed from: b */
    public final /* synthetic */ long f31508b;

    /* renamed from: c */
    public final /* synthetic */ C10437eb f31509c;

    public RunnableC10389bb(C10437eb c10437eb, C10724wa c10724wa, long j11) {
        this.f31507a = c10724wa;
        this.f31508b = j11;
        Objects.requireNonNull(c10437eb);
        this.f31509c = c10437eb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10437eb c10437eb = this.f31509c;
        c10437eb.m36910C(this.f31507a, false, this.f31508b);
        c10437eb.f31640e = null;
        c10437eb.f31753a.m36881J().m37386u(null);
    }
}
