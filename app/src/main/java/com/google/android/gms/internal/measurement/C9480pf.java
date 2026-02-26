package com.google.android.gms.internal.measurement;

import com.alibaba.analytics.core.model.Log;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.pf */
/* loaded from: classes5.dex */
public final class C9480pf extends AbstractC9379k {

    /* renamed from: c */
    public final C9548tf f29266c;

    public C9480pf(C9548tf c9548tf) {
        super("internal.registerCallback");
        this.f29266c = c9548tf;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        AbstractC9504r5.m35511a(this.f29136a, 3, list);
        String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c();
        InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(1));
        if (!(interfaceC9498rM35420a instanceof C9481q)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(2));
        if (!(interfaceC9498rM35420a2 instanceof C9447o)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        C9447o c9447o = (C9447o) interfaceC9498rM35420a2;
        if (!c9447o.mo34921o("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f29266c.m35612a(strMo34914c, c9447o.mo34921o(Log.FIELD_NAME_PRIORITY) ? AbstractC9504r5.m35517g(c9447o.mo34913b(Log.FIELD_NAME_PRIORITY).mo34915d().doubleValue()) : 1000, (C9481q) interfaceC9498rM35420a, c9447o.mo34913b("type").mo34914c());
        return InterfaceC9498r.f29284U;
    }
}
