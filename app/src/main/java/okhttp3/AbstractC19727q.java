package okhttp3;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okhttp3.q */
/* loaded from: classes3.dex */
public abstract class AbstractC19727q {

    /* renamed from: b */
    public static final b f58150b = new b(null);

    /* renamed from: a */
    public static final AbstractC19727q f58149a = new a();

    /* renamed from: okhttp3.q$a */
    public static final class a extends AbstractC19727q {
    }

    /* renamed from: okhttp3.q$b */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.q$c */
    public interface c {
        /* renamed from: a */
        AbstractC19727q mo52779a(InterfaceC19693e interfaceC19693e);
    }

    /* renamed from: A */
    public void m63226A(InterfaceC19693e call, C19687a0 response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    /* renamed from: B */
    public void m63227B(InterfaceC19693e call, Handshake handshake) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: C */
    public void m63228C(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: a */
    public void m63229a(InterfaceC19693e call, C19687a0 cachedResponse) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(cachedResponse, "cachedResponse");
    }

    /* renamed from: b */
    public void m63230b(InterfaceC19693e call, C19687a0 response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    /* renamed from: c */
    public void m63231c(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: d */
    public void m63232d(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: e */
    public void m63233e(InterfaceC19693e call, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
    }

    /* renamed from: f */
    public void mo29862f(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: g */
    public void m63234g(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: h */
    public void m63235h(InterfaceC19693e call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    /* renamed from: i */
    public void mo29863i(InterfaceC19693e call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
    }

    /* renamed from: j */
    public void m63236j(InterfaceC19693e call, InetSocketAddress inetSocketAddress, Proxy proxy) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(inetSocketAddress, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(proxy, "proxy");
    }

    /* renamed from: k */
    public void m63237k(InterfaceC19693e call, InterfaceC19697i connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
    }

    /* renamed from: l */
    public void m63238l(InterfaceC19693e call, InterfaceC19697i connection) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(connection, "connection");
    }

    /* renamed from: m */
    public void m63239m(InterfaceC19693e call, String domainName, List inetAddressList) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
        Intrinsics.checkNotNullParameter(inetAddressList, "inetAddressList");
    }

    /* renamed from: n */
    public void m63240n(InterfaceC19693e call, String domainName) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(domainName, "domainName");
    }

    /* renamed from: o */
    public void m63241o(InterfaceC19693e call, C19730t url, List proxies) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(proxies, "proxies");
    }

    /* renamed from: p */
    public void m63242p(InterfaceC19693e call, C19730t url) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(url, "url");
    }

    /* renamed from: q */
    public void m63243q(InterfaceC19693e call, long j11) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: r */
    public void m63244r(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: s */
    public void m63245s(InterfaceC19693e call, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
    }

    /* renamed from: t */
    public void m63246t(InterfaceC19693e call, C19770y request) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(request, "request");
    }

    /* renamed from: u */
    public void m63247u(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: v */
    public void m63248v(InterfaceC19693e call, long j11) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: w */
    public void m63249w(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }

    /* renamed from: x */
    public void m63250x(InterfaceC19693e call, IOException ioe) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(ioe, "ioe");
    }

    /* renamed from: y */
    public void m63251y(InterfaceC19693e call, C19687a0 response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    /* renamed from: z */
    public void m63252z(InterfaceC19693e call) {
        Intrinsics.checkNotNullParameter(call, "call");
    }
}
