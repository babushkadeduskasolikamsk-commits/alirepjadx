package okhttp3.internal.connection;

import com.alibaba.wireless.security.SecExceptionCode;
import hc0.AbstractC15098b;
import java.io.IOException;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.security.Principal;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import jc0.C17489e;
import kc0.C17736g;
import kc0.InterfaceC17733d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.StringsKt;
import lc0.C18912b;
import mc0.C19093d;
import mc0.C19094e;
import mc0.C19096g;
import mc0.C19100k;
import oc0.C19634h;
import okhttp3.AbstractC19727q;
import okhttp3.C19686a;
import okhttp3.C19687a0;
import okhttp3.C19691c0;
import okhttp3.C19720k;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.CertificatePinner;
import okhttp3.Handshake;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19697i;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okio.AbstractC19818x;
import okio.C19804l0;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import org.jetbrains.annotations.NotNull;
import rc0.AbstractC20742c;
import rc0.C20743d;

/* loaded from: classes3.dex */
public final class RealConnection extends C19093d.d implements InterfaceC19697i {

    /* renamed from: t */
    public static final C19706a f57994t = new C19706a(null);

    /* renamed from: c */
    public Socket f57995c;

    /* renamed from: d */
    public Socket f57996d;

    /* renamed from: e */
    public Handshake f57997e;

    /* renamed from: f */
    public Protocol f57998f;

    /* renamed from: g */
    public C19093d f57999g;

    /* renamed from: h */
    public InterfaceC19785g f58000h;

    /* renamed from: i */
    public InterfaceC19783f f58001i;

    /* renamed from: j */
    public boolean f58002j;

    /* renamed from: k */
    public boolean f58003k;

    /* renamed from: l */
    public int f58004l;

    /* renamed from: m */
    public int f58005m;

    /* renamed from: n */
    public int f58006n;

    /* renamed from: o */
    public int f58007o;

    /* renamed from: p */
    public final List f58008p;

    /* renamed from: q */
    public long f58009q;

    /* renamed from: r */
    public final C19715g f58010r;

    /* renamed from: s */
    public final C19691c0 f58011s;

    /* renamed from: okhttp3.internal.connection.RealConnection$a */
    public static final class C19706a {
        public C19706a() {
        }

        public /* synthetic */ C19706a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RealConnection(C19715g connectionPool, C19691c0 route) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(route, "route");
        this.f58010r = connectionPool;
        this.f58011s = route;
        this.f58007o = 1;
        this.f58008p = new ArrayList();
        this.f58009q = LongCompanionObject.MAX_VALUE;
    }

    /* renamed from: A */
    public final synchronized void m63044A() {
        this.f58003k = true;
    }

    /* renamed from: B */
    public final synchronized void m63045B() {
        this.f58002j = true;
    }

