package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m5 */
/* loaded from: classes5.dex */
public final class C9419m5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9419m5 zzi;
    private int zzb;
    private int zzg;
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";

    static {
        C9419m5 c9419m5 = new C9419m5();
        zzi = c9419m5;
        AbstractC9458oa.m35326s(C9419m5.class, c9419m5);
    }

    /* renamed from: G */
    public static C9419m5 m35156G() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new C9419m5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9402l5(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m35158C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final String m35159D() {
        return this.zze;
    }

    /* renamed from: E */
    public final int m35160E() {
        return this.zzg;
    }

    /* renamed from: F */
    public final String m35161F() {
        return this.zzh;
    }
}
