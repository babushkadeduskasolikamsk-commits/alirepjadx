package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.Mb */
/* loaded from: classes6.dex */
public abstract class AbstractC15793Mb {

    /* renamed from: a */
    public static final HashMap f46502a = new HashMap();

    /* renamed from: b */
    public static final Object f46503b = new Object();

    /* renamed from: a */
    public static C16408lf m54012a(String str) {
        C16408lf c16408lf;
        if (TextUtils.isEmpty(str)) {
            return C16408lf.f48101e;
        }
        HashMap map = f46502a;
        C16408lf c16408lf2 = (C16408lf) map.get(str);
        if (c16408lf2 != null) {
            return c16408lf2;
        }
        synchronized (f46503b) {
            try {
                c16408lf = (C16408lf) map.get(str);
                if (c16408lf == null) {
                    c16408lf = new C16408lf(str);
                    map.put(str, c16408lf);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c16408lf;
    }

    /* renamed from: a */
    public static C16408lf m54011a() {
        return C16408lf.f48101e;
    }
}
