package ru.mail.verify.core.utils;

import android.net.Network;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.taobao.orange.OConstant;
import hh0.AbstractC15131a;
import hh0.InterfaceC15133c;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import p315j$.util.Objects;
import ru.mail.libverify.p582o0.EnumC21221e;
import ru.mail.libverify.p582o0.InterfaceC21219c;
import ru.mail.verify.core.utils.ClientException;

/* renamed from: ru.mail.verify.core.utils.a */
/* loaded from: classes6.dex */
public final class C21282a {

    /* renamed from: a */
    public final String f63135a;

    /* renamed from: b */
    public final byte[] f63136b;

    /* renamed from: c */
    public final HttpURLConnection f63137c;

    /* renamed from: d */
    public final String f63138d;

    /* renamed from: e */
    public final boolean f63139e;

    /* renamed from: f */
    public boolean f63140f;

    /* renamed from: g */
    public boolean f63141g;

    /* renamed from: h */
    public Long f63142h;

    /* renamed from: i */
    public Long f63143i;

    /* renamed from: ru.mail.verify.core.utils.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f63144a;

        static {
            int[] iArr = new int[EnumC21221e.values().length];
            f63144a = iArr;
            try {
                iArr[EnumC21221e.GET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63144a[EnumC21221e.POST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63144a[EnumC21221e.HEAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63144a[EnumC21221e.PUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: ru.mail.verify.core.utils.a$b */
    public static class b implements InterfaceC21219c {

        /* renamed from: a */
        public HttpURLConnection f63145a;

        /* renamed from: b */
        public final String f63146b;

        /* renamed from: c */
        public final Network f63147c;

        /* renamed from: d */
        public byte[] f63148d;

        /* renamed from: e */
        public String f63149e;

        /* renamed from: f */
        public boolean f63150f;

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: a */
        public final InterfaceC21219c mo68242a(EnumC21221e enumC21221e) throws ProtocolException, ClientException {
            HttpURLConnection httpURLConnectionM68396d = m68396d();
            int i11 = a.f63144a[enumC21221e.ordinal()];
            if (i11 == 1) {
                httpURLConnectionM68396d.setRequestMethod("GET");
                httpURLConnectionM68396d.setDoInput(true);
                httpURLConnectionM68396d.setDoOutput(false);
                return this;
            }
            if (i11 == 2) {
                httpURLConnectionM68396d.setRequestMethod("POST");
                httpURLConnectionM68396d.setDoInput(true);
                httpURLConnectionM68396d.setDoOutput(true);
                return this;
            }
            if (i11 == 3) {
                httpURLConnectionM68396d.setRequestMethod("HEAD");
                httpURLConnectionM68396d.setDoInput(false);
                httpURLConnectionM68396d.setDoOutput(false);
                return this;
            }
            if (i11 != 4) {
                throw new IllegalArgumentException("Unsupported http method");
            }
            httpURLConnectionM68396d.setRequestMethod("PUT");
            httpURLConnectionM68396d.setDoInput(true);
            httpURLConnectionM68396d.setDoOutput(true);
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: b */
        public final C21282a mo68245b() {
            return new C21282a(this.f63146b, this.f63148d, this.f63149e, m68396d(), this.f63150f);
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: c */
        public final InterfaceC21219c mo68247c(int i11) {
            m68396d().setReadTimeout(i11);
            return this;
        }

        /* renamed from: d */
        public final HttpURLConnection m68396d() throws ClientException {
            if (this.f63145a == null) {
                try {
                    TextUtils.isEmpty(null);
                    Network network = this.f63147c;
                    if (network != null) {
                        this.f63145a = (HttpURLConnection) network.openConnection(new URL(this.f63146b));
                    } else {
                        this.f63145a = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f63146b).openConnection()));
                    }
                    m68396d().setConnectTimeout(SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED);
                    m68396d().setReadTimeout(SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED);
                    m68396d().setInstanceFollowRedirects(false);
                } catch (MalformedURLException e11) {
                    throw new ClientException(e11);
                }
            }
            return this.f63145a;
        }

