package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.m4 */
/* loaded from: classes6.dex */
public final class C16422m4 {

    /* renamed from: a */
    public final String f48128a;

    /* renamed from: b */
    public final String f48129b;

    /* renamed from: c */
    public final Integer f48130c;

    /* renamed from: d */
    public final String f48131d;

    /* renamed from: e */
    public final EnumC15906R5 f48132e;

    public C16422m4(String str, String str2, Integer num, String str3, EnumC15906R5 enumC15906R5) {
        this.f48128a = str;
        this.f48129b = str2;
        this.f48130c = num;
        this.f48131d = str3;
        this.f48132e = enumC15906R5;
    }

    /* renamed from: a */
    public static C16422m4 m55097a(C16297h4 c16297h4) {
        return new C16422m4(c16297h4.f47799b.getApiKey(), c16297h4.f47798a.f47023a.getAsString("PROCESS_CFG_PACKAGE_NAME"), c16297h4.f47798a.f47023a.getAsInteger("PROCESS_CFG_PROCESS_ID"), c16297h4.f47798a.f47023a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), c16297h4.f47799b.getReporterType());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C16422m4.class == obj.getClass()) {
            C16422m4 c16422m4 = (C16422m4) obj;
            String str = this.f48128a;
            if (str == null ? c16422m4.f48128a != null : !str.equals(c16422m4.f48128a)) {
                return false;
            }
            if (!this.f48129b.equals(c16422m4.f48129b)) {
                return false;
            }
            Integer num = this.f48130c;
            if (num == null ? c16422m4.f48130c != null : !num.equals(c16422m4.f48130c)) {
                return false;
            }
            String str2 = this.f48131d;
            if (str2 == null ? c16422m4.f48131d != null : !str2.equals(c16422m4.f48131d)) {
                return false;
            }
            if (this.f48132e == c16422m4.f48132e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f48128a;
        int iHashCode = (this.f48129b.hashCode() + ((str != null ? str.hashCode() : 0) * 31)) * 31;
        Integer num = this.f48130c;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        String str2 = this.f48131d;
        return this.f48132e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ClientDescription{mApiKey='" + this.f48128a + "', mPackageName='" + this.f48129b + "', mProcessID=" + this.f48130c + ", mProcessSessionID='" + this.f48131d + "', mReporterType=" + this.f48132e + '}';
    }
}
