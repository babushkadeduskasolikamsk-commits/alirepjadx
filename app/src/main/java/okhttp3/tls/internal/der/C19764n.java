package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.tls.internal.der.n */
/* loaded from: classes6.dex */
public final class C19764n {

    /* renamed from: a */
    public final long f58285a;

    /* renamed from: b */
    public final BigInteger f58286b;

    /* renamed from: c */
    public final C19751a f58287c;

    /* renamed from: d */
    public final List f58288d;

    /* renamed from: e */
    public final C19765o f58289e;

    /* renamed from: f */
    public final List f58290f;

    /* renamed from: g */
    public final C19763m f58291g;

    /* renamed from: h */
    public final C19755e f58292h;

    /* renamed from: i */
    public final C19755e f58293i;

    /* renamed from: j */
    public final List f58294j;

    public C19764n(long j11, BigInteger serialNumber, C19751a signature, List issuer, C19765o validity, List subject, C19763m subjectPublicKeyInfo, C19755e c19755e, C19755e c19755e2, List extensions) {
        Intrinsics.checkNotNullParameter(serialNumber, "serialNumber");
        Intrinsics.checkNotNullParameter(signature, "signature");
        Intrinsics.checkNotNullParameter(issuer, "issuer");
        Intrinsics.checkNotNullParameter(validity, "validity");
        Intrinsics.checkNotNullParameter(subject, "subject");
        Intrinsics.checkNotNullParameter(subjectPublicKeyInfo, "subjectPublicKeyInfo");
        Intrinsics.checkNotNullParameter(extensions, "extensions");
        this.f58285a = j11;
        this.f58286b = serialNumber;
        this.f58287c = signature;
        this.f58288d = issuer;
        this.f58289e = validity;
        this.f58290f = subject;
        this.f58291g = subjectPublicKeyInfo;
        this.f58292h = c19755e;
        this.f58293i = c19755e2;
        this.f58294j = extensions;
    }

    /* renamed from: a */
    public final List m63531a() {
        return this.f58294j;
    }

    /* renamed from: b */
    public final List m63532b() {
        return this.f58288d;
    }

    /* renamed from: c */
    public final C19755e m63533c() {
        return this.f58292h;
    }

    /* renamed from: d */
    public final BigInteger m63534d() {
        return this.f58286b;
    }

    /* renamed from: e */
    public final C19751a m63535e() {
        return this.f58287c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19764n)) {
            return false;
        }
        C19764n c19764n = (C19764n) obj;
        return this.f58285a == c19764n.f58285a && Intrinsics.areEqual(this.f58286b, c19764n.f58286b) && Intrinsics.areEqual(this.f58287c, c19764n.f58287c) && Intrinsics.areEqual(this.f58288d, c19764n.f58288d) && Intrinsics.areEqual(this.f58289e, c19764n.f58289e) && Intrinsics.areEqual(this.f58290f, c19764n.f58290f) && Intrinsics.areEqual(this.f58291g, c19764n.f58291g) && Intrinsics.areEqual(this.f58292h, c19764n.f58292h) && Intrinsics.areEqual(this.f58293i, c19764n.f58293i) && Intrinsics.areEqual(this.f58294j, c19764n.f58294j);
    }

    /* renamed from: f */
    public final String m63536f() {
        String strM63453a = this.f58287c.m63453a();
        int iHashCode = strM63453a.hashCode();
        if (iHashCode != -551630290) {
            if (iHashCode == 368620366 && strM63453a.equals("1.2.840.10045.4.3.2")) {
                return "SHA256withECDSA";
            }
        } else if (strM63453a.equals("1.2.840.113549.1.1.11")) {
            return "SHA256WithRSA";
        }
        throw new IllegalStateException(("unexpected signature algorithm: " + this.f58287c.m63453a()).toString());
    }

    /* renamed from: g */
    public final List m63537g() {
        return this.f58290f;
    }

    /* renamed from: h */
    public final C19763m m63538h() {
        return this.f58291g;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((int) this.f58285a) * 31) + this.f58286b.hashCode()) * 31) + this.f58287c.hashCode()) * 31) + this.f58288d.hashCode()) * 31) + this.f58289e.hashCode()) * 31) + this.f58290f.hashCode()) * 31) + this.f58291g.hashCode()) * 31;
        C19755e c19755e = this.f58292h;
        int iHashCode2 = (iHashCode + (c19755e != null ? c19755e.hashCode() : 0)) * 31;
        C19755e c19755e2 = this.f58293i;
        return ((iHashCode2 + (c19755e2 != null ? c19755e2.hashCode() : 0)) * 31) + this.f58294j.hashCode();
    }

    /* renamed from: i */
    public final C19755e m63539i() {
        return this.f58293i;
    }

    /* renamed from: j */
    public final C19765o m63540j() {
        return this.f58289e;
    }

    /* renamed from: k */
    public final long m63541k() {
        return this.f58285a;
    }

    public String toString() {
        return "TbsCertificate(version=" + this.f58285a + ", serialNumber=" + this.f58286b + ", signature=" + this.f58287c + ", issuer=" + this.f58288d + ", validity=" + this.f58289e + ", subject=" + this.f58290f + ", subjectPublicKeyInfo=" + this.f58291g + ", issuerUniqueID=" + this.f58292h + ", subjectUniqueID=" + this.f58293i + ", extensions=" + this.f58294j + ")";
    }
}
