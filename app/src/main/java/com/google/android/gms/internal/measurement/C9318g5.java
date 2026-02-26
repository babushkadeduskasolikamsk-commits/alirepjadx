package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.g5 */
/* loaded from: classes5.dex */
public final class C9318g5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9318g5 zzg;
    private int zzb;
    private int zzd = 14;
    private int zze = 11;
    private int zzf = 60;

    static {
        C9318g5 c9318g5 = new C9318g5();
        zzg = c9318g5;
        AbstractC9458oa.m35326s(C9318g5.class, c9318g5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i12 == 3) {
            return new C9318g5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9301f5(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }
}
