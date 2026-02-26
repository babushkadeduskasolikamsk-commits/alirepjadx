package pc0;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pc0.k */
/* loaded from: classes3.dex */
public interface InterfaceC20147k {

    /* renamed from: pc0.k$a */
    /* loaded from: classes6.dex */
    public static final class a {
        /* renamed from: a */
        public static boolean m64580a(InterfaceC20147k interfaceC20147k, SSLSocketFactory sslSocketFactory) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            return false;
        }

        /* renamed from: b */
        public static X509TrustManager m64581b(InterfaceC20147k interfaceC20147k, SSLSocketFactory sslSocketFactory) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            return null;
        }
    }

    /* renamed from: a */
    boolean mo64549a();

    /* renamed from: b */
    boolean mo64550b(SSLSocket sSLSocket);

    /* renamed from: c */
    String mo64551c(SSLSocket sSLSocket);

    /* renamed from: d */
    X509TrustManager mo64552d(SSLSocketFactory sSLSocketFactory);

    /* renamed from: e */
    boolean mo64553e(SSLSocketFactory sSLSocketFactory);

    /* renamed from: f */
    void mo64554f(SSLSocket sSLSocket, String str, List list);
}