        public b(String str, InterfaceC15133c interfaceC15133c, Network network) {
            this.f63146b = str;
            this.f63147c = network;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: b */
        public final InterfaceC21219c mo68244b(int i11) {
            m68396d().setConnectTimeout(i11);
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: c */
        public final InterfaceC21219c mo68246c() {
            m68396d().setInstanceFollowRedirects(false);
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: a */
        public final InterfaceC21219c mo68239a() {
            this.f63150f = true;
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: a */
        public final InterfaceC21219c mo68243a(boolean z11) throws ClientException {
            HttpURLConnection httpURLConnectionM68396d = m68396d();
            if (z11) {
                httpURLConnectionM68396d.addRequestProperty("Connection", "Keep-Alive");
                return this;
            }
            httpURLConnectionM68396d.addRequestProperty("Connection", "Close");
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: a */
        public final InterfaceC21219c mo68241a(String str, String str2) {
            m68396d().addRequestProperty(str, str2);
            return this;
        }

        @Override // ru.mail.libverify.p582o0.InterfaceC21219c
        /* renamed from: a */
        public final InterfaceC21219c mo68240a(String str) throws ClientException {
            if (!TextUtils.isEmpty(str)) {
                this.f63148d = str.getBytes(StandardCharsets.UTF_8);
                if (this.f63150f) {
                    this.f63149e = str;
                }
                HttpURLConnection httpURLConnectionM68396d = m68396d();
                httpURLConnectionM68396d.addRequestProperty("Content-Type", MimeType.FORM);
                httpURLConnectionM68396d.setRequestProperty("Charset", OConstant.UTF_8);
                httpURLConnectionM68396d.setRequestProperty("Content-Length", Integer.toString(this.f63148d.length));
            }
            return this;
        }
    }

    /* renamed from: b */
    public static InterfaceC21219c m68382b(String str, InterfaceC15133c interfaceC15133c, Network network) {
        return new b(str, interfaceC15133c, network);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0018, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0019, code lost:
    
        hh0.AbstractC15131a.m52859h("HttpConnection", "emptyAndClose %s", r6.getMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        return;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m68383e(java.io.InputStream r6) throws java.io.IOException {
        /*
            java.lang.String r0 = "emptyAndClose %s"
            java.lang.String r1 = "HttpConnection"
            if (r6 != 0) goto L7
            return
        L7:
            r2 = 1024(0x400, float:1.435E-42)
            r3 = 0
            r4 = 1
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L25
        Ld:
            int r5 = r6.read(r2)     // Catch: java.lang.Throwable -> L25
            if (r5 < 0) goto L14
            goto Ld
        L14:
            r6.close()     // Catch: java.io.IOException -> L18
            return
        L18:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[r4]
            r2[r3] = r6
            hh0.AbstractC15131a.m52859h(r1, r0, r2)
            return
        L25:
            r2 = move-exception
            r6.close()     // Catch: java.io.IOException -> L2a
            goto L36
        L2a:
            r6 = move-exception
            java.lang.String r6 = r6.getMessage()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            r4[r3] = r6
            hh0.AbstractC15131a.m52859h(r1, r0, r4)
        L36:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.verify.core.utils.C21282a.m68383e(java.io.InputStream):void");
    }

    /* renamed from: a */
    public final String m68384a(String str, boolean z11) {
        m68394m();
        int iM68391j = m68391j();
        if (Thread.interrupted()) {
            m68387f();
            throw new ClientException("The thread has been cancelled after connection start", ClientException.EnumC21280a.CANCELLED);
        }
        boolean z12 = false;
        boolean z13 = z11 && iM68391j >= 400;
        if (!z11 && iM68391j != 200) {
            z12 = true;
        }
        if (z13 || z12) {
            m68387f();
            throw new ServerException(iM68391j);
        }
        m68395n();
        return this.f63137c.getHeaderField(str);
    }

    /* renamed from: c */
    public final void m68385c() {
        m68394m();
        this.f63137c.disconnect();
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00df A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[Catch: all -> 0x0029, SYNTHETIC, TryCatch #5 {all -> 0x0029, blocks: (B:3:0x0005, B:7:0x0013, B:9:0x0020, B:14:0x002d, B:31:0x0088, B:63:0x00e7, B:62:0x00e4, B:64:0x00e8, B:65:0x00f0, B:66:0x00f1, B:67:0x00fd, B:59:0x00df), top: B:80:0x0005, inners: #0 }] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m68386d(java.io.ByteArrayOutputStream r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.mail.verify.core.utils.C21282a.m68386d(java.io.ByteArrayOutputStream):void");
    }

    /* renamed from: f */
    public final void m68387f() {
        m68394m();
        try {
            m68383e(this.f63137c.getInputStream());
        } catch (IOException e11) {
            AbstractC15131a.m52859h("HttpConnection", "emptyAndClose %s", e11.getMessage());
        }
        try {
            m68383e(this.f63137c.getErrorStream());
        } catch (IOException e12) {
            AbstractC15131a.m52859h("HttpConnection", "emptyAndClose %s", e12.getMessage());
        }
        m68395n();
        m68394m();
        this.f63137c.disconnect();
    }

    /* renamed from: g */
    public final InputStream m68388g() throws IOException {
        InputStream inputStream;
        m68394m();
        try {
            inputStream = this.f63137c.getInputStream();
            try {
                m68383e(this.f63137c.getErrorStream());
            } catch (IOException e11) {
                AbstractC15131a.m52862k("HttpConnection", "getInputStream", e11);
            }
        } catch (FileNotFoundException e12) {
            InputStream errorStream = this.f63137c.getErrorStream();
            AbstractC15131a.m52862k("HttpConnection", "getInputStream", e12);
            if (errorStream == null) {
                throw new IOException("errorStream is null");
            }
            inputStream = errorStream;
        }
        m68395n();
        return inputStream;
    }

    /* renamed from: h */
    public final long m68389h() {
        try {
            String strM68384a = m68384a("X-Android-Received-Millis", false);
            if (strM68384a != null) {
                return Long.parseLong(strM68384a);
            }
        } catch (Throwable unused) {
        }
        Long l11 = this.f63143i;
        if (l11 == null) {
            return 0L;
        }
        return l11.longValue();
    }

    /* renamed from: i */
    public final String m68390i() {
        m68394m();
        try {
            if (this.f63136b != null) {
                if (Thread.interrupted()) {
                    m68387f();
                    throw new ClientException("The thread has been cancelled before post data", ClientException.EnumC21280a.CANCELLED);
                }
                AbstractC15131a.m52861j("HttpConnection", "post data started");
                if (this.f63139e) {
                    AbstractC15131a.m52861j("HttpConnection", this.f63138d);
                }
                try {
                    DataOutputStream dataOutputStream = new DataOutputStream(this.f63137c.getOutputStream());
                    try {
                        dataOutputStream.write(this.f63136b);
                        dataOutputStream.flush();
                        AbstractC15131a.m52861j("HttpConnection", "post data completed");
                        dataOutputStream.close();
                    } catch (Throwable th2) {
                        try {
                            dataOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Exception unused) {
                    Objects.toString(this.f63137c.getURL());
                }
            }
            int iM68391j = m68391j();
            if (Thread.interrupted()) {
                m68387f();
                throw new ClientException("The thread has been cancelled after connection start", ClientException.EnumC21280a.CANCELLED);
            }
            if (iM68391j != 200 && iM68391j != 202) {
                m68394m();
                m68387f();
                throw new ServerException(iM68391j);
            }
            InputStream inputStreamM68388g = m68388g();
            try {
                StringBuilder sb2 = new StringBuilder(1024);
                InputStreamReader inputStreamReader = new InputStreamReader(inputStreamM68388g, Constants.ENCODING);
                try {
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb2.append(line);
                        } finally {
                        }
                    }
                    bufferedReader.close();
                    inputStreamReader.close();
                    String string = sb2.toString();
                    m68395n();
                    AbstractC15131a.m52861j("HttpConnection", string);
                    if (inputStreamM68388g != null) {
                        inputStreamM68388g.close();
                    }
                    return string;
                } finally {
                }
            } finally {
            }
        } finally {
            m68394m();
            this.f63137c.disconnect();
        }
    }

    /* renamed from: j */
    public final int m68391j() throws ClientException, IOException {
        m68394m();
        if (Thread.interrupted()) {
            throw new ClientException("The thread has been cancelled before the request start", ClientException.EnumC21280a.CANCELLED);
        }
        try {
            this.f63142h = Long.valueOf(System.currentTimeMillis());
            int responseCode = this.f63137c.getResponseCode();
            this.f63143i = Long.valueOf(System.currentTimeMillis());
            m68395n();
            return responseCode;
        } catch (IOException unused) {
            this.f63142h = Long.valueOf(System.currentTimeMillis());
            int responseCode2 = this.f63137c.getResponseCode();
            this.f63143i = Long.valueOf(System.currentTimeMillis());
            m68395n();
            return responseCode2;
        } catch (NullPointerException e11) {
            throw new ClientException(new IOException(e11));
        }
    }

    /* renamed from: k */
    public final long m68392k() {
        try {
            String strM68384a = m68384a("X-Android-Sent-Millis", false);
            if (strM68384a != null) {
                return Long.parseLong(strM68384a);
            }
        } catch (Throwable unused) {
        }
        Long l11 = this.f63142h;
        if (l11 == null) {
            return 0L;
        }
        return l11.longValue();
    }

    /* renamed from: l */
    public final String m68393l() {
        return this.f63135a;
    }

    /* renamed from: m */
    public final void m68394m() {
        String requestMethod;
        if (!this.f63139e || this.f63140f) {
            return;
        }
        this.f63140f = true;
        try {
            requestMethod = this.f63137c.getRequestMethod();
        } catch (Exception unused) {
            requestMethod = null;
        }
        try {
            AbstractC15131a.m52861j("HttpConnection", "\r\nURL: " + this.f63135a + "\r\nMethod:" + requestMethod);
            StringBuilder sb2 = new StringBuilder();
            for (String str : this.f63137c.getRequestProperties().keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                sb2.append(this.f63137c.getRequestProperty(str));
                sb2.append('\n');
            }
            AbstractC15131a.m52861j("HttpConnection", sb2.toString());
        } catch (Exception unused2) {
        }
    }

    /* renamed from: n */
    public final void m68395n() {
        if (!this.f63139e || this.f63141g) {
            return;
        }
        this.f63141g = true;
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("contentLength : ");
            sb2.append(this.f63137c.getContentLength());
            sb2.append('\n');
            for (String str : this.f63137c.getHeaderFields().keySet()) {
                sb2.append(str);
                sb2.append(" : ");
                sb2.append(this.f63137c.getHeaderField(str));
                sb2.append('\n');
            }
            AbstractC15131a.m52861j("HttpConnection", sb2.toString());
        } catch (Exception unused) {
        }
    }

    public C21282a(String str, byte[] bArr, String str2, HttpURLConnection httpURLConnection, boolean z11) {
        this.f63142h = null;
        this.f63143i = null;
        this.f63135a = str;
        this.f63138d = str2;
        this.f63139e = z11;
        this.f63136b = bArr;
        this.f63137c = httpURLConnection;
    }
}
