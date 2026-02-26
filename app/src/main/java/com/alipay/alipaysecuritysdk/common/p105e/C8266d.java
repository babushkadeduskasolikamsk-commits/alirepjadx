package com.alipay.alipaysecuritysdk.common.p105e;

import android.content.Context;

/* renamed from: com.alipay.alipaysecuritysdk.common.e.d */
/* loaded from: classes.dex */
public final class C8266d {
    /* renamed from: a */
    public static boolean m31126a(Context context, String str) {
        return !m31127b(context, str);
    }

    /* renamed from: b */
    public static boolean m31127b(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
