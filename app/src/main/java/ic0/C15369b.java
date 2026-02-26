package ic0;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.C19686a;
import okhttp3.C19687a0;
import okhttp3.C19691c0;
import okhttp3.C19695g;
import okhttp3.C19724n;
import okhttp3.C19730t;
import okhttp3.C19770y;
import okhttp3.InterfaceC19688b;
import okhttp3.InterfaceC19726p;

/* renamed from: ic0.b */
/* loaded from: classes3.dex */
public final class C15369b implements InterfaceC19688b {

    /* renamed from: d */
    public final InterfaceC19726p f45429d;

    public C15369b(InterfaceC19726p defaultDns) {
        Intrinsics.checkNotNullParameter(defaultDns, "defaultDns");
        this.f45429d = defaultDns;
    }

    @Override // okhttp3.InterfaceC19688b
    /* renamed from: a */
    public C19770y mo14968a(C19691c0 c19691c0, C19687a0 response) {
        Proxy proxy;
        InterfaceC19726p interfaceC19726pM62840c;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C19686a c19686aM62930a;
        Intrinsics.checkNotNullParameter(response, "response");
        List<C19695g> listM62862e = response.m62862e();
        C19770y c19770yM62857S = response.m62857S();
        C19730t c19730tM63666l = c19770yM62857S.m63666l();
        boolean z11 = response.m62863g() == 407;
        if (c19691c0 == null || (proxy = c19691c0.m62931b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C19695g c19695g : listM62862e) {
            if (StringsKt.equals("Basic", c19695g.m62958c(), true)) {
                if (c19691c0 == null || (c19686aM62930a = c19691c0.m62930a()) == null || (interfaceC19726pM62840c = c19686aM62930a.m62840c()) == null) {
                    interfaceC19726pM62840c = this.f45429d;
                }
                if (z11) {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m53414b(proxy, c19730tM63666l, interfaceC19726pM62840c), inetSocketAddress.getPort(), c19730tM63666l.m63310v(), c19695g.m62957b(), c19695g.m62958c(), c19730tM63666l.m63312x(), Authenticator.RequestorType.PROXY);
                } else {
                    String strM63298i = c19730tM63666l.m63298i();
                    Intrinsics.checkNotNullExpressionValue(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strM63298i, m53414b(proxy, c19730tM63666l, interfaceC19726pM62840c), c19730tM63666l.m63303o(), c19730tM63666l.m63310v(), c19695g.m62957b(), c19695g.m62958c(), c19730tM63666l.m63312x(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z11 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    Intrinsics.checkNotNullExpressionValue(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    Intrinsics.checkNotNullExpressionValue(password, "auth.password");
                    return c19770yM62857S.m63663i().m63671e(str, C19724n.m63216a(userName, new String(password), c19695g.m62956a())).m63668b();
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public final InetAddress m53414b(Proxy proxy, C19730t c19730t, InterfaceC19726p interfaceC19726p) {
        Proxy.Type type = proxy.type();
        if (type != null && AbstractC15368a.f45428a[type.ordinal()] == 1) {
            return (InetAddress) CollectionsKt.first(interfaceC19726p.mo29864a(c19730t.m63298i()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "(address() as InetSocketAddress).address");
        return address;
    }

    public /* synthetic */ C15369b(InterfaceC19726p interfaceC19726p, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? InterfaceC19726p.f58147a : interfaceC19726p);
    }
}
