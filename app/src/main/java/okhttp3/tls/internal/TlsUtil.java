package okhttp3.tls.internal;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SignatureException;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import org.jetbrains.annotations.NotNull;
import tc0.C21841b;
import tc0.C21842c;

/* loaded from: classes6.dex */
public final class TlsUtil {

    /* renamed from: a */
    public static final char[] f58182a;

    /* renamed from: b */
    public static final Lazy f58183b;

    /* renamed from: c */
    public static final TlsUtil f58184c = new TlsUtil();

    static {
        char[] charArray = "password".toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "(this as java.lang.String).toCharArray()");
        f58182a = charArray;
        f58183b = LazyKt.lazy(new Function0<C21841b>() { // from class: okhttp3.tls.internal.TlsUtil$localhost$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final C21841b invoke() throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, UnknownHostException {
                C21842c.a aVarM69809c = new C21842c.a().m69809c("localhost");
                InetAddress byName = InetAddress.getByName("localhost");
                Intrinsics.checkNotNullExpressionValue(byName, "InetAddress.getByName(\"localhost\")");
                String canonicalHostName = byName.getCanonicalHostName();
                Intrinsics.checkNotNullExpressionValue(canonicalHostName, "InetAddress.getByName(\"l…lhost\").canonicalHostName");
                C21842c c21842cM69808b = aVarM69809c.m69807a(canonicalHostName).m69808b();
                return new C21841b.a().m69804d(c21842cM69808b, new X509Certificate[0]).m69802b(c21842cM69808b.m69805a()).m69803c();
            }
        });
    }

    /* renamed from: b */
    public static final X509KeyManager m63363b(String str, C21842c c21842c, X509Certificate... intermediates) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        Intrinsics.checkNotNullParameter(intermediates, "intermediates");
        KeyStore keyStoreM63365a = f58184c.m63365a(str);
        if (c21842c != null) {
            Certificate[] certificateArr = new Certificate[intermediates.length + 1];
            certificateArr[0] = c21842c.m69805a();
            ArraysKt.copyInto$default(intermediates, certificateArr, 1, 0, 0, 12, (Object) null);
            keyStoreM63365a.setKeyEntry("private", c21842c.m69806b().getPrivate(), f58182a, certificateArr);
        }
        KeyManagerFactory factory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        factory.init(keyStoreM63365a, f58182a);
        Intrinsics.checkNotNullExpressionValue(factory, "factory");
        KeyManager[] keyManagers = factory.getKeyManagers();
        Intrinsics.checkNotNull(keyManagers);
        if (keyManagers.length == 1 && (keyManagers[0] instanceof X509KeyManager)) {
            KeyManager keyManager = keyManagers[0];
            if (keyManager != null) {
                return (X509KeyManager) keyManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509KeyManager");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected key managers:");
        String string = Arrays.toString(keyManagers);
        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* renamed from: c */
    public static final X509TrustManager m63364c(String str, List trustedCertificates, List insecureHosts) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        Intrinsics.checkNotNullParameter(trustedCertificates, "trustedCertificates");
        Intrinsics.checkNotNullParameter(insecureHosts, "insecureHosts");
        KeyStore keyStoreM63365a = f58184c.m63365a(str);
        int size = trustedCertificates.size();
        for (int i11 = 0; i11 < size; i11++) {
            keyStoreM63365a.setCertificateEntry("cert_" + i11, (Certificate) trustedCertificates.get(i11));
        }
        TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        factory.init(keyStoreM63365a);
        Intrinsics.checkNotNullExpressionValue(factory, "factory");
        TrustManager[] trustManagers = factory.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
            X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
            return insecureHosts.isEmpty() ? x509TrustManager : C19634h.f57590c.m62713h() ? new C19731a(x509TrustManager, insecureHosts) : new C19732b(C19733c.m63372a(x509TrustManager), insecureHosts);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected trust managers: ");
        String string = Arrays.toString(trustManagers);
        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString().toString());
    }

    /* renamed from: a */
    public final KeyStore m63365a(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (str == null) {
            str = KeyStore.getDefaultType();
        }
        KeyStore keyStore = KeyStore.getInstance(str);
        keyStore.load(null, f58182a);
        Intrinsics.checkNotNullExpressionValue(keyStore, "KeyStore.getInstance(key…utStream, password)\n    }");
        return keyStore;
    }
}
