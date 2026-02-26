package lc0;

import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import hc0.AbstractC15098b;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;
import kc0.AbstractC17734e;
import kc0.C17738i;
import kc0.C17740k;
import kc0.InterfaceC17733d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19723m;
import okhttp3.internal.connection.RealConnection;
import okio.C19781e;
import okio.C19804l0;
import okio.C19809o;
import okio.InterfaceC19783f;
import okio.InterfaceC19785g;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: lc0.b */
/* loaded from: classes6.dex */
public final class C18912b implements InterfaceC17733d {

    /* renamed from: h */
    public static final d f55226h = new d(null);

    /* renamed from: a */
    public int f55227a;

    /* renamed from: b */
    public final C18911a f55228b;

    /* renamed from: c */
    public C19729s f55229c;

    /* renamed from: d */
    public final C19769x f55230d;

    /* renamed from: e */
    public final RealConnection f55231e;

    /* renamed from: f */
    public final InterfaceC19785g f55232f;

    /* renamed from: g */
    public final InterfaceC19783f f55233g;

    /* renamed from: lc0.b$a */
    public abstract class a implements InterfaceC19802k0 {

        /* renamed from: a */
        public final C19809o f55234a;

        /* renamed from: b */
        public boolean f55235b;

        public a() {
            this.f55234a = new C19809o(C18912b.this.f55232f.mo60810o());
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            try {
                return C18912b.this.f55232f.mo16137Q1(sink, j11);
            } catch (IOException e11) {
                C18912b.this.mo57710c().m63045B();
                m60808b();
                throw e11;
            }
        }

        /* renamed from: a */
        public final boolean m60807a() {
            return this.f55235b;
        }

        /* renamed from: b */
        public final void m60808b() {
            if (C18912b.this.f55227a == 6) {
                return;
            }
            if (C18912b.this.f55227a == 5) {
                C18912b.this.m60798r(this.f55234a);
                C18912b.this.f55227a = 6;
            } else {
                throw new IllegalStateException("state: " + C18912b.this.f55227a);
            }
        }

        /* renamed from: c */
        public final void m60809c(boolean z11) {
            this.f55235b = z11;
        }

        @Override // okio.InterfaceC19802k0
        /* renamed from: o */
        public C19804l0 mo60810o() {
            return this.f55234a;
        }
    }

    /* renamed from: lc0.b$b */
    public final class b implements InterfaceC19790i0 {

        /* renamed from: a */
        public final C19809o f55237a;

        /* renamed from: b */
        public boolean f55238b;

        public b() {
            this.f55237a = new C19809o(C18912b.this.f55233g.mo60811o());
        }

        @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            if (this.f55238b) {
                return;
            }
            this.f55238b = true;
            C18912b.this.f55233g.mo63816f0("0\r\n\r\n");
            C18912b.this.m60798r(this.f55237a);
            C18912b.this.f55227a = 3;
        }

