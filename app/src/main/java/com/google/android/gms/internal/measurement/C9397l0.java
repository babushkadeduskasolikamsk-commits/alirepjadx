package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.l0 */
/* loaded from: classes5.dex */
public final class C9397l0 extends AbstractC9613y {
    public C9397l0() {
        this.f29458a.add(zzbk.ADD);
        this.f29458a.add(zzbk.DIVIDE);
        this.f29458a.add(zzbk.MODULUS);
        this.f29458a.add(zzbk.MULTIPLY);
        this.f29458a.add(zzbk.NEGATE);
        this.f29458a.add(zzbk.POST_DECREMENT);
        this.f29458a.add(zzbk.POST_INCREMENT);
        this.f29458a.add(zzbk.PRE_DECREMENT);
        this.f29458a.add(zzbk.PRE_INCREMENT);
        this.f29458a.add(zzbk.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        if (iOrdinal == 0) {
            AbstractC9504r5.m35511a(zzbk.ADD.name(), 2, list);
            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
            if (!(interfaceC9498rM35420a instanceof InterfaceC9430n) && !(interfaceC9498rM35420a instanceof C9565v) && !(interfaceC9498rM35420a2 instanceof InterfaceC9430n) && !(interfaceC9498rM35420a2 instanceof C9565v)) {
                return new C9362j(Double.valueOf(interfaceC9498rM35420a.mo34915d().doubleValue() + interfaceC9498rM35420a2.mo34915d().doubleValue()));
            }
            return new C9565v(String.valueOf(interfaceC9498rM35420a.mo34914c()).concat(String.valueOf(interfaceC9498rM35420a2.mo34914c())));
        }
        if (iOrdinal == 21) {
            AbstractC9504r5.m35511a(zzbk.DIVIDE.name(), 2, list);
            return new C9362j(Double.valueOf(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue() / c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()));
        }
        if (iOrdinal == 59) {
            AbstractC9504r5.m35511a(zzbk.SUBTRACT.name(), 2, list);
            return new C9362j(Double.valueOf(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue() + new C9362j(Double.valueOf(-c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue())).mo34915d().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            AbstractC9504r5.m35511a(str, 2, list);
            InterfaceC9498r interfaceC9498rM35420a3 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            c9486q4.m35420a((InterfaceC9498r) list.get(1));
            return interfaceC9498rM35420a3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            AbstractC9504r5.m35511a(str, 1, list);
            return c9486q4.m35420a((InterfaceC9498r) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                AbstractC9504r5.m35511a(zzbk.MODULUS.name(), 2, list);
                return new C9362j(Double.valueOf(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue() % c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()));
            case 45:
                AbstractC9504r5.m35511a(zzbk.MULTIPLY.name(), 2, list);
                return new C9362j(Double.valueOf(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue() * c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()));
            case 46:
                AbstractC9504r5.m35511a(zzbk.NEGATE.name(), 1, list);
                return new C9362j(Double.valueOf(-c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()));
            default:
                return super.m36169b(str);
        }
    }
}
