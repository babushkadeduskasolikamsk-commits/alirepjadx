package dagger.internal;

/* renamed from: dagger.internal.e */
/* loaded from: classes3.dex */
public abstract class AbstractC13999e {
    /* renamed from: a */
    public static void m49565a(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* renamed from: b */
    public static Object m49566b(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: c */
    public static Object m49567c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static Object m49568d(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable component method");
    }

    /* renamed from: e */
    public static Object m49569e(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
