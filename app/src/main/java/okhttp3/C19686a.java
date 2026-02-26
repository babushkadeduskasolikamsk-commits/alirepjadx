package okhttp3;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.orange.OConstant;
import hc0.AbstractC15098b;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19730t;
import p315j$.util.Objects;

/* renamed from: okhttp3.a */
/* loaded from: classes3.dex */
public final class C19686a {

    /* renamed from: a */
    public final C19730t f57681a;

    /* renamed from: b */
    public final List f57682b;

    /* renamed from: c */
    public final List f57683c;

    /* renamed from: d */
    public final InterfaceC19726p f57684d;

    /* renamed from: e */
    public final SocketFactory f57685e;

    /* renamed from: f */
    public final SSLSocketFactory f57686f;

    /* renamed from: g */
    public final HostnameVerifier f57687g;

    /* renamed from: h */
    public final CertificatePinner f57688h;

    /* renamed from: i */
    public final InterfaceC19688b f57689i;

    /* renamed from: j */
    public final Proxy f57690j;

    /* renamed from: k */
    public final ProxySelector f57691k;

    public C19686a(String uriHost, int i11, InterfaceC19726p dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, InterfaceC19688b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        Intrinsics.checkNotNullParameter(uriHost, "uriHost");
        Intrinsics.checkNotNullParameter(dns, "dns");
        Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
        Intrinsics.checkNotNullParameter(proxyAuthenticator, "proxyAuthenticator");
        Intrinsics.checkNotNullParameter(protocols, "protocols");
        Intrinsics.checkNotNullParameter(connectionSpecs, "connectionSpecs");
        Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
        this.f57684d = dns;
        this.f57685e = socketFactory;
        this.f57686f = sSLSocketFactory;
        this.f57687g = hostnameVerifier;
        this.f57688h = certificatePinner;
        this.f57689i = proxyAuthenticator;
        this.f57690j = proxy;
        this.f57691k = proxySelector;
        this.f57681a = new C19730t.a().m63337v(sSLSocketFactory != null ? "https" : OConstant.HTTP).m63326k(uriHost).m63332q(i11).m63321f();
        this.f57682b = AbstractC15098b.m52745Q(protocols);
        this.f57683c = AbstractC15098b.m52745Q(connectionSpecs);
    }

    /* renamed from: a */
    public final CertificatePinner m62838a() {
        return this.f57688h;
    }

    /* renamed from: b */
    public final List m62839b() {
        return this.f57683c;
    }

    /* renamed from: c */
    public final InterfaceC19726p m62840c() {
        return this.f57684d;
    }

    /* renamed from: d */
    public final boolean m62841d(C19686a that) {
        Intrinsics.checkNotNullParameter(that, "that");
        return Intrinsics.areEqual(this.f57684d, that.f57684d) && Intrinsics.areEqual(this.f57689i, that.f57689i) && Intrinsics.areEqual(this.f57682b, that.f57682b) && Intrinsics.areEqual(this.f57683c, that.f57683c) && Intrinsics.areEqual(this.f57691k, that.f57691k) && Intrinsics.areEqual(this.f57690j, that.f57690j) && Intrinsics.areEqual(this.f57686f, that.f57686f) && Intrinsics.areEqual(this.f57687g, that.f57687g) && Intrinsics.areEqual(this.f57688h, that.f57688h) && this.f57681a.m63303o() == that.f57681a.m63303o();
    }

    /* renamed from: e */
    public final HostnameVerifier m62842e() {
        return this.f57687g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C19686a)) {
            return false;
        }
        C19686a c19686a = (C19686a) obj;
        return Intrinsics.areEqual(this.f57681a, c19686a.f57681a) && m62841d(c19686a);
    }

    /* renamed from: f */
    public final List m62843f() {
        return this.f57682b;
    }

    /* renamed from: g */
    public final Proxy m62844g() {
        return this.f57690j;
    }

    /* renamed from: h */
    public final InterfaceC19688b m62845h() {
        return this.f57689i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f57681a.hashCode()) * 31) + this.f57684d.hashCode()) * 31) + this.f57689i.hashCode()) * 31) + this.f57682b.hashCode()) * 31) + this.f57683c.hashCode()) * 31) + this.f57691k.hashCode()) * 31) + Objects.hashCode(this.f57690j)) * 31) + Objects.hashCode(this.f57686f)) * 31) + Objects.hashCode(this.f57687g)) * 31) + Objects.hashCode(this.f57688h);
    }

    /* renamed from: i */
    public final ProxySelector m62846i() {
        return this.f57691k;
    }

    /* renamed from: j */
    public final SocketFactory m62847j() {
        return this.f57685e;
    }

    /* renamed from: k */
    public final SSLSocketFactory m62848k() {
        return this.f57686f;
    }

    /* renamed from: l */
    public final C19730t m62849l() {
        return this.f57681a;
    }

    public String toString() {
        StringBuilder sb2;
        Object obj;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Address{");
        sb3.append(this.f57681a.m63298i());
        sb3.append(':');
        sb3.append(this.f57681a.m63303o());
        sb3.append(AVFSCacheConstants.COMMA_SEP);
        if (this.f57690j != null) {
            sb2 = new StringBuilder();
            sb2.append("proxy=");
            obj = this.f57690j;
        } else {
            sb2 = new StringBuilder();
            sb2.append("proxySelector=");
            obj = this.f57691k;
        }
        sb2.append(obj);
        sb3.append(sb2.toString());
        sb3.append("}");
        return sb3.toString();
    }
}
