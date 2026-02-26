package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.bd */
/* loaded from: classes5.dex */
public final class C10391bd {

    /* renamed from: a */
    public RunnableC10375ad f31512a;

    /* renamed from: b */
    public final /* synthetic */ C10471gd f31513b;

    public C10391bd(C10471gd c10471gd) {
        Objects.requireNonNull(c10471gd);
        this.f31513b = c10471gd;
    }

    /* renamed from: a */
    public final void m36834a() {
        C10471gd c10471gd = this.f31513b;
        c10471gd.mo36698h();
        RunnableC10375ad runnableC10375ad = this.f31512a;
        if (runnableC10375ad != null) {
            c10471gd.m36962t().removeCallbacks(runnableC10375ad);
        }
        C10433e7 c10433e7 = c10471gd.f31753a;
        c10433e7.m36905x().f31803t.m36854b(false);
        c10471gd.m36957o(false);
        if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32361U0)) {
            C10433e7 c10433e72 = c10471gd.f31753a;
            if (c10433e72.m36873B().m37321u0()) {
                c10433e7.mo36887a().m37588w().m37556a("Retrying trigger URI registration in foreground");
                c10433e72.m36873B().m37325w0();
            }
        }
    }

    /* renamed from: b */
    public final void m36835b(long j11) {
        C10471gd c10471gd = this.f31513b;
        this.f31512a = new RunnableC10375ad(this, c10471gd.f31753a.mo36891e().currentTimeMillis(), j11);
        c10471gd.m36962t().postDelayed(this.f31512a, 2000L);
    }
}
