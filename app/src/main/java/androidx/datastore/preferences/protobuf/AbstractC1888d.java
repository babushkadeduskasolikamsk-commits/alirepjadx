package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.d */
/* loaded from: classes3.dex */
public abstract class AbstractC1888d {

    /* renamed from: a */
    public static boolean f6708a;

    /* renamed from: b */
    public static final Class f6709b = m8514a("libcore.io.Memory");

    /* renamed from: c */
    public static final boolean f6710c;

    static {
        f6710c = (f6708a || m8514a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* renamed from: a */
    public static Class m8514a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class m8515b() {
        return f6709b;
    }

    /* renamed from: c */
    public static boolean m8516c() {
        if (f6708a) {
            return true;
        }
        return (f6709b == null || f6710c) ? false : true;
    }
}
