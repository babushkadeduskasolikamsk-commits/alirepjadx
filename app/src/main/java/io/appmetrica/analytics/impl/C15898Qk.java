package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Qk */
/* loaded from: classes6.dex */
public final class C15898Qk {

    /* renamed from: a */
    public final C16328ia f46744a = new C16328ia();

    /* renamed from: b */
    public final HashMap f46745b = new HashMap();

    /* renamed from: c */
    public C16539ql f46746c = null;

    /* renamed from: d */
    public final C15850Ok f46747d = new C15850Ok(this);

    /* renamed from: a */
    public static final C15898Qk m54157a() {
        return AbstractC15874Pk.f46691a;
    }

    /* renamed from: a */
    public final C15803Ml m54158a(Context context, C16173c5 c16173c5, C16339il c16339il) {
        C15803Ml c15803Ml = (C15803Ml) this.f46745b.get(c16173c5.f47412a);
        boolean z11 = true;
        if (c15803Ml == null) {
            synchronized (this.f46745b) {
                try {
                    c15803Ml = (C15803Ml) this.f46745b.get(c16173c5.f47412a);
                    if (c15803Ml == null) {
                        c15803Ml = new C15803Ml(context, c16173c5.f47412a, c16339il, this.f46747d);
                        this.f46745b.put(c16173c5.f47412a, c15803Ml);
                        z11 = false;
                    }
                } finally {
                }
            }
        }
        if (z11) {
            c15803Ml.m54061a(c16339il);
        }
        return c15803Ml;
    }

    /* renamed from: a */
    public final void m54159a(C16173c5 c16173c5, InterfaceC16113Zk interfaceC16113Zk) {
        synchronized (this.f46745b) {
            try {
                this.f46744a.m54956a(c16173c5.f47412a, interfaceC16113Zk);
                C16539ql c16539ql = this.f46746c;
                if (c16539ql != null) {
                    interfaceC16113Zk.mo53887a(c16539ql);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
