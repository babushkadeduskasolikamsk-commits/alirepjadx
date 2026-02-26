package com.google.protobuf;

/* renamed from: com.google.protobuf.i0 */
/* loaded from: classes.dex */
public abstract class AbstractC12553i0 {

    /* renamed from: a */
    public static final InterfaceC12547g0 f37639a = m45487c();

    /* renamed from: b */
    public static final InterfaceC12547g0 f37640b = new C12550h0();

    /* renamed from: a */
    public static InterfaceC12547g0 m45485a() {
        return f37639a;
    }

    /* renamed from: b */
    public static InterfaceC12547g0 m45486b() {
        return f37640b;
    }

    /* renamed from: c */
    public static InterfaceC12547g0 m45487c() {
        try {
            return (InterfaceC12547g0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
