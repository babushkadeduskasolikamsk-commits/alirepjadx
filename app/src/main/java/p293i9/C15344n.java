package p293i9;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import p326j9.AbstractC17461k;

/* renamed from: i9.n */
/* loaded from: classes4.dex */
public class C15344n implements X509TrustManager {

    /* renamed from: a */
    public static TrustManager[] f45405a;

    /* renamed from: a */
    public static synchronized TrustManager[] m53383a() {
        try {
            if (f45405a == null) {
                f45405a = new TrustManager[]{new C15344n()};
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f45405a;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        AbstractC17461k.m57049f("X509TrustManager", "checkClientTrusted");
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws NoSuchAlgorithmException, KeyStoreException, CertificateException {
        AbstractC17461k.m57049f("X509TrustManager", "checkServerTrusted");
        if (x509CertificateArr == null || x509CertificateArr.length <= 0) {
            throw new IllegalArgumentException("checkServerTrusted: X509Certificate array is null");
        }
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("X509");
            trustManagerFactory.init((KeyStore) null);
            if (trustManagerFactory.getTrustManagers() != null) {
                for (TrustManager trustManager : trustManagerFactory.getTrustManagers()) {
                    try {
                        ((X509TrustManager) trustManager).checkServerTrusted(x509CertificateArr, str);
                    } catch (CertificateException e11) {
                        for (Throwable cause = e11; cause != null; cause = cause.getCause()) {
                            if ((cause instanceof CertificateExpiredException) || (cause instanceof CertificateNotYetValidException)) {
                                return;
                            }
                        }
                        throw e11;
                    }
                }
            }
        } catch (KeyStoreException e12) {
            throw new CertificateException(e12);
        } catch (NoSuchAlgorithmException e13) {
            throw new CertificateException(e13);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return new X509Certificate[0];
    }
}
