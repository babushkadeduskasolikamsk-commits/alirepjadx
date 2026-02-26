package kc0;

import hc0.AbstractC15098b;
import java.io.IOException;
import java.net.ProtocolException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;
import okhttp3.internal.connection.C19711c;
import okio.AbstractC19818x;
import okio.InterfaceC19783f;

/* renamed from: kc0.b */
/* loaded from: classes3.dex */
public final class C17731b implements InterfaceC19766u {

    /* renamed from: a */
    public final boolean f52592a;

    public C17731b(boolean z11) {
        this.f52592a = z11;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) throws IOException {
        C19687a0.a aVarM63103p;
        boolean z11;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C17736g c17736g = (C17736g) chain;
        C19711c c19711cM57736h = c17736g.m57736h();
        Intrinsics.checkNotNull(c19711cM57736h);
        C19770y c19770yM57738j = c17736g.m57738j();
        AbstractC19771z abstractC19771zM63655a = c19770yM57738j.m63655a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        c19711cM57736h.m63107t(c19770yM57738j);
        if (!C17735f.m57724b(c19770yM57738j.m63662h()) || abstractC19771zM63655a == null) {
            c19711cM57736h.m63101n();
            aVarM63103p = null;
            z11 = true;
        } else {
            if (StringsKt.equals("100-continue", c19770yM57738j.m63658d("Expect"), true)) {
                c19711cM57736h.m63093f();
                aVarM63103p = c19711cM57736h.m63103p(true);
                c19711cM57736h.m63105r();
                z11 = false;
            } else {
                aVarM63103p = null;
                z11 = true;
            }
            if (aVarM63103p != null) {
                c19711cM57736h.m63101n();
                if (!c19711cM57736h.m63095h().m63072y()) {
                    c19711cM57736h.m63100m();
                }
            } else if (abstractC19771zM63655a.isDuplex()) {
                c19711cM57736h.m63093f();
                abstractC19771zM63655a.writeTo(AbstractC19818x.m64008c(c19711cM57736h.m63090c(c19770yM57738j, true)));
            } else {
                InterfaceC19783f interfaceC19783fM64008c = AbstractC19818x.m64008c(c19711cM57736h.m63090c(c19770yM57738j, false));
                abstractC19771zM63655a.writeTo(interfaceC19783fM64008c);
                interfaceC19783fM64008c.close();
            }
        }
        if (abstractC19771zM63655a == null || !abstractC19771zM63655a.isDuplex()) {
            c19711cM57736h.m63092e();
        }
        if (aVarM63103p == null) {
            aVarM63103p = c19711cM57736h.m63103p(false);
            Intrinsics.checkNotNull(aVarM63103p);
            if (z11) {
                c19711cM57736h.m63105r();
                z11 = false;
            }
        }
        C19687a0 c19687a0M62873c = aVarM63103p.m62888r(c19770yM57738j).m62879i(c19711cM57736h.m63095h().m63068u()).m62889s(jCurrentTimeMillis).m62887q(System.currentTimeMillis()).m62873c();
        int iM62863g = c19687a0M62873c.m62863g();
        if (iM62863g == 100) {
            C19687a0.a aVarM63103p2 = c19711cM57736h.m63103p(false);
            Intrinsics.checkNotNull(aVarM63103p2);
            if (z11) {
                c19711cM57736h.m63105r();
            }
            c19687a0M62873c = aVarM63103p2.m62888r(c19770yM57738j).m62879i(c19711cM57736h.m63095h().m63068u()).m62889s(jCurrentTimeMillis).m62887q(System.currentTimeMillis()).m62873c();
            iM62863g = c19687a0M62873c.m62863g();
        }
        c19711cM57736h.m63104q(c19687a0M62873c);
        C19687a0 c19687a0M62873c2 = (this.f52592a && iM62863g == 101) ? c19687a0M62873c.m62852E().m62872b(AbstractC15098b.f44677c).m62873c() : c19687a0M62873c.m62852E().m62872b(c19711cM57736h.m63102o(c19687a0M62873c)).m62873c();
        if (StringsKt.equals("close", c19687a0M62873c2.m62857S().m63658d("Connection"), true) || StringsKt.equals("close", C19687a0.m62850k(c19687a0M62873c2, "Connection", null, 2, null), true)) {
            c19711cM57736h.m63100m();
        }
        if (iM62863g == 204 || iM62863g == 205) {
            AbstractC19689b0 abstractC19689b0M62859a = c19687a0M62873c2.m62859a();
            if ((abstractC19689b0M62859a != null ? abstractC19689b0M62859a.mo29879g() : -1L) > 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("HTTP ");
                sb2.append(iM62863g);
                sb2.append(" had non-zero Content-Length: ");
                AbstractC19689b0 abstractC19689b0M62859a2 = c19687a0M62873c2.m62859a();
                sb2.append(abstractC19689b0M62859a2 != null ? Long.valueOf(abstractC19689b0M62859a2.mo29879g()) : null);
                throw new ProtocolException(sb2.toString());
            }
        }
        return c19687a0M62873c2;
    }
}
