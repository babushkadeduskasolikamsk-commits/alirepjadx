package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.qf */
/* loaded from: classes5.dex */
public final class C9497qf extends AbstractC9379k {

    /* renamed from: c */
    public final C9523s7 f29282c;

    /* renamed from: d */
    public final Map f29283d;

    public C9497qf(C9523s7 c9523s7) {
        super("require");
        this.f29283d = new HashMap();
        this.f29282c = c9523s7;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9379k
    /* renamed from: a */
    public final InterfaceC9498r mo34726a(C9486q4 c9486q4, List list) {
        InterfaceC9498r interfaceC9498r;
        AbstractC9504r5.m35511a("require", 1, list);
        String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c();
        Map map = this.f29283d;
        if (map.containsKey(strMo34914c)) {
            return (InterfaceC9498r) map.get(strMo34914c);
        }
        Map map2 = this.f29282c.f29316a;
        if (map2.containsKey(strMo34914c)) {
            try {
                interfaceC9498r = (InterfaceC9498r) ((Callable) map2.get(strMo34914c)).call();
            } catch (Exception unused) {
                throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(strMo34914c)));
            }
        } else {
            interfaceC9498r = InterfaceC9498r.f29284U;
        }
        if (interfaceC9498r instanceof AbstractC9379k) {
            this.f29283d.put(strMo34914c, (AbstractC9379k) interfaceC9498r);
        }
        return interfaceC9498r;
    }
}
