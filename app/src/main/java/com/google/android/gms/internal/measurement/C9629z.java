package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.z */
/* loaded from: classes5.dex */
public final class C9629z {

    /* renamed from: a */
    public final Map f29477a = new HashMap();

    /* renamed from: b */
    public final C9414m0 f29478b = new C9414m0();

    public C9629z() {
        m36229a(new C9597x());
        m36229a(new C9211a0());
        m36229a(new C9228b0());
        m36229a(new C9296f0());
        m36229a(new C9380k0());
        m36229a(new C9397l0());
        m36229a(new C9431n0());
    }

    /* renamed from: a */
    public final void m36229a(AbstractC9613y abstractC9613y) {
        Iterator it = abstractC9613y.f29458a.iterator();
        while (it.hasNext()) {
            this.f29477a.put(((zzbk) it.next()).zzb().toString(), abstractC9613y);
        }
    }

    /* renamed from: b */
    public final InterfaceC9498r m36230b(C9486q4 c9486q4, InterfaceC9498r interfaceC9498r) {
        AbstractC9504r5.m35522l(c9486q4);
        if (!(interfaceC9498r instanceof C9515s)) {
            return interfaceC9498r;
        }
        C9515s c9515s = (C9515s) interfaceC9498r;
        ArrayList arrayListM35538b = c9515s.m35538b();
        String strM35537a = c9515s.m35537a();
        Map map = this.f29477a;
        return (map.containsKey(strM35537a) ? (AbstractC9613y) map.get(strM35537a) : this.f29478b).mo34703a(strM35537a, c9486q4, arrayListM35538b);
    }
}
