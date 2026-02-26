package anet.channel.session;

import android.os.Build;
import android.util.Pair;
import anet.channel.InterfaceC3020g;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.taobao.accs.common.Constants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import p009a5.AbstractC0115a;
import p033b5.C3288a;
import p033b5.C3289b;
import p383l5.C18868c;
import p601s5.AbstractC21430c;
import p601s5.AbstractC21433f;
import p601s5.AbstractC21437j;
import p601s5.AbstractC21441n;
import p601s5.C21429b;

/* renamed from: anet.channel.session.b */
/* loaded from: classes3.dex */
public abstract class AbstractC3033b {

    /* renamed from: anet.channel.session.b$a */
    public static class a implements HostnameVerifier {

        /* renamed from: a */
        public final /* synthetic */ String f11046a;

        public a(String str) {
            this.f11046a = str;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(this.f11046a, sSLSession);
        }
    }

    /* renamed from: anet.channel.session.b$b */
    public static class b {

        /* renamed from: a */
        public int f11047a;

        /* renamed from: b */
        public byte[] f11048b;

        /* renamed from: c */
        public Map f11049c;

        /* renamed from: d */
        public int f11050d;

        /* renamed from: e */
        public boolean f11051e;
    }

    /* renamed from: a */
    public static b m14263a(C18868c c18868c) {
        return m14265c(c18868c, null);
    }

    /* renamed from: b */
    public static void m14264b(C18868c c18868c, InterfaceC3020g interfaceC3020g) {
        m14265c(c18868c, interfaceC3020g);
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0363 A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #16 {all -> 0x0084, blocks: (B:12:0x0036, B:16:0x004e, B:58:0x00dc, B:60:0x00ee, B:62:0x014c, B:64:0x0156, B:66:0x015c, B:76:0x01bf, B:77:0x01d3, B:79:0x01f5, B:88:0x0208, B:90:0x0223, B:92:0x0231, B:93:0x0238, B:97:0x0255, B:100:0x026c, B:102:0x0285, B:95:0x0246, B:96:0x024d, B:134:0x0334, B:136:0x0363, B:142:0x039b, B:144:0x03ca, B:107:0x029b, B:109:0x02a1, B:110:0x02a5, B:112:0x02ad, B:114:0x02c3, B:113:0x02be, B:121:0x02e1, B:128:0x0315, B:151:0x0404, B:158:0x0428, B:165:0x044c, B:172:0x046e), top: B:199:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ca A[Catch: all -> 0x0084, TRY_LEAVE, TryCatch #16 {all -> 0x0084, blocks: (B:12:0x0036, B:16:0x004e, B:58:0x00dc, B:60:0x00ee, B:62:0x014c, B:64:0x0156, B:66:0x015c, B:76:0x01bf, B:77:0x01d3, B:79:0x01f5, B:88:0x0208, B:90:0x0223, B:92:0x0231, B:93:0x0238, B:97:0x0255, B:100:0x026c, B:102:0x0285, B:95:0x0246, B:96:0x024d, B:134:0x0334, B:136:0x0363, B:142:0x039b, B:144:0x03ca, B:107:0x029b, B:109:0x02a1, B:110:0x02a5, B:112:0x02ad, B:114:0x02c3, B:113:0x02be, B:121:0x02e1, B:128:0x0315, B:151:0x0404, B:158:0x0428, B:165:0x044c, B:172:0x046e), top: B:199:0x0036 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03f3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x038c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static anet.channel.session.AbstractC3033b.b m14265c(p383l5.C18868c r23, anet.channel.InterfaceC3020g r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: anet.channel.session.AbstractC3033b.m14265c(l5.c, anet.channel.g):anet.channel.session.b$b");
    }

