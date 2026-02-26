package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: com.my.tracker.obfuscated.t0 */
/* loaded from: classes.dex */
public final class C12720t0 {
    /* renamed from: a */
    public static <T> T m46425a(Context context, String str, Class<T> cls) {
        try {
            return cls.cast(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str));
        } catch (Throwable th2) {
            C12728v0.m46440a("SystemUtils: exception when access to application info with key - " + str, th2);
            return null;
        }
    }

    /* renamed from: a */
    public static String m46426a(String str) {
        String str2;
        try {
            str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (Throwable th2) {
            C12728v0.m46440a("SystemUtils: error occurred when getting value for property - " + str, th2);
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        C12728v0.m46439a("SystemUtils: value in system properties is null for " + str);
        return null;
    }
}
