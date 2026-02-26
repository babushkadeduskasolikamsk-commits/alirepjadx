package z40;

import com.google.firebase.perf.util.Timer;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.Permission;
import java.util.Map;
import x40.C22913g;

/* renamed from: z40.c */
/* loaded from: classes5.dex */
public final class C23328c extends HttpURLConnection {

    /* renamed from: a */
    public final C23330e f69439a;

    public C23328c(HttpURLConnection httpURLConnection, Timer timer, C22913g c22913g) {
        super(httpURLConnection.getURL());
        this.f69439a = new C23330e(httpURLConnection, timer, c22913g);
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        this.f69439a.m73824a(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() {
        this.f69439a.m73826b();
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        this.f69439a.m73828c();
    }

    public boolean equals(Object obj) {
        return this.f69439a.equals(obj);
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.f69439a.m73829d();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.f69439a.m73830e();
    }

    @Override // java.net.URLConnection
    public Object getContent() {
        return this.f69439a.m73831f();
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        return this.f69439a.m73833h();
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        return this.f69439a.m73834i();
    }

    @Override // java.net.URLConnection
    public long getContentLengthLong() {
        return this.f69439a.m73835j();
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        return this.f69439a.m73836k();
    }

    @Override // java.net.URLConnection
    public long getDate() {
        return this.f69439a.m73837l();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.f69439a.m73838m();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.f69439a.m73839n();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.f69439a.m73840o();
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        return this.f69439a.m73841p();
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        return this.f69439a.m73842q();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i11) {
        return this.f69439a.m73843r(i11);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j11) {
        return this.f69439a.m73845t(str, j11);
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i11) {
        return this.f69439a.m73846u(str, i11);
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i11) {
        return this.f69439a.m73847v(i11);
    }

    @Override // java.net.URLConnection
    public long getHeaderFieldLong(String str, long j11) {
        return this.f69439a.m73848w(str, j11);
    }

    @Override // java.net.URLConnection
    public Map getHeaderFields() {
        return this.f69439a.m73849x();
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        return this.f69439a.m73850y();
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() {
        return this.f69439a.m73851z();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.f69439a.m73798A();
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        return this.f69439a.m73799B();
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() {
        return this.f69439a.m73800C();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() {
        return this.f69439a.m73801D();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.f69439a.m73802E();
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        return this.f69439a.m73803F();
    }

    @Override // java.net.URLConnection
    public Map getRequestProperties() {
        return this.f69439a.m73804G();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.f69439a.m73805H(str);
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() {
        return this.f69439a.m73806I();
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() {
        return this.f69439a.m73807J();
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.f69439a.m73808K();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.f69439a.m73809L();
    }

    public int hashCode() {
        return this.f69439a.hashCode();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z11) {
        this.f69439a.m73810M(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i11) {
        this.f69439a.m73811N(i11);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i11) {
        this.f69439a.m73812O(i11);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z11) {
        this.f69439a.m73813P(z11);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z11) {
        this.f69439a.m73814Q(z11);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z11) {
        this.f69439a.m73815R(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i11) {
        this.f69439a.m73816S(i11);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j11) {
        this.f69439a.m73818U(j11);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z11) {
        this.f69439a.m73819V(z11);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i11) {
        this.f69439a.m73820W(i11);
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) {
        this.f69439a.m73821X(str);
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        this.f69439a.m73822Y(str, str2);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z11) {
        this.f69439a.m73823Z(z11);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.f69439a.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.f69439a.m73827b0();
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) {
        return this.f69439a.m73832g(clsArr);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        return this.f69439a.m73844s(str);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(long j11) {
        this.f69439a.m73817T(j11);
    }
}
