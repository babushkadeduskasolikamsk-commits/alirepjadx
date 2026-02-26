package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.android.gms.internal.measurement.j1 */
/* loaded from: classes.dex */
public abstract class AbstractC9364j1 {

    /* renamed from: a */
    public static final ThreadLocal f29124a = new C9348i1();

    /* renamed from: a */
    public static SharedPreferences m35039a(Context context, String str, int i11, AbstractC9280e1 abstractC9280e1) {
        AbstractC9614y0.m36170a();
        SharedPreferencesC9331h1 sharedPreferencesC9331h1 = str.equals("") ? new SharedPreferencesC9331h1() : null;
        if (sharedPreferencesC9331h1 != null) {
            return sharedPreferencesC9331h1;
        }
        ThreadLocal threadLocal = f29124a;
        AbstractC11267o.m40603d(((Boolean) threadLocal.get()).booleanValue());
        threadLocal.set(Boolean.FALSE);
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            threadLocal.set(Boolean.TRUE);
            return sharedPreferences;
        } catch (Throwable th2) {
            f29124a.set(Boolean.TRUE);
            throw th2;
        }
    }
}
