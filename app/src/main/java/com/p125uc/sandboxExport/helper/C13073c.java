package com.p125uc.sandboxExport.helper;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: com.uc.sandboxExport.helper.c */
/* loaded from: classes5.dex */
public final class C13073c {

    /* renamed from: com.uc.sandboxExport.helper.c$a */
    public static class a {

        /* renamed from: a */
        private static Method f38776a;

        static {
            try {
                f38776a = Class.forName("android.util.Log").getDeclaredMethod("println", Integer.TYPE, String.class, String.class);
            } catch (Throwable unused) {
            }
        }

        /* renamed from: a */
        public static void m46838a(int i11, String str, String str2) {
            Method method = f38776a;
            if (method != null) {
                try {
                    method.invoke(null, Integer.valueOf(i11), str, str2);
                    return;
                } catch (Throwable unused) {
                    f38776a = null;
                }
            }
            Log.println(i11, str, str2);
        }
    }

    /* renamed from: a */
    public static String m46831a(String str, Object... objArr) {
        if (objArr == null) {
            return str;
        }
        try {
            return objArr.length != 0 ? String.format(Locale.getDefault(), str, objArr) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* renamed from: b */
    public static void m46837b(String str, String str2, Object... objArr) {
        String strM46831a = m46831a(str2, objArr);
        Throwable thM46832a = m46832a(objArr);
        if (thM46832a != null) {
            m46835a(str, strM46831a, thM46832a);
        } else {
            m46834a(str, strM46831a);
        }
    }

    /* renamed from: a */
    public static Throwable m46832a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    /* renamed from: a */
    public static void m46833a(int i11, String str, String str2, Throwable th2) {
        a.m46838a(i11, str, str2);
        if (th2 != null) {
            a.m46838a(i11, str, th2.toString());
            a.m46838a(i11, str, Log.getStackTraceString(th2));
        }
    }

    /* renamed from: a */
    public static void m46834a(String str, String str2) {
        m46833a(6, str, str2, null);
    }

    /* renamed from: a */
    public static void m46835a(String str, String str2, Throwable th2) {
        m46833a(6, str, str2, th2);
    }

    /* renamed from: a */
    public static void m46836a(String str, String str2, Object... objArr) {
        String strM46831a = m46831a(str2, objArr);
        Throwable thM46832a = m46832a(objArr);
        if (thM46832a != null) {
            m46833a(4, str, strM46831a, thM46832a);
        } else {
            m46833a(4, str, strM46831a, null);
        }
    }
}
