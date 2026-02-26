package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.d0 */
/* loaded from: classes6.dex */
public final class C16193d0 {

    /* renamed from: a */
    public final String f47497a;

    /* renamed from: b */
    public final long f47498b;

    public C16193d0(String str, long j11) {
        this.f47497a = str;
        this.f47498b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C16193d0.class == obj.getClass()) {
            C16193d0 c16193d0 = (C16193d0) obj;
            if (this.f47498b != c16193d0.f47498b) {
                return false;
            }
            String str = this.f47497a;
            String str2 = c16193d0.f47497a;
            if (str == null ? str2 == null : str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f47497a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j11 = this.f47498b;
        return (iHashCode * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }
}
