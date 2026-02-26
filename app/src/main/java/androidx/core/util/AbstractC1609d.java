package androidx.core.util;

import p315j$.util.Objects;

/* renamed from: androidx.core.util.d */
/* loaded from: classes.dex */
public abstract class AbstractC1609d {

    /* renamed from: androidx.core.util.d$a */
    public static class a {
        /* renamed from: a */
        public static boolean m7156a(Object obj, Object obj2) {
            return Objects.equals(obj, obj2);
        }

        /* renamed from: b */
        public static int m7157b(Object... objArr) {
            return Objects.hash(objArr);
        }
    }

    /* renamed from: a */
    public static boolean m7151a(Object obj, Object obj2) {
        return a.m7156a(obj, obj2);
    }

    /* renamed from: b */
    public static int m7152b(Object... objArr) {
        return a.m7157b(objArr);
    }

    /* renamed from: c */
    public static Object m7153c(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: d */
    public static Object m7154d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: e */
    public static String m7155e(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
