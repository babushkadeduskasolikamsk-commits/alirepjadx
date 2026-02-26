package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.u */
/* loaded from: classes3.dex */
public class C1929u implements InterfaceC1912l0 {

    /* renamed from: a */
    public static final C1929u f6881a = new C1929u();

    /* renamed from: c */
    public static C1929u m9074c() {
        return f6881a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
    /* renamed from: a */
    public InterfaceC1910k0 mo8598a(Class cls) {
        if (!GeneratedMessageLite.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC1910k0) GeneratedMessageLite.m8275u(cls.asSubclass(GeneratedMessageLite.class)).m8287h();
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e11);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1912l0
    /* renamed from: b */
    public boolean mo8599b(Class cls) {
        return GeneratedMessageLite.class.isAssignableFrom(cls);
    }
}
