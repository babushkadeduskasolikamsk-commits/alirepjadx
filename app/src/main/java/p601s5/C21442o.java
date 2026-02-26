package p601s5;

import android.net.SSLCertificateSocketFactory;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* renamed from: s5.o */
/* loaded from: classes3.dex */
public class C21442o extends SSLSocketFactory {

    /* renamed from: a */
    public final String f63478a = "awcn.TlsSniSocketFactory";

    /* renamed from: b */
    public Method f63479b = null;

    /* renamed from: c */
    public String f63480c;

    public C21442o(String str) {
        this.f63480c = str;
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
        if (this.f63480c == null) {
            this.f63480c = str;
        }
        if (ALog.m14361g(1)) {
            ALog.m14360f("awcn.TlsSniSocketFactory", "customized createSocket", null, Constants.KEY_HOST, this.f63480c);
        }
        InetAddress inetAddress = socket.getInetAddress();
        if (z11) {
            socket.close();
        }
        SSLCertificateSocketFactory sSLCertificateSocketFactory = (SSLCertificateSocketFactory) SSLCertificateSocketFactory.getDefault(0);
        SSLSocket sSLSocket = (SSLSocket) sSLCertificateSocketFactory.createSocket(inetAddress, i11);
        sSLSocket.setEnabledProtocols(sSLSocket.getSupportedProtocols());
        sSLCertificateSocketFactory.setHostname(sSLSocket, this.f63480c);
        SSLSession session = sSLSocket.getSession();
        if (ALog.m14361g(1)) {
            ALog.m14357c("awcn.TlsSniSocketFactory", null, null, "SSLSession PeerHost", session.getPeerHost());
        }
        return sSLSocket;
    }
}
