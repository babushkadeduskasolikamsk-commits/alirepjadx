package pc0;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.Intrinsics;
import pc0.InterfaceC20147k;

/* renamed from: pc0.j */
/* loaded from: classes3.dex */
public final class C20146j implements InterfaceC20147k {

    /* renamed from: a */
    public InterfaceC20147k f59098a;

    /* renamed from: b */
    public final a f59099b;

    /* renamed from: pc0.j$a */
    public interface a {
        /* renamed from: b */
        boolean mo64570b(SSLSocket sSLSocket);

        /* renamed from: c */
        InterfaceC20147k mo64571c(SSLSocket sSLSocket);
    }

    public C20146j(a socketAdapterFactory) {
        Intrinsics.checkNotNullParameter(socketAdapterFactory, "socketAdapterFactory");
        this.f59099b = socketAdapterFactory;
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: a */
    public boolean mo64549a() {
        return true;
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: b */
    public boolean mo64550b(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        return this.f59099b.mo64570b(sslSocket);
    }

    @Override // pc0.InterfaceC20147k
    /* renamed from: c */
    public String mo64551c(SSLSocket sslSocket) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        InterfaceC20147k interfaceC20147kM64579g = m64579g(sslSocket);
        if (interfaceC20147kM64579g != null) {
            return interfaceC20147kM64579g.mo64551c(sslSocket);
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
        InterfaceC20147k interfaceC20147kM64579g = m64579g(sslSocket);
        if (interfaceC20147kM64579g != null) {
            interfaceC20147kM64579g.mo64554f(sslSocket, str, protocols);
        }
    }

    /* renamed from: g */
    public final synchronized InterfaceC20147k m64579g(SSLSocket sSLSocket) {
        try {
            if (this.f59098a == null && this.f59099b.mo64570b(sSLSocket)) {
                this.f59098a = this.f59099b.mo64571c(sSLSocket);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f59098a;
    }
}
