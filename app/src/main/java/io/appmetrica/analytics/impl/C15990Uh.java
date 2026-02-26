package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfiguration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.Uh */
/* loaded from: classes6.dex */
public final class C15990Uh {

    /* renamed from: a */
    public final C16025W4 f46936a;

    /* renamed from: b */
    public final C15923Rm f46937b;

    /* renamed from: c */
    public final C16014Vh f46938c;

    /* renamed from: d */
    public final C16318i0 f46939d;

    /* renamed from: e */
    public InterfaceC16089Yk f46940e;

    /* renamed from: f */
    public final C16587sj f46941f;

    public C15990Uh(C16318i0 c16318i0, C15923Rm c15923Rm, C16025W4 c16025w4, C16587sj c16587sj) {
        this(c16318i0, c15923Rm, c16025w4, c16587sj, new C16014Vh(c16318i0, c16587sj));
    }

    /* renamed from: a */
    public final void m54323a(C16061Xg c16061Xg) {
        C16285gh c16285gh = c16061Xg.f47095e;
        InterfaceC16089Yk interfaceC16089Yk = this.f46940e;
        if (interfaceC16089Yk != null) {
            c16285gh.f47799b.setUuid(((C16065Xk) interfaceC16089Yk).m54473g());
        } else {
            c16285gh.getClass();
        }
        this.f46938c.m54353a(c16061Xg);
    }

    /* renamed from: b */
    public final void m54328b(String str) {
        C16035We c16035We = this.f46936a.f47798a;
        synchronized (c16035We) {
            c16035We.f47023a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
        }
    }

    public C15990Uh(C16318i0 c16318i0, C15923Rm c15923Rm, C16025W4 c16025w4, C16587sj c16587sj, C16014Vh c16014Vh) {
        this.f46939d = c16318i0;
        this.f46936a = c16025w4;
        this.f46937b = c15923Rm;
        this.f46941f = c16587sj;
        this.f46938c = c16014Vh;
    }

    /* renamed from: a */
    public final void m54324a(C16065Xk c16065Xk) {
        this.f46940e = c16065Xk;
        this.f46936a.f47799b.setUuid(c16065Xk.m54473g());
    }

    /* renamed from: a */
    public final void m54322a(C15954T5 c15954t5, C16285gh c16285gh, int i11, Map map) {
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        this.f46939d.m54945b();
        if (!AbstractC16391kn.m55075a(map)) {
            c15954t5.setValue(AbstractC16055Xa.m54437b(map));
            m54321a(c15954t5, c16285gh);
        }
        m54323a(new C16061Xg(c15954t5, false, i11, null, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f)));
    }

    /* renamed from: a */
    public static C15954T5 m54321a(C15954T5 c15954t5, C16285gh c16285gh) {
        if (AbstractC16577s9.f48544a.contains(Integer.valueOf(c15954t5.f46870d))) {
            c15954t5.f46869c = c16285gh.m54888d();
        }
        return c15954t5;
    }

    /* renamed from: a */
    public final void m54327a(List list) {
        C16035We c16035We = this.f46936a.f47798a;
        synchronized (c16035We) {
            c16035We.f47023a.put("PROCESS_CFG_CUSTOM_HOSTS", AbstractC16055Xa.m54436b(list));
        }
    }

    /* renamed from: a */
    public final void m54326a(HashMap map) {
        C16035We c16035We = this.f46936a.f47798a;
        synchronized (c16035We) {
            c16035We.f47023a.put("PROCESS_CFG_CLIDS", AbstractC16055Xa.m54437b(map));
        }
    }

    /* renamed from: a */
    public final void m54325a(String str) {
        C16035We c16035We = this.f46936a.f47798a;
        synchronized (c16035We) {
            c16035We.f47023a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
        }
    }
}
