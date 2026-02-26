package kc0;

import hc0.AbstractC15098b;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Collection;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19691c0;
import okhttp3.C19730t;
import okhttp3.C19769x;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import okhttp3.internal.connection.C19711c;
import okhttp3.internal.connection.C19713e;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* renamed from: kc0.j */
/* loaded from: classes3.dex */
public final class C17739j implements InterfaceC19766u {

    /* renamed from: b */
    public static final a f52612b = new a(null);

    /* renamed from: a */
    public final C19769x f52613a;

    /* renamed from: kc0.j$a */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C17739j(C19769x client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f52613a = client;
    }

    /* renamed from: a */
    public final C19770y m57744a(C19687a0 c19687a0, String str) {
        String strM62850k;
        C19730t c19730tM63309u;
        if (!this.f52613a.m63598v() || (strM62850k = C19687a0.m62850k(c19687a0, "Location", null, 2, null)) == null || (c19730tM63309u = c19687a0.m62857S().m63666l().m63309u(strM62850k)) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(c19730tM63309u.m63310v(), c19687a0.m62857S().m63666l().m63310v()) && !this.f52613a.m63599w()) {
            return null;
        }
        C19770y.a aVarM63663i = c19687a0.m62857S().m63663i();
        if (C17735f.m57724b(str)) {
            int iM62863g = c19687a0.m62863g();
            C17735f c17735f = C17735f.f52598a;
            boolean z11 = c17735f.m57728d(str) || iM62863g == 308 || iM62863g == 307;
            if (!c17735f.m57727c(str) || iM62863g == 308 || iM62863g == 307) {
                aVarM63663i.m63673g(str, z11 ? c19687a0.m62857S().m63655a() : null);
            } else {
                aVarM63663i.m63673g("GET", null);
            }
            if (!z11) {
                aVarM63663i.m63675i("Transfer-Encoding");
                aVarM63663i.m63675i("Content-Length");
                aVarM63663i.m63675i("Content-Type");
            }
        }
        if (!AbstractC15098b.m52759g(c19687a0.m62857S().m63666l(), c19730tM63309u)) {
            aVarM63663i.m63675i("Authorization");
        }
        return aVarM63663i.m63679m(c19730tM63309u).m63668b();
    }

