package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.y8 */
/* loaded from: classes5.dex */
public final class RunnableC10754y8 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ boolean f32488a;

    /* renamed from: b */
    public final /* synthetic */ C10580na f32489b;

    public RunnableC10754y8(C10580na c10580na, boolean z11) {
        this.f32488a = z11;
        Objects.requireNonNull(c10580na);
        this.f32489b = c10580na;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C10580na c10580na = this.f32489b;
        C10433e7 c10433e7 = c10580na.f31753a;
        boolean zM36893g = c10433e7.m36893g();
        boolean zM36892f = c10433e7.m36892f();
        boolean z11 = this.f32488a;
        c10433e7.m36886P(z11);
        if (zM36892f == z11) {
            c10433e7.mo36887a().m37588w().m37557b("Default data collection state already set to", Boolean.valueOf(z11));
        }
        if (c10433e7.m36893g() == zM36893g || c10433e7.m36893g() != c10433e7.m36892f()) {
            c10433e7.mo36887a().m37585t().m37558c("Default data collection is different than actual status", Boolean.valueOf(z11), Boolean.valueOf(zM36893g));
        }
        c10580na.m37291X();
    }
}
