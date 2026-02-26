package dz;

/* renamed from: dz.d */
/* loaded from: classes.dex */
public abstract class AbstractC14099d {
    /* renamed from: a */
    public static void m49801a(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* renamed from: b */
    public static Object m49802b(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: c */
    public static Object m49803c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static Object m49804d(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
