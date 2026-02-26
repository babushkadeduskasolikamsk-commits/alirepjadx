package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1907j0 {

    /* renamed from: a */
    public static final InterfaceC1901h0 f6812a = m8833c();

    /* renamed from: b */
    public static final InterfaceC1901h0 f6813b = new C1904i0();

    /* renamed from: a */
    public static InterfaceC1901h0 m8831a() {
        return f6812a;
    }

    /* renamed from: b */
    public static InterfaceC1901h0 m8832b() {
        return f6813b;
    }

    /* renamed from: c */
    public static InterfaceC1901h0 m8833c() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return (InterfaceC1901h0) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
