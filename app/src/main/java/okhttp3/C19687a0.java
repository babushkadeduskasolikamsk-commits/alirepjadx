package okhttp3;

import java.io.Closeable;
import java.util.List;
import kc0.AbstractC17734e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19729s;
import okhttp3.internal.connection.C19711c;
import okio.C19781e;
import okio.InterfaceC19785g;

/* renamed from: okhttp3.a0 */
/* loaded from: classes3.dex */
public final class C19687a0 implements Closeable {

    /* renamed from: a */
    public C19692d f57692a;

    /* renamed from: b */
    public final C19770y f57693b;

    /* renamed from: c */
    public final Protocol f57694c;

    /* renamed from: d */
    public final String f57695d;

    /* renamed from: e */
    public final int f57696e;

    /* renamed from: f */
    public final Handshake f57697f;

    /* renamed from: g */
    public final C19729s f57698g;

    /* renamed from: h */
    public final AbstractC19689b0 f57699h;

    /* renamed from: i */
    public final C19687a0 f57700i;

    /* renamed from: j */
    public final C19687a0 f57701j;

    /* renamed from: k */
    public final C19687a0 f57702k;

    /* renamed from: l */
    public final long f57703l;

    /* renamed from: m */
    public final long f57704m;

    /* renamed from: n */
    public final C19711c f57705n;

