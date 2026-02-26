package io.appmetrica.analytics.impl;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.rj */
/* loaded from: classes6.dex */
public final class C16562rj {

    /* renamed from: a */
    public volatile long f48504a;

    /* renamed from: b */
    public C16657ve f48505b;

    /* renamed from: c */
    public TimeProvider f48506c;

    /* renamed from: c */
    public static C16562rj m55356c() {
        return AbstractC16537qj.f48408a;
    }

    /* renamed from: a */
    public final synchronized long m55357a() {
        return (System.currentTimeMillis() / 1000) + this.f48504a;
    }

    /* renamed from: b */
    public final synchronized void m55360b() {
        this.f48505b.m55516c(false);
        this.f48505b.m55441b();
    }

    /* renamed from: d */
    public final synchronized long m55361d() {
        return this.f48504a;
    }

    /* renamed from: e */
    public final synchronized void m55362e() {
        m55359a(C16278ga.f47728C.m54878w(), new SystemTimeProvider());
    }

    /* renamed from: f */
    public final synchronized boolean m55363f() {
        return this.f48505b.m55510a(true);
    }

    /* renamed from: a */
    public final synchronized void m55358a(long j11, @Nullable Long l11) {
        try {
            this.f48504a = (j11 - this.f48506c.currentTimeMillis()) / 1000;
            boolean z11 = true;
            if (this.f48505b.m55510a(true)) {
                if (l11 != null) {
                    long jAbs = Math.abs(j11 - this.f48506c.currentTimeMillis());
                    C16657ve c16657ve = this.f48505b;
                    if (jAbs <= TimeUnit.SECONDS.toMillis(l11.longValue())) {
                        z11 = false;
                    }
                    c16657ve.m55516c(z11);
                } else {
                    this.f48505b.m55516c(false);
                }
            }
            this.f48505b.m55517d(this.f48504a);
            this.f48505b.m55441b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @VisibleForTesting
    /* renamed from: a */
    public final void m55359a(C16657ve c16657ve, TimeProvider timeProvider) {
        this.f48505b = c16657ve;
        this.f48504a = c16657ve.m55507a(0);
        this.f48506c = timeProvider;
    }
}