    /* renamed from: C */
    public final boolean m63046C(List list) {
        List<C19691c0> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        for (C19691c0 c19691c0 : list2) {
            Proxy.Type type = c19691c0.m62931b().type();
            Proxy.Type type2 = Proxy.Type.DIRECT;
            if (type == type2 && this.f58011s.m62931b().type() == type2 && Intrinsics.areEqual(this.f58011s.m62933d(), c19691c0.m62933d())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: D */
    public final void m63047D(long j11) {
        this.f58009q = j11;
    }

    /* renamed from: E */
    public final void m63048E(boolean z11) {
        this.f58002j = z11;
    }

    /* renamed from: F */
    public Socket m63049F() {
        Socket socket = this.f57996d;
        Intrinsics.checkNotNull(socket);
        return socket;
    }

    /* renamed from: G */
    public final void m63050G(int i11) throws SocketException {
        Socket socket = this.f57996d;
        Intrinsics.checkNotNull(socket);
        InterfaceC19785g interfaceC19785g = this.f58000h;
        Intrinsics.checkNotNull(interfaceC19785g);
        InterfaceC19783f interfaceC19783f = this.f58001i;
        Intrinsics.checkNotNull(interfaceC19783f);
        socket.setSoTimeout(0);
        C19093d c19093dM61302a = new C19093d.b(true, C17489e.f50554h).m61314m(socket, this.f58011s.m62930a().m62849l().m63298i(), interfaceC19785g, interfaceC19783f).m61312k(this).m61313l(i11).m61302a();
        this.f57999g = c19093dM61302a;
        this.f58007o = C19093d.f55626D.m61315a().m61428d();
        C19093d.m61251G1(c19093dM61302a, false, null, 3, null);
    }

    /* renamed from: H */
    public final boolean m63051H(C19730t c19730t) {
        Handshake handshake;
        if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        C19730t c19730tM62849l = this.f58011s.m62930a().m62849l();
        if (c19730t.m63303o() != c19730tM62849l.m63303o()) {
            return false;
        }
        if (Intrinsics.areEqual(c19730t.m63298i(), c19730tM62849l.m63298i())) {
            return true;
        }
        if (!this.f58003k && (handshake = this.f57997e) != null) {
            Intrinsics.checkNotNull(handshake);
            if (m63054g(c19730t, handshake)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: I */
    public final synchronized void m63052I(C19713e call, IOException iOException) {
        try {
            Intrinsics.checkNotNullParameter(call, "call");
            if (iOException instanceof StreamResetException) {
                if (((StreamResetException) iOException).errorCode == ErrorCode.REFUSED_STREAM) {
                    int i11 = this.f58006n + 1;
                    this.f58006n = i11;
                    if (i11 > 1) {
                        this.f58002j = true;
                        this.f58004l++;
                    }
                } else if (((StreamResetException) iOException).errorCode != ErrorCode.CANCEL || !call.mo62954t()) {
                    this.f58002j = true;
                    this.f58004l++;
                }
            } else if (!m63072y() || (iOException instanceof ConnectionShutdownException)) {
                this.f58002j = true;
                if (this.f58005m == 0) {
                    if (iOException != null) {
                        m63056i(call.m63132n(), this.f58011s, iOException);
                    }
                    this.f58004l++;
                }
            }
        } finally {
        }
    }

    @Override // okhttp3.InterfaceC19697i
    /* renamed from: a */
    public Protocol mo62968a() {
        Protocol protocol = this.f57998f;
        Intrinsics.checkNotNull(protocol);
        return protocol;
    }

    @Override // okhttp3.InterfaceC19697i
    /* renamed from: b */
    public C19691c0 mo62969b() {
        return this.f58011s;
    }

    @Override // mc0.C19093d.d
    /* renamed from: c */
    public synchronized void mo61316c(C19093d connection, C19100k settings) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(settings, "settings");
        this.f58007o = settings.m61428d();
    }

    @Override // mc0.C19093d.d
    /* renamed from: d */
    public void mo61317d(C19096g stream) {
        Intrinsics.checkNotNullParameter(stream, "stream");
        stream.m61365d(ErrorCode.REFUSED_STREAM, null);
    }

    /* renamed from: f */
    public final void m63053f() throws IOException {
        Socket socket = this.f57995c;
        if (socket != null) {
            AbstractC15098b.m52763k(socket);
        }
    }

    /* renamed from: g */
    public final boolean m63054g(C19730t c19730t, Handshake handshake) {
        List listM62831d = handshake.m62831d();
        if (!listM62831d.isEmpty()) {
            C20743d c20743d = C20743d.f61321a;
            String strM63298i = c19730t.m63298i();
            Object obj = listM62831d.get(0);
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
            }
            if (c20743d.m66430c(strM63298i, (X509Certificate) obj)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014e A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m63055h(int r15, int r16, int r17, int r18, boolean r19, okhttp3.InterfaceC19693e r20, okhttp3.AbstractC19727q r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.RealConnection.m63055h(int, int, int, int, boolean, okhttp3.e, okhttp3.q):void");
    }

    /* renamed from: i */
    public final void m63056i(C19769x client, C19691c0 failedRoute, IOException failure) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(failedRoute, "failedRoute");
        Intrinsics.checkNotNullParameter(failure, "failure");
        if (failedRoute.m62931b().type() != Proxy.Type.DIRECT) {
            C19686a c19686aM62930a = failedRoute.m62930a();
            c19686aM62930a.m62846i().connectFailed(c19686aM62930a.m62849l().m63311w(), failedRoute.m62931b().address(), failure);
        }
        client.m63600x().m63158b(failedRoute);
    }

    /* renamed from: j */
    public final void m63057j(int i11, int i12, InterfaceC19693e interfaceC19693e, AbstractC19727q abstractC19727q) throws IOException {
        Socket socket;
        int i13;
        Proxy proxyM62931b = this.f58011s.m62931b();
        C19686a c19686aM62930a = this.f58011s.m62930a();
        Proxy.Type type = proxyM62931b.type();
        if (type != null && ((i13 = AbstractC19714f.f58078a[type.ordinal()]) == 1 || i13 == 2)) {
            socket = c19686aM62930a.m62847j().createSocket();
            Intrinsics.checkNotNull(socket);
        } else {
            socket = new Socket(proxyM62931b);
        }
        this.f57995c = socket;
        abstractC19727q.m63236j(interfaceC19693e, this.f58011s.m62933d(), proxyM62931b);
        socket.setSoTimeout(i12);
        try {
            C19634h.f57590c.m62712g().mo62676f(socket, this.f58011s.m62933d(), i11);
            try {
                this.f58000h = AbstractC19818x.m64009d(AbstractC19818x.m64017l(socket));
                this.f58001i = AbstractC19818x.m64008c(AbstractC19818x.m64013h(socket));
            } catch (NullPointerException e11) {
                if (Intrinsics.areEqual(e11.getMessage(), "throw with null exception")) {
                    throw new IOException(e11);
                }
            }
        } catch (ConnectException e12) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f58011s.m62933d());
            connectException.initCause(e12);
            throw connectException;
        }
    }

    /* renamed from: k */
    public final void m63058k(C19710b c19710b) throws Throwable {
        final C19686a c19686aM62930a = this.f58011s.m62930a();
        SSLSocketFactory sSLSocketFactoryM62848k = c19686aM62930a.m62848k();
        SSLSocket sSLSocket = null;
        try {
            Intrinsics.checkNotNull(sSLSocketFactoryM62848k);
            Socket socketCreateSocket = sSLSocketFactoryM62848k.createSocket(this.f57995c, c19686aM62930a.m62849l().m63298i(), c19686aM62930a.m62849l().m63303o(), true);
            if (socketCreateSocket == null) {
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            }
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                C19720k c19720kM63085a = c19710b.m63085a(sSLSocket2);
                if (c19720kM63085a.m63181h()) {
                    C19634h.f57590c.m62712g().mo62668e(sSLSocket2, c19686aM62930a.m62849l().m63298i(), c19686aM62930a.m62843f());
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f57676e;
                Intrinsics.checkNotNullExpressionValue(sslSocketSession, "sslSocketSession");
                final Handshake handshakeM62833a = companion.m62833a(sslSocketSession);
                HostnameVerifier hostnameVerifierM62842e = c19686aM62930a.m62842e();
                Intrinsics.checkNotNull(hostnameVerifierM62842e);
                if (hostnameVerifierM62842e.verify(c19686aM62930a.m62849l().m63298i(), sslSocketSession)) {
                    final CertificatePinner certificatePinnerM62838a = c19686aM62930a.m62838a();
                    Intrinsics.checkNotNull(certificatePinnerM62838a);
                    this.f57997e = new Handshake(handshakeM62833a.m62832e(), handshakeM62833a.m62828a(), handshakeM62833a.m62830c(), new Function0<List<? extends Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final List<? extends Certificate> invoke() {
                            AbstractC20742c abstractC20742cM62818d = certificatePinnerM62838a.m62818d();
                            Intrinsics.checkNotNull(abstractC20742cM62818d);
                            return abstractC20742cM62818d.mo64557a(handshakeM62833a.m62831d(), c19686aM62930a.m62849l().m63298i());
                        }
                    });
                    certificatePinnerM62838a.m62816b(c19686aM62930a.m62849l().m63298i(), new Function0<List<? extends X509Certificate>>() { // from class: okhttp3.internal.connection.RealConnection$connectTls$2
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final List<? extends X509Certificate> invoke() {
                            Handshake handshake = this.this$0.f57997e;
                            Intrinsics.checkNotNull(handshake);
                            List<Certificate> listM62831d = handshake.m62831d();
                            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM62831d, 10));
                            for (Certificate certificate : listM62831d) {
                                if (certificate == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                                }
                                arrayList.add((X509Certificate) certificate);
                            }
                            return arrayList;
                        }
                    });
                    String strMo62669h = c19720kM63085a.m63181h() ? C19634h.f57590c.m62712g().mo62669h(sSLSocket2) : null;
                    this.f57996d = sSLSocket2;
                    this.f58000h = AbstractC19818x.m64009d(AbstractC19818x.m64017l(sSLSocket2));
                    this.f58001i = AbstractC19818x.m64008c(AbstractC19818x.m64013h(sSLSocket2));
                    this.f57998f = strMo62669h != null ? Protocol.INSTANCE.m62836a(strMo62669h) : Protocol.HTTP_1_1;
                    C19634h.f57590c.m62712g().mo62692b(sSLSocket2);
                    return;
                }
                List listM62831d = handshakeM62833a.m62831d();
                if (listM62831d.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + c19686aM62930a.m62849l().m63298i() + " not verified (no certificates)");
                }
                Object obj = listM62831d.get(0);
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\n              |Hostname ");
                sb2.append(c19686aM62930a.m62849l().m63298i());
                sb2.append(" not verified:\n              |    certificate: ");
                sb2.append(CertificatePinner.f57669d.m62822a(x509Certificate));
                sb2.append("\n              |    DN: ");
                Principal subjectDN = x509Certificate.getSubjectDN();
                Intrinsics.checkNotNullExpressionValue(subjectDN, "cert.subjectDN");
                sb2.append(subjectDN.getName());
                sb2.append("\n              |    subjectAltNames: ");
                sb2.append(C20743d.f61321a.m66428a(x509Certificate));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(StringsKt.trimMargin$default(sb2.toString(), null, 1, null));
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    C19634h.f57590c.m62712g().mo62692b(sSLSocket);
                }
                if (sSLSocket != null) {
                    AbstractC15098b.m52763k(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: l */
    public final void m63059l(int i11, int i12, int i13, InterfaceC19693e interfaceC19693e, AbstractC19727q abstractC19727q) throws IOException {
        C19770y c19770yM63061n = m63061n();
        C19730t c19730tM63666l = c19770yM63061n.m63666l();
        for (int i14 = 0; i14 < 21; i14++) {
            m63057j(i11, i12, interfaceC19693e, abstractC19727q);
            c19770yM63061n = m63060m(i12, i13, c19770yM63061n, c19730tM63666l);
            if (c19770yM63061n == null) {
                return;
            }
            Socket socket = this.f57995c;
            if (socket != null) {
                AbstractC15098b.m52763k(socket);
            }
            this.f57995c = null;
            this.f58001i = null;
            this.f58000h = null;
            abstractC19727q.m63235h(interfaceC19693e, this.f58011s.m62933d(), this.f58011s.m62931b(), null);
        }
    }

    /* renamed from: m */
    public final C19770y m63060m(int i11, int i12, C19770y c19770y, C19730t c19730t) throws IOException {
        String str = "CONNECT " + AbstractC15098b.m52743O(c19730t, true) + " HTTP/1.1";
        while (true) {
            InterfaceC19785g interfaceC19785g = this.f58000h;
            Intrinsics.checkNotNull(interfaceC19785g);
            InterfaceC19783f interfaceC19783f = this.f58001i;
            Intrinsics.checkNotNull(interfaceC19783f);
            C18912b c18912b = new C18912b(null, this, interfaceC19785g, interfaceC19783f);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            interfaceC19785g.mo60810o().mo63981g(i11, timeUnit);
            interfaceC19783f.mo60811o().mo63981g(i12, timeUnit);
            c18912b.m60797A(c19770y.m63660f(), str);
            c18912b.mo57708a();
            C19687a0.a aVarMo57714g = c18912b.mo57714g(false);
            Intrinsics.checkNotNull(aVarMo57714g);
            C19687a0 c19687a0M62873c = aVarMo57714g.m62888r(c19770y).m62873c();
            c18912b.m60806z(c19687a0M62873c);
            int iM62863g = c19687a0M62873c.m62863g();
            if (iM62863g == 200) {
                if (interfaceC19785g.mo63815f().mo63811c1() && interfaceC19783f.mo63815f().mo63811c1()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iM62863g != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + c19687a0M62873c.m62863g());
            }
            C19770y c19770yMo14968a = this.f58011s.m62930a().m62845h().mo14968a(this.f58011s, c19687a0M62873c);
            if (c19770yMo14968a == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if (StringsKt.equals("close", C19687a0.m62850k(c19687a0M62873c, "Connection", null, 2, null), true)) {
                return c19770yMo14968a;
            }
            c19770y = c19770yMo14968a;
        }
    }

    /* renamed from: n */
    public final C19770y m63061n() {
        C19770y c19770yM63668b = new C19770y.a().m63679m(this.f58011s.m62930a().m62849l()).m63673g("CONNECT", null).m63671e("Host", AbstractC15098b.m52743O(this.f58011s.m62930a().m62849l(), true)).m63671e("Proxy-Connection", "Keep-Alive").m63671e("User-Agent", "okhttp/4.9.1").m63668b();
        C19770y c19770yMo14968a = this.f58011s.m62930a().m62845h().mo14968a(this.f58011s, new C19687a0.a().m62888r(c19770yM63668b).m62886p(Protocol.HTTP_1_1).m62877g(SecExceptionCode.SEC_ERROR_DYN_ENC_DECRYPT_MISMATCH_KEY_DATA).m62883m("Preemptive Authenticate").m62872b(AbstractC15098b.f44677c).m62889s(-1L).m62887q(-1L).m62880j("Proxy-Authenticate", "OkHttp-Preemptive").m62873c());
        return c19770yMo14968a != null ? c19770yMo14968a : c19770yM63668b;
    }

    /* renamed from: o */
    public final void m63062o(C19710b c19710b, int i11, InterfaceC19693e interfaceC19693e, AbstractC19727q abstractC19727q) throws Throwable {
        if (this.f58011s.m62930a().m62848k() != null) {
            abstractC19727q.m63228C(interfaceC19693e);
            m63058k(c19710b);
            abstractC19727q.m63227B(interfaceC19693e, this.f57997e);
            if (this.f57998f == Protocol.HTTP_2) {
                m63050G(i11);
                return;
            }
            return;
        }
        List listM62843f = this.f58011s.m62930a().m62843f();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listM62843f.contains(protocol)) {
            this.f57996d = this.f57995c;
            this.f57998f = Protocol.HTTP_1_1;
        } else {
            this.f57996d = this.f57995c;
            this.f57998f = protocol;
            m63050G(i11);
        }
    }

    /* renamed from: p */
    public final List m63063p() {
        return this.f58008p;
    }

    /* renamed from: q */
    public final C19715g m63064q() {
        return this.f58010r;
    }

    /* renamed from: r */
    public final long m63065r() {
        return this.f58009q;
    }

    /* renamed from: s */
    public final boolean m63066s() {
        return this.f58002j;
    }

    /* renamed from: t */
    public final int m63067t() {
        return this.f58004l;
    }

    public String toString() {
        Object objM62828a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f58011s.m62930a().m62849l().m63298i());
        sb2.append(':');
        sb2.append(this.f58011s.m62930a().m62849l().m63303o());
        sb2.append(',');
        sb2.append(" proxy=");
        sb2.append(this.f58011s.m62931b());
        sb2.append(" hostAddress=");
        sb2.append(this.f58011s.m62933d());
        sb2.append(" cipherSuite=");
        Handshake handshake = this.f57997e;
        if (handshake == null || (objM62828a = handshake.m62828a()) == null) {
            objM62828a = "none";
        }
        sb2.append(objM62828a);
        sb2.append(" protocol=");
        sb2.append(this.f57998f);
        sb2.append('}');
        return sb2.toString();
    }

    /* renamed from: u */
    public Handshake m63068u() {
        return this.f57997e;
    }

    /* renamed from: v */
    public final synchronized void m63069v() {
        this.f58005m++;
    }

    /* renamed from: w */
    public final boolean m63070w(C19686a address, List list) {
        Intrinsics.checkNotNullParameter(address, "address");
        if (AbstractC15098b.f44682h && !Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        if (this.f58008p.size() >= this.f58007o || this.f58002j || !this.f58011s.m62930a().m62841d(address)) {
            return false;
        }
        if (Intrinsics.areEqual(address.m62849l().m63298i(), mo62969b().m62930a().m62849l().m63298i())) {
            return true;
        }
        if (this.f57999g == null || list == null || !m63046C(list) || address.m62842e() != C20743d.f61321a || !m63051H(address.m62849l())) {
            return false;
        }
        try {
            CertificatePinner certificatePinnerM62838a = address.m62838a();
            Intrinsics.checkNotNull(certificatePinnerM62838a);
            String strM63298i = address.m62849l().m63298i();
            Handshake handshakeM63068u = m63068u();
            Intrinsics.checkNotNull(handshakeM63068u);
            certificatePinnerM62838a.m62815a(strM63298i, handshakeM63068u.m62831d());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    /* renamed from: x */
    public final boolean m63071x(boolean z11) {
        long j11;
        if (AbstractC15098b.f44682h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        long jNanoTime = System.nanoTime();
        Socket socket = this.f57995c;
        Intrinsics.checkNotNull(socket);
        Socket socket2 = this.f57996d;
        Intrinsics.checkNotNull(socket2);
        InterfaceC19785g interfaceC19785g = this.f58000h;
        Intrinsics.checkNotNull(interfaceC19785g);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        C19093d c19093d = this.f57999g;
        if (c19093d != null) {
            return c19093d.m61271F0(jNanoTime);
        }
        synchronized (this) {
            j11 = jNanoTime - this.f58009q;
        }
        if (j11 < 10000000000L || !z11) {
            return true;
        }
        return AbstractC15098b.m52732D(socket2, interfaceC19785g);
    }

    /* renamed from: y */
    public final boolean m63072y() {
        return this.f57999g != null;
    }

    /* renamed from: z */
    public final InterfaceC17733d m63073z(C19769x client, C17736g chain) throws SocketException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Socket socket = this.f57996d;
        Intrinsics.checkNotNull(socket);
        InterfaceC19785g interfaceC19785g = this.f58000h;
        Intrinsics.checkNotNull(interfaceC19785g);
        InterfaceC19783f interfaceC19783f = this.f58001i;
        Intrinsics.checkNotNull(interfaceC19783f);
        C19093d c19093d = this.f57999g;
        if (c19093d != null) {
            return new C19094e(client, this, chain, c19093d);
        }
        socket.setSoTimeout(chain.m57740l());
        C19804l0 c19804l0Mo60810o = interfaceC19785g.mo60810o();
        long jM57737i = chain.m57737i();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c19804l0Mo60810o.mo63981g(jM57737i, timeUnit);
        interfaceC19783f.mo60811o().mo63981g(chain.m57739k(), timeUnit);
        return new C18912b(client, this, interfaceC19785g, interfaceC19783f);
    }
}
