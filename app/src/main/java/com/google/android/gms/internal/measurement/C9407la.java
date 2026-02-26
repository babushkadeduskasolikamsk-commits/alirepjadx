package com.google.android.gms.internal.measurement;

import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.la */
/* loaded from: classes5.dex */
public final class C9407la extends AbstractC9379k {

    /* renamed from: c */
    public final /* synthetic */ InterfaceC9223ac f29163c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9407la(C9222ab c9222ab, String str, InterfaceC9223ac interfaceC9223ac) {
        super("getValue");
        this.f29163c = interfaceC9223ac;
        Objects.requireNonNull(c9222ab);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        AbstractC9504r5.m35511a("getValue", 2, list);
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(0));
        InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(1));
        String strMo34727a = this.f29163c.mo34727a(interfaceC9498rM35420a.mo34914c());
        return strMo34727a != null ? new C9565v(strMo34727a) : interfaceC9498rM35420a2;
    }
}
