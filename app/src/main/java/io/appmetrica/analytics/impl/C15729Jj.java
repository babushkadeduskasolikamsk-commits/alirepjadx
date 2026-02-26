package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: io.appmetrica.analytics.impl.Jj */
/* loaded from: classes6.dex */
public final class C15729Jj {

    /* renamed from: a */
    public final C16348j5 f46354a;

    /* renamed from: b */
    public final C16137ak f46355b;

    /* renamed from: c */
    public final C15801Mj f46356c;

    /* renamed from: d */
    public long f46357d;

    /* renamed from: e */
    public long f46358e;

    /* renamed from: f */
    public AtomicLong f46359f;

    /* renamed from: g */
    public boolean f46360g;

    /* renamed from: h */
    public volatile C16088Yj f46361h;

    /* renamed from: i */
    public long f46362i;

    /* renamed from: j */
    public long f46363j;

    /* renamed from: k */
    public final SystemTimeProvider f46364k;

    public C15729Jj(C16348j5 c16348j5, C16137ak c16137ak, C15801Mj c15801Mj, SystemTimeProvider systemTimeProvider) {
        this.f46354a = c16348j5;
        this.f46355b = c16137ak;
        this.f46356c = c15801Mj;
        this.f46364k = systemTimeProvider;
        m53932a();
    }

    /* renamed from: a */
    public final void m53932a() {
        C15801Mj c15801Mj = this.f46356c;
        long jElapsedRealtime = this.f46364k.elapsedRealtime();
        Long l11 = c15801Mj.f46546c;
        if (l11 != null) {
            jElapsedRealtime = l11.longValue();
        }
        this.f46358e = jElapsedRealtime;
        Long l12 = this.f46356c.f46545b;
        this.f46357d = l12 == null ? -1L : l12.longValue();
        Long l13 = this.f46356c.f46548e;
        this.f46359f = new AtomicLong(l13 == null ? 0L : l13.longValue());
        Boolean bool = this.f46356c.f46549f;
        this.f46360g = bool == null ? true : bool.booleanValue();
        Long l14 = this.f46356c.f46550g;
        long jLongValue = l14 != null ? l14.longValue() : 0L;
        this.f46362i = jLongValue;
        C15801Mj c15801Mj2 = this.f46356c;
        long jLongValue2 = jLongValue - this.f46358e;
        Long l15 = c15801Mj2.f46551h;
        if (l15 != null) {
            jLongValue2 = l15.longValue();
        }
        this.f46363j = jLongValue2;
    }

    public final String toString() {
        return "Session{id=" + this.f46357d + ", creationTime=" + this.f46358e + ", currentReportId=" + this.f46359f + ", sessionRequestParams=" + this.f46361h + ", sleepStart=" + this.f46362i + '}';
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m53933a(long r13) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C15729Jj.m53933a(long):boolean");
    }
}
