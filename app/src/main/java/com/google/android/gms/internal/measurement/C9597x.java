package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.x */
/* loaded from: classes5.dex */
public final class C9597x extends AbstractC9613y {
    public C9597x() {
        this.f29458a.add(zzbk.BITWISE_AND);
        this.f29458a.add(zzbk.BITWISE_LEFT_SHIFT);
        this.f29458a.add(zzbk.BITWISE_NOT);
        this.f29458a.add(zzbk.BITWISE_OR);
        this.f29458a.add(zzbk.BITWISE_RIGHT_SHIFT);
        this.f29458a.add(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f29458a.add(zzbk.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        zzbk zzbkVar = zzbk.ADD;
        switch (AbstractC9504r5.m35515e(str).ordinal()) {
            case 4:
                AbstractC9504r5.m35511a(zzbk.BITWISE_AND.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) & AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue())));
            case 5:
                AbstractC9504r5.m35511a(zzbk.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) << ((int) (AbstractC9504r5.m35518h(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()) & 31))));
            case 6:
                AbstractC9504r5.m35511a(zzbk.BITWISE_NOT.name(), 1, list);
                return new C9362j(Double.valueOf(~AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue())));
            case 7:
                AbstractC9504r5.m35511a(zzbk.BITWISE_OR.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) | AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue())));
            case 8:
                AbstractC9504r5.m35511a(zzbk.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) >> ((int) (AbstractC9504r5.m35518h(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()) & 31))));
            case 9:
                AbstractC9504r5.m35511a(zzbk.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35518h(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) >>> ((int) (AbstractC9504r5.m35518h(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue()) & 31))));
            case 10:
                AbstractC9504r5.m35511a(zzbk.BITWISE_XOR.name(), 2, list);
                return new C9362j(Double.valueOf(AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue()) ^ AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue())));
            default:
                return super.m36169b(str);
        }
    }
}
