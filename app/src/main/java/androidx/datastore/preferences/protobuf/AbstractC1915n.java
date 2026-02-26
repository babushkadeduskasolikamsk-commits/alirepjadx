package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.n */
/* loaded from: classes3.dex */
public abstract class AbstractC1915n {

    /* renamed from: a */
    public static final Class f6840a = m8950c();

    /* renamed from: a */
    public static C1917o m8948a() {
        C1917o c1917oM8949b = m8949b("getEmptyRegistry");
        return c1917oM8949b != null ? c1917oM8949b : C1917o.f6842c;
    }

    /* renamed from: b */
    public static final C1917o m8949b(String str) {
        Class cls = f6840a;
        if (cls == null) {
            return null;
        }
        try {
            return (C1917o) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class m8950c() {
        try {
            return Class.forName("androidx.datastore.preferences.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
