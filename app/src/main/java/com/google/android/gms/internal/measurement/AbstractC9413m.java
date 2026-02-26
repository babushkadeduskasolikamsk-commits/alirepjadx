package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.m */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC9413m {
    /* renamed from: a */
    public static InterfaceC9498r m35151a(InterfaceC9430n interfaceC9430n, InterfaceC9498r interfaceC9498r, C9486q4 c9486q4, List list) {
        if (interfaceC9430n.mo34921o(interfaceC9498r.mo34914c())) {
            InterfaceC9498r interfaceC9498rMo34913b = interfaceC9430n.mo34913b(interfaceC9498r.mo34914c());
            if (interfaceC9498rMo34913b instanceof AbstractC9379k) {
                return ((AbstractC9379k) interfaceC9498rMo34913b).mo34726a(c9486q4, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", interfaceC9498r.mo34914c()));
        }
        if (!"hasOwnProperty".equals(interfaceC9498r.mo34914c())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", interfaceC9498r.mo34914c()));
        }
        AbstractC9504r5.m35511a("hasOwnProperty", 1, list);
        return interfaceC9430n.mo34921o(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c()) ? InterfaceC9498r.f29289f0 : InterfaceC9498r.f29290g0;
    }

    /* renamed from: b */
    public static Iterator m35152b(Map map) {
        return new C9396l(map.keySet().iterator());
    }
}
