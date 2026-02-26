package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k5 */
/* loaded from: classes5.dex */
public final class C9385k5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9385k5 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C9385k5 c9385k5 = new C9385k5();
        zzf = c9385k5;
        AbstractC9458oa.m35326s(C9385k5.class, c9385k5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new C9385k5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9368j5(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m35082C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final String m35083D() {
        return this.zze;
    }
}
