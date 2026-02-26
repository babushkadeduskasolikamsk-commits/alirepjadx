package okhttp3.internal.connection;

import hc0.AbstractC15098b;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19727q;
import okhttp3.C19686a;
import okhttp3.C19691c0;
import okhttp3.C19730t;
import okhttp3.InterfaceC19693e;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes3.dex */
public final class RouteSelector {

    /* renamed from: i */
    public static final C19707a f58012i = new C19707a(null);

    /* renamed from: a */
    public List f58013a;

    /* renamed from: b */
    public int f58014b;

    /* renamed from: c */
    public List f58015c;

    /* renamed from: d */
    public final List f58016d;

    /* renamed from: e */
    public final C19686a f58017e;

    /* renamed from: f */
    public final C19716h f58018f;

    /* renamed from: g */
    public final InterfaceC19693e f58019g;

    /* renamed from: h */
    public final AbstractC19727q f58020h;

    /* renamed from: okhttp3.internal.connection.RouteSelector$a */
    public static final class C19707a {
        public C19707a() {
        }

        /* renamed from: a */
        public final String m63081a(InetSocketAddress socketHost) {
            Intrinsics.checkNotNullParameter(socketHost, "$this$socketHost");
            InetAddress address = socketHost.getAddress();
            if (address != null) {
                String hostAddress = address.getHostAddress();
                Intrinsics.checkNotNullExpressionValue(hostAddress, "address.hostAddress");
                return hostAddress;
            }
            String hostName = socketHost.getHostName();
            Intrinsics.checkNotNullExpressionValue(hostName, "hostName");
            return hostName;
        }

        public /* synthetic */ C19707a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: okhttp3.internal.connection.RouteSelector$b */
    public static final class C19708b {

        /* renamed from: a */
        public int f58021a;

        /* renamed from: b */
        public final List f58022b;

        public C19708b(List routes) {
            Intrinsics.checkNotNullParameter(routes, "routes");
            this.f58022b = routes;
        }

        /* renamed from: a */
        public final List m63082a() {
            return this.f58022b;
        }

        /* renamed from: b */
        public final boolean m63083b() {
            return this.f58021a < this.f58022b.size();
        }

        /* renamed from: c */
        public final C19691c0 m63084c() {
            if (!m63083b()) {
                throw new NoSuchElementException();
            }
            List list = this.f58022b;
            int i11 = this.f58021a;
            this.f58021a = i11 + 1;
            return (C19691c0) list.get(i11);
        }
    }

    public RouteSelector(C19686a address, C19716h routeDatabase, InterfaceC19693e call, AbstractC19727q eventListener) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(routeDatabase, "routeDatabase");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f58017e = address;
        this.f58018f = routeDatabase;
        this.f58019g = call;
        this.f58020h = eventListener;
        this.f58013a = CollectionsKt.emptyList();
        this.f58015c = CollectionsKt.emptyList();
        this.f58016d = new ArrayList();
        m63080g(address.m62849l(), address.m62844g());
    }

    /* renamed from: b */
    public final boolean m63075b() {
        return m63076c() || !this.f58016d.isEmpty();
    }

    /* renamed from: c */
    public final boolean m63076c() {
        return this.f58014b < this.f58013a.size();
    }

    /* renamed from: d */
    public final C19708b m63077d() {
        if (!m63075b()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (m63076c()) {
            Proxy proxyM63078e = m63078e();
            Iterator it = this.f58015c.iterator();
            while (it.hasNext()) {
                C19691c0 c19691c0 = new C19691c0(this.f58017e, proxyM63078e, (InetSocketAddress) it.next());
                if (this.f58018f.m63159c(c19691c0)) {
                    this.f58016d.add(c19691c0);
                } else {
                    arrayList.add(c19691c0);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            CollectionsKt.addAll(arrayList, this.f58016d);
            this.f58016d.clear();
        }
        return new C19708b(arrayList);
    }

    /* renamed from: e */
    public final Proxy m63078e() throws SocketException, UnknownHostException {
        if (m63076c()) {
            List list = this.f58013a;
            int i11 = this.f58014b;
            this.f58014b = i11 + 1;
            Proxy proxy = (Proxy) list.get(i11);
            m63079f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f58017e.m62849l().m63298i() + "; exhausted proxy configurations: " + this.f58013a);
    }

    /* renamed from: f */
    public final void m63079f(Proxy proxy) throws SocketException, UnknownHostException {
        String strM63298i;
        int iM63303o;
        ArrayList arrayList = new ArrayList();
        this.f58015c = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strM63298i = this.f58017e.m62849l().m63298i();
            iM63303o = this.f58017e.m62849l().m63303o();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strM63298i = f58012i.m63081a(inetSocketAddress);
            iM63303o = inetSocketAddress.getPort();
        }
        if (1 > iM63303o || 65535 < iM63303o) {
            throw new SocketException("No route to " + strM63298i + ':' + iM63303o + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strM63298i, iM63303o));
            return;
        }
        this.f58020h.m63240n(this.f58019g, strM63298i);
        List listMo29864a = this.f58017e.m62840c().mo29864a(strM63298i);
        if (listMo29864a.isEmpty()) {
            throw new UnknownHostException(this.f58017e.m62840c() + " returned no addresses for " + strM63298i);
        }
        this.f58020h.m63239m(this.f58019g, strM63298i, listMo29864a);
        Iterator it = listMo29864a.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iM63303o));
        }
    }

    /* renamed from: g */
    public final void m63080g(final C19730t c19730t, final Proxy proxy) {
        Function0<List<? extends Proxy>> function0 = new Function0<List<? extends Proxy>>() { // from class: okhttp3.internal.connection.RouteSelector$resetNextProxy$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final List<? extends Proxy> invoke() {
                Proxy proxy2 = proxy;
                if (proxy2 != null) {
                    return CollectionsKt.listOf(proxy2);
                }
                URI uriM63311w = c19730t.m63311w();
                if (uriM63311w.getHost() == null) {
                    return AbstractC15098b.m52772t(Proxy.NO_PROXY);
                }
                List<Proxy> listSelect = this.this$0.f58017e.m62846i().select(uriM63311w);
                List<Proxy> list = listSelect;
                return (list == null || list.isEmpty()) ? AbstractC15098b.m52772t(Proxy.NO_PROXY) : AbstractC15098b.m52745Q(listSelect);
            }
        };
        this.f58020h.m63242p(this.f58019g, c19730t);
        List<? extends Proxy> listInvoke = function0.invoke();
        this.f58013a = listInvoke;
        this.f58014b = 0;
        this.f58020h.m63241o(this.f58019g, c19730t, listInvoke);
    }
}
