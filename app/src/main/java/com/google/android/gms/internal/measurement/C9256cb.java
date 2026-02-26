package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.cb */
/* loaded from: classes5.dex */
public final class C9256cb implements InterfaceC9374jb {

    /* renamed from: a */
    public final InterfaceC9374jb[] f28967a;

    public C9256cb(InterfaceC9374jb... interfaceC9374jbArr) {
        this.f28967a = interfaceC9374jbArr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9374jb
    /* renamed from: a */
    public final boolean mo34785a(Class cls) {
        for (int i11 = 0; i11 < 2; i11++) {
            if (this.f28967a[i11].mo34785a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9374jb
    /* renamed from: b */
    public final InterfaceC9358ib mo34786b(Class cls) {
        for (int i11 = 0; i11 < 2; i11++) {
            InterfaceC9374jb interfaceC9374jb = this.f28967a[i11];
            if (interfaceC9374jb.mo34785a(cls)) {
                return interfaceC9374jb.mo34786b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }
}
