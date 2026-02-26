package com.google.android.gms.measurement.internal;

import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC9483q1;
import d00.AbstractC13910m;

/* renamed from: com.google.android.gms.measurement.internal.v */
/* loaded from: classes.dex */
public abstract class AbstractC10697v {

    /* renamed from: d */
    public static volatile Handler f32222d;

    /* renamed from: a */
    public final InterfaceC10514j8 f32223a;

    /* renamed from: b */
    public final Runnable f32224b;

    /* renamed from: c */
    public volatile long f32225c;

    public AbstractC10697v(InterfaceC10514j8 interfaceC10514j8) {
        AbstractC13910m.m49335l(interfaceC10514j8);
        this.f32223a = interfaceC10514j8;
        this.f32224b = new RunnableC10681u(this, interfaceC10514j8);
    }

    /* renamed from: a */
    public abstract void mo36848a();

    /* renamed from: b */
    public final void m37594b(long j11) {
        m37596d();
        if (j11 >= 0) {
            InterfaceC10514j8 interfaceC10514j8 = this.f32223a;
            this.f32225c = interfaceC10514j8.mo36891e().currentTimeMillis();
            if (m37598f().postDelayed(this.f32224b, j11)) {
                return;
            }
            interfaceC10514j8.mo36887a().m37580o().m37557b("Failed to schedule delayed post. time", Long.valueOf(j11));
        }
    }

    /* renamed from: c */
    public final boolean m37595c() {
        return this.f32225c != 0;
    }

    /* renamed from: d */
    public final void m37596d() {
        this.f32225c = 0L;
        m37598f().removeCallbacks(this.f32224b);
    }

    /* renamed from: e */
    public final /* synthetic */ void m37597e(long j11) {
        this.f32225c = 0L;
    }

    /* renamed from: f */
    public final Handler m37598f() {
        Handler handler;
        if (f32222d != null) {
            return f32222d;
        }
        synchronized (AbstractC10697v.class) {
            try {
                if (f32222d == null) {
                    f32222d = new HandlerC9483q1(this.f32223a.mo36890d().getMainLooper());
                }
                handler = f32222d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }
}
