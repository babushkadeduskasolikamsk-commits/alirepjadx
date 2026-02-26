package pc0;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import pc0.InterfaceC20147k;

/* renamed from: pc0.a */
/* loaded from: classes3.dex */
public final class C20137a implements InterfaceC20147k {

    /* renamed from: a */
    public static final a f59074a = new a(null);

    /* renamed from: pc0.a$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final InterfaceC20147k m64555a() {
            if (m64556b()) {
                return new C20137a();
            }
            return null;
        }

        /* renamed from: b */
        public final boolean m64556b() {
            return C19634h.f57590c.m62713h() && Build.VERSION.SDK_INT >= 29;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: a */
    public boolean mo64549a() {
        return f59074a.m64556b();
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: b */
    public boolean mo64550b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return SSLSockets.isSupportedSocket(sslSocket);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: c */
    public String mo64551c(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        String applicationProtocol = sslSocket.getApplicationProtocol();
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
    public void mo64554f(SSLSocket sslSocket, String str, List protocols) throws IOException {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sslSocket, true);
            SSLParameters sslParameters = sslSocket.getSSLParameters();
            Intrinsics.checkNotNullExpressionValue(sslParameters, "sslParameters");
            Object[] array = C19634h.f57590c.m62707b(protocols).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            sslParameters.setApplicationProtocols((String[]) array);
            sslSocket.setSSLParameters(sslParameters);
        } catch (IllegalArgumentException e11) {
            throw new IOException("Android internal error", e11);
        }
    }
}
