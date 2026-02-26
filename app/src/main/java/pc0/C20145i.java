package pc0;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19630d;
import oc0.C19634h;
import org.conscrypt.Conscrypt;
import pc0.C20146j;
import pc0.InterfaceC20147k;

/* renamed from: pc0.i */
/* loaded from: classes3.dex */
public final class C20145i implements InterfaceC20147k {

    /* renamed from: b */
    public static final b f59097b = new b(null);

    /* renamed from: a */
    public static final C20146j.a f59096a = new a();

    /* renamed from: pc0.i$a */
    public static final class a implements C20146j.a {
        @Override // pc0.C20146j.a
        /* renamed from: b */
        public boolean mo64570b(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return C19630d.f57571f.m62691c() && Conscrypt.isConscrypt(sslSocket);
        }

        @Override // pc0.C20146j.a
        /* renamed from: c */
        public InterfaceC20147k mo64571c(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new C20145i();
        }
    }

    /* renamed from: pc0.i$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final C20146j.a m64578a() {
            return C20145i.f59096a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: a */
    public boolean mo64549a() {
        return C19630d.f57571f.m62691c();
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: b */
    public boolean mo64550b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return Conscrypt.isConscrypt(sslSocket);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: c */
    public String mo64551c(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        if (mo64550b(sslSocket)) {
            return Conscrypt.getApplicationProtocol(sslSocket);
        }
        return null;
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: d */
    public X509TrustManager mo64552d(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return InterfaceC20147k.a.m64581b(this, sslSocketFactory);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: e */
    public boolean mo64553e(SSLSocketFactory sslSocketFactory) {
        Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
        return InterfaceC20147k.a.m64580a(this, sslSocketFactory);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: f */
    public void mo64554f(SSLSocket sslSocket, String str, List protocols) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        if (mo64550b(sslSocket)) {
            Conscrypt.setUseSessionTickets(sslSocket, true);
            Object[] array = C19634h.f57590c.m62707b(protocols).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            Conscrypt.setApplicationProtocols(sslSocket, (String[]) array);
        }
    }
}
