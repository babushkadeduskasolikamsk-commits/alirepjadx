package okhttp3.internal.connection;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19720k;

/* renamed from: okhttp3.internal.connection.b */
/* loaded from: classes3.dex */
public final class C19710b {

    /* renamed from: a */
    public int f58024a;

    /* renamed from: b */
    public boolean f58025b;

    /* renamed from: c */
    public boolean f58026c;

    /* renamed from: d */
    public final List f58027d;

    public C19710b(List connectionSpecs) {
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        this.f58027d = connectionSpecs;
    }

    /* renamed from: a */
    public final C19720k m63085a(SSLSocket sslSocket) throws UnknownServiceException, CloneNotSupportedException {
        C19720k c19720k;
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        int i11 = this.f58024a;
        int size = this.f58027d.size();
        while (true) {
            if (i11 >= size) {
                c19720k = null;
                break;
            }
            c19720k = (C19720k) this.f58027d.get(i11);
            if (c19720k.m63178e(sslSocket)) {
                this.f58024a = i11 + 1;
                break;
            }
            i11++;
        }
        if (c19720k != null) {
            this.f58025b = m63087c(sslSocket);
            c19720k.m63176c(sslSocket, this.f58026c);
            return c19720k;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Unable to find acceptable protocols. isFallback=");
        sb2.append(this.f58026c);
        sb2.append(',');
        sb2.append(" modes=");
        sb2.append(this.f58027d);
        sb2.append(',');
        sb2.append(" supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        Intrinsics.checkNotNull(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
        sb2.append(string);
        throw new UnknownServiceException(sb2.toString());
    }

    /* renamed from: b */
    public final boolean m63086b(IOException e11) {
        Intrinsics.checkNotNullParameter(e11, "e");
        this.f58026c = true;
        if (!this.f58025b || (e11 instanceof ProtocolException) || (e11 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e11 instanceof SSLHandshakeException) && (e11.getCause() instanceof CertificateException)) || (e11 instanceof SSLPeerUnverifiedException) || !(e11 instanceof SSLException)) ? false : true;
    }

    /* renamed from: c */
    public final boolean m63087c(SSLSocket sSLSocket) {
        int size = this.f58027d.size();
        for (int i11 = this.f58024a; i11 < size; i11++) {
            if (((C19720k) this.f58027d.get(i11)).m63178e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}
