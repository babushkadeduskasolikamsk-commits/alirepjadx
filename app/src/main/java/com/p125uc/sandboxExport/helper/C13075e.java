package com.p125uc.sandboxExport.helper;

import java.lang.reflect.Method;

/* renamed from: com.uc.sandboxExport.helper.e */
/* loaded from: classes5.dex */
public final class C13075e {

    /* renamed from: a */
    private static Class<?> f38779a;

    /* renamed from: b */
    private static Method f38780b;

    /* renamed from: c */
    private static Method f38781c;

    /* renamed from: d */
    private static Method f38782d;

    /* renamed from: e */
    private static Method f38783e;

    /* renamed from: f */
    private static Method f38784f;

    /* renamed from: g */
    private static Method f38785g;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            f38779a = cls;
            f38780b = cls.getMethod("get", String.class);
            f38781c = f38779a.getMethod("get", String.class, String.class);
            f38782d = f38779a.getMethod("getInt", String.class, Integer.TYPE);
            f38783e = f38779a.getMethod("getLong", String.class, Long.TYPE);
            f38784f = f38779a.getMethod("getBoolean", String.class, Boolean.TYPE);
            f38785g = f38779a.getMethod("set", String.class, String.class);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static boolean m46840a(String str) {
        Method method;
        if (f38779a != null && (method = f38784f) != null) {
            try {
                return ((Boolean) method.invoke(null, str, Boolean.FALSE)).booleanValue();
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return false;
    }
}
