package xf0;

import hh0.AbstractC15131a;
import rg0.InterfaceC20816a;

/* renamed from: xf0.b */
/* loaded from: classes6.dex */
public final class C22984b implements InterfaceC22983a {

    /* renamed from: a */
    public final InterfaceC20816a f68260a;

    public C22984b(InterfaceC20816a interfaceC20816a) {
        this.f68260a = interfaceC20816a;
    }

    @Override // xf0.InterfaceC22983a
    /* renamed from: a */
    public final long mo72841a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lMo50321e = this.f68260a.mo50321e("api_server_diff", null);
        return lMo50321e == null ? jCurrentTimeMillis : lMo50321e.longValue() + jCurrentTimeMillis;
    }

    @Override // xf0.InterfaceC22983a
    /* renamed from: b */
    public final long mo72843b() {
        return System.currentTimeMillis();
    }

    @Override // xf0.InterfaceC22983a
    /* renamed from: a */
    public final boolean mo72842a(Long l11, long j11, long j12) {
        if (l11 == null || l11.longValue() <= 0 || j11 <= 0 || j12 <= 0 || j12 <= j11) {
            return false;
        }
        long jLongValue = l11.longValue() - (((j12 - j11) / 2) + j11);
        this.f68260a.mo50317a("api_server_diff", jLongValue).commit();
        AbstractC15131a.m52855d("ru.mail.libverify.i0.b", "Difference with server time: %dms", Long.valueOf(jLongValue));
        return true;
    }
}
