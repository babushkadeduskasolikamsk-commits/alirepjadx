package oc0;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pc0.C20137a;
import pc0.C20138b;
import pc0.C20142f;
import pc0.C20143g;
import pc0.C20145i;
import pc0.C20146j;
import pc0.InterfaceC20147k;
import rc0.AbstractC20742c;

/* renamed from: oc0.a */
/* loaded from: classes3.dex */
public final class C19627a extends C19634h {

    /* renamed from: e */
    public static final boolean f57558e;

    /* renamed from: f */
    public static final a f57559f = new a(null);

    /* renamed from: d */
    public final List f57560d;

    /* renamed from: oc0.a$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final C19634h m62672a() {
            if (m62673b()) {
                return new C19627a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m62673b() {
            return C19627a.f57558e;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        f57558e = C19634h.f57590c.m62713h() && Build.VERSION.SDK_INT >= 29;
    }

    public C19627a() {
        List listListOfNotNull = CollectionsKt.listOfNotNull((Object[]) new InterfaceC20147k[]{C20137a.f59074a.m64555a(), new C20146j(C20142f.f59083g.m64569d()), new C20146j(C20145i.f59097b.m64578a()), new C20146j(C20143g.f59091b.m64573a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOfNotNull) {
            if (((InterfaceC20147k) obj).mo64549a()) {
                arrayList.add(obj);
            }
        }
        this.f57560d = arrayList;
    }

    @Override // oc0.C19634h
    /* renamed from: c */
    public AbstractC20742c mo62667c(X509TrustManager trustManager) {
        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
        C20138b c20138bM64558a = C20138b.f59075d.m64558a(trustManager);
        return c20138bM64558a != null ? c20138bM64558a : super.mo62667c(trustManager);
    }

    @Override // oc0.C19634h
    /* renamed from: e */
    public void mo62668e(SSLSocket sslSocket, String str, List protocols) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Iterator it = this.f57560d.iterator();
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
    /* renamed from: h */
    public String mo62669h(SSLSocket sslSocket) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Iterator it = this.f57560d.iterator();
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
    /* renamed from: j */
    public boolean mo62670j(String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(hostname);
    }

    @Override // oc0.C19634h
    /* renamed from: q */
    public X509TrustManager mo62671q(SSLSocketFactory sslSocketFactory) {
        Object next;
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        Iterator it = this.f57560d.iterator();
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
