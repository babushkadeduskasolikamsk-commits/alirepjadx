package okhttp3;

import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import hc0.AbstractC15098b;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oc0.C19634h;
import okhttp3.AbstractC19727q;
import okhttp3.InterfaceC19693e;
import okhttp3.internal.connection.C19713e;
import okhttp3.internal.connection.C19716h;
import qc0.C20447a;
import rc0.AbstractC20742c;
import rc0.C20743d;

/* renamed from: okhttp3.x */
/* loaded from: classes3.dex */
public class C19769x implements Cloneable, InterfaceC19693e.a {

    /* renamed from: A */
    public final int f58327A;

    /* renamed from: B */
    public final int f58328B;

    /* renamed from: C */
    public final long f58329C;

    /* renamed from: D */
    public final C19716h f58330D;

    /* renamed from: a */
    public final C19725o f58331a;

    /* renamed from: b */
    public final C19719j f58332b;

    /* renamed from: c */
    public final List f58333c;

    /* renamed from: d */
    public final List f58334d;

    /* renamed from: e */
    public final AbstractC19727q.c f58335e;

    /* renamed from: f */
    public final boolean f58336f;

    /* renamed from: g */
    public final InterfaceC19688b f58337g;

    /* renamed from: h */
    public final boolean f58338h;

    /* renamed from: i */
    public final boolean f58339i;

    /* renamed from: j */
    public final InterfaceC19723m f58340j;

    /* renamed from: k */
    public final C19690c f58341k;

    /* renamed from: l */
    public final InterfaceC19726p f58342l;

    /* renamed from: m */
    public final Proxy f58343m;

    /* renamed from: n */
    public final ProxySelector f58344n;

    /* renamed from: o */
    public final InterfaceC19688b f58345o;

    /* renamed from: p */
    public final SocketFactory f58346p;

    /* renamed from: q */
    public final SSLSocketFactory f58347q;

    /* renamed from: r */
    public final X509TrustManager f58348r;

    /* renamed from: s */
    public final List f58349s;

    /* renamed from: t */
    public final List f58350t;

    /* renamed from: u */
    public final HostnameVerifier f58351u;

    /* renamed from: v */
    public final CertificatePinner f58352v;

    /* renamed from: w */
    public final AbstractC20742c f58353w;

    /* renamed from: x */
    public final int f58354x;

    /* renamed from: y */
    public final int f58355y;

    /* renamed from: z */
    public final int f58356z;

    /* renamed from: G */
    public static final b f58326G = new b(null);

