package com.google.protobuf;

/* renamed from: com.google.protobuf.t */
/* loaded from: classes.dex */
public class C12575t implements InterfaceC12558k0 {

    /* renamed from: a */
    public static final C12575t f37709a = new C12575t();

    /* renamed from: c */
    public static C12575t m45695c() {
        return f37709a;
    }

    @Override // com.google.protobuf.InterfaceC12558k0
    /* renamed from: a */
    public InterfaceC12556j0 mo45361a(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC12556j0) GeneratedMessageLite.m45040y(cls.asSubclass(GeneratedMessageLite.class)).m45054n();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }

    @Override // com.google.protobuf.InterfaceC12558k0
    /* renamed from: b */
    public boolean mo45362b(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
