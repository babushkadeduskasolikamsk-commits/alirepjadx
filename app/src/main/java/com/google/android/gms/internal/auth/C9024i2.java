package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.i2 */
/* loaded from: classes5.dex */
public final class C9024i2 implements InterfaceC9052n2 {

    /* renamed from: a */
    public final InterfaceC9052n2[] f28644a;

    public C9024i2(InterfaceC9052n2... interfaceC9052n2Arr) {
        this.f28644a = interfaceC9052n2Arr;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9052n2
    /* renamed from: a */
    public final InterfaceC9047m2 mo34433a(Class cls) {
        InterfaceC9052n2[] interfaceC9052n2Arr = this.f28644a;
        for (int i11 = 0; i11 < 2; i11++) {
            InterfaceC9052n2 interfaceC9052n2 = interfaceC9052n2Arr[i11];
            if (interfaceC9052n2.mo34434b(cls)) {
                return interfaceC9052n2.mo34433a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9052n2
    /* renamed from: b */
    public final boolean mo34434b(Class cls) {
        InterfaceC9052n2[] interfaceC9052n2Arr = this.f28644a;
        for (int i11 = 0; i11 < 2; i11++) {
            if (interfaceC9052n2Arr[i11].mo34434b(cls)) {
                return true;
            }
        }
        return false;
    }
}
