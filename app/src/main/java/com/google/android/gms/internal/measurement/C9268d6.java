package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d6 */
/* loaded from: classes.dex */
public final class C9268d6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9268d6 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C9268d6 c9268d6 = new C9268d6();
        zzf = c9268d6;
        AbstractC9458oa.m35326s(C9268d6.class, c9268d6);
    }

    /* renamed from: C */
    public static C9251c6 m34854C() {
        return (C9251c6) zzf.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", C9217a6.f28933a, "zze", C9285e6.f29006a});
        }
        if (i12 == 3) {
            return new C9268d6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9251c6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: E */
    public final int m34856E() {
        int iM34763a = AbstractC9234b6.m34763a(this.zzd);
        if (iM34763a == 0) {
            return 1;
        }
        return iM34763a;
    }

    /* renamed from: F */
    public final int m34857F() {
        int iM34933a = AbstractC9302f6.m34933a(this.zze);
        if (iM34933a == 0) {
            return 1;
        }
        return iM34933a;
    }

    /* renamed from: G */
    public final /* synthetic */ void m34858G(int i11) {
        this.zzd = i11 - 1;
        this.zzb |= 1;
    }

    /* renamed from: H */
    public final /* synthetic */ void m34859H(int i11) {
        this.zze = i11 - 1;
        this.zzb |= 2;
    }
}
