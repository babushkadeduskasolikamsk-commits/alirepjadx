package kc0;

import hc0.AbstractC15098b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19689b0;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19721l;
import okhttp3.C19767v;
import okhttp3.C19770y;
import okhttp3.InterfaceC19723m;
import okhttp3.InterfaceC19766u;
import okio.AbstractC19818x;
import okio.C19811q;

/* renamed from: kc0.a */
/* loaded from: classes3.dex */
public final class C17730a implements InterfaceC19766u {

    /* renamed from: a */
    public final InterfaceC19723m f52591a;

    public C17730a(InterfaceC19723m cookieJar) {
        Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
        this.f52591a = cookieJar;
    }

    /* renamed from: a */
    public final String m57704a(List list) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            C19721l c19721l = (C19721l) obj;
            if (i11 > 0) {
                sb2.append("; ");
            }
            sb2.append(c19721l.m63194f());
            sb2.append('=');
            sb2.append(c19721l.m63197i());
            i11 = i12;
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        AbstractC19689b0 abstractC19689b0M62859a;
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        C19770y.a aVarM63663i = c19770yMo57731b.m63663i();
        AbstractC19771z abstractC19771zM63655a = c19770yMo57731b.m63655a();
        if (abstractC19771zM63655a != null) {
            C19767v c19767vContentType = abstractC19771zM63655a.contentType();
            if (c19767vContentType != null) {
                aVarM63663i.m63671e("Content-Type", c19767vContentType.toString());
            }
            long jContentLength = abstractC19771zM63655a.contentLength();
            if (jContentLength != -1) {
                aVarM63663i.m63671e("Content-Length", String.valueOf(jContentLength));
                aVarM63663i.m63675i("Transfer-Encoding");
            } else {
                aVarM63663i.m63671e("Transfer-Encoding", "chunked");
                aVarM63663i.m63675i("Content-Length");
            }
        }
        boolean z11 = false;
        if (c19770yMo57731b.m63658d("Host") == null) {
            aVarM63663i.m63671e("Host", AbstractC15098b.m52744P(c19770yMo57731b.m63666l(), false, 1, null));
        }
        if (c19770yMo57731b.m63658d("Connection") == null) {
            aVarM63663i.m63671e("Connection", "Keep-Alive");
        }
        if (c19770yMo57731b.m63658d("Accept-Encoding") == null && c19770yMo57731b.m63658d("Range") == null) {
            aVarM63663i.m63671e("Accept-Encoding", "gzip");
            z11 = true;
        }
        List listMo20240a = this.f52591a.mo20240a(c19770yMo57731b.m63666l());
        if (!listMo20240a.isEmpty()) {
            aVarM63663i.m63671e("Cookie", m57704a(listMo20240a));
        }
        if (c19770yMo57731b.m63658d("User-Agent") == null) {
            aVarM63663i.m63671e("User-Agent", "okhttp/4.9.1");
        }
        C19687a0 c19687a0Mo57730a = chain.mo57730a(aVarM63663i.m63668b());
        AbstractC17734e.m57721f(this.f52591a, c19770yMo57731b.m63666l(), c19687a0Mo57730a.m62868n());
        C19687a0.a aVarM62888r = c19687a0Mo57730a.m62852E().m62888r(c19770yMo57731b);
        if (z11 && StringsKt.equals("gzip", C19687a0.m62850k(c19687a0Mo57730a, "Content-Encoding", null, 2, null), true) && AbstractC17734e.m57717b(c19687a0Mo57730a) && (abstractC19689b0M62859a = c19687a0Mo57730a.m62859a()) != null) {
            C19811q c19811q = new C19811q(abstractC19689b0M62859a.mo29881j());
            aVarM62888r.m62881k(c19687a0Mo57730a.m62868n().m63266k().m63279j("Content-Encoding").m63279j("Content-Length").m63276g());
            aVarM62888r.m62872b(new C17737h(C19687a0.m62850k(c19687a0Mo57730a, "Content-Type", null, 2, null), -1L, AbstractC19818x.m64009d(c19811q)));
        }
        return aVarM62888r.m62873c();
    }
}
