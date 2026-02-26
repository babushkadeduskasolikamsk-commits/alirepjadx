package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e5 */
/* loaded from: classes5.dex */
public final class C9284e5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9284e5 zzd;
    private InterfaceC9560ua zzb = AbstractC9458oa.m35332y();

    static {
        C9284e5 c9284e5 = new C9284e5();
        zzd = c9284e5;
        AbstractC9458oa.m35326s(C9284e5.class, c9284e5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"zzb"});
        }
        if (i12 == 3) {
            return new C9284e5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9267d5(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }
}
