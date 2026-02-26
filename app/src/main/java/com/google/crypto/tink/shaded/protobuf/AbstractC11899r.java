package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.r */
/* loaded from: classes5.dex */
public abstract class AbstractC11899r {

    /* renamed from: a */
    public static final AbstractC11895p f36001a = new C11897q();

    /* renamed from: b */
    public static final AbstractC11895p f36002b = m42808c();

    /* renamed from: a */
    public static AbstractC11895p m42806a() {
        AbstractC11895p abstractC11895p = f36002b;
        if (abstractC11895p != null) {
            return abstractC11895p;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC11895p m42807b() {
        return f36001a;
    }

    /* renamed from: c */
    public static AbstractC11895p m42808c() {
        try {
            return (AbstractC11895p) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
