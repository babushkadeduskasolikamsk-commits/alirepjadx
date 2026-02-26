package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.g0 */
/* loaded from: classes.dex */
public abstract class AbstractC11877g0 {

    /* renamed from: a */
    public static final InterfaceC11871e0 f35889a = m42471c();

    /* renamed from: b */
    public static final InterfaceC11871e0 f35890b = new C11874f0();

    /* renamed from: a */
    public static InterfaceC11871e0 m42469a() {
        return f35889a;
    }

    /* renamed from: b */
    public static InterfaceC11871e0 m42470b() {
        return f35890b;
    }

    /* renamed from: c */
    public static InterfaceC11871e0 m42471c() {
        try {
            return (InterfaceC11871e0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