        @Override // okio.InterfaceC19790i0, java.io.Flushable
        public synchronized void flush() {
            if (this.f55238b) {
                return;
            }
            C18912b.this.f55233g.flush();
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f55238b) {
                throw new IllegalStateException("closed");
            }
            if (j11 == 0) {
                return;
            }
            C18912b.this.f55233g.mo63838x1(j11);
            C18912b.this.f55233g.mo63816f0("\r\n");
            C18912b.this.f55233g.mo16242l0(source, j11);
            C18912b.this.f55233g.mo63816f0("\r\n");
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: o */
        public C19804l0 mo60811o() {
            return this.f55237a;
        }
    }

    /* renamed from: lc0.b$c */
    public final class c extends a {

        /* renamed from: d */
        public long f55240d;

        /* renamed from: e */
        public boolean f55241e;

        /* renamed from: f */
        public final C19730t f55242f;

        /* renamed from: g */
        public final /* synthetic */ C18912b f55243g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C18912b c18912b, C19730t url) {
            super();
            Intrinsics.checkNotNullParameter(url, "url");
            this.f55243g = c18912b;
            this.f55242f = url;
            this.f55240d = -1L;
            this.f55241e = true;
        }

        @Override // lc0.C18912b.a, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (!(j11 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
            }
            if (m60807a()) {
                throw new IllegalStateException("closed");
            }
            if (!this.f55241e) {
                return -1L;
            }
            long j12 = this.f55240d;
            if (j12 == 0 || j12 == -1) {
                m60812e();
                if (!this.f55241e) {
                    return -1L;
                }
            }
            long jMo16137Q1 = super.mo16137Q1(sink, Math.min(j11, this.f55240d));
            if (jMo16137Q1 != -1) {
                this.f55240d -= jMo16137Q1;
                return jMo16137Q1;
            }
            this.f55243g.mo57710c().m63045B();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            m60808b();
            throw protocolException;
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m60807a()) {
                return;
            }
            if (this.f55241e && !AbstractC15098b.m52768p(this, 100, TimeUnit.MILLISECONDS)) {
                this.f55243g.mo57710c().m63045B();
                m60808b();
            }
            m60809c(true);
        }

        /* renamed from: e */
        public final void m60812e() throws ProtocolException {
            if (this.f55240d != -1) {
                this.f55243g.f55232f.mo63839y0();
            }
            try {
                this.f55240d = this.f55243g.f55232f.mo63808a2();
                String strMo63839y0 = this.f55243g.f55232f.mo63839y0();
                if (strMo63839y0 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
                }
                String string = StringsKt.trim((CharSequence) strMo63839y0).toString();
                if (this.f55240d < 0 || (string.length() > 0 && !StringsKt.startsWith$default(string, FixedSizeBlockingDeque.SEPERATOR_1, false, 2, (Object) null))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f55240d + string + Typography.quote);
                }
                if (this.f55240d == 0) {
                    this.f55241e = false;
                    C18912b c18912b = this.f55243g;
                    c18912b.f55229c = c18912b.f55228b.m60786a();
                    C19769x c19769x = this.f55243g.f55230d;
                    Intrinsics.checkNotNull(c19769x);
                    InterfaceC19723m interfaceC19723mM63594q = c19769x.m63594q();
                    C19730t c19730t = this.f55242f;
                    C19729s c19729s = this.f55243g.f55229c;
                    Intrinsics.checkNotNull(c19729s);
                    AbstractC17734e.m57721f(interfaceC19723mM63594q, c19730t, c19729s);
                    m60808b();
                }
            } catch (NumberFormatException e11) {
                throw new ProtocolException(e11.getMessage());
            }
        }
    }

    /* renamed from: lc0.b$d */
    public static final class d {
        public d() {
        }

        public /* synthetic */ d(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: lc0.b$e */
    public final class e extends a {

        /* renamed from: d */
        public long f55244d;

        public e(long j11) {
            super();
            this.f55244d = j11;
            if (j11 == 0) {
                m60808b();
            }
        }

        @Override // lc0.C18912b.a, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (!(j11 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
            }
            if (m60807a()) {
                throw new IllegalStateException("closed");
            }
            long j12 = this.f55244d;
            if (j12 == 0) {
                return -1L;
            }
            long jMo16137Q1 = super.mo16137Q1(sink, Math.min(j12, j11));
            if (jMo16137Q1 == -1) {
                C18912b.this.mo57710c().m63045B();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                m60808b();
                throw protocolException;
            }
            long j13 = this.f55244d - jMo16137Q1;
            this.f55244d = j13;
            if (j13 == 0) {
                m60808b();
            }
            return jMo16137Q1;
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m60807a()) {
                return;
            }
            if (this.f55244d != 0 && !AbstractC15098b.m52768p(this, 100, TimeUnit.MILLISECONDS)) {
                C18912b.this.mo57710c().m63045B();
                m60808b();
            }
            m60809c(true);
        }
    }

    /* renamed from: lc0.b$f */
    public final class f implements InterfaceC19790i0 {

        /* renamed from: a */
        public final C19809o f55246a;

        /* renamed from: b */
        public boolean f55247b;

        public f() {
            this.f55246a = new C19809o(C18912b.this.f55233g.mo60811o());
        }

        @Override // okio.InterfaceC19790i0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f55247b) {
                return;
            }
            this.f55247b = true;
            C18912b.this.m60798r(this.f55246a);
            C18912b.this.f55227a = 3;
        }

        @Override // okio.InterfaceC19790i0, java.io.Flushable
        public void flush() {
            if (this.f55247b) {
                return;
            }
            C18912b.this.f55233g.flush();
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: l0 */
        public void mo16242l0(C19781e source, long j11) {
            Intrinsics.checkNotNullParameter(source, "source");
            if (this.f55247b) {
                throw new IllegalStateException("closed");
            }
            AbstractC15098b.m52761i(source.size(), 0L, j11);
            C18912b.this.f55233g.mo16242l0(source, j11);
        }

        @Override // okio.InterfaceC19790i0
        /* renamed from: o */
        public C19804l0 mo60811o() {
            return this.f55246a;
        }
    }

    /* renamed from: lc0.b$g */
    public final class g extends a {

        /* renamed from: d */
        public boolean f55249d;

        public g() {
            super();
        }

        @Override // lc0.C18912b.a, okio.InterfaceC19802k0
        /* renamed from: Q1 */
        public long mo16137Q1(C19781e sink, long j11) throws IOException {
            Intrinsics.checkNotNullParameter(sink, "sink");
            if (!(j11 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j11).toString());
            }
            if (m60807a()) {
                throw new IllegalStateException("closed");
            }
            if (this.f55249d) {
                return -1L;
            }
            long jMo16137Q1 = super.mo16137Q1(sink, j11);
            if (jMo16137Q1 != -1) {
                return jMo16137Q1;
            }
            this.f55249d = true;
            m60808b();
            return -1L;
        }

        @Override // okio.InterfaceC19802k0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (m60807a()) {
                return;
            }
            if (!this.f55249d) {
                m60808b();
            }
            m60809c(true);
        }
    }

    public C18912b(C19769x c19769x, RealConnection connection, InterfaceC19785g source, InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f55230d = c19769x;
        this.f55231e = connection;
        this.f55232f = source;
        this.f55233g = sink;
        this.f55228b = new C18911a(source);
    }

    /* renamed from: A */
    public final void m60797A(C19729s headers, String requestLine) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(requestLine, "requestLine");
        if (!(this.f55227a == 0)) {
            throw new IllegalStateException(("state: " + this.f55227a).toString());
        }
        this.f55233g.mo63816f0(requestLine).mo63816f0("\r\n");
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f55233g.mo63816f0(headers.m63264f(i11)).mo63816f0(": ").mo63816f0(headers.m63268p(i11)).mo63816f0("\r\n");
        }
        this.f55233g.mo63816f0("\r\n");
        this.f55227a = 1;
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: a */
    public void mo57708a() {
        this.f55233g.flush();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: b */
    public InterfaceC19802k0 mo57709b(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!AbstractC17734e.m57717b(response)) {
            return m60803w(0L);
        }
        if (m60800t(response)) {
            return m60802v(response.m62857S().m63666l());
        }
        long jM52771s = AbstractC15098b.m52771s(response);
        return jM52771s != -1 ? m60803w(jM52771s) : m60805y();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: c */
    public RealConnection mo57710c() {
        return this.f55231e;
    }

    @Override // kc0.InterfaceC17733d
    public void cancel() throws IOException {
        mo57710c().m63053f();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: d */
    public long mo57711d(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (!AbstractC17734e.m57717b(response)) {
            return 0L;
        }
        if (m60800t(response)) {
            return -1L;
        }
        return AbstractC15098b.m52771s(response);
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: e */
    public InterfaceC19790i0 mo57712e(C19770y request, long j11) throws ProtocolException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (request.m63655a() != null && request.m63655a().isDuplex()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if (m60799s(request)) {
            return m60801u();
        }
        if (j11 != -1) {
            return m60804x();
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: f */
    public void mo57713f(C19770y request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C17738i c17738i = C17738i.f52611a;
        Proxy.Type type = mo57710c().mo62969b().m62931b().type();
        Intrinsics.checkNotNullExpressionValue(type, "connection.route().proxy.type()");
        m60797A(request.m63660f(), c17738i.m57741a(request, type));
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: g */
    public C19687a0.a mo57714g(boolean z11) {
        int i11 = this.f55227a;
        boolean z12 = true;
        if (i11 != 1 && i11 != 3) {
            z12 = false;
        }
        if (!z12) {
            throw new IllegalStateException(("state: " + this.f55227a).toString());
        }
        try {
            C17740k c17740kM57750a = C17740k.f52614d.m57750a(this.f55228b.m60787b());
            C19687a0.a aVarM62881k = new C19687a0.a().m62886p(c17740kM57750a.f52615a).m62877g(c17740kM57750a.f52616b).m62883m(c17740kM57750a.f52617c).m62881k(this.f55228b.m60786a());
            if (z11 && c17740kM57750a.f52616b == 100) {
                return null;
            }
            if (c17740kM57750a.f52616b == 100) {
                this.f55227a = 3;
                return aVarM62881k;
            }
            this.f55227a = 4;
            return aVarM62881k;
        } catch (EOFException e11) {
            throw new IOException("unexpected end of stream on " + mo57710c().mo62969b().m62930a().m62849l().m63308t(), e11);
        }
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: h */
    public void mo57715h() {
        this.f55233g.flush();
    }

    /* renamed from: r */
    public final void m60798r(C19809o c19809o) {
        C19804l0 c19804l0M63989i = c19809o.m63989i();
        c19809o.m63990j(C19804l0.f58522e);
        c19804l0M63989i.mo63975a();
        c19804l0M63989i.mo63976b();
    }

    /* renamed from: s */
    public final boolean m60799s(C19770y c19770y) {
        return StringsKt.equals("chunked", c19770y.m63658d("Transfer-Encoding"), true);
    }

    /* renamed from: t */
    public final boolean m60800t(C19687a0 c19687a0) {
        return StringsKt.equals("chunked", C19687a0.m62850k(c19687a0, "Transfer-Encoding", null, 2, null), true);
    }

    /* renamed from: u */
    public final InterfaceC19790i0 m60801u() {
        if (this.f55227a == 1) {
            this.f55227a = 2;
            return new b();
        }
        throw new IllegalStateException(("state: " + this.f55227a).toString());
    }

    /* renamed from: v */
    public final InterfaceC19802k0 m60802v(C19730t c19730t) {
        if (this.f55227a == 4) {
            this.f55227a = 5;
            return new c(this, c19730t);
        }
        throw new IllegalStateException(("state: " + this.f55227a).toString());
    }

    /* renamed from: w */
    public final InterfaceC19802k0 m60803w(long j11) {
        if (this.f55227a == 4) {
            this.f55227a = 5;
            return new e(j11);
        }
        throw new IllegalStateException(("state: " + this.f55227a).toString());
    }

    /* renamed from: x */
    public final InterfaceC19790i0 m60804x() {
        if (this.f55227a == 1) {
            this.f55227a = 2;
            return new f();
        }
        throw new IllegalStateException(("state: " + this.f55227a).toString());
    }

    /* renamed from: y */
    public final InterfaceC19802k0 m60805y() {
        if (this.f55227a == 4) {
            this.f55227a = 5;
            mo57710c().m63045B();
            return new g();
        }
        throw new IllegalStateException(("state: " + this.f55227a).toString());
    }

    /* renamed from: z */
    public final void m60806z(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        long jM52771s = AbstractC15098b.m52771s(response);
        if (jM52771s == -1) {
            return;
        }
        InterfaceC19802k0 interfaceC19802k0M60803w = m60803w(jM52771s);
        AbstractC15098b.m52739K(interfaceC19802k0M60803w, Integer.MAX_VALUE, TimeUnit.MILLISECONDS);
        interfaceC19802k0M60803w.close();
    }
}
