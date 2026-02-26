package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.D3 */
/* loaded from: classes6.dex */
public final class C15563D3 {

    /* renamed from: a */
    public final long f45984a;

    public C15563D3(long j11) {
        this.f45984a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C15563D3.class == obj.getClass() && this.f45984a == ((C15563D3) obj).f45984a;
    }

    public final int hashCode() {
        long j11 = this.f45984a;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public final String toString() {
        return "CacheControl{lastKnownLocationTtl=" + this.f45984a + '}';
    }
}
