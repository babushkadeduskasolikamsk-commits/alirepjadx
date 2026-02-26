package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Nh */
/* loaded from: classes6.dex */
public final class C15823Nh {

    /* renamed from: a */
    public final HashMap f46603a = new HashMap();

    /* renamed from: b */
    public final C16568s0 f46604b;

    /* renamed from: c */
    public final ICommonExecutor f46605c;

    public C15823Nh(ICommonExecutor iCommonExecutor, C16568s0 c16568s0) {
        this.f46605c = iCommonExecutor;
        this.f46604b = c16568s0;
    }

    /* renamed from: a */
    public static C15823Nh m54108a() {
        return AbstractC15799Mh.f46542a;
    }

    /* renamed from: a */
    public final C15627Fh m54109a(Context context, String str) {
        C15627Fh c15627Fh;
        C15627Fh c15627Fh2 = (C15627Fh) this.f46603a.get(str);
        if (c15627Fh2 != null) {
            return c15627Fh2;
        }
        synchronized (this.f46603a) {
            try {
                c15627Fh = (C15627Fh) this.f46603a.get(str);
                if (c15627Fh == null) {
                    this.f46604b.getClass();
                    if (C16543r0.f48449f == null) {
                        this.f46605c.execute(new RunnableC15775Lh(this, context));
                    }
                    c15627Fh = new C15627Fh(this.f46605c, context.getApplicationContext(), str, new C16568s0());
                    this.f46603a.put(str, c15627Fh);
                    c15627Fh.m53808c(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c15627Fh;
    }
}
