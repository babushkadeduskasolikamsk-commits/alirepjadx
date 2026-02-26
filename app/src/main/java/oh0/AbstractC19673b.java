package oh0;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p369io.CloseableKt;
import lh0.AbstractC18926a;

/* renamed from: oh0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC19673b {
    /* renamed from: a */
    public static final X509TrustManager m62805a() {
        return m62809e(null);
    }

    /* renamed from: b */
    public static final KeyStore m62806b(Context context, int i11) throws Resources.NotFoundException, NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        Resources resources = context.getApplicationContext().getResources();
        InputStream inputStreamOpenRawResource = resources.openRawResource(i11);
        try {
            Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X509").generateCertificate(inputStreamOpenRawResource);
            CloseableKt.closeFinally(inputStreamOpenRawResource, null);
            Intrinsics.checkNotNull(certificateGenerateCertificate, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            String resourceEntryName = resources.getResourceEntryName(i11);
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, null);
            keyStore.setCertificateEntry(resourceEntryName, (X509Certificate) certificateGenerateCertificate);
            Intrinsics.checkNotNullExpressionValue(keyStore, "getInstance(KeyStore.get…certName, cert)\n        }");
            return keyStore;
        } finally {
        }
    }

    /* renamed from: c */
    public static final SSLSocketFactory m62807c(TrustManager trustManager) throws NoSuchAlgorithmException, KeyManagementException {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        sSLContext.init(null, new TrustManager[]{trustManager}, null);
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(socketFactory, "getInstance(\"SSL\")\n     … }\n        .socketFactory");
        return socketFactory;
    }

    /* renamed from: d */
    public static final X509TrustManager m62808d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return m62810f(m62805a(), m62809e(m62806b(context, AbstractC18926a.f55262a)));
    }

    /* renamed from: e */
    public static final X509TrustManager m62809e(KeyStore keyStore) throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStore);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        Intrinsics.checkNotNullExpressionValue(trustManagers, "getInstance(KeyManagerFa… }\n        .trustManagers");
        Object objFirst = ArraysKt.first(trustManagers);
        Intrinsics.checkNotNull(objFirst, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        return (X509TrustManager) objFirst;
    }

    /* renamed from: f */
    public static final X509TrustManager m62810f(X509TrustManager... x509TrustManagerArr) {
        return new C19672a(x509TrustManagerArr);
    }
}
