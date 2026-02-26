package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.Zc */
/* loaded from: classes6.dex */
public abstract class AbstractC16105Zc {

    /* renamed from: a */
    public static C16602t9 f47248a;

    /* renamed from: a */
    public static final synchronized C16602t9 m54530a(Context context) {
        C16602t9 c16602t9;
        c16602t9 = f47248a;
        if (c16602t9 == null) {
            c16602t9 = new C16602t9(context, "uuid.dat");
            f47248a = c16602t9;
        }
        return c16602t9;
    }
}
