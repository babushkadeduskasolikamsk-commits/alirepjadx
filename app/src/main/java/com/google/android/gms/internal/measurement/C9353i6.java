package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.i6 */
/* loaded from: classes.dex */
public final class C9353i6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9353i6 zzf;
    private int zzb;
    private int zzd;
    private long zze;

    static {
        C9353i6 c9353i6 = new C9353i6();
        zzf = c9353i6;
        AbstractC9458oa.m35326s(C9353i6.class, c9353i6);
    }

    /* renamed from: G */
    public static C9336h6 m35022G() {
        return (C9336h6) zzf.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new C9353i6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9336h6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35024C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m35025D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final boolean m35026E() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: F */
    public final long m35027F() {
        return this.zze;
    }

    /* renamed from: H */
    public final /* synthetic */ void m35028H(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    /* renamed from: I */
    public final /* synthetic */ void m35029I(long j11) {
        this.zzb |= 2;
        this.zze = j11;
    }
}
