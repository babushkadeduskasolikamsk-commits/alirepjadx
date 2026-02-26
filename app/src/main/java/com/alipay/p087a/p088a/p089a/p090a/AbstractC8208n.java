package com.alipay.p087a.p088a.p089a.p090a;

import android.content.Context;
import android.util.Log;

/* renamed from: com.alipay.a.a.a.a.n */
/* loaded from: classes4.dex */
public abstract class AbstractC8208n {

    /* renamed from: a */
    public static Boolean f25300a;

    /* renamed from: a */
    public static final boolean m30930a(Context context) {
        Boolean bool = f25300a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            boolean z11 = (context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).flags & 2) != 0;
            f25300a = Boolean.valueOf(z11);
            return z11;
        } catch (Exception e11) {
            Log.e("MiscUtils", "", e11);
            return false;
        }
    }
}
