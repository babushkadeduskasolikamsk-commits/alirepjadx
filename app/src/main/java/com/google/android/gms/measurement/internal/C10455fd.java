package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.fd */
/* loaded from: classes5.dex */
public final class C10455fd {

    /* renamed from: a */
    public final /* synthetic */ C10471gd f31678a;

    public C10455fd(C10471gd c10471gd) {
        Objects.requireNonNull(c10471gd);
        this.f31678a = c10471gd;
    }

    /* renamed from: a */
    public final void m36935a() {
        C10471gd c10471gd = this.f31678a;
        c10471gd.mo36698h();
        C10433e7 c10433e7 = c10471gd.f31753a;
        if (c10433e7.m36905x().m37077A(c10433e7.mo36891e().currentTimeMillis())) {
            c10433e7.m36905x().f31796m.m36854b(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                c10433e7.mo36887a().m37588w().m37556a("Detected application was in foreground");
                m36937c(c10433e7.mo36891e().currentTimeMillis(), false);
            }
        }
    }

    /* renamed from: b */
    public final void m36936b(long j11, boolean z11) {
        C10471gd c10471gd = this.f31678a;
        c10471gd.mo36698h();
        c10471gd.m36959q();
        C10433e7 c10433e7 = c10471gd.f31753a;
        if (c10433e7.m36905x().m37077A(j11)) {
            c10433e7.m36905x().f31796m.m36854b(true);
            c10471gd.f31753a.m36883L().m37068p();
        }
        c10433e7.m36905x().f31800q.m36934b(j11);
        if (c10433e7.m36905x().f31796m.m36853a()) {
            m36937c(j11, z11);
        }
    }

    /* renamed from: c */
    public final void m36937c(long j11, boolean z11) {
        C10471gd c10471gd = this.f31678a;
        c10471gd.mo36698h();
        if (c10471gd.f31753a.m36893g()) {
            C10433e7 c10433e7 = c10471gd.f31753a;
            c10433e7.m36905x().f31800q.m36934b(j11);
            c10433e7.mo36887a().m37588w().m37557b("Session started, time", Long.valueOf(c10433e7.mo36891e().elapsedRealtime()));
            long j12 = j11 / 1000;
            C10433e7 c10433e72 = c10471gd.f31753a;
            c10433e72.m36873B().m37269B("auto", "_sid", Long.valueOf(j12), j11);
            c10433e7.m36905x().f31801r.m36934b(j12);
            c10433e7.m36905x().f31796m.m36854b(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j12);
            c10433e72.m36873B().m37320u("auto", "_s", j11, bundle);
            String strM37057a = c10433e7.m36905x().f31806w.m37057a();
            if (TextUtils.isEmpty(strM37057a)) {
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("_ffr", strM37057a);
            c10433e72.m36873B().m37320u("auto", "_ssr", j11, bundle2);
        }
    }
}
