package com.google.android.gms.measurement.internal;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ad */
/* loaded from: classes5.dex */
public final class RunnableC10375ad implements Runnable {

    /* renamed from: a */
    public final long f31436a;

    /* renamed from: b */
    public final long f31437b;

    /* renamed from: c */
    public final /* synthetic */ C10391bd f31438c;

    public RunnableC10375ad(C10391bd c10391bd, long j11, long j12) {
        Objects.requireNonNull(c10391bd);
        this.f31438c = c10391bd;
        this.f31436a = j11;
        this.f31437b = j12;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31438c.f31513b.f31753a.mo36888b().m36705t(new Runnable() { // from class: com.google.android.gms.measurement.internal.zc
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                RunnableC10375ad runnableC10375ad = this.f32531a;
                C10471gd c10471gd = runnableC10375ad.f31438c.f31513b;
                c10471gd.mo36698h();
                C10433e7 c10433e7 = c10471gd.f31753a;
                c10433e7.mo36887a().m37587v().m37556a("Application going to the background");
                c10433e7.m36905x().f31803t.m36854b(true);
                c10471gd.m36957o(true);
                if (!c10433e7.m36904w().m37148N()) {
                    long j11 = runnableC10375ad.f31437b;
                    C10423dd c10423dd = c10471gd.f31703f;
                    c10423dd.m36859d(false, false, j11);
                    c10423dd.m36857b(j11);
                }
                c10433e7.mo36887a().m37586u().m37557b("Application backgrounded at: timestamp_millis", Long.valueOf(runnableC10375ad.f31436a));
                C10433e7 c10433e72 = c10471gd.f31753a;
                C10580na c10580naM36873B = c10433e72.m36873B();
                c10580naM36873B.mo36698h();
                C10433e7 c10433e73 = c10580naM36873B.f31753a;
                c10580naM36873B.m36686j();
                C10598oc c10598ocM36881J = c10433e73.m36881J();
                c10598ocM36881J.mo36698h();
                c10598ocM36881J.m36686j();
                if (!c10598ocM36881J.m37390y() || c10598ocM36881J.f31753a.m36874C().m37423W() >= 242600) {
                    c10433e73.m36881J().m37385t();
                }
                if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32349O0)) {
                    long jM37138D = c10433e7.m36874C().m37417P(c10433e7.mo36890d().getPackageName(), c10433e7.m36904w().m37152R()) ? 1000L : c10433e7.m36904w().m37138D(c10433e7.mo36890d().getPackageName(), AbstractC10734x4.f32328E);
                    c10433e7.mo36887a().m37588w().m37557b("[sgtm] Scheduling batch upload with minimum latency in millis", Long.valueOf(jM37138D));
                    c10433e72.m36885N().m37591o(jM37138D);
                }
            }
        });
    }
}
