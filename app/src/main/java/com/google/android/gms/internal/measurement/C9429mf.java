package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.mf */
/* loaded from: classes5.dex */
public final class C9429mf extends AbstractC9379k {

    /* renamed from: c */
    public final boolean f29188c;

    /* renamed from: d */
    public final boolean f29189d;

    /* renamed from: e */
    public final /* synthetic */ C9446nf f29190e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9429mf(C9446nf c9446nf, boolean z11, boolean z12) {
        super("log");
        Objects.requireNonNull(c9446nf);
        this.f29190e = c9446nf;
        this.f29188c = z11;
        this.f29189d = z12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        AbstractC9504r5.m35512b("log", 1, list);
        if (list.size() == 1) {
            this.f29190e.m35268h().mo36228a(3, c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c(), Collections.EMPTY_LIST, this.f29188c, this.f29189d);
            return InterfaceC9498r.f29284U;
        }
        int iM35517g = AbstractC9504r5.m35517g(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34915d().doubleValue());
        int i11 = iM35517g != 2 ? iM35517g != 3 ? iM35517g != 5 ? iM35517g != 6 ? 3 : 2 : 5 : 1 : 4;
        String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(1)).mo34914c();
        if (list.size() == 2) {
            this.f29190e.m35268h().mo36228a(i11, strMo34914c, Collections.EMPTY_LIST, this.f29188c, this.f29189d);
            return InterfaceC9498r.f29284U;
        }
        ArrayList arrayList = new ArrayList();
        for (int i12 = 2; i12 < Math.min(list.size(), 5); i12++) {
            arrayList.add(c9486q4.m35420a((InterfaceC9498r) list.get(i12)).mo34914c());
        }
        this.f29190e.m35268h().mo36228a(i11, strMo34914c, arrayList, this.f29188c, this.f29189d);
        return InterfaceC9498r.f29284U;
    }
}
