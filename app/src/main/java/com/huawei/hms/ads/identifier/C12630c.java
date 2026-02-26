package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* renamed from: com.huawei.hms.ads.identifier.c */
/* loaded from: classes.dex */
public class C12630c {
    /* renamed from: a */
    public static String m45838a(Context context) {
        return m45839a(context, "com.huawei.hwid") ? "com.huawei.hwid" : m45839a(context, "com.huawei.hms") ? "com.huawei.hms" : m45839a(context, "com.huawei.hwid.tv") ? "com.huawei.hwid.tv" : "com.huawei.hwid";
    }

    /* renamed from: b */
    public static PackageInfo m45840b(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    return packageManager.getPackageInfo(str, 128);
                }
            } catch (PackageManager.NameNotFoundException | Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static boolean m45839a(Context context, String str) {
        return m45840b(context, str) != null;
    }
}
