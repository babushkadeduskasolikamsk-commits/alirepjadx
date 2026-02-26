package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u5 */
/* loaded from: classes.dex */
public final class C9555u5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9555u5 zzk;
    private int zzb;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C9555u5 c9555u5 = new C9555u5();
        zzk = c9555u5;
        AbstractC9458oa.m35326s(C9555u5.class, c9555u5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i12 == 3) {
            return new C9555u5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9538t5(bArr);
        }
        if (i12 == 5) {
            return zzk;
        }
        throw null;
    }
}
