package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.dd */
/* loaded from: classes5.dex */
public final class C10423dd {

    /* renamed from: a */
    public long f31577a;

    /* renamed from: b */
    public long f31578b;

    /* renamed from: c */
    public final AbstractC10697v f31579c;

    /* renamed from: d */
    public final /* synthetic */ C10471gd f31580d;

    public C10423dd(C10471gd c10471gd) {
        Objects.requireNonNull(c10471gd);
        this.f31580d = c10471gd;
        this.f31579c = new C10407cd(this, c10471gd.f31753a);
        long jElapsedRealtime = c10471gd.f31753a.mo36891e().elapsedRealtime();
        this.f31577a = jElapsedRealtime;
        this.f31578b = jElapsedRealtime;
    }

    /* renamed from: a */
    public final void m36856a(long j11) {
        this.f31580d.mo36698h();
        this.f31579c.m37596d();
        this.f31577a = j11;
        this.f31578b = j11;
    }

    /* renamed from: b */
    public final void m36857b(long j11) {
        this.f31579c.m37596d();
    }

    /* renamed from: c */
    public final void m36858c() {
        this.f31579c.m37596d();
        long jElapsedRealtime = this.f31580d.f31753a.mo36891e().elapsedRealtime();
        this.f31577a = jElapsedRealtime;
        this.f31578b = jElapsedRealtime;
    }

    /* renamed from: d */
    public final boolean m36859d(boolean z11, boolean z12, long j11) {
        C10471gd c10471gd = this.f31580d;
        c10471gd.mo36698h();
        c10471gd.m36686j();
        if (c10471gd.f31753a.m36893g()) {
            C10433e7 c10433e7 = c10471gd.f31753a;
            c10433e7.m36905x().f31800q.m36934b(c10433e7.mo36891e().currentTimeMillis());
        }
        long j12 = j11 - this.f31577a;
        if (!z11 && j12 < 1000) {
            c10471gd.f31753a.mo36887a().m37588w().m37557b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j12));
            return false;
        }
        if (!z12) {
            j12 = j11 - this.f31578b;
            this.f31578b = j11;
        }
        C10433e7 c10433e72 = c10471gd.f31753a;
        c10433e72.mo36887a().m37588w().m37557b("Recording user engagement, ms", Long.valueOf(j12));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j12);
        boolean z13 = !c10433e72.m36904w().m37148N();
        C10433e7 c10433e73 = c10471gd.f31753a;
        C10616pe.m37401k0(c10433e73.m36880I().m36917q(z13), bundle, true);
        if (!z12) {
            c10433e73.m36873B().m37318t("auto", "_e", bundle);
        }
        this.f31577a = j11;
        AbstractC10697v abstractC10697v = this.f31579c;
        abstractC10697v.m37596d();
        abstractC10697v.m37594b(((Long) AbstractC10734x4.f32418r0.m37656b(null)).longValue());
        return true;
    }
}
