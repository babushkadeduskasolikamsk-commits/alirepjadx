package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Wj */
/* loaded from: classes6.dex */
public final class C16040Wj {

    /* renamed from: a */
    public final C16741yn f47049a;

    public C16040Wj(C16741yn c16741yn) {
        this.f47049a = c16741yn;
    }

    /* renamed from: a */
    public final long m54406a() {
        long jOptLong;
        C16741yn c16741yn = this.f47049a;
        synchronized (c16741yn) {
            jOptLong = c16741yn.f48915a.m55623a().optLong("session_id", -1L);
        }
        long j11 = jOptLong >= 10000000000L ? 1 + jOptLong : 10000000000L;
        this.f47049a.m55603c(j11);
        return j11;
    }
}
