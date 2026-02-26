package mc0;

import com.taobao.accs.common.Constants;
import hc0.AbstractC15098b;
import io.appmetrica.analytics.impl.AbstractC16607te;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kc0.AbstractC17734e;
import kc0.C17736g;
import kc0.C17738i;
import kc0.C17740k;
import kc0.InterfaceC17733d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.Protocol;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http2.ErrorCode;
import okio.C19804l0;
import okio.InterfaceC19790i0;
import okio.InterfaceC19802k0;

/* renamed from: mc0.e */
/* loaded from: classes3.dex */
public final class C19094e implements InterfaceC17733d {

    /* renamed from: a */
    public volatile C19096g f55736a;

    /* renamed from: b */
    public final Protocol f55737b;

    /* renamed from: c */
    public volatile boolean f55738c;

    /* renamed from: d */
    public final RealConnection f55739d;

    /* renamed from: e */
    public final C17736g f55740e;

    /* renamed from: f */
    public final C19093d f55741f;

    /* renamed from: i */
    public static final a f55735i = new a(null);

    /* renamed from: g */
    public static final List f55733g = AbstractC15098b.m52772t("connection", Constants.KEY_HOST, "keep-alive", "proxy-connection", AbstractC16607te.f48617c, "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* renamed from: h */
    public static final List f55734h = AbstractC15098b.m52772t("connection", Constants.KEY_HOST, "keep-alive", "proxy-connection", AbstractC16607te.f48617c, "transfer-encoding", "encoding", "upgrade");

    /* renamed from: mc0.e$a */
    public static final class a {
        public a() {
        }

        /* renamed from: a */
        public final List m61332a(C19770y request) {
            Intrinsics.checkNotNullParameter(request, "request");
            C19729s c19729sM63660f = request.m63660f();
            ArrayList arrayList = new ArrayList(c19729sM63660f.size() + 4);
            arrayList.add(new C19090a(C19090a.f55591f, request.m63662h()));
            arrayList.add(new C19090a(C19090a.f55592g, C17738i.f52611a.m57743c(request.m63666l())));
            String strM63658d = request.m63658d("Host");
            if (strM63658d != null) {
                arrayList.add(new C19090a(C19090a.f55594i, strM63658d));
            }
            arrayList.add(new C19090a(C19090a.f55593h, request.m63666l().m63310v()));
            int size = c19729sM63660f.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strM63264f = c19729sM63660f.m63264f(i11);
                Locale locale = Locale.US;
                Intrinsics.checkNotNullExpressionValue(locale, "Locale.US");
                if (strM63264f == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String lowerCase = strM63264f.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                if (!C19094e.f55733g.contains(lowerCase) || (Intrinsics.areEqual(lowerCase, AbstractC16607te.f48617c) && Intrinsics.areEqual(c19729sM63660f.m63268p(i11), "trailers"))) {
                    arrayList.add(new C19090a(lowerCase, c19729sM63660f.m63268p(i11)));
                }
            }
            return arrayList;
        }

        /* renamed from: b */
        public final C19687a0.a m61333b(C19729s headerBlock, Protocol protocol) throws ProtocolException, NumberFormatException {
            Intrinsics.checkNotNullParameter(headerBlock, "headerBlock");
            Intrinsics.checkNotNullParameter(protocol, "protocol");
            C19729s.a aVar = new C19729s.a();
            int size = headerBlock.size();
            C17740k c17740kM57750a = null;
            for (int i11 = 0; i11 < size; i11++) {
                String strM63264f = headerBlock.m63264f(i11);
                String strM63268p = headerBlock.m63268p(i11);
                if (Intrinsics.areEqual(strM63264f, ":status")) {
                    c17740kM57750a = C17740k.f52614d.m57750a("HTTP/1.1 " + strM63268p);
                } else if (!C19094e.f55734h.contains(strM63264f)) {
                    aVar.m63274e(strM63264f, strM63268p);
                }
            }
            if (c17740kM57750a != null) {
                return new C19687a0.a().m62886p(protocol).m62877g(c17740kM57750a.f52616b).m62883m(c17740kM57750a.f52617c).m62881k(aVar.m63276g());
            }
            throw new ProtocolException("Expected ':status' header not present");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19094e(C19769x client, RealConnection connection, C17736g chain, C19093d http2Connection) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(http2Connection, "http2Connection");
        this.f55739d = connection;
        this.f55740e = chain;
        this.f55741f = http2Connection;
        List listM63575E = client.m63575E();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f55737b = listM63575E.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: a */
    public void mo57708a() {
        C19096g c19096g = this.f55736a;
        Intrinsics.checkNotNull(c19096g);
        c19096g.m61375n().close();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: b */
    public InterfaceC19802k0 mo57709b(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        C19096g c19096g = this.f55736a;
        Intrinsics.checkNotNull(c19096g);
        return c19096g.m61377p();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: c */
    public RealConnection mo57710c() {
        return this.f55739d;
    }

    @Override // kc0.InterfaceC17733d
    public void cancel() {
        this.f55738c = true;
        C19096g c19096g = this.f55736a;
        if (c19096g != null) {
            c19096g.m61367f(ErrorCode.CANCEL);
        }
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: d */
    public long mo57711d(C19687a0 response) {
        Intrinsics.checkNotNullParameter(response, "response");
        if (AbstractC17734e.m57717b(response)) {
            return AbstractC15098b.m52771s(response);
        }
        return 0L;
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: e */
    public InterfaceC19790i0 mo57712e(C19770y request, long j11) {
        Intrinsics.checkNotNullParameter(request, "request");
        C19096g c19096g = this.f55736a;
        Intrinsics.checkNotNull(c19096g);
        return c19096g.m61375n();
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: f */
    public void mo57713f(C19770y request) throws IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.f55736a != null) {
            return;
        }
        this.f55736a = this.f55741f.m61278Q0(f55735i.m61332a(request), request.m63655a() != null);
        if (this.f55738c) {
            C19096g c19096g = this.f55736a;
            Intrinsics.checkNotNull(c19096g);
            c19096g.m61367f(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        C19096g c19096g2 = this.f55736a;
        Intrinsics.checkNotNull(c19096g2);
        C19804l0 c19804l0M61383v = c19096g2.m61383v();
        long jM57737i = this.f55740e.m57737i();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c19804l0M61383v.mo63981g(jM57737i, timeUnit);
        C19096g c19096g3 = this.f55736a;
        Intrinsics.checkNotNull(c19096g3);
        c19096g3.m61361E().mo63981g(this.f55740e.m57739k(), timeUnit);
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: g */
    public C19687a0.a mo57714g(boolean z11) throws ProtocolException, NumberFormatException {
        C19096g c19096g = this.f55736a;
        Intrinsics.checkNotNull(c19096g);
        C19687a0.a aVarM61333b = f55735i.m61333b(c19096g.m61359C(), this.f55737b);
        if (z11 && aVarM61333b.m62878h() == 100) {
            return null;
        }
        return aVarM61333b;
    }

    @Override // kc0.InterfaceC17733d
    /* renamed from: h */
    public void mo57715h() {
        this.f55741f.flush();
    }
}
