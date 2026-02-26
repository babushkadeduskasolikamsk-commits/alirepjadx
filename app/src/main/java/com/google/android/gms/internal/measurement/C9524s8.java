package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.s8 */
/* loaded from: classes5.dex */
public final class C9524s8 extends AbstractC9379k {

    /* renamed from: c */
    public final C9244c f29317c;

    public C9524s8(C9244c c9244c) {
        super("internal.eventLogger");
        this.f29317c = c9244c;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        AbstractC9504r5.m35511a(this.f29136a, 3, list);
        String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c();
        long jM35519i = (long) AbstractC9504r5.m35519i(c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34915d().doubleValue());
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(2));
        this.f29317c.m34796e(strMo34914c, jM35519i, interfaceC9498rM35420a instanceof C9447o ? AbstractC9504r5.m35521k((C9447o) interfaceC9498rM35420a) : new HashMap());
        return InterfaceC9498r.f29284U;
    }
}
