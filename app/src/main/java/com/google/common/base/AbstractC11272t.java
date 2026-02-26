package com.google.common.base;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.google.common.base.t */
/* loaded from: classes5.dex */
public abstract class AbstractC11272t {

    /* renamed from: a */
    public static final Object f34962a;

    /* renamed from: b */
    public static final Method f34963b;

    /* renamed from: c */
    public static final Method f34964c;

    static {
        Object objM40638b = m40638b();
        f34962a = objM40638b;
        f34963b = objM40638b == null ? null : m40637a();
        f34964c = objM40638b != null ? m40640d(objM40638b) : null;
    }

    /* renamed from: a */
    public static Method m40637a() {
        return m40639c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* renamed from: b */
    public static Object m40638b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Method m40639c(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static Method m40640d(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            Method methodM40639c = m40639c("getStackTraceDepth", Throwable.class);
            if (methodM40639c == null) {
                return null;
            }
            methodM40639c.invoke(obj, new Throwable());
            return methodM40639c;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static void m40641e(Throwable th2) {
        AbstractC11267o.m40615p(th2);
        if (th2 instanceof RuntimeException) {
            throw ((RuntimeException) th2);
        }
        if (th2 instanceof Error) {
            throw ((Error) th2);
        }
    }
}
