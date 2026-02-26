package oc0;

import hc0.AbstractC15098b;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import okhttp3.Protocol;
import okio.C19781e;
import pc0.C20139c;
import rc0.AbstractC20742c;
import rc0.C20740a;
import rc0.C20741b;
import rc0.InterfaceC20744e;

/* renamed from: oc0.h */
/* loaded from: classes3.dex */
public class C19634h {

    /* renamed from: a */
    public static volatile C19634h f57588a;

    /* renamed from: b */
    public static final Logger f57589b;

    /* renamed from: c */
    public static final a f57590c;

    /* renamed from: oc0.h$a */
    public static final class a {
        public a() {
        }

        /* renamed from: b */
        public final List m62707b(List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Protocol) it.next()).getProtocol());
            }
            return arrayList2;
        }

        /* renamed from: c */
        public final byte[] m62708c(List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            C19781e c19781e = new C19781e();
            for (String str : m62707b(protocols)) {
                c19781e.writeByte(str.length());
                c19781e.mo63816f0(str);
            }
            return c19781e.mo63807a1();
        }

        /* renamed from: d */
        public final C19634h m62709d() {
            C20139c.f59080c.m64560b();
            C19634h c19634hM62672a = C19627a.f57559f.m62672a();
            if (c19634hM62672a != null) {
                return c19634hM62672a;
            }
            C19634h c19634hM62679a = C19628b.f57562g.m62679a();
            Intrinsics.checkNotNull(c19634hM62679a);
            return c19634hM62679a;
        }

        /* renamed from: e */
        public final C19634h m62710e() {
            C19633g c19633gM62700a;
            C19629c c19629cM62685a;
            C19630d c19630dM62690b;
            if (m62715j() && (c19630dM62690b = C19630d.f57571f.m62690b()) != null) {
                return c19630dM62690b;
            }
            if (m62714i() && (c19629cM62685a = C19629c.f57568f.m62685a()) != null) {
                return c19629cM62685a;
            }
            if (m62716k() && (c19633gM62700a = C19633g.f57586f.m62700a()) != null) {
                return c19633gM62700a;
            }
            C19632f c19632fM62697a = C19632f.f57584e.m62697a();
            if (c19632fM62697a != null) {
                return c19632fM62697a;
            }
            C19634h c19634hM62695a = C19631e.f57574i.m62695a();
            return c19634hM62695a != null ? c19634hM62695a : new C19634h();
        }

        /* renamed from: f */
        public final C19634h m62711f() {
            return m62713h() ? m62709d() : m62710e();
        }

        /* renamed from: g */
        public final C19634h m62712g() {
            return C19634h.f57588a;
        }

        /* renamed from: h */
        public final boolean m62713h() {
            return Intrinsics.areEqual("Dalvik", System.getProperty("java.vm.name"));
        }

        /* renamed from: i */
        public final boolean m62714i() {
            Provider provider = Security.getProviders()[0];
            Intrinsics.checkNotNullExpressionValue(provider, "Security.getProviders()[0]");
            return Intrinsics.areEqual("BC", provider.getName());
        }

        /* renamed from: j */
        public final boolean m62715j() {
            Provider provider = Security.getProviders()[0];
            Intrinsics.checkNotNullExpressionValue(provider, "Security.getProviders()[0]");
            return Intrinsics.areEqual("Conscrypt", provider.getName());
        }

        /* renamed from: k */
        public final boolean m62716k() {
            Provider provider = Security.getProviders()[0];
            Intrinsics.checkNotNullExpressionValue(provider, "Security.getProviders()[0]");
            return Intrinsics.areEqual("OpenJSSE", provider.getName());
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f57590c = aVar;
        f57588a = aVar.m62711f();
        f57589b = Logger.getLogger(C19769x.class.getName());
    }

    /* renamed from: l */
    public static /* synthetic */ void m62703l(C19634h c19634h, String str, int i11, Throwable th2, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
        }
        if ((i12 & 2) != 0) {
            i11 = 4;
        }
        if ((i12 & 4) != 0) {
            th2 = null;
        }
        c19634h.m62705k(str, i11, th2);
    }

    /* renamed from: b */
    public void mo62692b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
    }

    /* renamed from: c */
    public AbstractC20742c mo62667c(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        return new C20740a(mo62675d(trustManager));
    }

    /* renamed from: d */
    public InterfaceC20744e mo62675d(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C20741b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* renamed from: e */
    public void mo62668e(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
    }

    /* renamed from: f */
    public void mo62676f(Socket socket, InetSocketAddress address, int i11) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        socket.connect(address, i11);
    }

    /* renamed from: g */
    public final String m62704g() {
        return "OkHttp";
    }

    /* renamed from: h */
    public String mo62669h(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return null;
    }

    /* renamed from: i */
    public Object mo62677i(String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        if (f57589b.isLoggable(Level.FINE)) {
            return new Throwable(closer);
        }
        return null;
    }

    /* renamed from: j */
    public boolean mo62670j(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return true;
    }

    /* renamed from: k */
    public void m62705k(String message, int i11, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        f57589b.log(i11 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    /* renamed from: m */
    public void mo62678m(String message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (obj == null) {
            message = message + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        m62705k(message, 5, (Throwable) obj);
    }

    /* renamed from: n */
    public SSLContext mo62683n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        Intrinsics.checkNotNullExpressionValue(sSLContext, "SSLContext.getInstance(\"TLS\")");
        return sSLContext;
    }

    /* renamed from: o */
    public SSLSocketFactory mo62688o(X509TrustManager trustManager) throws KeyManagementException {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            SSLContext sSLContextMo62683n = mo62683n();
            sSLContextMo62683n.init(null, new TrustManager[]{trustManager}, null);
            SSLSocketFactory socketFactory = sSLContextMo62683n.getSocketFactory();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e11) {
            throw new AssertionError("No System TLS: " + e11, e11);
        }
    }

    /* renamed from: p */
    public X509TrustManager mo62684p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory factory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    /* renamed from: q */
    public X509TrustManager mo62671q(SSLSocketFactory sslSocketFactory) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        try {
            Class<?> sslContextClass = Class.forName("sun.security.ssl.SSLContextImpl");
            Intrinsics.checkNotNullExpressionValue(sslContextClass, "sslContextClass");
            Object objM52736H = AbstractC15098b.m52736H(sslSocketFactory, sslContextClass, "context");
            if (objM52736H != null) {
                return (X509TrustManager) AbstractC15098b.m52736H(objM52736H, X509TrustManager.class, "trustManager");
            }
        } catch (ClassNotFoundException unused) {
        }
        return null;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "javaClass.simpleName");
        return simpleName;
    }
}