    /* renamed from: E */
    public static final List f58324E = AbstractC15098b.m52772t(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* renamed from: F */
    public static final List f58325F = AbstractC15098b.m52772t(C19720k.f58099h, C19720k.f58101j);

    /* renamed from: okhttp3.x$b */
    public static final class b {
        public b() {
        }

        /* renamed from: a */
        public final List m63653a() {
            return C19769x.f58325F;
        }

        /* renamed from: b */
        public final List m63654b() {
            return C19769x.f58324E;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19769x(a builder) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorM63612J;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f58331a = builder.m63649w();
        this.f58332b = builder.m63646t();
        this.f58333c = AbstractC15098b.m52745Q(builder.m63605C());
        this.f58334d = AbstractC15098b.m52745Q(builder.m63607E());
        this.f58335e = builder.m63651y();
        this.f58336f = builder.m63614L();
        this.f58337g = builder.m63640n();
        this.f58338h = builder.m63652z();
        this.f58339i = builder.m63603A();
        this.f58340j = builder.m63648v();
        this.f58341k = builder.m63641o();
        this.f58342l = builder.m63650x();
        this.f58343m = builder.m63610H();
        if (builder.m63610H() != null) {
            proxySelectorM63612J = C20447a.f60165a;
        } else {
            proxySelectorM63612J = builder.m63612J();
            proxySelectorM63612J = proxySelectorM63612J == null ? ProxySelector.getDefault() : proxySelectorM63612J;
            if (proxySelectorM63612J == null) {
                proxySelectorM63612J = C20447a.f60165a;
            }
        }
        this.f58344n = proxySelectorM63612J;
        this.f58345o = builder.m63611I();
        this.f58346p = builder.m63616N();
        List listM63647u = builder.m63647u();
        this.f58349s = listM63647u;
        this.f58350t = builder.m63609G();
        this.f58351u = builder.m63604B();
        this.f58354x = builder.m63642p();
        this.f58355y = builder.m63645s();
        this.f58356z = builder.m63613K();
        this.f58327A = builder.m63618P();
        this.f58328B = builder.m63608F();
        this.f58329C = builder.m63606D();
        C19716h c19716hM63615M = builder.m63615M();
        this.f58330D = c19716hM63615M == null ? new C19716h() : c19716hM63615M;
        List list = listM63647u;
        if ((list instanceof Collection) && list.isEmpty()) {
            this.f58347q = null;
            this.f58353w = null;
            this.f58348r = null;
            this.f58352v = CertificatePinner.f57668c;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C19720k) it.next()).m63179f()) {
                    if (builder.m63617O() != null) {
                        this.f58347q = builder.m63617O();
                        AbstractC20742c abstractC20742cM63643q = builder.m63643q();
                        Intrinsics.checkNotNull(abstractC20742cM63643q);
                        this.f58353w = abstractC20742cM63643q;
                        X509TrustManager x509TrustManagerM63619Q = builder.m63619Q();
                        Intrinsics.checkNotNull(x509TrustManagerM63619Q);
                        this.f58348r = x509TrustManagerM63619Q;
                        CertificatePinner certificatePinnerM63644r = builder.m63644r();
                        Intrinsics.checkNotNull(abstractC20742cM63643q);
                        this.f58352v = certificatePinnerM63644r.m62819e(abstractC20742cM63643q);
                    } else {
                        C19634h.a aVar = C19634h.f57590c;
                        X509TrustManager x509TrustManagerMo62684p = aVar.m62712g().mo62684p();
                        this.f58348r = x509TrustManagerMo62684p;
                        C19634h c19634hM62712g = aVar.m62712g();
                        Intrinsics.checkNotNull(x509TrustManagerMo62684p);
                        this.f58347q = c19634hM62712g.mo62688o(x509TrustManagerMo62684p);
                        AbstractC20742c.a aVar2 = AbstractC20742c.f61320a;
                        Intrinsics.checkNotNull(x509TrustManagerMo62684p);
                        AbstractC20742c abstractC20742cM66427a = aVar2.m66427a(x509TrustManagerMo62684p);
                        this.f58353w = abstractC20742cM66427a;
                        CertificatePinner certificatePinnerM63644r2 = builder.m63644r();
                        Intrinsics.checkNotNull(abstractC20742cM66427a);
                        this.f58352v = certificatePinnerM63644r2.m62819e(abstractC20742cM66427a);
                    }
                }
            }
            this.f58347q = null;
            this.f58353w = null;
            this.f58348r = null;
            this.f58352v = CertificatePinner.f57668c;
        }
        m63583M();
    }

    /* renamed from: A */
    public final long m63571A() {
        return this.f58329C;
    }

    /* renamed from: B */
    public final List m63572B() {
        return this.f58334d;
    }

    /* renamed from: C */
    public a m63573C() {
        return new a(this);
    }

    /* renamed from: D */
    public final int m63574D() {
        return this.f58328B;
    }

    /* renamed from: E */
    public final List m63575E() {
        return this.f58350t;
    }

    /* renamed from: F */
    public final Proxy m63576F() {
        return this.f58343m;
    }

    /* renamed from: G */
    public final InterfaceC19688b m63577G() {
        return this.f58345o;
    }

    /* renamed from: H */
    public final ProxySelector m63578H() {
        return this.f58344n;
    }

    /* renamed from: I */
    public final int m63579I() {
        return this.f58356z;
    }

    /* renamed from: J */
    public final boolean m63580J() {
        return this.f58336f;
    }

    /* renamed from: K */
    public final SocketFactory m63581K() {
        return this.f58346p;
    }

    /* renamed from: L */
    public final SSLSocketFactory m63582L() {
        SSLSocketFactory sSLSocketFactory = this.f58347q;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* renamed from: M */
    public final void m63583M() {
        List list = this.f58333c;
        if (list == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + this.f58333c).toString());
        }
        List list2 = this.f58334d;
        if (list2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        }
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + this.f58334d).toString());
        }
        List list3 = this.f58349s;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                if (((C19720k) it.next()).m63179f()) {
                    if (this.f58347q == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f58353w == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f58348r == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (!(this.f58347q == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(this.f58353w == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!(this.f58348r == null)) {
            throw new IllegalStateException("Check failed.");
        }
        if (!Intrinsics.areEqual(this.f58352v, CertificatePinner.f57668c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: N */
    public final int m63584N() {
        return this.f58327A;
    }

    /* renamed from: O */
    public final X509TrustManager m63585O() {
        return this.f58348r;
    }

    @Override // okhttp3.InterfaceC19693e.a
    /* renamed from: a */
    public InterfaceC19693e mo62955a(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new C19713e(this, request, false);
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: f */
    public final InterfaceC19688b m63586f() {
        return this.f58337g;
    }

    /* renamed from: h */
    public final C19690c m63587h() {
        return this.f58341k;
    }

    /* renamed from: j */
    public final int m63588j() {
        return this.f58354x;
    }

    /* renamed from: l */
    public final AbstractC20742c m63589l() {
        return this.f58353w;
    }

    /* renamed from: m */
    public final CertificatePinner m63590m() {
        return this.f58352v;
    }

    /* renamed from: n */
    public final int m63591n() {
        return this.f58355y;
    }

    /* renamed from: o */
    public final C19719j m63592o() {
        return this.f58332b;
    }

    /* renamed from: p */
    public final List m63593p() {
        return this.f58349s;
    }

    /* renamed from: q */
    public final InterfaceC19723m m63594q() {
        return this.f58340j;
    }

    /* renamed from: r */
    public final C19725o m63595r() {
        return this.f58331a;
    }

    /* renamed from: s */
    public final InterfaceC19726p m63596s() {
        return this.f58342l;
    }

    /* renamed from: u */
    public final AbstractC19727q.c m63597u() {
        return this.f58335e;
    }

    /* renamed from: v */
    public final boolean m63598v() {
        return this.f58338h;
    }

    /* renamed from: w */
    public final boolean m63599w() {
        return this.f58339i;
    }

    /* renamed from: x */
    public final C19716h m63600x() {
        return this.f58330D;
    }

    /* renamed from: y */
    public final HostnameVerifier m63601y() {
        return this.f58351u;
    }

    /* renamed from: z */
    public final List m63602z() {
        return this.f58333c;
    }

    /* renamed from: okhttp3.x$a */
    public static final class a {

        /* renamed from: A */
        public int f58357A;

        /* renamed from: B */
        public int f58358B;

        /* renamed from: C */
        public long f58359C;

        /* renamed from: D */
        public C19716h f58360D;

        /* renamed from: a */
        public C19725o f58361a;

        /* renamed from: b */
        public C19719j f58362b;

        /* renamed from: c */
        public final List f58363c;

        /* renamed from: d */
        public final List f58364d;

        /* renamed from: e */
        public AbstractC19727q.c f58365e;

        /* renamed from: f */
        public boolean f58366f;

        /* renamed from: g */
        public InterfaceC19688b f58367g;

        /* renamed from: h */
        public boolean f58368h;

        /* renamed from: i */
        public boolean f58369i;

        /* renamed from: j */
        public InterfaceC19723m f58370j;

        /* renamed from: k */
        public C19690c f58371k;

        /* renamed from: l */
        public InterfaceC19726p f58372l;

        /* renamed from: m */
        public Proxy f58373m;

        /* renamed from: n */
        public ProxySelector f58374n;

        /* renamed from: o */
        public InterfaceC19688b f58375o;

        /* renamed from: p */
        public SocketFactory f58376p;

        /* renamed from: q */
        public SSLSocketFactory f58377q;

        /* renamed from: r */
        public X509TrustManager f58378r;

        /* renamed from: s */
        public List f58379s;

        /* renamed from: t */
        public List f58380t;

        /* renamed from: u */
        public HostnameVerifier f58381u;

        /* renamed from: v */
        public CertificatePinner f58382v;

        /* renamed from: w */
        public AbstractC20742c f58383w;

        /* renamed from: x */
        public int f58384x;

        /* renamed from: y */
        public int f58385y;

        /* renamed from: z */
        public int f58386z;

        public a() {
            this.f58361a = new C19725o();
            this.f58362b = new C19719j();
            this.f58363c = new ArrayList();
            this.f58364d = new ArrayList();
            this.f58365e = AbstractC15098b.m52757e(AbstractC19727q.f58149a);
            this.f58366f = true;
            InterfaceC19688b interfaceC19688b = InterfaceC19688b.f57719a;
            this.f58367g = interfaceC19688b;
            this.f58368h = true;
            this.f58369i = true;
            this.f58370j = InterfaceC19723m.f58137a;
            this.f58372l = InterfaceC19726p.f58147a;
            this.f58375o = interfaceC19688b;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "SocketFactory.getDefault()");
            this.f58376p = socketFactory;
            b bVar = C19769x.f58326G;
            this.f58379s = bVar.m63653a();
            this.f58380t = bVar.m63654b();
            this.f58381u = C20743d.f61321a;
            this.f58382v = CertificatePinner.f57668c;
            this.f58385y = 10000;
            this.f58386z = 10000;
            this.f58357A = 10000;
            this.f58359C = 1024L;
        }

        /* renamed from: A */
        public final boolean m63603A() {
            return this.f58369i;
        }

        /* renamed from: B */
        public final HostnameVerifier m63604B() {
            return this.f58381u;
        }

        /* renamed from: C */
        public final List m63605C() {
            return this.f58363c;
        }

        /* renamed from: D */
        public final long m63606D() {
            return this.f58359C;
        }

        /* renamed from: E */
        public final List m63607E() {
            return this.f58364d;
        }

        /* renamed from: F */
        public final int m63608F() {
            return this.f58358B;
        }

        /* renamed from: G */
        public final List m63609G() {
            return this.f58380t;
        }

        /* renamed from: H */
        public final Proxy m63610H() {
            return this.f58373m;
        }

        /* renamed from: I */
        public final InterfaceC19688b m63611I() {
            return this.f58375o;
        }

        /* renamed from: J */
        public final ProxySelector m63612J() {
            return this.f58374n;
        }

        /* renamed from: K */
        public final int m63613K() {
            return this.f58386z;
        }

        /* renamed from: L */
        public final boolean m63614L() {
            return this.f58366f;
        }

        /* renamed from: M */
        public final C19716h m63615M() {
            return this.f58360D;
        }

        /* renamed from: N */
        public final SocketFactory m63616N() {
            return this.f58376p;
        }

        /* renamed from: O */
        public final SSLSocketFactory m63617O() {
            return this.f58377q;
        }

        /* renamed from: P */
        public final int m63618P() {
            return this.f58357A;
        }

        /* renamed from: Q */
        public final X509TrustManager m63619Q() {
            return this.f58378r;
        }

        /* renamed from: R */
        public final a m63620R(HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            if (!Intrinsics.areEqual(hostnameVerifier, this.f58381u)) {
                this.f58360D = null;
            }
            this.f58381u = hostnameVerifier;
            return this;
        }

        /* renamed from: S */
        public final a m63621S(List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            List mutableList = CollectionsKt.toMutableList((Collection) protocols);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!(mutableList.contains(protocol) || mutableList.contains(Protocol.HTTP_1_1))) {
                throw new IllegalArgumentException(("protocols must contain h2_prior_knowledge or http/1.1: " + mutableList).toString());
            }
            if (!(!mutableList.contains(protocol) || mutableList.size() <= 1)) {
                throw new IllegalArgumentException(("protocols containing h2_prior_knowledge cannot use other protocols: " + mutableList).toString());
            }
            if (mutableList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException(("protocols must not contain http/1.0: " + mutableList).toString());
            }
            if (mutableList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            mutableList.remove(Protocol.SPDY_3);
            if (!Intrinsics.areEqual(mutableList, this.f58380t)) {
                this.f58360D = null;
            }
            List listUnmodifiableList = Collections.unmodifiableList(mutableList);
            Intrinsics.checkNotNullExpressionValue(listUnmodifiableList, "Collections.unmodifiableList(protocolsCopy)");
            this.f58380t = listUnmodifiableList;
            return this;
        }

        /* renamed from: T */
        public final a m63622T(long j11, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.f58386z = AbstractC15098b.m52760h(MtopJSBridge.MtopJSParam.TIMEOUT, j11, unit);
            return this;
        }

        /* renamed from: U */
        public final a m63623U(boolean z11) {
            this.f58366f = z11;
            return this;
        }

        /* renamed from: V */
        public final a m63624V(SSLSocketFactory sslSocketFactory) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, SecurityException, IllegalArgumentException {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            if (!Intrinsics.areEqual(sslSocketFactory, this.f58377q)) {
                this.f58360D = null;
            }
            this.f58377q = sslSocketFactory;
            C19634h.a aVar = C19634h.f57590c;
            X509TrustManager x509TrustManagerMo62671q = aVar.m62712g().mo62671q(sslSocketFactory);
            if (x509TrustManagerMo62671q != null) {
                this.f58378r = x509TrustManagerMo62671q;
                C19634h c19634hM62712g = aVar.m62712g();
                X509TrustManager x509TrustManager = this.f58378r;
                Intrinsics.checkNotNull(x509TrustManager);
                this.f58383w = c19634hM62712g.mo62667c(x509TrustManager);
                return this;
            }
            throw new IllegalStateException("Unable to extract the trust manager on " + aVar.m62712g() + AVFSCacheConstants.COMMA_SEP + "sslSocketFactory is " + sslSocketFactory.getClass());
        }

        /* renamed from: W */
        public final a m63625W(SSLSocketFactory sslSocketFactory, X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            if (!Intrinsics.areEqual(sslSocketFactory, this.f58377q) || !Intrinsics.areEqual(trustManager, this.f58378r)) {
                this.f58360D = null;
            }
            this.f58377q = sslSocketFactory;
            this.f58383w = AbstractC20742c.f61320a.m66427a(trustManager);
            this.f58378r = trustManager;
            return this;
        }

        /* renamed from: X */
        public final a m63626X(long j11, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.f58357A = AbstractC15098b.m52760h(MtopJSBridge.MtopJSParam.TIMEOUT, j11, unit);
            return this;
        }

        /* renamed from: a */
        public final a m63627a(InterfaceC19766u interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.f58363c.add(interceptor);
            return this;
        }

        /* renamed from: b */
        public final a m63628b(InterfaceC19766u interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.f58364d.add(interceptor);
            return this;
        }

        /* renamed from: c */
        public final a m63629c(InterfaceC19688b authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            this.f58367g = authenticator;
            return this;
        }

        /* renamed from: d */
        public final C19769x m63630d() {
            return new C19769x(this);
        }

        /* renamed from: e */
        public final a m63631e(C19690c c19690c) {
            this.f58371k = c19690c;
            return this;
        }

        /* renamed from: f */
        public final a m63632f(CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "certificatePinner");
            if (!Intrinsics.areEqual(certificatePinner, this.f58382v)) {
                this.f58360D = null;
            }
            this.f58382v = certificatePinner;
            return this;
        }

        /* renamed from: g */
        public final a m63633g(long j11, TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.f58385y = AbstractC15098b.m52760h(MtopJSBridge.MtopJSParam.TIMEOUT, j11, unit);
            return this;
        }

        /* renamed from: h */
        public final a m63634h(C19719j connectionPool) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            this.f58362b = connectionPool;
            return this;
        }

        /* renamed from: i */
        public final a m63635i(InterfaceC19723m cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            this.f58370j = cookieJar;
            return this;
        }

        /* renamed from: j */
        public final a m63636j(InterfaceC19726p dns) {
            Intrinsics.checkNotNullParameter(dns, "dns");
            if (!Intrinsics.areEqual(dns, this.f58372l)) {
                this.f58360D = null;
            }
            this.f58372l = dns;
            return this;
        }

        /* renamed from: k */
        public final a m63637k(AbstractC19727q eventListener) {
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            this.f58365e = AbstractC15098b.m52757e(eventListener);
            return this;
        }

        /* renamed from: l */
        public final a m63638l(boolean z11) {
            this.f58368h = z11;
            return this;
        }

        /* renamed from: m */
        public final a m63639m(boolean z11) {
            this.f58369i = z11;
            return this;
        }

        /* renamed from: n */
        public final InterfaceC19688b m63640n() {
            return this.f58367g;
        }

        /* renamed from: o */
        public final C19690c m63641o() {
            return this.f58371k;
        }

        /* renamed from: p */
        public final int m63642p() {
            return this.f58384x;
        }

        /* renamed from: q */
        public final AbstractC20742c m63643q() {
            return this.f58383w;
        }

        /* renamed from: r */
        public final CertificatePinner m63644r() {
            return this.f58382v;
        }

        /* renamed from: s */
        public final int m63645s() {
            return this.f58385y;
        }

        /* renamed from: t */
        public final C19719j m63646t() {
            return this.f58362b;
        }

        /* renamed from: u */
        public final List m63647u() {
            return this.f58379s;
        }

        /* renamed from: v */
        public final InterfaceC19723m m63648v() {
            return this.f58370j;
        }

        /* renamed from: w */
        public final C19725o m63649w() {
            return this.f58361a;
        }

        /* renamed from: x */
        public final InterfaceC19726p m63650x() {
            return this.f58372l;
        }

        /* renamed from: y */
        public final AbstractC19727q.c m63651y() {
            return this.f58365e;
        }

        /* renamed from: z */
        public final boolean m63652z() {
            return this.f58368h;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(C19769x okHttpClient) {
            this();
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.f58361a = okHttpClient.m63595r();
            this.f58362b = okHttpClient.m63592o();
            CollectionsKt.addAll(this.f58363c, okHttpClient.m63602z());
            CollectionsKt.addAll(this.f58364d, okHttpClient.m63572B());
            this.f58365e = okHttpClient.m63597u();
            this.f58366f = okHttpClient.m63580J();
            this.f58367g = okHttpClient.m63586f();
            this.f58368h = okHttpClient.m63598v();
            this.f58369i = okHttpClient.m63599w();
            this.f58370j = okHttpClient.m63594q();
            this.f58371k = okHttpClient.m63587h();
            this.f58372l = okHttpClient.m63596s();
            this.f58373m = okHttpClient.m63576F();
            this.f58374n = okHttpClient.m63578H();
            this.f58375o = okHttpClient.m63577G();
            this.f58376p = okHttpClient.m63581K();
            this.f58377q = okHttpClient.f58347q;
            this.f58378r = okHttpClient.m63585O();
            this.f58379s = okHttpClient.m63593p();
            this.f58380t = okHttpClient.m63575E();
            this.f58381u = okHttpClient.m63601y();
            this.f58382v = okHttpClient.m63590m();
            this.f58383w = okHttpClient.m63589l();
            this.f58384x = okHttpClient.m63588j();
            this.f58385y = okHttpClient.m63591n();
            this.f58386z = okHttpClient.m63579I();
            this.f58357A = okHttpClient.m63584N();
            this.f58358B = okHttpClient.m63574D();
            this.f58359C = okHttpClient.m63571A();
            this.f58360D = okHttpClient.m63600x();
        }
    }

    public C19769x() {
        this(new a());
    }
}
