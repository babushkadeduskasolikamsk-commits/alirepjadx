package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.os.Build;

/* renamed from: com.my.tracker.obfuscated.i0 */
/* loaded from: classes.dex */
public final class C12676i0 {

    /* renamed from: a */
    public static final boolean f38016a;

    /* renamed from: b */
    public static final boolean f38017b;

    static {
        int i11 = Build.VERSION.SDK_INT;
        boolean z11 = false;
        f38016a = i11 <= 30;
        if (i11 <= 30 && !Build.MODEL.equals("Pixel 5")) {
            z11 = true;
        }
        f38017b = z11;
    }

    /* renamed from: a */
    public static boolean m46056a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return false;
        }
        String str = Build.MANUFACTURER;
        return "Xiaomi".equalsIgnoreCase(str) || "Meizu".equalsIgnoreCase(str);
    }

    /* renamed from: a */
    public static boolean m46057a(String str, Context context) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }
}
