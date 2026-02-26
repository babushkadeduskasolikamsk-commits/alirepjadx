package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.y9 */
/* loaded from: classes6.dex */
public final class C16727y9 {

    /* renamed from: a */
    public final long f48894a;

    public C16727y9(long j11) {
        this.f48894a = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C16727y9) && this.f48894a == ((C16727y9) obj).f48894a;
    }

    public final int hashCode() {
        long j11 = this.f48894a;
        return (int) (j11 ^ (j11 >>> 32));
    }

    public final String toString() {
        return "ExternalAttributionConfig(collectingInterval=" + this.f48894a + ')';
    }
}
