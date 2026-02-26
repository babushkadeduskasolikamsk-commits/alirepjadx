package p046c0;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.Socket;
import javax.net.ssl.HandshakeCompletedEvent;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import p235g0.AbstractC14671l;

/* renamed from: c0.a */
/* loaded from: classes3.dex */
public class C3496a extends SSLSocketFactory {

    /* renamed from: a */
    public SSLSocketFactory f12164a;

    /* renamed from: b */
    public String f12165b;

    /* renamed from: c */
    public int f12166c;

    /* renamed from: d */
    public String f12167d;

    /* renamed from: c0.a$a */
    public class a implements HandshakeCompletedListener {
        public a() {
        }

        @Override // javax.net.ssl.HandshakeCompletedListener
        public void handshakeCompleted(HandshakeCompletedEvent handshakeCompletedEvent) {
            AbstractC14671l.m51719a("tag", "Handshake finished!");
            AbstractC14671l.m51719a("tag", "\t CipherSuite:" + handshakeCompletedEvent.getCipherSuite());
            AbstractC14671l.m51719a("tag", "\t SessionId " + handshakeCompletedEvent.getSession());
            AbstractC14671l.m51719a("tag", "\t PeerHost " + handshakeCompletedEvent.getSession().getPeerHost());
        }
    }

    public C3496a(String str, int i11, SSLSocketFactory sSLSocketFactory, String str2) {
        this.f12165b = str;
        this.f12166c = i11;
        if (sSLSocketFactory != null) {
            this.f12164a = sSLSocketFactory;
        } else {
            this.f12164a = (SSLSocketFactory) SSLSocketFactory.getDefault();
        }
        this.f12167d = str2;
    }

    /* renamed from: a */
    public final void m15463a(Socket socket, String str, int i11) throws IOException {
        byte[] bytes;
        String str2;
        OutputStream outputStream = socket.getOutputStream();
        String str3 = "CONNECT " + str + StringUtils.PROCESS_POSTFIX_DELIMITER + i11 + " HTTP/1.1\nUser-Agent: " + this.f12167d + "\nHost:" + str + "\r\n\r\n";
        try {
            bytes = str3.getBytes("ASCII7");
        } catch (UnsupportedEncodingException unused) {
            bytes = str3.getBytes();
        }
        outputStream.write(bytes);
        outputStream.flush();
        byte[] bArr = new byte[200];
        InputStream inputStream = socket.getInputStream();
        int i12 = 0;
        int i13 = 0;
        boolean z11 = false;
        while (i12 < 2) {
            int i14 = inputStream.read();
            if (i14 < 0) {
                throw new IOException("Unexpected EOF from proxy");
            }
            if (i14 == 10) {
                i12++;
                z11 = true;
            } else if (i14 != 13) {
                if (!z11 && i13 < 200) {
                    bArr[i13] = (byte) i14;
                    i13++;
                }
                i12 = 0;
            }
        }
        try {
            str2 = new String(bArr, 0, i13, "ASCII7");
        } catch (UnsupportedEncodingException unused2) {
            str2 = new String(bArr, 0, i13);
        }
        if (str2.toLowerCase().indexOf("200 connection established") != -1) {
            return;
        }
        throw new IOException("Unable to tunnel through " + this.f12165b + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f12166c + ".  Proxy returns \"" + str2 + "\"");
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) {
        return createSocket((Socket) null, str, i11, true);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return this.f12164a.getDefaultCipherSuites();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return this.f12164a.getSupportedCipherSuites();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) {
        return createSocket((Socket) null, str, i11, true);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) {
        return createSocket((Socket) null, inetAddress.getHostName(), i11, true);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) {
        return createSocket((Socket) null, inetAddress.getHostName(), i11, true);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        Socket socket2 = new Socket(this.f12165b, this.f12166c);
        m15463a(socket2, str, i11);
        SSLSocket sSLSocket = (SSLSocket) this.f12164a.createSocket(socket2, str, i11, z11);
        sSLSocket.addHandshakeCompletedListener(new a());
        sSLSocket.startHandshake();
        return sSLSocket;
    }
}
