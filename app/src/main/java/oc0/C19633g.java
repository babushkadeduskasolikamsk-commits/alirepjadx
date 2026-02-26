package oc0;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.openjsse.net.ssl.OpenJSSE;

/* renamed from: oc0.g */
/* loaded from: classes6.dex */
public final class C19633g extends C19634h {

    /* renamed from: e */
    public static final boolean f57585e;

    /* renamed from: f */
    public static final a f57586f;

    /* renamed from: d */
    public final Provider f57587d;

    /* renamed from: oc0.g$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C19633g m62700a() {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (m62701b()) {
                return new C19633g(defaultConstructorMarker);
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m62701b() {
            return C19633g.f57585e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f57586f = aVar;
        boolean z11 = false;
        try {
            Class.forName("org.openjsse.net.ssl.OpenJSSE", false, aVar.getClass().getClassLoader());
            z11 = true;
        } catch (ClassNotFoundException unused) {
        }
        f57585e = z11;
    }

    public C19633g() {
        this.f57587d = new OpenJSSE();
    }

    @Override // oc0.C19634h
    /* renamed from: e */
    public void mo62668e(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        super.mo62668e(sslSocket, str, protocols);
    }

    @Override // oc0.C19634h
    /* renamed from: h */
    public String mo62669h(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return super.mo62669h(sslSocket);
    }

    @Override // oc0.C19634h
    /* renamed from: n */
    public SSLContext mo62683n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLSv1.3", this.f57587d);
        Intrinsics.checkNotNullExpressionValue(sSLContext, "SSLContext.getInstance(\"TLSv1.3\", provider)");
        return sSLContext;
    }

    @Override // oc0.C19634h
    /* renamed from: p */
    public X509TrustManager mo62684p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.f57587d);
        factory.init((KeyStore) null);
        Intrinsics.checkNotNullExpressionValue(factory, "factory");
        TrustManager[] trustManagers = factory.getTrustManagers();
        Intrinsics.checkNotNull(trustManagers);
        if (trustManagers.length == 1 && (trustManagers[0] instanceof X509TrustManager)) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager != null) {
                return (X509TrustManager) trustManager;
            }
            throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unexpected default trust managers: ");
        String string = Arrays.toString(trustManagers);
        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        sb2.append(string);
        throw new IllegalStateException(sb2.toString().toString());
    }

    @Override // oc0.C19634h
    /* renamed from: q */
    public X509TrustManager mo62671q(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with OpenJSSE");
    }

    public /* synthetic */ C19633g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
