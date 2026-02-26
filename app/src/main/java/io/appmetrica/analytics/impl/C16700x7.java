package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.x7 */
/* loaded from: classes6.dex */
public final class C16700x7 {

    /* renamed from: a */
    public final long f48848a;

    /* renamed from: b */
    public final int f48849b;

    public C16700x7(int i11, long j11) {
        this.f48848a = j11;
        this.f48849b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16700x7)) {
            return false;
        }
        C16700x7 c16700x7 = (C16700x7) obj;
        return this.f48848a == c16700x7.f48848a && this.f48849b == c16700x7.f48849b;
    }

    public final int hashCode() {
        long j11 = this.f48848a;
        return (((int) (j11 ^ (j11 >>> 32))) * 31) + this.f48849b;
    }

    public final String toString() {
        return "DecimalProtoModel(mantissa=" + this.f48848a + ", exponent=" + this.f48849b + ')';
    }
}
