package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.f0 */
/* loaded from: classes5.dex */
public final class C9296f0 extends AbstractC9613y {
    public C9296f0() {
        this.f29458a.add(zzbk.AND);
        this.f29458a.add(zzbk.NOT);
        this.f29458a.add(zzbk.OR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9613y
    /* renamed from: a */
    public final InterfaceC9498r mo34703a(String str, C9486q4 c9486q4, List list) {
        zzbk zzbkVar = zzbk.ADD;
        int iOrdinal = AbstractC9504r5.m35515e(str).ordinal();
        if (iOrdinal == 1) {
            AbstractC9504r5.m35511a(zzbk.AND.name(), 2, list);
            InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
            return interfaceC9498rM35420a.mo34916e().booleanValue() ? c9486q4.m35420a((InterfaceC9498r) list.get(1)) : interfaceC9498rM35420a;
        }
        if (iOrdinal == 47) {
            AbstractC9504r5.m35511a(zzbk.NOT.name(), 1, list);
            return new C9312g(Boolean.valueOf(!c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34916e().booleanValue()));
        }
        if (iOrdinal != 50) {
            return super.m36169b(str);
        }
        AbstractC9504r5.m35511a(zzbk.OR.name(), 2, list);
        InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        return !interfaceC9498rM35420a2.mo34916e().booleanValue() ? c9486q4.m35420a((InterfaceC9498r) list.get(1)) : interfaceC9498rM35420a2;
    }
}
