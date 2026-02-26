package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.C4 */
/* loaded from: classes6.dex */
public final class C15539C4 {

    /* renamed from: a */
    public final boolean f45952a;

    /* renamed from: b */
    public final boolean f45953b;

    /* renamed from: c */
    public final boolean f45954c;

    /* renamed from: d */
    public final boolean f45955d;

    /* renamed from: e */
    public final boolean f45956e;

    /* renamed from: f */
    public final Boolean f45957f;

    public C15539C4(C15489A4 c15489a4) {
        this.f45952a = c15489a4.f45864a;
        this.f45953b = c15489a4.f45865b;
        this.f45954c = c15489a4.f45866c;
        this.f45955d = c15489a4.f45867d;
        this.f45956e = c15489a4.f45868e;
        this.f45957f = c15489a4.f45869f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15539C4.class == obj.getClass()) {
            C15539C4 c15539c4 = (C15539C4) obj;
            if (this.f45952a != c15539c4.f45952a || this.f45953b != c15539c4.f45953b || this.f45954c != c15539c4.f45954c || this.f45955d != c15539c4.f45955d || this.f45956e != c15539c4.f45956e) {
                return false;
            }
            Boolean bool = this.f45957f;
            Boolean bool2 = c15539c4.f45957f;
            if (bool != null) {
                return bool.equals(bool2);
            }
            if (bool2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (((((((((this.f45952a ? 1 : 0) * 31) + (this.f45953b ? 1 : 0)) * 31) + (this.f45954c ? 1 : 0)) * 31) + (this.f45955d ? 1 : 0)) * 31) + (this.f45956e ? 1 : 0)) * 31;
        Boolean bool = this.f45957f;
        return i11 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "CollectingFlags{permissionsCollectingEnabled=" + this.f45952a + ", featuresCollectingEnabled=" + this.f45953b + ", googleAid=" + this.f45954c + ", simInfo=" + this.f45955d + ", huaweiOaid=" + this.f45956e + ", sslPinning=" + this.f45957f + '}';
    }
}
