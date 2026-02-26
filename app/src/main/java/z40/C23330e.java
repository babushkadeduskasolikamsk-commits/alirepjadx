package z40;

import android.os.Build;
import com.google.firebase.perf.util.Timer;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Permission;
import java.util.Map;
import w40.C22673a;
import x40.C22913g;

/* renamed from: z40.e */
/* loaded from: classes.dex */
public class C23330e {

    /* renamed from: f */
    public static final C22673a f69442f = C22673a.m72213e();

    /* renamed from: a */
    public final HttpURLConnection f69443a;

    /* renamed from: b */
    public final C22913g f69444b;

    /* renamed from: c */
    public long f69445c = -1;

    /* renamed from: d */
    public long f69446d = -1;

    /* renamed from: e */
    public final Timer f69447e;

    public C23330e(HttpURLConnection httpURLConnection, Timer timer, C22913g c22913g) {
        this.f69443a = httpURLConnection;
        this.f69444b = c22913g;
        this.f69447e = timer;
        c22913g.m72589w(httpURLConnection.getURL().toString());
    }

    /* renamed from: A */
    public boolean m73798A() {
        return this.f69443a.getInstanceFollowRedirects();
    }

    /* renamed from: B */
    public long m73799B() {
        m73825a0();
        return this.f69443a.getLastModified();
    }