    public C19687a0(C19770y request, Protocol protocol, String message, int i11, Handshake handshake, C19729s headers, AbstractC19689b0 abstractC19689b0, C19687a0 c19687a0, C19687a0 c19687a02, C19687a0 c19687a03, long j11, long j12, C19711c c19711c) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f57693b = request;
        this.f57694c = protocol;
        this.f57695d = message;
        this.f57696e = i11;
        this.f57697f = handshake;
        this.f57698g = headers;
        this.f57699h = abstractC19689b0;
        this.f57700i = c19687a0;
        this.f57701j = c19687a02;
        this.f57702k = c19687a03;
        this.f57703l = j11;
        this.f57704m = j12;
        this.f57705n = c19711c;
    }

    /* renamed from: k */
    public static /* synthetic */ String m62850k(C19687a0 c19687a0, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return c19687a0.m62866j(str, str2);
    }

    /* renamed from: B0 */
    public final boolean m62851B0() {
        int i11 = this.f57696e;
        return 200 <= i11 && 299 >= i11;
    }

    /* renamed from: E */
    public final a m62852E() {
        return new a(this);
    }

    /* renamed from: G */
    public final AbstractC19689b0 m62853G(long j11) {
        AbstractC19689b0 abstractC19689b0 = this.f57699h;
        Intrinsics.checkNotNull(abstractC19689b0);
        InterfaceC19785g interfaceC19785gPeek = abstractC19689b0.mo29881j().peek();
        C19781e c19781e = new C19781e();
        interfaceC19785gPeek.request(j11);
        c19781e.m63836v0(interfaceC19785gPeek, Math.min(j11, interfaceC19785gPeek.mo63815f().size()));
        return AbstractC19689b0.f57722b.m62899c(c19781e, this.f57699h.mo29880h(), c19781e.size());
    }

    /* renamed from: I */
    public final C19687a0 m62854I() {
        return this.f57702k;
    }

    /* renamed from: K */
    public final Protocol m62855K() {
        return this.f57694c;
    }

    /* renamed from: N */
    public final long m62856N() {
        return this.f57704m;
    }

    /* renamed from: S */
    public final C19770y m62857S() {
        return this.f57693b;
    }

    /* renamed from: U */
    public final long m62858U() {
        return this.f57703l;
    }

    /* renamed from: a */
    public final AbstractC19689b0 m62859a() {
        return this.f57699h;
    }

    /* renamed from: b */
    public final C19692d m62860b() {
        C19692d c19692d = this.f57692a;
        if (c19692d != null) {
            return c19692d;
        }
        C19692d c19692dM62951b = C19692d.f57768p.m62951b(this.f57698g);
        this.f57692a = c19692dM62951b;
        return c19692dM62951b;
    }

    /* renamed from: c */
    public final C19687a0 m62861c() {
        return this.f57701j;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC19689b0 abstractC19689b0 = this.f57699h;
        if (abstractC19689b0 == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        abstractC19689b0.close();
    }

    /* renamed from: e */
    public final List m62862e() {
        String str;
        C19729s c19729s = this.f57698g;
        int i11 = this.f57696e;
        if (i11 == 401) {
            str = "WWW-Authenticate";
        } else {
            if (i11 != 407) {
                return CollectionsKt.emptyList();
            }
            str = "Proxy-Authenticate";
        }
        return AbstractC17734e.m57716a(c19729s, str);
    }

    /* renamed from: g */
    public final int m62863g() {
        return this.f57696e;
    }

    /* renamed from: h */
    public final C19711c m62864h() {
        return this.f57705n;
    }

    /* renamed from: i */
    public final Handshake m62865i() {
        return this.f57697f;
    }

    /* renamed from: j */
    public final String m62866j(String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        String strM63262b = this.f57698g.m63262b(name);
        return strM63262b != null ? strM63262b : str;
    }

    /* renamed from: m */
    public final List m62867m(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f57698g.m63269q(name);
    }

    /* renamed from: n */
    public final C19729s m62868n() {
        return this.f57698g;
    }

    /* renamed from: s */
    public final String m62869s() {
        return this.f57695d;
    }

    /* renamed from: t */
    public final C19687a0 m62870t() {
        return this.f57700i;
    }

    public String toString() {
        return "Response{protocol=" + this.f57694c + ", code=" + this.f57696e + ", message=" + this.f57695d + ", url=" + this.f57693b.m63666l() + '}';
    }

    /* renamed from: okhttp3.a0$a */
    public static class a {

        /* renamed from: a */
        public C19770y f57706a;

        /* renamed from: b */
        public Protocol f57707b;

        /* renamed from: c */
        public int f57708c;

        /* renamed from: d */
        public String f57709d;

        /* renamed from: e */
        public Handshake f57710e;

        /* renamed from: f */
        public C19729s.a f57711f;

        /* renamed from: g */
        public AbstractC19689b0 f57712g;

        /* renamed from: h */
        public C19687a0 f57713h;

        /* renamed from: i */
        public C19687a0 f57714i;

        /* renamed from: j */
        public C19687a0 f57715j;

        /* renamed from: k */
        public long f57716k;

        /* renamed from: l */
        public long f57717l;

        /* renamed from: m */
        public C19711c f57718m;

        public a() {
            this.f57708c = -1;
            this.f57711f = new C19729s.a();
        }

        /* renamed from: a */
        public a m62871a(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f57711f.m63271b(name, value);
            return this;
        }

        /* renamed from: b */
        public a m62872b(AbstractC19689b0 abstractC19689b0) {
            this.f57712g = abstractC19689b0;
            return this;
        }

        /* renamed from: c */
        public C19687a0 m62873c() {
            int i11 = this.f57708c;
            if (!(i11 >= 0)) {
                throw new IllegalStateException(("code < 0: " + this.f57708c).toString());
            }
            C19770y c19770y = this.f57706a;
            if (c19770y == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f57707b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f57709d;
            if (str != null) {
                return new C19687a0(c19770y, protocol, str, i11, this.f57710e, this.f57711f.m63276g(), this.f57712g, this.f57713h, this.f57714i, this.f57715j, this.f57716k, this.f57717l, this.f57718m);
            }
            throw new IllegalStateException("message == null");
        }

        /* renamed from: d */
        public a m62874d(C19687a0 c19687a0) {
            m62876f("cacheResponse", c19687a0);
            this.f57714i = c19687a0;
            return this;
        }

        /* renamed from: e */
        public final void m62875e(C19687a0 c19687a0) {
            if (c19687a0 != null) {
                if (!(c19687a0.m62859a() == null)) {
                    throw new IllegalArgumentException("priorResponse.body != null");
                }
            }
        }

        /* renamed from: f */
        public final void m62876f(String str, C19687a0 c19687a0) {
            if (c19687a0 != null) {
                if (!(c19687a0.m62859a() == null)) {
                    throw new IllegalArgumentException((str + ".body != null").toString());
                }
                if (!(c19687a0.m62870t() == null)) {
                    throw new IllegalArgumentException((str + ".networkResponse != null").toString());
                }
                if (!(c19687a0.m62861c() == null)) {
                    throw new IllegalArgumentException((str + ".cacheResponse != null").toString());
                }
                if (c19687a0.m62854I() == null) {
                    return;
                }
                throw new IllegalArgumentException((str + ".priorResponse != null").toString());
            }
        }

        /* renamed from: g */
        public a m62877g(int i11) {
            this.f57708c = i11;
            return this;
        }

        /* renamed from: h */
        public final int m62878h() {
            return this.f57708c;
        }

        /* renamed from: i */
        public a m62879i(Handshake handshake) {
            this.f57710e = handshake;
            return this;
        }

        /* renamed from: j */
        public a m62880j(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f57711f.m63280k(name, value);
            return this;
        }

        /* renamed from: k */
        public a m62881k(C19729s headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f57711f = headers.m63266k();
            return this;
        }

        /* renamed from: l */
        public final void m62882l(C19711c deferredTrailers) {
            Intrinsics.checkNotNullParameter(deferredTrailers, "deferredTrailers");
            this.f57718m = deferredTrailers;
        }

        /* renamed from: m */
        public a m62883m(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f57709d = message;
            return this;
        }

        /* renamed from: n */
        public a m62884n(C19687a0 c19687a0) {
            m62876f("networkResponse", c19687a0);
            this.f57713h = c19687a0;
            return this;
        }

        /* renamed from: o */
        public a m62885o(C19687a0 c19687a0) {
            m62875e(c19687a0);
            this.f57715j = c19687a0;
            return this;
        }

        /* renamed from: p */
        public a m62886p(Protocol protocol) {
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            this.f57707b = protocol;
            return this;
        }

        /* renamed from: q */
        public a m62887q(long j11) {
            this.f57717l = j11;
            return this;
        }

        /* renamed from: r */
        public a m62888r(C19770y request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.f57706a = request;
            return this;
        }

        /* renamed from: s */
        public a m62889s(long j11) {
            this.f57716k = j11;
            return this;
        }

        public a(C19687a0 response) {
            Intrinsics.checkNotNullParameter(response, "response");
            this.f57708c = -1;
            this.f57706a = response.m62857S();
            this.f57707b = response.m62855K();
            this.f57708c = response.m62863g();
            this.f57709d = response.m62869s();
            this.f57710e = response.m62865i();
            this.f57711f = response.m62868n().m63266k();
            this.f57712g = response.m62859a();
            this.f57713h = response.m62870t();
            this.f57714i = response.m62861c();
            this.f57715j = response.m62854I();
            this.f57716k = response.m62858U();
            this.f57717l = response.m62856N();
            this.f57718m = response.m62864h();
        }
    }
}
