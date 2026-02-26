package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.r */
/* loaded from: classes3.dex */
public abstract class AbstractC1923r {

    /* renamed from: a */
    public static final AbstractC1919p f6871a = new C1921q();

    /* renamed from: b */
    public static final AbstractC1919p f6872b = m9045c();

    /* renamed from: a */
    public static AbstractC1919p m9043a() {
        AbstractC1919p abstractC1919p = f6872b;
        if (abstractC1919p != null) {
            return abstractC1919p;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC1919p m9044b() {
        return f6871a;
    }

    /* renamed from: c */
    public static AbstractC1919p m9045c() {
        if (C1934w0.f6889d) {
            return null;
        }
        try {
            return (AbstractC1919p) Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