    /* renamed from: C */
    public OutputStream m73800C() throws IOException {
        try {
            OutputStream outputStream = this.f69443a.getOutputStream();
            return outputStream != null ? new C23327b(outputStream, this.f69444b, this.f69447e) : outputStream;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: D */
    public Permission m73801D() throws IOException {
        try {
            return this.f69443a.getPermission();
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: E */
    public int m73802E() {
        return this.f69443a.getReadTimeout();
    }

    /* renamed from: F */
    public String m73803F() {
        return this.f69443a.getRequestMethod();
    }

    /* renamed from: G */
    public Map m73804G() {
        return this.f69443a.getRequestProperties();
    }

    /* renamed from: H */
    public String m73805H(String str) {
        return this.f69443a.getRequestProperty(str);
    }

    /* renamed from: I */
    public int m73806I() throws IOException {
        m73825a0();
        if (this.f69446d == -1) {
            long jM43861c = this.f69447e.m43861c();
            this.f69446d = jM43861c;
            this.f69444b.m72588v(jM43861c);
        }
        try {
            int responseCode = this.f69443a.getResponseCode();
            this.f69444b.m72580k(responseCode);
            return responseCode;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: J */
    public String m73807J() throws IOException {
        m73825a0();
        if (this.f69446d == -1) {
            long jM43861c = this.f69447e.m43861c();
            this.f69446d = jM43861c;
            this.f69444b.m72588v(jM43861c);
        }
        try {
            String responseMessage = this.f69443a.getResponseMessage();
            this.f69444b.m72580k(this.f69443a.getResponseCode());
            return responseMessage;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: K */
    public URL m73808K() {
        return this.f69443a.getURL();
    }

    /* renamed from: L */
    public boolean m73809L() {
        return this.f69443a.getUseCaches();
    }

    /* renamed from: M */
    public void m73810M(boolean z11) {
        this.f69443a.setAllowUserInteraction(z11);
    }

    /* renamed from: N */
    public void m73811N(int i11) {
        this.f69443a.setChunkedStreamingMode(i11);
    }

    /* renamed from: O */
    public void m73812O(int i11) {
        this.f69443a.setConnectTimeout(i11);
    }

    /* renamed from: P */
    public void m73813P(boolean z11) {
        this.f69443a.setDefaultUseCaches(z11);
    }

    /* renamed from: Q */
    public void m73814Q(boolean z11) {
        this.f69443a.setDoInput(z11);
    }

    /* renamed from: R */
    public void m73815R(boolean z11) {
        this.f69443a.setDoOutput(z11);
    }

    /* renamed from: S */
    public void m73816S(int i11) {
        this.f69443a.setFixedLengthStreamingMode(i11);
    }

    /* renamed from: T */
    public void m73817T(long j11) {
        this.f69443a.setFixedLengthStreamingMode(j11);
    }

    /* renamed from: U */
    public void m73818U(long j11) {
        this.f69443a.setIfModifiedSince(j11);
    }

    /* renamed from: V */
    public void m73819V(boolean z11) {
        this.f69443a.setInstanceFollowRedirects(z11);
    }

    /* renamed from: W */
    public void m73820W(int i11) {
        this.f69443a.setReadTimeout(i11);
    }

    /* renamed from: X */
    public void m73821X(String str) {
        this.f69443a.setRequestMethod(str);
    }

    /* renamed from: Y */
    public void m73822Y(String str, String str2) {
        if ("User-Agent".equalsIgnoreCase(str)) {
            this.f69444b.m72590x(str2);
        }
        this.f69443a.setRequestProperty(str, str2);
    }

    /* renamed from: Z */
    public void m73823Z(boolean z11) {
        this.f69443a.setUseCaches(z11);
    }

    /* renamed from: a */
    public void m73824a(String str, String str2) {
        this.f69443a.addRequestProperty(str, str2);
    }

    /* renamed from: a0 */
    public final void m73825a0() {
        if (this.f69445c == -1) {
            this.f69447e.m43864g();
            long jM43863e = this.f69447e.m43863e();
            this.f69445c = jM43863e;
            this.f69444b.m72583n(jM43863e);
        }
        String strM73803F = m73803F();
        if (strM73803F != null) {
            this.f69444b.m72579j(strM73803F);
        } else if (m73840o()) {
            this.f69444b.m72579j("POST");
        } else {
            this.f69444b.m72579j("GET");
        }
    }

    /* renamed from: b */
    public void m73826b() {
        if (this.f69445c == -1) {
            this.f69447e.m43864g();
            long jM43863e = this.f69447e.m43863e();
            this.f69445c = jM43863e;
            this.f69444b.m72583n(jM43863e);
        }
        try {
            this.f69443a.connect();
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: b0 */
    public boolean m73827b0() {
        return this.f69443a.usingProxy();
    }

    /* renamed from: c */
    public void m73828c() {
        this.f69444b.m72587u(this.f69447e.m43861c());
        this.f69444b.m72575b();
        this.f69443a.disconnect();
    }

    /* renamed from: d */
    public boolean m73829d() {
        return this.f69443a.getAllowUserInteraction();
    }

    /* renamed from: e */
    public int m73830e() {
        return this.f69443a.getConnectTimeout();
    }

    public boolean equals(Object obj) {
        return this.f69443a.equals(obj);
    }

    /* renamed from: f */
    public Object m73831f() throws IOException {
        m73825a0();
        this.f69444b.m72580k(this.f69443a.getResponseCode());
        try {
            Object content = this.f69443a.getContent();
            if (content instanceof InputStream) {
                this.f69444b.m72584o(this.f69443a.getContentType());
                return new C23326a((InputStream) content, this.f69444b, this.f69447e);
            }
            this.f69444b.m72584o(this.f69443a.getContentType());
            this.f69444b.m72585p(this.f69443a.getContentLength());
            this.f69444b.m72587u(this.f69447e.m43861c());
            this.f69444b.m72575b();
            return content;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: g */
    public Object m73832g(Class[] clsArr) throws IOException {
        m73825a0();
        this.f69444b.m72580k(this.f69443a.getResponseCode());
        try {
            Object content = this.f69443a.getContent(clsArr);
            if (content instanceof InputStream) {
                this.f69444b.m72584o(this.f69443a.getContentType());
                return new C23326a((InputStream) content, this.f69444b, this.f69447e);
            }
            this.f69444b.m72584o(this.f69443a.getContentType());
            this.f69444b.m72585p(this.f69443a.getContentLength());
            this.f69444b.m72587u(this.f69447e.m43861c());
            this.f69444b.m72575b();
            return content;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }

    /* renamed from: h */
    public String m73833h() {
        m73825a0();
        return this.f69443a.getContentEncoding();
    }

    public int hashCode() {
        return this.f69443a.hashCode();
    }

    /* renamed from: i */
    public int m73834i() {
        m73825a0();
        return this.f69443a.getContentLength();
    }

    /* renamed from: j */
    public long m73835j() {
        m73825a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f69443a.getContentLengthLong();
        }
        return 0L;
    }

    /* renamed from: k */
    public String m73836k() {
        m73825a0();
        return this.f69443a.getContentType();
    }

    /* renamed from: l */
    public long m73837l() {
        m73825a0();
        return this.f69443a.getDate();
    }

    /* renamed from: m */
    public boolean m73838m() {
        return this.f69443a.getDefaultUseCaches();
    }

    /* renamed from: n */
    public boolean m73839n() {
        return this.f69443a.getDoInput();
    }

    /* renamed from: o */
    public boolean m73840o() {
        return this.f69443a.getDoOutput();
    }

    /* renamed from: p */
    public InputStream m73841p() {
        m73825a0();
        try {
            this.f69444b.m72580k(this.f69443a.getResponseCode());
        } catch (IOException unused) {
            f69442f.m72214a("IOException thrown trying to obtain the response code");
        }
        InputStream errorStream = this.f69443a.getErrorStream();
        return errorStream != null ? new C23326a(errorStream, this.f69444b, this.f69447e) : errorStream;
    }

    /* renamed from: q */
    public long m73842q() {
        m73825a0();
        return this.f69443a.getExpiration();
    }

    /* renamed from: r */
    public String m73843r(int i11) {
        m73825a0();
        return this.f69443a.getHeaderField(i11);
    }

    /* renamed from: s */
    public String m73844s(String str) {
        m73825a0();
        return this.f69443a.getHeaderField(str);
    }

    /* renamed from: t */
    public long m73845t(String str, long j11) {
        m73825a0();
        return this.f69443a.getHeaderFieldDate(str, j11);
    }

    public String toString() {
        return this.f69443a.toString();
    }

    /* renamed from: u */
    public int m73846u(String str, int i11) {
        m73825a0();
        return this.f69443a.getHeaderFieldInt(str, i11);
    }

    /* renamed from: v */
    public String m73847v(int i11) {
        m73825a0();
        return this.f69443a.getHeaderFieldKey(i11);
    }

    /* renamed from: w */
    public long m73848w(String str, long j11) {
        m73825a0();
        if (Build.VERSION.SDK_INT >= 24) {
            return this.f69443a.getHeaderFieldLong(str, j11);
        }
        return 0L;
    }

    /* renamed from: x */
    public Map m73849x() {
        m73825a0();
        return this.f69443a.getHeaderFields();
    }

    /* renamed from: y */
    public long m73850y() {
        return this.f69443a.getIfModifiedSince();
    }

    /* renamed from: z */
    public InputStream m73851z() throws IOException {
        m73825a0();
        this.f69444b.m72580k(this.f69443a.getResponseCode());
        this.f69444b.m72584o(this.f69443a.getContentType());
        try {
            InputStream inputStream = this.f69443a.getInputStream();
            return inputStream != null ? new C23326a(inputStream, this.f69444b, this.f69447e) : inputStream;
        } catch (IOException e11) {
            this.f69444b.m72587u(this.f69447e.m43861c());
            AbstractC23333h.m73855d(this.f69444b);
            throw e11;
        }
    }
}
