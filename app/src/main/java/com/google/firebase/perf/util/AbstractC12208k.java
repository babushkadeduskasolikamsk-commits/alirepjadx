package com.google.firebase.perf.util;

import android.content.Context;
import android.content.pm.PackageManager;
import okhttp3.C19730t;
import w40.C22673a;

/* renamed from: com.google.firebase.perf.util.k */
/* loaded from: classes.dex */
public abstract class AbstractC12208k {

    /* renamed from: a */
    public static Boolean f36716a;

    /* renamed from: a */
    public static void m43887a(boolean z11, String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static boolean m43888b(Context context) {
        Boolean bool = f36716a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            f36716a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e11) {
            C22673a.m72213e().m72214a("No perf logcat meta data found " + e11.getMessage());
            return false;
        }
    }

    /* renamed from: c */
    public static int m43889c(long j11) {
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j11 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j11;
    }

    /* renamed from: d */
    public static String m43890d(String str) {
        C19730t c19730tM63291m = C19730t.m63291m(str);
        return c19730tM63291m != null ? c19730tM63291m.m63300k().m63315C("").m63330o("").m63334s(null).m63324i(null).toString() : str;
    }

    /* renamed from: e */
    public static String m43891e(String str, int i11) {
        int iLastIndexOf;
        if (str.length() <= i11) {
            return str;
        }
        if (str.charAt(i11) == '/') {
            return str.substring(0, i11);
        }
        C19730t c19730tM63291m = C19730t.m63291m(str);
        return c19730tM63291m == null ? str.substring(0, i11) : (c19730tM63291m.m63294d().lastIndexOf(47) < 0 || (iLastIndexOf = str.lastIndexOf(47, i11 + (-1))) < 0) ? str.substring(0, i11) : str.substring(0, iLastIndexOf);
    }
}
