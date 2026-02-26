package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.ka */
/* loaded from: classes5.dex */
public final class C9390ka implements InterfaceC9374jb {

    /* renamed from: a */
    public static final C9390ka f29146a = new C9390ka();

    /* renamed from: c */
    public static C9390ka m35114c() {
        return f29146a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9374jb
    /* renamed from: a */
    public final boolean mo34785a(Class cls) {
        return AbstractC9458oa.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9374jb
    /* renamed from: b */
    public final InterfaceC9358ib mo34786b(Class cls) {
        if (!AbstractC9458oa.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC9358ib) AbstractC9458oa.m35325r(cls.asSubclass(AbstractC9458oa.class)).mo34707B(3, null, null);
        } catch (Exception e11) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e11);
        }
    }
}
