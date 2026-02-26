package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.PackageInfo;

/* renamed from: com.my.tracker.obfuscated.h */
/* loaded from: classes.dex */
public abstract class AbstractC12670h {
    /* renamed from: a */
    public static PackageInfo m46051a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (Throwable th2) {
            C12728v0.m46443b("InstallHandler: unable to read app version from package manager: " + th2);
            return null;
        }
    }

    /* renamed from: b */
    public static String m46052b(Context context) {
        try {
            return context.getPackageManager().getInstallerPackageName(context.getPackageName());
        } catch (Throwable th2) {
            C12728v0.m46440a("ReferrerHandler: cannot retrieve \"installer\", exception", th2);
            return null;
        }
    }
}