    /* renamed from: b */
    public final C19770y m57745b(C19687a0 c19687a0, C19711c c19711c) throws ProtocolException {
        RealConnection realConnectionM63095h;
        C19691c0 c19691c0Mo62969b = (c19711c == null || (realConnectionM63095h = c19711c.m63095h()) == null) ? null : realConnectionM63095h.mo62969b();
        int iM62863g = c19687a0.m62863g();
        String strM63662h = c19687a0.m62857S().m63662h();
        if (iM62863g != 307 && iM62863g != 308) {
            if (iM62863g == 401) {
                return this.f52613a.m63586f().mo14968a(c19691c0Mo62969b, c19687a0);
            }
            if (iM62863g == 421) {
                AbstractC19771z abstractC19771zM63655a = c19687a0.m62857S().m63655a();
                if ((abstractC19771zM63655a != null && abstractC19771zM63655a.isOneShot()) || c19711c == null || !c19711c.m63098k()) {
                    return null;
                }
                c19711c.m63095h().m63044A();
                return c19687a0.m62857S();
            }
            if (iM62863g == 503) {
                C19687a0 c19687a0M62854I = c19687a0.m62854I();
                if ((c19687a0M62854I == null || c19687a0M62854I.m62863g() != 503) && m57749f(c19687a0, Integer.MAX_VALUE) == 0) {
                    return c19687a0.m62857S();
                }
                return null;
            }
            if (iM62863g == 407) {
                Intrinsics.checkNotNull(c19691c0Mo62969b);
                if (c19691c0Mo62969b.m62931b().type() == Proxy.Type.HTTP) {
                    return this.f52613a.m63577G().mo14968a(c19691c0Mo62969b, c19687a0);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iM62863g == 408) {
                if (!this.f52613a.m63580J()) {
                    return null;
                }
                AbstractC19771z abstractC19771zM63655a2 = c19687a0.m62857S().m63655a();
                if (abstractC19771zM63655a2 != null && abstractC19771zM63655a2.isOneShot()) {
                    return null;
                }
                C19687a0 c19687a0M62854I2 = c19687a0.m62854I();
                if ((c19687a0M62854I2 == null || c19687a0M62854I2.m62863g() != 408) && m57749f(c19687a0, 0) <= 0) {
                    return c19687a0.m62857S();
                }
                return null;
            }
            switch (iM62863g) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return m57744a(c19687a0, strM63662h);
    }

    /* renamed from: c */
    public final boolean m57746c(IOException iOException, boolean z11) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z11 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* renamed from: d */
    public final boolean m57747d(IOException iOException, C19713e c19713e, C19770y c19770y, boolean z11) {
        if (this.f52613a.m63580J()) {
            return !(z11 && m57748e(iOException, c19770y)) && m57746c(iOException, z11) && c19713e.m63120A();
        }
        return false;
    }

    /* renamed from: e */
    public final boolean m57748e(IOException iOException, C19770y c19770y) {
        AbstractC19771z abstractC19771zM63655a = c19770y.m63655a();
        return (abstractC19771zM63655a != null && abstractC19771zM63655a.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    /* renamed from: f */
    public final int m57749f(C19687a0 c19687a0, int i11) throws NumberFormatException {
        String strM62850k = C19687a0.m62850k(c19687a0, "Retry-After", null, 2, null);
        if (strM62850k == null) {
            return i11;
        }
        if (!new Regex("\\d+").matches(strM62850k)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strM62850k);
        Intrinsics.checkNotNullExpressionValue(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        C19711c c19711cM63136r;
        C19770y c19770yM57745b;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C17736g c17736g = (C17736g) chain;
        C19770y c19770yM57738j = c17736g.m57738j();
        C19713e c19713eM57734f = c17736g.m57734f();
        List listEmptyList = CollectionsKt.emptyList();
        C19687a0 c19687a0 = null;
        boolean z11 = true;
        int i11 = 0;
        while (true) {
            c19713eM57734f.m63130l(c19770yM57738j, z11);
            try {
                if (c19713eM57734f.mo62954t()) {
                    throw new IOException("Canceled");
                }
                try {
                    C19687a0 c19687a0Mo57730a = c17736g.mo57730a(c19770yM57738j);
                    if (c19687a0 != null) {
                        c19687a0Mo57730a = c19687a0Mo57730a.m62852E().m62885o(c19687a0.m62852E().m62872b(null).m62873c()).m62873c();
                    }
                    c19687a0 = c19687a0Mo57730a;
                    c19711cM63136r = c19713eM57734f.m63136r();
                    c19770yM57745b = m57745b(c19687a0, c19711cM63136r);
                } catch (IOException e11) {
                    if (!m57747d(e11, c19713eM57734f, c19770yM57738j, !(e11 instanceof ConnectionShutdownException))) {
                        throw AbstractC15098b.m52751W(e11, listEmptyList);
                    }
                    listEmptyList = CollectionsKt.plus((Collection<? extends IOException>) listEmptyList, e11);
                    c19713eM57734f.m63131m(true);
                    z11 = false;
                } catch (RouteException e12) {
                    if (!m57747d(e12.getLastConnectException(), c19713eM57734f, c19770yM57738j, false)) {
                        throw AbstractC15098b.m52751W(e12.getFirstConnectException(), listEmptyList);
                    }
                    listEmptyList = CollectionsKt.plus((Collection<? extends IOException>) listEmptyList, e12.getFirstConnectException());
                    c19713eM57734f.m63131m(true);
                    z11 = false;
                }
                if (c19770yM57745b == null) {
                    if (c19711cM63136r != null && c19711cM63136r.m63099l()) {
                        c19713eM57734f.m63122C();
                    }
                    c19713eM57734f.m63131m(false);
                    return c19687a0;
                }
                AbstractC19771z abstractC19771zM63655a = c19770yM57745b.m63655a();
                if (abstractC19771zM63655a != null && abstractC19771zM63655a.isOneShot()) {
                    c19713eM57734f.m63131m(false);
                    return c19687a0;
                }
                AbstractC19689b0 abstractC19689b0M62859a = c19687a0.m62859a();
                if (abstractC19689b0M62859a != null) {
                    AbstractC15098b.m52762j(abstractC19689b0M62859a);
                }
                i11++;
                if (i11 > 20) {
                    throw new ProtocolException("Too many follow-up requests: " + i11);
                }
                c19713eM57734f.m63131m(true);
                c19770yM57738j = c19770yM57745b;
                z11 = true;
            } catch (Throwable th2) {
                c19713eM57734f.m63131m(true);
                throw th2;
            }
        }
    }
}
