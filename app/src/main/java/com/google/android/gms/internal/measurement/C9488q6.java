package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.q6 */
/* loaded from: classes.dex */
public final class C9488q6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9488q6 zzg;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private C9555u5 zzf;

    static {
        C9488q6 c9488q6 = new C9488q6();
        zzg = c9488q6;
        AbstractC9458oa.m35326s(C9488q6.class, c9488q6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i12 == 3) {
            return new C9488q6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9471p6(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }
}
