package okhttp3.internal.connection;

import hc0.AbstractC15098b;
import java.io.IOException;
import kc0.C17736g;
import kc0.InterfaceC17733d;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19727q;
import okhttp3.C19686a;
import okhttp3.C19691c0;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* renamed from: okhttp3.internal.connection.d */
/* loaded from: classes3.dex */
public final class C19712d {

    /* renamed from: a */
    public RouteSelector.C19708b f58045a;

    /* renamed from: b */
    public RouteSelector f58046b;

    /* renamed from: c */
    public int f58047c;

    /* renamed from: d */
    public int f58048d;

    /* renamed from: e */
    public int f58049e;

    /* renamed from: f */
    public C19691c0 f58050f;

    /* renamed from: g */
    public final C19715g f58051g;

    /* renamed from: h */
    public final C19686a f58052h;

    /* renamed from: i */
    public final C19713e f58053i;

    /* renamed from: j */
    public final AbstractC19727q f58054j;

    public C19712d(C19715g connectionPool, C19686a address, C19713e call, AbstractC19727q eventListener) {
        Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        this.f58051g = connectionPool;
        this.f58052h = address;
        this.f58053i = call;
        this.f58054j = eventListener;
    }

    /* renamed from: a */
    public final InterfaceC17733d m63110a(C19769x client, C17736g chain) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(chain, "chain");
        try {
            try {
                return m63112c(chain.m57735g(), chain.m57737i(), chain.m57739k(), client.m63574D(), client.m63580J(), !Intrinsics.areEqual(chain.m57738j().m63662h(), "GET")).m63073z(client, chain);
            } catch (IOException e11) {
                e = e11;
                IOException iOException = e;
                m63117h(iOException);
                throw new RouteException(iOException);
            } catch (RouteException e12) {
                e = e12;
                RouteException routeException = e;
                m63117h(routeException.getLastConnectException());
                throw routeException;
            }
        } catch (IOException e13) {
            e = e13;
        } catch (RouteException e14) {
            e = e14;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final okhttp3.internal.connection.RealConnection m63111b(int r14, int r15, int r16, int r17, boolean r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 381
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.connection.C19712d.m63111b(int, int, int, int, boolean):okhttp3.internal.connection.RealConnection");
    }

    /* renamed from: c */
    public final RealConnection m63112c(int i11, int i12, int i13, int i14, boolean z11, boolean z12) throws IOException {
        while (true) {
            RealConnection realConnectionM63111b = m63111b(i11, i12, i13, i14, z11);
            boolean z13 = z11;
            int i15 = i14;
            int i16 = i13;
            int i17 = i12;
            int i18 = i11;
            if (realConnectionM63111b.m63071x(z12)) {
                return realConnectionM63111b;
            }
            realConnectionM63111b.m63045B();
            if (this.f58050f == null) {
                RouteSelector.C19708b c19708b = this.f58045a;
                if (c19708b != null ? c19708b.m63083b() : true) {
                    continue;
                } else {
                    RouteSelector routeSelector = this.f58046b;
                    if (!(routeSelector != null ? routeSelector.m63075b() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
            i11 = i18;
            i12 = i17;
            i13 = i16;
            i14 = i15;
            z11 = z13;
        }
    }

    /* renamed from: d */
    public final C19686a m63113d() {
        return this.f58052h;
    }

    /* renamed from: e */
    public final boolean m63114e() {
        RouteSelector routeSelector;
        if (this.f58047c == 0 && this.f58048d == 0 && this.f58049e == 0) {
            return false;
        }
        if (this.f58050f != null) {
            return true;
        }
        C19691c0 c19691c0M63115f = m63115f();
        if (c19691c0M63115f != null) {
            this.f58050f = c19691c0M63115f;
            return true;
        }
        RouteSelector.C19708b c19708b = this.f58045a;
        if ((c19708b == null || !c19708b.m63083b()) && (routeSelector = this.f58046b) != null) {
            return routeSelector.m63075b();
        }
        return true;
    }

    /* renamed from: f */
    public final C19691c0 m63115f() {
        RealConnection realConnectionM63133o;
        if (this.f58047c > 1 || this.f58048d > 1 || this.f58049e > 0 || (realConnectionM63133o = this.f58053i.m63133o()) == null) {
            return null;
        }
        synchronized (realConnectionM63133o) {
            if (realConnectionM63133o.m63067t() != 0) {
                return null;
            }
            if (AbstractC15098b.m52759g(realConnectionM63133o.mo62969b().m62930a().m62849l(), this.f58052h.m62849l())) {
                return realConnectionM63133o.mo62969b();
            }
            return null;
        }
    }

    /* renamed from: g */
    public final boolean m63116g(C19730t url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C19730t c19730tM62849l = this.f58052h.m62849l();
        return url.m63303o() == c19730tM62849l.m63303o() && Intrinsics.areEqual(url.m63298i(), c19730tM62849l.m63298i());
    }

    /* renamed from: h */
    public final void m63117h(IOException e11) {
        Intrinsics.checkNotNullParameter(e11, "e");
        this.f58050f = null;
        if ((e11 instanceof StreamResetException) && ((StreamResetException) e11).errorCode == ErrorCode.REFUSED_STREAM) {
            this.f58047c++;
        } else if (e11 instanceof ConnectionShutdownException) {
            this.f58048d++;
        } else {
            this.f58049e++;
        }
    }
}
