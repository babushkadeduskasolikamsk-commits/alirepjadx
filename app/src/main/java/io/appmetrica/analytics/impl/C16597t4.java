package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.t4 */
/* loaded from: classes6.dex */
public final class C16597t4 {

    /* renamed from: a */
    public final String f48607a;

    /* renamed from: b */
    public final Integer f48608b;

    /* renamed from: c */
    public final String f48609c;

    public C16597t4(String str, Integer num, String str2) {
        this.f48607a = str;
        this.f48608b = num;
        this.f48609c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C16597t4.class == obj.getClass()) {
            C16597t4 c16597t4 = (C16597t4) obj;
            if (!this.f48607a.equals(c16597t4.f48607a)) {
                return false;
            }
            Integer num = this.f48608b;
            if (num == null ? c16597t4.f48608b != null : !num.equals(c16597t4.f48608b)) {
                return false;
            }
            String str = this.f48609c;
            String str2 = c16597t4.f48609c;
            if (str != null) {
                return str.equals(str2);
            }
            if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f48607a.hashCode() * 31;
        Integer num = this.f48608b;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str = this.f48609c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }
}
