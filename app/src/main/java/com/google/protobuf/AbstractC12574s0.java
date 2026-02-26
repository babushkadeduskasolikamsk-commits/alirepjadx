package com.google.protobuf;

/* renamed from: com.google.protobuf.s0 */
/* loaded from: classes.dex */
public abstract class AbstractC12574s0 {

    /* renamed from: a */
    public static final InterfaceC12570q0 f37707a = m45694c();

    /* renamed from: b */
    public static final InterfaceC12570q0 f37708b = new C12572r0();

    /* renamed from: a */
    public static InterfaceC12570q0 m45692a() {
        return f37707a;
    }

    /* renamed from: b */
    public static InterfaceC12570q0 m45693b() {
        return f37708b;
    }

    /* renamed from: c */
    public static InterfaceC12570q0 m45694c() {
        try {
            return (InterfaceC12570q0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
