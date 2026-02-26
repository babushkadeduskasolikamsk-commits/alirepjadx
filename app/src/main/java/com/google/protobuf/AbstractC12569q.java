package com.google.protobuf;

/* renamed from: com.google.protobuf.q */
/* loaded from: classes.dex */
public abstract class AbstractC12569q {

    /* renamed from: a */
    public static final AbstractC12565o f37699a = new C12567p();

    /* renamed from: b */
    public static final AbstractC12565o f37700b = m45667c();

    /* renamed from: a */
    public static AbstractC12565o m45665a() {
        AbstractC12565o abstractC12565o = f37700b;
        if (abstractC12565o != null) {
            return abstractC12565o;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC12565o m45666b() {
        return f37699a;
    }

    /* renamed from: c */
    public static AbstractC12565o m45667c() {
        try {
            return (AbstractC12565o) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
