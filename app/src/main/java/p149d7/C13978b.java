package p149d7;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* renamed from: d7.b */
/* loaded from: classes3.dex */
public class C13978b implements X509TrustManager {

    /* renamed from: a */
    public static final X509Certificate[] f41474a = new X509Certificate[0];

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return f41474a;
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }
}
