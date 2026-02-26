package androidx.tracing;

import android.os.Build;
import android.os.Trace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: androidx.tracing.a */
/* loaded from: classes.dex */
public abstract class AbstractC2819a {

    /* renamed from: a */
    public static long f10133a;

    /* renamed from: b */
    public static Method f10134b;

    /* renamed from: c */
    public static Method f10135c;

    /* renamed from: d */
    public static Method f10136d;

    /* renamed from: e */
    public static Method f10137e;

    /* renamed from: a */
    public static void m13254a(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2821c.m13268a(m13265l(str), i11);
        } else {
            m13255b(m13265l(str), i11);
        }
    }

    /* renamed from: b */
    public static void m13255b(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f10135c == null) {
                f10135c = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
            }
            f10135c.invoke(null, Long.valueOf(f10133a), str, Integer.valueOf(i11));
        } catch (Exception e11) {
            m13260g("asyncTraceBegin", e11);
        }
    }

    /* renamed from: c */
    public static void m13256c(String str) {
        AbstractC2820b.m13266a(m13265l(str));
    }

    /* renamed from: d */
    public static void m13257d(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2821c.m13269b(m13265l(str), i11);
        } else {
            m13258e(m13265l(str), i11);
        }
    }

    /* renamed from: e */
    public static void m13258e(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f10136d == null) {
                f10136d = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
            }
            f10136d.invoke(null, Long.valueOf(f10133a), str, Integer.valueOf(i11));
        } catch (Exception e11) {
            m13260g("asyncTraceEnd", e11);
        }
    }

    /* renamed from: f */
    public static void m13259f() {
        AbstractC2820b.m13267b();
    }

    /* renamed from: g */
    public static void m13260g(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (!(cause instanceof RuntimeException)) {
                throw new RuntimeException(cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* renamed from: h */
    public static boolean m13261h() {
        return Build.VERSION.SDK_INT >= 29 ? AbstractC2821c.m13270c() : m13262i();
    }

    /* renamed from: i */
    public static boolean m13262i() {
        try {
            if (f10134b == null) {
                f10133a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                f10134b = Trace.class.getMethod("isTagEnabled", Long.TYPE);
            }
            return ((Boolean) f10134b.invoke(null, Long.valueOf(f10133a))).booleanValue();
        } catch (Exception e11) {
            m13260g("isTagEnabled", e11);
            return false;
        }
    }

    /* renamed from: j */
    public static void m13263j(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (Build.VERSION.SDK_INT >= 29) {
            AbstractC2821c.m13271d(m13265l(str), i11);
        } else {
            m13264k(m13265l(str), i11);
        }
    }

    /* renamed from: k */
    public static void m13264k(String str, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (f10137e == null) {
                f10137e = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
            }
            f10137e.invoke(null, Long.valueOf(f10133a), str, Integer.valueOf(i11));
        } catch (Exception e11) {
            m13260g("traceCounter", e11);
        }
    }

    /* renamed from: l */
    public static String m13265l(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
