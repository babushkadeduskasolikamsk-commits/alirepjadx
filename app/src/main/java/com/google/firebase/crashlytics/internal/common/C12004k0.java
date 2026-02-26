package com.google.firebase.crashlytics.internal.common;

import android.content.Context;

/* renamed from: com.google.firebase.crashlytics.internal.common.k0 */
/* loaded from: classes.dex */
public class C12004k0 {

    /* renamed from: a */
    public String f36268a;

    /* renamed from: b */
    public static String m43244b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? "" : installerPackageName;
    }

    /* renamed from: a */
    public synchronized String m43245a(Context context) {
        try {
            if (this.f36268a == null) {
                this.f36268a = m43244b(context);
            }
        } finally {
        }
        return "".equals(this.f36268a) ? null : this.f36268a;
    }
}
