package pc0;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19629c;
import oc0.C19634h;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import pc0.C20146j;
import pc0.InterfaceC20147k;

/* renamed from: pc0.g */
/* loaded from: classes3.dex */
public final class C20143g implements InterfaceC20147k {

    /* renamed from: b */
    public static final b f59091b = new b(null);

    /* renamed from: a */
    public static final C20146j.a f59090a = new a();

    /* renamed from: pc0.g$a */
    public static final class a implements C20146j.a {
        @Override // pc0.C20146j.a
        /* renamed from: b */
        public boolean mo64570b(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            C19629c.f57568f.m62686b();
            return false;
        }

        @Override // pc0.C20146j.a
        /* renamed from: c */
        public InterfaceC20147k mo64571c(SSLSocket sslSocket) {
            Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
            return new C20143g();
        }
    }

    /* renamed from: pc0.g$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final C20146j.a m64573a() {
            return C20143g.f59090a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: a */
    public boolean mo64549a() {
        return C19629c.f57568f.m62686b();
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: b */
    public boolean mo64550b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return false;
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: c */
    public String mo64551c(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        String applicationProtocol = ((BCSSLSocket) sslSocket).getApplicationProtocol();
        if (applicationProtocol == null || (applicationProtocol.hashCode() == 0 && applicationProtocol.equals(""))) {
            return null;
        }
        return applicationProtocol;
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
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sslSocket;
            BCSSLParameters sslParameters = bCSSLSocket.getParameters();
            Intrinsics.checkNotNullExpressionValue(sslParameters, "sslParameters");
            Object[] array = C19634h.f57590c.m62707b(protocols).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            sslParameters.setApplicationProtocols((String[]) array);
            bCSSLSocket.setParameters(sslParameters);
        }
    }
}
