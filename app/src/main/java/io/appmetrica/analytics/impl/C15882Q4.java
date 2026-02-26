package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Q4 */
/* loaded from: classes6.dex */
public final class C15882Q4 {

    /* renamed from: a */
    public final C16554rb f46729a;

    public C15882Q4() {
        this(C16278ga.m54855h().m54864i());
    }

    /* renamed from: a */
    public static C16001V4 m54140a(C15834O4 c15834o4) {
        return new C16001V4(new C15953T4(c15834o4), c15834o4);
    }

    public C15882Q4(C16554rb c16554rb) {
        this.f46729a = c16554rb;
    }

    /* renamed from: a */
    public final C16590sm m54141a(C15834O4 c15834o4, C15803Ml c15803Ml) {
        C16590sm c16590sm = new C16590sm(c15834o4, new C16309hg(c15803Ml));
        C16554rb c16554rb = this.f46729a;
        synchronized (c16554rb) {
            c16554rb.f48473c.add(c16590sm);
        }
        return c16590sm;
    }
}
