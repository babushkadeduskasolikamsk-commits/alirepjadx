package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.q9 */
/* loaded from: classes5.dex */
public final class C9491q9 extends C9447o {

    /* renamed from: b */
    public final C9244c f29279b;

    public C9491q9(C9244c c9244c) {
        this.f29279b = c9244c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.measurement.C9447o, com.google.android.gms.internal.measurement.InterfaceC9498r
    /* renamed from: l */
    public final InterfaceC9498r mo34920l(String str, C9486q4 c9486q4, List list) {
        switch (str.hashCode()) {
            case 21624207:
                if (str.equals("getEventName")) {
                    AbstractC9504r5.m35511a("getEventName", 0, list);
                    return new C9565v(this.f29279b.m34794c().m34732b());
                }
                break;
            case 45521504:
                if (str.equals("getTimestamp")) {
                    AbstractC9504r5.m35511a("getTimestamp", 0, list);
                    return new C9362j(Double.valueOf(this.f29279b.m34794c().m34731a()));
                }
                break;
            case 146575578:
                if (str.equals("getParamValue")) {
                    AbstractC9504r5.m35511a("getParamValue", 1, list);
                    return AbstractC9522s6.m35581a(this.f29279b.m34794c().m34735e(c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c()));
                }
                break;
            case 700587132:
                if (str.equals("getParams")) {
                    AbstractC9504r5.m35511a("getParams", 0, list);
                    Map mapM34736f = this.f29279b.m34794c().m34736f();
                    C9447o c9447o = new C9447o();
                    for (String str2 : mapM34736f.keySet()) {
                        c9447o.mo34918i(str2, AbstractC9522s6.m35581a(mapM34736f.get(str2)));
                    }
                    return c9447o;
                }
                break;
            case 920706790:
                if (str.equals("setParamValue")) {
                    AbstractC9504r5.m35511a("setParamValue", 2, list);
                    String strMo34914c = c9486q4.m35420a((InterfaceC9498r) list.get(0)).mo34914c();
                    InterfaceC9498r interfaceC9498rM35420a = c9486q4.m35420a((InterfaceC9498r) list.get(1));
                    this.f29279b.m34794c().m34734d(strMo34914c, AbstractC9504r5.m35520j(interfaceC9498rM35420a));
                    return interfaceC9498rM35420a;
                }
                break;
            case 1570616835:
                if (str.equals("setEventName")) {
                    AbstractC9504r5.m35511a("setEventName", 1, list);
                    InterfaceC9498r interfaceC9498rM35420a2 = c9486q4.m35420a((InterfaceC9498r) list.get(0));
                    if (InterfaceC9498r.f29284U.equals(interfaceC9498rM35420a2) || InterfaceC9498r.f29285a0.equals(interfaceC9498rM35420a2)) {
                        throw new IllegalArgumentException("Illegal event name");
                    }
                    this.f29279b.m34794c().m34733c(interfaceC9498rM35420a2.mo34914c());
                    return new C9565v(interfaceC9498rM35420a2.mo34914c());
                }
                break;
        }
        return super.mo34920l(str, c9486q4, list);
    }
}
