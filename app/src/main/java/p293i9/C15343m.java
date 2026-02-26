package p293i9;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: i9.m */
/* loaded from: classes4.dex */
public class C15343m extends SSLSocketFactory {

    /* renamed from: a */
    public Method f45403a = null;

    /* renamed from: b */
    public String f45404b;

    public C15343m(String str) {
        this.f45404b = str;
    }

    /* renamed from: a */
    public String m53382a() {
        return this.f45404b;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return null;
    }

    public boolean equals(Object obj) {
        if (TextUtils.isEmpty(this.f45404b) || !(obj instanceof C15343m)) {
            return false;
        }
        String str = ((C15343m) obj).f45404b;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f45404b.equals(str);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) {
        return null;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return null;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        AbstractC17461k.m57049f("UtSslSocketFactory", "bizHost", this.f45404b, Constants.KEY_HOST, str, "port", Integer.valueOf(i11), "autoClose", Boolean.valueOf(z11));
        if (!TextUtils.isEmpty(this.f45404b)) {
            AbstractC17461k.m57049f("UtSslSocketFactory", "customized createSocket. host: " + this.f45404b);
            try {
                SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(10000, new SSLSessionCache(C23156d.m73331o().m73373k()));
                if (Build.VERSION.SDK_INT < 24) {
                    sSLCertificateSocketFactory.setTrustManagers(C15344n.m53383a());
                } else {
                    sSLCertificateSocketFactory.setTrustManagers(C15341k.m53380a());
                }
                SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(socket, this.f45404b, i11, z11);
                sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
                sSLCertificateSocketFactory.setUseSessionTickets(sSLSocket, true);
                sSLCertificateSocketFactory.setHostname(sSLSocket, this.f45404b);
                sSLSocket.startHandshake();
                AbstractC17461k.m57049f("UtSslSocketFactory", "customized createSocket end");
                return sSLSocket;
            } catch (Throwable th2) {
                throw new IOException("createSocket exception: " + th2);
            }
        }
        throw new IOException("SDK set empty bizHost");
    }
}
