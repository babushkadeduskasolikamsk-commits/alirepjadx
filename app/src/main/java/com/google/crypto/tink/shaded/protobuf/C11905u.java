package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.u */
/* loaded from: classes.dex */
public class C11905u implements InterfaceC11882i0 {

    /* renamed from: a */
    public static final C11905u f36006a = new C11905u();

    /* renamed from: c */
    public static C11905u m42822c() {
        return f36006a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
    /* renamed from: a */
    public InterfaceC11880h0 mo42343a(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC11880h0) GeneratedMessageLite.m42161r(cls.asSubclass(GeneratedMessageLite.class)).m42170j();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC11882i0
    /* renamed from: b */
    public boolean mo42344b(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
