package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Rl */
/* loaded from: classes6.dex */
public final class C15922Rl {

    /* renamed from: a */
    public final long f46788a;

    public C15922Rl(long j11) {
        this.f46788a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C15922Rl.class == obj.getClass() && this.f46788a == ((C15922Rl) obj).f46788a;
    }

    public final int hashCode() {
        long j11 = this.f46788a;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public final String toString() {
        return "StatSending{disabledReportingInterval=" + this.f46788a + '}';
    }
}