    /* renamed from: d */
    public static HttpURLConnection m14266d(C18868c c18868c) throws ProtocolException {
        Pair pairM14286k = NetworkStatusHelper.m14286k();
        Proxy proxy = pairM14286k != null ? new Proxy(Proxy.Type.HTTP, new InetSocketAddress((String) pairM14286k.first, ((Integer) pairM14286k.second).intValue())) : null;
        AbstractC21437j.m68846a();
        NetworkStatusHelper.m14283h().isMobile();
        URL urlM60617p = c18868c.m60617p();
        HttpURLConnection httpURLConnection = proxy != null ? (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(urlM60617p.openConnection(proxy))) : (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(urlM60617p.openConnection()));
        httpURLConnection.setConnectTimeout(c18868c.m60606e());
        httpURLConnection.setReadTimeout(c18868c.m60613l());
        httpURLConnection.setRequestMethod(c18868c.m60612k());
        if (c18868c.m60602a()) {
            httpURLConnection.setDoOutput(true);
        }
        Map mapM60608g = c18868c.m60608g();
        for (Map.Entry entry : mapM60608g.entrySet()) {
            httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String strM60609h = (String) mapM60608g.get("Host");
        if (strM60609h == null) {
            strM60609h = c18868c.m60609h();
        }
        String strM68856e = c18868c.m60611j().m68818a() ? AbstractC21441n.m68856e(strM60609h, StringUtils.PROCESS_POSTFIX_DELIMITER, String.valueOf(c18868c.m60611j().m68820c())) : strM60609h;
        httpURLConnection.setRequestProperty("Host", strM68856e);
        if (NetworkStatusHelper.m14277b().equals("cmwap")) {
            httpURLConnection.setRequestProperty("x-online-host", strM68856e);
        }
        if (!mapM60608g.containsKey("Accept-Encoding")) {
            httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        }
        if (urlM60617p.getProtocol().equalsIgnoreCase("https")) {
            m14270h(httpURLConnection, c18868c, strM60609h);
        }
        httpURLConnection.setInstanceFollowRedirects(false);
        return httpURLConnection;
    }

    /* renamed from: e */
    public static void m14267e(C18868c c18868c, b bVar, InterfaceC3020g interfaceC3020g, int i11, Throwable th2) {
        String strM68800b = AbstractC21430c.m68800b(i11);
        ALog.m14359e("awcn.HttpConnector", "onException", c18868c.m60615n(), "errorCode", Integer.valueOf(i11), "errMsg", strM68800b, "url", c18868c.m60618q(), Constants.KEY_HOST, c18868c.m60609h());
        if (bVar != null) {
            bVar.f11047a = i11;
        }
        if (!c18868c.f55027r.isDone.get()) {
            c18868c.f55027r.statusCode = i11;
            c18868c.f55027r.msg = strM68800b;
            c18868c.f55027r.rspEnd = System.currentTimeMillis();
            if (i11 != -204) {
                AbstractC0115a.m388b().mo392c(new ExceptionStatistic(i11, strM68800b, c18868c.f55027r, th2));
            }
        }
        if (interfaceC3020g != null) {
            interfaceC3020g.onFinish(i11, strM68800b, c18868c.f55027r);
        }
    }

    /* renamed from: f */
    public static void m14268f(HttpURLConnection httpURLConnection, C18868c c18868c, b bVar, InterfaceC3020g interfaceC3020g) throws Throwable {
        InputStream errorStream;
        ByteArrayOutputStream byteArrayOutputStream;
        httpURLConnection.getURL().toString();
        C21429b c21429b = null;
        try {
            errorStream = httpURLConnection.getInputStream();
        } catch (IOException e11) {
            if (e11 instanceof FileNotFoundException) {
                ALog.m14365k("awcn.HttpConnector", "File not found", c18868c.m60615n(), "url", c18868c.m60618q());
            }
            try {
                errorStream = httpURLConnection.getErrorStream();
            } catch (Exception e12) {
                ALog.m14358d("awcn.HttpConnector", "get error stream failed.", c18868c.m60615n(), e12, new Object[0]);
                errorStream = null;
            }
        }
        if (errorStream == null) {
            m14267e(c18868c, bVar, interfaceC3020g, -404, null);
            return;
        }
        if (interfaceC3020g == null) {
            int i11 = bVar.f11050d;
            if (i11 <= 0) {
                i11 = 1024;
            } else if (bVar.f11051e) {
                i11 *= 2;
            }
            byteArrayOutputStream = new ByteArrayOutputStream(i11);
        } else {
            byteArrayOutputStream = null;
        }
        try {
            C21429b c21429b2 = new C21429b(errorStream);
            try {
                InputStream gZIPInputStream = bVar.f11051e ? new GZIPInputStream(c21429b2) : c21429b2;
                C3288a c3288aM14941c = null;
                while (!Thread.currentThread().isInterrupted()) {
                    if (c3288aM14941c == null) {
                        c3288aM14941c = C3289b.m14939a().m14941c(2048);
                    }
                    int iM14936i = c3288aM14941c.m14936i(gZIPInputStream);
                    if (iM14936i == -1) {
                        if (byteArrayOutputStream != null) {
                            c3288aM14941c.m14937j();
                        } else {
                            interfaceC3020g.onDataReceive(c3288aM14941c, true);
                        }
                        if (byteArrayOutputStream != null) {
                            bVar.f11048b = byteArrayOutputStream.toByteArray();
                        }
                        c18868c.f55027r.recDataTime = System.currentTimeMillis() - c18868c.f55027r.rspStart;
                        c18868c.f55027r.rspBodyDeflateSize = c21429b2.m68798a();
                        try {
                            gZIPInputStream.close();
                            return;
                        } catch (IOException unused) {
                            return;
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        c3288aM14941c.m14938m(byteArrayOutputStream);
                    } else {
                        interfaceC3020g.onDataReceive(c3288aM14941c, false);
                        c3288aM14941c = null;
                    }
                    long j11 = iM14936i;
                    c18868c.f55027r.recDataSize += j11;
                    c18868c.f55027r.rspBodyInflateSize += j11;
                }
                throw new CancellationException("task cancelled");
            } catch (Throwable th2) {
                th = th2;
                c21429b = c21429b2;
                c18868c.f55027r.recDataTime = System.currentTimeMillis() - c18868c.f55027r.rspStart;
                c18868c.f55027r.rspBodyDeflateSize = c21429b.m68798a();
                try {
                    errorStream.close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: g */
    public static int m14269g(HttpURLConnection httpURLConnection, C18868c c18868c) throws IOException {
        int i11 = 0;
        if (!c18868c.m60602a()) {
            return 0;
        }
        OutputStream outputStream = null;
        try {
            try {
                outputStream = httpURLConnection.getOutputStream();
                int iM60621t = c18868c.m60621t(outputStream);
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e11) {
                        ALog.m14358d("awcn.HttpConnector", "postData", c18868c.m60615n(), e11, new Object[0]);
                    }
                }
                i11 = iM60621t;
            } catch (Throwable th2) {
                if (outputStream != null) {
                    try {
                        outputStream.flush();
                        outputStream.close();
                    } catch (IOException e12) {
                        ALog.m14358d("awcn.HttpConnector", "postData", c18868c.m60615n(), e12, new Object[0]);
                    }
                }
                throw th2;
            }
        } catch (Exception e13) {
            ALog.m14358d("awcn.HttpConnector", "postData error", c18868c.m60615n(), e13, new Object[0]);
            if (outputStream != null) {
                try {
                    outputStream.flush();
                    outputStream.close();
                } catch (IOException e14) {
                    ALog.m14358d("awcn.HttpConnector", "postData", c18868c.m60615n(), e14, new Object[0]);
                }
            }
        }
        long j11 = i11;
        c18868c.f55027r.reqBodyInflateSize = j11;
        c18868c.f55027r.reqBodyDeflateSize = j11;
        c18868c.f55027r.sendDataSize = j11;
        return i11;
    }

    /* renamed from: h */
    public static void m14270h(HttpURLConnection httpURLConnection, C18868c c18868c, String str) {
        if (Integer.parseInt(Build.VERSION.SDK) < 8) {
            ALog.m14359e("awcn.HttpConnector", "supportHttps", "[supportHttps]Froyo 以下版本不支持https", new Object[0]);
            return;
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) httpURLConnection;
        if (c18868c.m60616o() != null) {
            httpsURLConnection.setSSLSocketFactory(c18868c.m60616o());
        } else if (AbstractC21433f.m68813b() != null) {
            httpsURLConnection.setSSLSocketFactory(AbstractC21433f.m68813b());
            if (ALog.m14361g(2)) {
                ALog.m14360f("awcn.HttpConnector", "HttpSslUtil", c18868c.m60615n(), "SslSocketFactory", AbstractC21433f.m68813b());
            }
        }
        if (c18868c.m60610i() != null) {
            httpsURLConnection.setHostnameVerifier(c18868c.m60610i());
            return;
        }
        if (AbstractC21433f.m68812a() == null) {
            httpsURLConnection.setHostnameVerifier(new a(str));
            return;
        }
        httpsURLConnection.setHostnameVerifier(AbstractC21433f.m68812a());
        if (ALog.m14361g(2)) {
            ALog.m14360f("awcn.HttpConnector", "HttpSslUtil", c18868c.m60615n(), "HostnameVerifier", AbstractC21433f.m68812a());
        }
    }
}
