package androidx.camera.core;

import android.os.Build;
import android.util.Log;

/* renamed from: androidx.camera.core.c1 */
/* loaded from: classes3.dex */
public abstract class AbstractC0967c1 {

    /* renamed from: a */
    public static int f3463a = 3;

    /* renamed from: a */
    public static void m3806a(String str, String str2) {
        m3812g(m3816k(str), 3);
    }

    /* renamed from: b */
    public static void m3807b(String str, String str2, Throwable th2) {
        m3812g(m3816k(str), 3);
    }

    /* renamed from: c */
    public static void m3808c(String str, String str2) {
        String strM3816k = m3816k(str);
        if (m3812g(strM3816k, 6)) {
            Log.e(strM3816k, str2);
        }
    }

    /* renamed from: d */
    public static void m3809d(String str, String str2, Throwable th2) {
        String strM3816k = m3816k(str);
        if (m3812g(strM3816k, 6)) {
            Log.e(strM3816k, str2, th2);
        }
    }

    /* renamed from: e */
    public static void m3810e(String str, String str2) {
        m3812g(m3816k(str), 4);
    }

    /* renamed from: f */
    public static boolean m3811f(String str) {
        return m3812g(m3816k(str), 3);
    }

    /* renamed from: g */
    public static boolean m3812g(String str, int i11) {
        return f3463a <= i11 || Log.isLoggable(str, i11);
    }

    /* renamed from: h */
    public static boolean m3813h(String str) {
        return m3812g(m3816k(str), 2);
    }

    /* renamed from: i */
    public static void m3814i() {
        f3463a = 3;
    }

    /* renamed from: j */
    public static void m3815j(int i11) {
        f3463a = i11;
    }

    /* renamed from: k */
    public static String m3816k(String str) {
        return (Build.VERSION.SDK_INT > 25 || 23 >= str.length()) ? str : str.substring(0, 23);
    }

    /* renamed from: l */
    public static void m3817l(String str, String str2) {
        m3812g(m3816k(str), 5);
    }

    /* renamed from: m */
    public static void m3818m(String str, String str2, Throwable th2) {
        m3812g(m3816k(str), 5);
    }
}
