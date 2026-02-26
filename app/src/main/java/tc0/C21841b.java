package tc0;

import hc0.AbstractC15098b;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import okhttp3.tls.internal.TlsUtil;

/* renamed from: tc0.b */
/* loaded from: classes6.dex */
public final class C21841b {

    /* renamed from: a */
    public final X509KeyManager f64875a;

    /* renamed from: b */
    public final X509TrustManager f64876b;

    /* renamed from: tc0.b$a */
    public static final class a {

        /* renamed from: a */
        public C21842c f64877a;

        /* renamed from: b */
        public X509Certificate[] f64878b;

        /* renamed from: c */
        public final List f64879c = new ArrayList();

        /* renamed from: d */
        public final List f64880d = new ArrayList();

        /* renamed from: a */
        public final a m69801a() throws NoSuchAlgorithmException, KeyStoreException {
            X509TrustManager x509TrustManagerMo62684p = C19634h.f57590c.m62712g().mo62684p();
            List list = this.f64879c;
            X509Certificate[] acceptedIssuers = x509TrustManagerMo62684p.getAcceptedIssuers();
            Collections.addAll(list, (X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
            return this;
        }

        /* renamed from: b */
        public final a m69802b(X509Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            this.f64879c.add(certificate);
            return this;
        }

        /* renamed from: c */
        public final C21841b m69803c() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
            List listM52745Q = AbstractC15098b.m52745Q(this.f64880d);
            C21842c c21842c = this.f64877a;
            X509Certificate[] x509CertificateArr = this.f64878b;
            if (x509CertificateArr == null) {
                x509CertificateArr = new X509Certificate[0];
            }
            return new C21841b(TlsUtil.m63363b(null, c21842c, (X509Certificate[]) Arrays.copyOf(x509CertificateArr, x509CertificateArr.length)), TlsUtil.m63364c(null, this.f64879c, listM52745Q), null);
        }

        /* renamed from: d */
        public final a m69804d(C21842c heldCertificate, X509Certificate... intermediates) {
            Intrinsics.checkNotNullParameter(heldCertificate, "heldCertificate");
            Intrinsics.checkNotNullParameter(intermediates, "intermediates");
            this.f64877a = heldCertificate;
            this.f64878b = (X509Certificate[]) Arrays.copyOf(intermediates, intermediates.length);
            return this;
        }
    }

    public C21841b(X509KeyManager x509KeyManager, X509TrustManager x509TrustManager) {
        this.f64875a = x509KeyManager;
        this.f64876b = x509TrustManager;
    }

    /* renamed from: a */
    public final SSLContext m69798a() throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContextMo62683n = C19634h.f57590c.m62712g().mo62683n();
        sSLContextMo62683n.init(new KeyManager[]{this.f64875a}, new TrustManager[]{this.f64876b}, new SecureRandom());
        return sSLContextMo62683n;
    }

    /* renamed from: b */
    public final SSLSocketFactory m69799b() {
        SSLSocketFactory socketFactory = m69798a().getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "sslContext().socketFactory");
        return socketFactory;
    }

    /* renamed from: c */
    public final X509TrustManager m69800c() {
        return this.f64876b;
    }

    public /* synthetic */ C21841b(X509KeyManager x509KeyManager, X509TrustManager x509TrustManager, DefaultConstructorMarker defaultConstructorMarker) {
        this(x509KeyManager, x509TrustManager);
    }
}
