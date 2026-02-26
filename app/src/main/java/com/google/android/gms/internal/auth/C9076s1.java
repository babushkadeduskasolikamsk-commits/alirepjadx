package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.s1 */
/* loaded from: classes5.dex */
public final class C9076s1 implements InterfaceC9052n2 {

    /* renamed from: a */
    public static final C9076s1 f28715a = new C9076s1();

    /* renamed from: c */
    public static C9076s1 m34529c() {
        return f28715a;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9052n2
    /* renamed from: a */
    public final InterfaceC9047m2 mo34433a(Class cls) {
        if (!AbstractC9086u1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC9047m2) AbstractC9086u1.m34572b(cls.asSubclass(AbstractC9086u1.class)).mo34579j(3, null, null);
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e11);
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9052n2
    /* renamed from: b */
    public final boolean mo34434b(Class cls) {
        return AbstractC9086u1.class.isAssignableFrom(cls);
    }
}
