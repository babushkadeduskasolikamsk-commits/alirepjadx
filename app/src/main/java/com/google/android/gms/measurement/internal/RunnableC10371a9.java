package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.a9 */
/* loaded from: classes.dex */
public final class RunnableC10371a9 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ long f31428a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f31429b;

    public RunnableC10371a9(C10580na c10580na, long j11) {
        this.f31428a = j11;
        Objects.requireNonNull(c10580na);
        this.f31429b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10433e7 c10433e7 = this.f31429b.f31753a;
        C10448f6 c10448f6 = c10433e7.m36905x().f31795l;
        long j11 = this.f31428a;
        c10448f6.m36934b(j11);
        c10433e7.mo36887a().m37587v().m37557b("Session timeout duration set", Long.valueOf(j11));
    }
}
