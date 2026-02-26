package k50;

/* renamed from: k50.d */
/* loaded from: classes5.dex */
public abstract class AbstractC17681d {
    /* renamed from: a */
    public static void m57603a(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    /* renamed from: b */
    public static Object m57604b(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: c */
    public static Object m57605c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static Object m57606d(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
