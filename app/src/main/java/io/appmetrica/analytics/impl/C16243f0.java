package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.f0 */
/* loaded from: classes6.dex */
public final class C16243f0 {

    /* renamed from: a */
    public final HashMap f47637a = new HashMap();

    /* renamed from: a */
    public final synchronized C16218e0 m54779a(C16173c5 c16173c5, C16408lf c16408lf, C16582se c16582se) {
        C16218e0 c16218e0;
        c16218e0 = (C16218e0) this.f47637a.get(c16173c5.toString());
        if (c16218e0 == null) {
            C16193d0 c16193d0M55382d = c16582se.m55382d();
            c16218e0 = new C16218e0(c16193d0M55382d.f47497a, c16193d0M55382d.f47498b, new C15505Ak(c16408lf, "[App Environment]"));
            this.f47637a.put(c16173c5.toString(), c16218e0);
        }
        return c16218e0;
    }

    /* renamed from: a */
    public final synchronized void m54780a(C16193d0 c16193d0, C16582se c16582se) {
        c16582se.m55378a(c16193d0).m55441b();
    }
}
