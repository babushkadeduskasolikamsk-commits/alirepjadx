package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.t0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1928t0 {

    /* renamed from: a */
    public static final InterfaceC1924r0 f6879a = m9073c();

    /* renamed from: b */
    public static final InterfaceC1924r0 f6880b = new C1926s0();

    /* renamed from: a */
    public static InterfaceC1924r0 m9071a() {
        return f6879a;
    }

    /* renamed from: b */
    public static InterfaceC1924r0 m9072b() {
        return f6880b;
    }

    /* renamed from: c */
    public static InterfaceC1924r0 m9073c() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return (InterfaceC1924r0) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
