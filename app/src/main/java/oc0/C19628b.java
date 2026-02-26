package oc0;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pc0.C20138b;
import pc0.C20142f;
import pc0.C20143g;
import pc0.C20144h;
import pc0.C20145i;
import pc0.C20146j;
import pc0.C20148l;
import pc0.InterfaceC20147k;
import rc0.AbstractC20742c;
import rc0.InterfaceC20744e;

/* renamed from: oc0.b */
/* loaded from: classes6.dex */
public final class C19628b extends C19634h {

    /* renamed from: f */
    public static final boolean f57561f;

    /* renamed from: g */
    public static final a f57562g = new a(null);

    /* renamed from: d */
    public final List f57563d;

    /* renamed from: e */
    public final C20144h f57564e;

    /* renamed from: oc0.b$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C19634h m62679a() {
            if (m62680b()) {
                return new C19628b();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m62680b() {
            return C19628b.f57561f;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: oc0.b$b */
    public static final class b implements InterfaceC20744e {

        /* renamed from: a */
        public final X509TrustManager f57565a;

        /* renamed from: b */
        public final Method f57566b;

        public b(X509TrustManager trustManager, Method findByIssuerAndSignatureMethod) {
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            Intrinsics.checkNotNullParameter(findByIssuerAndSignatureMethod, "findByIssuerAndSignatureMethod");
            this.f57565a = trustManager;
            this.f57566b = findByIssuerAndSignatureMethod;
        }

        @Override // rc0.InterfaceC20744e
        /* renamed from: a */
        public X509Certificate mo62681a(X509Certificate cert) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(cert, "cert");
            try {
                Object objInvoke = this.f57566b.invoke(this.f57565a, cert);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e11) {
                throw new AssertionError("unable to get issues and signature", e11);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f57565a, bVar.f57565a) && Intrinsics.areEqual(this.f57566b, bVar.f57566b);
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.f57565a;
            int iHashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.f57566b;
            return iHashCode + (method != null ? method.hashCode() : 0);
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.f57565a + ", findByIssuerAndSignatureMethod=" + this.f57566b + ")";
        }
    }

    static {
        boolean z11 = false;
        if (C19634h.f57590c.m62713h() && Build.VERSION.SDK_INT < 30) {
            z11 = true;
        }
        f57561f = z11;
    }

    public C19628b() {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new InterfaceC20147k[]{C20148l.a.m64582b(C20148l.f59100j, null, 1, null), new C20146j(C20142f.f59083g.m64569d()), new C20146j(C20145i.f59097b.m64578a()), new C20146j(C20143g.f59091b.m64573a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (((InterfaceC20147k) obj).mo64549a()) {
                arrayList.add(obj);
            }
        }
        this.f57563d = arrayList;
        this.f57564e = C20144h.f59092d.m64576a();
    }

    @Override // oc0.C19634h
    /* renamed from: c */
    public AbstractC20742c mo62667c(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        C20138b c20138bM64558a = C20138b.f59075d.m64558a(trustManager);
        return c20138bM64558a != null ? c20138bM64558a : super.mo62667c(trustManager);
    }

    @Override // oc0.C19634h
    /* renamed from: d */
    public InterfaceC20744e mo62675d(X509TrustManager trustManager) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        try {
            Method method = trustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            Intrinsics.checkNotNullExpressionValue(method, "method");
            method.setAccessible(true);
            return new b(trustManager, method);
        } catch (NoSuchMethodException unused) {
            return super.mo62675d(trustManager);
        }
    }

    @Override // oc0.C19634h
    /* renamed from: e */
    public void mo62668e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator it = this.f57563d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((InterfaceC20147k) next).mo64550b(sslSocket)) {
                    break;
                }
            }
        }
        InterfaceC20147k interfaceC20147k = (InterfaceC20147k) next;
        if (interfaceC20147k != null) {
            interfaceC20147k.mo64554f(sslSocket, str, protocols);
        }
    }

    @Override // oc0.C19634h
    /* renamed from: f */
    public void mo62676f(Socket socket, InetSocketAddress address, int i11) throws IOException {
        Intrinsics.checkNotNullParameter(socket, "socket");
        Intrinsics.checkNotNullParameter(address, "address");
        try {
            socket.connect(address, i11);
        } catch (ClassCastException e11) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e11;
            }
            throw new IOException("Exception in connect", e11);
        }
    }

    @Override // oc0.C19634h
    /* renamed from: h */
    public String mo62669h(SSLSocket sslSocket) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator it = this.f57563d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC20147k) next).mo64550b(sslSocket)) {
                break;
            }
        }
        InterfaceC20147k interfaceC20147k = (InterfaceC20147k) next;
        if (interfaceC20147k != null) {
            return interfaceC20147k.mo64551c(sslSocket);
        }
        return null;
    }

    @Override // oc0.C19634h
    /* renamed from: i */
    public Object mo62677i(String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        return this.f57564e.m64574a(closer);
    }

    @Override // oc0.C19634h
    /* renamed from: j */
    public boolean mo62670j(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 24) {
            return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
        }
        if (i11 < 23) {
            return true;
        }
        NetworkSecurityPolicy networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        Intrinsics.checkNotNullExpressionValue(networkSecurityPolicy, "NetworkSecurityPolicy.getInstance()");
        return networkSecurityPolicy.isCleartextTrafficPermitted();
    }

    @Override // oc0.C19634h
    /* renamed from: m */
    public void mo62678m(String message, Object obj) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.f57564e.m64575b(obj)) {
            return;
        }
        C19634h.m62703l(this, message, 5, null, 4, null);
    }

    @Override // oc0.C19634h
    /* renamed from: q */
    public X509TrustManager mo62671q(SSLSocketFactory sslSocketFactory) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Iterator it = this.f57563d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((InterfaceC20147k) next).mo64553e(sslSocketFactory)) {
                break;
            }
        }
        InterfaceC20147k interfaceC20147k = (InterfaceC20147k) next;
        if (interfaceC20147k != null) {
            return interfaceC20147k.mo64552d(sslSocketFactory);
        }
        return null;
    }
}
