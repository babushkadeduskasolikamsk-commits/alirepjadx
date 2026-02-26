package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.q0 */
/* loaded from: classes.dex */
public abstract class AbstractC11898q0 {

    /* renamed from: a */
    public static final InterfaceC11894o0 f35999a = m42805c();

    /* renamed from: b */
    public static final InterfaceC11894o0 f36000b = new C11896p0();

    /* renamed from: a */
    public static InterfaceC11894o0 m42803a() {
        return f35999a;
    }

    /* renamed from: b */
    public static InterfaceC11894o0 m42804b() {
        return f36000b;
    }

    /* renamed from: c */
    public static InterfaceC11894o0 m42805c() {
        try {
            return (InterfaceC11894o0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
