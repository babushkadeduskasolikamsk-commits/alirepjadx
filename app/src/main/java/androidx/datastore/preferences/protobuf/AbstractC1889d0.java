package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.d0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1889d0 {

    /* renamed from: a */
    public static final InterfaceC1883b0 f6711a = m8519c();

    /* renamed from: b */
    public static final InterfaceC1883b0 f6712b = new C1886c0();

    /* renamed from: a */
    public static InterfaceC1883b0 m8517a() {
        return f6711a;
    }

    /* renamed from: b */
    public static InterfaceC1883b0 m8518b() {
        return f6712b;
    }

    /* renamed from: c */
    public static InterfaceC1883b0 m8519c() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return (InterfaceC1883b0) Class.forName("androidx.datastore.preferences.protobuf.ListFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
