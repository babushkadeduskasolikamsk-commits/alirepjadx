package okhttp3.tls.internal.der;

import java.security.GeneralSecurityException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okio.C19781e;

/* renamed from: okhttp3.tls.internal.der.f */
/* loaded from: classes6.dex */
public final class C19756f {

    /* renamed from: a */
    public final C19764n f58252a;

    /* renamed from: b */
    public final C19751a f58253b;

    /* renamed from: c */
    public final C19755e f58254c;

    public C19756f(C19764n tbsCertificate, C19751a signatureAlgorithm, C19755e signatureValue) {
        Intrinsics.checkNotNullParameter(tbsCertificate, "tbsCertificate");
        Intrinsics.checkNotNullParameter(signatureAlgorithm, "signatureAlgorithm");
        Intrinsics.checkNotNullParameter(signatureValue, "signatureValue");
        this.f58252a = tbsCertificate;
        this.f58253b = signatureAlgorithm;
        this.f58254c = signatureValue;
    }

    /* renamed from: a */
    public final C19751a m63465a() {
        return this.f58253b;
    }

    /* renamed from: b */
    public final C19755e m63466b() {
        return this.f58254c;
    }

    /* renamed from: c */
    public final C19764n m63467c() {
        return this.f58252a;
    }

    /* renamed from: d */
    public final X509Certificate m63468d() throws CertificateException {
        try {
            Collection<? extends Certificate> certificates = CertificateFactory.getInstance("X.509").generateCertificates(new C19781e().mo63792M1(CertificateAdapters.f58238s.m63445c().m63441p(this)).mo63812c2());
            Intrinsics.checkNotNullExpressionValue(certificates, "certificates");
            Object objSingle = CollectionsKt.single(certificates);
            if (objSingle != null) {
                return (X509Certificate) objSingle;
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException("failed to decode certificate", e11);
        } catch (GeneralSecurityException e12) {
            throw new IllegalArgumentException("failed to decode certificate", e12);
        } catch (NoSuchElementException e13) {
            throw new IllegalArgumentException("failed to decode certificate", e13);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19756f)) {
            return false;
        }
        C19756f c19756f = (C19756f) obj;
        return Intrinsics.areEqual(this.f58252a, c19756f.f58252a) && Intrinsics.areEqual(this.f58253b, c19756f.f58253b) && Intrinsics.areEqual(this.f58254c, c19756f.f58254c);
    }

    public int hashCode() {
        C19764n c19764n = this.f58252a;
        int iHashCode = (c19764n != null ? c19764n.hashCode() : 0) * 31;
        C19751a c19751a = this.f58253b;
        int iHashCode2 = (iHashCode + (c19751a != null ? c19751a.hashCode() : 0)) * 31;
        C19755e c19755e = this.f58254c;
        return iHashCode2 + (c19755e != null ? c19755e.hashCode() : 0);
    }

    public String toString() {
        return "Certificate(tbsCertificate=" + this.f58252a + ", signatureAlgorithm=" + this.f58253b + ", signatureValue=" + this.f58254c + ")";
    }
}
