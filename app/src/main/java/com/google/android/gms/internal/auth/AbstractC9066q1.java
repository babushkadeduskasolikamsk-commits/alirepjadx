package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.q1 */
/* loaded from: classes5.dex */
public abstract class AbstractC9066q1 {

    /* renamed from: a */
    public static final AbstractC9056o1 f28704a = new C9061p1();

    /* renamed from: b */
    public static final AbstractC9056o1 f28705b;

    static {
        AbstractC9056o1 abstractC9056o1 = null;
        try {
            abstractC9056o1 = (AbstractC9056o1) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f28705b = abstractC9056o1;
    }

    /* renamed from: a */
    public static AbstractC9056o1 m34491a() {
        AbstractC9056o1 abstractC9056o1 = f28705b;
        if (abstractC9056o1 != null) {
            return abstractC9056o1;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC9056o1 m34492b() {
        return f28704a;
    }
}
