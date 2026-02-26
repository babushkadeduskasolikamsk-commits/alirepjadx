package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC9483q1;

/* renamed from: com.google.android.gms.measurement.internal.gd */
/* loaded from: classes5.dex */
public final class C10471gd extends AbstractC10367a5 {

    /* renamed from: c */
    public Handler f31700c;

    /* renamed from: d */
    public boolean f31701d;

    /* renamed from: e */
    public final C10455fd f31702e;

    /* renamed from: f */
    public final C10423dd f31703f;

    /* renamed from: g */
    public final C10391bd f31704g;

    public C10471gd(C10433e7 c10433e7) {
        super(c10433e7);
        this.f31701d = true;
        this.f31702e = new C10455fd(this);
        this.f31703f = new C10423dd(this);
        this.f31704g = new C10391bd(this);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC10367a5
    /* renamed from: m */
    public final boolean mo36689m() {
        return false;
    }

    /* renamed from: o */
    public final void m36957o(boolean z11) {
        mo36698h();
        this.f31701d = z11;
    }

    /* renamed from: p */
    public final boolean m36958p() {
        mo36698h();
        return this.f31701d;
    }

    /* renamed from: r */
    public final /* synthetic */ void m36960r(long j11) {
        mo36698h();
        m36959q();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37588w().m37557b("Activity resumed, time", Long.valueOf(j11));
        if (c10433e7.m36904w().m37142H(null, AbstractC10734x4.f32363V0)) {
            if (c10433e7.m36904w().m37148N() || this.f31701d) {
                this.f31703f.m36856a(j11);
            }
        } else if (c10433e7.m36904w().m37148N() || c10433e7.m36905x().f31803t.m36853a()) {
            this.f31703f.m36856a(j11);
        }
        this.f31704g.m36834a();
        C10455fd c10455fd = this.f31702e;
        C10471gd c10471gd = c10455fd.f31678a;
        c10471gd.mo36698h();
        if (c10471gd.f31753a.m36893g()) {
            c10455fd.m36936b(c10471gd.f31753a.mo36891e().currentTimeMillis(), false);
        }
    }

    /* renamed from: s */
    public final /* synthetic */ void m36961s(long j11) {
        mo36698h();
        m36959q();
        C10433e7 c10433e7 = this.f31753a;
        c10433e7.mo36887a().m37588w().m37557b("Activity paused, time", Long.valueOf(j11));
        this.f31704g.m36835b(j11);
        if (c10433e7.m36904w().m37148N()) {
            this.f31703f.m36857b(j11);
        }
    }

    /* renamed from: t */
    public final /* synthetic */ Handler m36962t() {
        return this.f31700c;
    }

    /* renamed from: u, reason: merged with bridge method [inline-methods] */
    public final void m36959q() {
        mo36698h();
        if (this.f31700c == null) {
            this.f31700c = new HandlerC9483q1(Looper.getMainLooper());
        }
    }
}
