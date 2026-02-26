package p233fz;

import android.os.Build;
import android.util.Log;

/* renamed from: fz.a */
/* loaded from: classes.dex */
public abstract class AbstractC14656a {
    /* renamed from: a */
    public static String m51650a(String str, String str2) {
        String str3 = str + str2;
        return str3.length() > 23 ? str3.substring(0, 23) : str3;
    }

    /* renamed from: b */
    public static void m51651b(String str, String str2, Object obj) {
        if (Log.isLoggable(m51654e(str), 3)) {
            String.format(str2, obj);
        }
    }

    /* renamed from: c */
    public static void m51652c(String str, String str2, Object... objArr) {
        if (Log.isLoggable(m51654e(str), 3)) {
            String.format(str2, objArr);
        }
    }

    /* renamed from: d */
    public static void m51653d(String str, String str2, Throwable th2) {
        String strM51654e = m51654e(str);
        if (Log.isLoggable(strM51654e, 6)) {
            Log.e(strM51654e, str2, th2);
        }
    }

    /* renamed from: e */
    public static String m51654e(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return m51650a("TRuntime.", str);
        }
        return "TRuntime." + str;
    }

    /* renamed from: f */
    public static void m51655f(String str, String str2, Object obj) {
        if (Log.isLoggable(m51654e(str), 4)) {
            String.format(str2, obj);
        }
    }

    /* renamed from: g */
    public static void m51656g(String str, String str2, Object obj) {
        if (Log.isLoggable(m51654e(str), 5)) {
            String.format(str2, obj);
        }
    }
}
