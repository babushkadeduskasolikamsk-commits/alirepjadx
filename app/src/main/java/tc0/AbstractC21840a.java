package tc0;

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

/* renamed from: tc0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21840a {
    /* renamed from: a */
    public static final X509Certificate m69797a(String decodeCertificatePem) throws CertificateException {
        Intrinsics.checkNotNullParameter(decodeCertificatePem, "$this$decodeCertificatePem");
        try {
            Collection<? extends Certificate> certificates = CertificateFactory.getInstance("X.509").generateCertificates(new C19781e().mo63816f0(decodeCertificatePem).mo63812c2());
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
}
