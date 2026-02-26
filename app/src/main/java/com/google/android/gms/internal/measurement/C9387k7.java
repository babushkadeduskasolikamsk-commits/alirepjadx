package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k7 */
/* loaded from: classes.dex */
public final class C9387k7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9387k7 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C9387k7 c9387k7 = new C9387k7();
        zzg = c9387k7;
        AbstractC9458oa.m35326s(C9387k7.class, c9387k7);
    }

    /* renamed from: D */
    public static C9286e7 m35105D() {
        return (C9286e7) zzg.m35341o();
    }

    /* renamed from: E */
    public static C9387k7 m35106E() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C9354i7.f29105a, "zze", C9303f7.f29043a, "zzf", C9320g7.f29063a});
        }
        if (i12 == 3) {
            return new C9387k7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9286e7(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    /* renamed from: C */
    public final zzin m35108C() {
        zzin zzinVarZzb = zzin.zzb(this.zze);
        return zzinVarZzb == null ? zzin.CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN : zzinVarZzb;
    }

    /* renamed from: F */
    public final /* synthetic */ void m35109F(zzin zzinVar) {
        this.zze = zzinVar.zza();
        this.zzb |= 2;
    }

    /* renamed from: H */
    public final int m35110H() {
        int iM35057a = AbstractC9370j7.m35057a(this.zzd);
        if (iM35057a == 0) {
            return 1;
        }
        return iM35057a;
    }

    /* renamed from: I */
    public final int m35111I() {
        int iM34987a = AbstractC9337h7.m34987a(this.zzf);
        if (iM34987a == 0) {
            return 1;
        }
        return iM34987a;
    }

    /* renamed from: J */
    public final /* synthetic */ void m35112J(int i11) {
        this.zzd = i11 - 1;
        this.zzb |= 1;
    }

    /* renamed from: K */
    public final /* synthetic */ void m35113K(int i11) {
        this.zzf = i11 - 1;
        this.zzb |= 4;
    }
}
