package p601s5;

import anet.channel.util.ALog;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* renamed from: s5.f */
/* loaded from: classes3.dex */
public abstract class AbstractC21433f {

    /* renamed from: a */
    public static SSLSocketFactory f63453a;

    /* renamed from: b */
    public static HostnameVerifier f63454b;

    /* renamed from: c */
    public static final HostnameVerifier f63455c = new b();

    /* renamed from: d */
    public static final SSLSocketFactory f63456d = c.m68816a();

    /* renamed from: s5.f$b */
    public static class b implements HostnameVerifier {
        public b() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* renamed from: a */
    public static HostnameVerifier m68812a() {
        return f63454b;
    }

    /* renamed from: b */
    public static SSLSocketFactory m68813b() {
        return f63453a;
    }

    /* renamed from: c */
    public static void m68814c(HostnameVerifier hostnameVerifier) {
        f63454b = hostnameVerifier;
    }

    /* renamed from: d */
    public static void m68815d(SSLSocketFactory sSLSocketFactory) {
        f63453a = sSLSocketFactory;
    }

    /* renamed from: s5.f$c */
    public static class c {
        /* renamed from: a */
        public static SSLSocketFactory m68816a() {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{new a()}, null);
                return sSLContext.getSocketFactory();
            } catch (Throwable th2) {
                ALog.m14365k("awcn.SSLTrustAllSocketFactory", "getSocketFactory error :" + th2.getMessage(), null, new Object[0]);
                return null;
            }
        }

        /* renamed from: s5.f$c$a */
        public static class a implements X509TrustManager {
            public a() {
            }

            @Override // javax.net.ssl.X509TrustManager
            public X509Certificate[] getAcceptedIssuers() {
                return null;
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            }

            @Override // javax.net.ssl.X509TrustManager
            public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            }
        }
    }
}
