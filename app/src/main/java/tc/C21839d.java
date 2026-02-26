package tc;

import android.net.SSLCertificateSocketFactory;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p551rc.AbstractC20728d;

/* renamed from: tc.d */
/* loaded from: classes4.dex */
public class C21839d extends SSLSocketFactory {

    /* renamed from: a */
    public Method f64873a = null;

    /* renamed from: b */
    public String f64874b;

    public C21839d(String str) {
        this.f64874b = str;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() {
        return null;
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
        if (this.f64874b == null) {
            this.f64874b = str;
        }
        AbstractC20728d.m66348f("SslSocketFactory", "host=" + this.f64874b + ", port=" + i11 + ", autoClose=" + z11);
        InetAddress inetAddress = socket.getInetAddress();
        if (z11) {
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i11);
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        sSLCertificateSocketFactory.setHostname(sSLSocket, this.f64874b);
        AbstractC20728d.m66348f("SslSocketFactory", "SSLSession PeerHost " + sSLSocket.getSession().getPeerHost());
        return sSLSocket;
    }
}
