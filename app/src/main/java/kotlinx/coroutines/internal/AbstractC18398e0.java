package kotlinx.coroutines.internal;

/* renamed from: kotlinx.coroutines.internal.e0 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC18398e0 {

    /* renamed from: a */
    public static final int f53602a = Runtime.getRuntime().availableProcessors();

    /* renamed from: a */
    public static final int m59006a() {
        return f53602a;
    }

    /* renamed from: b */
    public static final String m59007b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
