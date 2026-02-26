package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m7 */
/* loaded from: classes.dex */
public final class C9421m7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9421m7 zzj;
    private int zzb;
    private long zzd;
    private String zze = "";
    private String zzf = "";
    private long zzg;
    private float zzh;
    private double zzi;

    static {
        C9421m7 c9421m7 = new C9421m7();
        zzj = c9421m7;
        AbstractC9458oa.m35326s(C9421m7.class, c9421m7);
    }

    /* renamed from: N */
    public static C9404l7 m35166N() {
        return (C9404l7) zzj.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new C9421m7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9404l7(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35168C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final long m35169D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final String m35170E() {
        return this.zze;
    }

    /* renamed from: F */
    public final boolean m35171F() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: G */
    public final String m35172G() {
        return this.zzf;
    }

    /* renamed from: H */
    public final boolean m35173H() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: I */
    public final long m35174I() {
        return this.zzg;
    }

    /* renamed from: J */
    public final boolean m35175J() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: K */
    public final float m35176K() {
        return this.zzh;
    }

    /* renamed from: L */
    public final boolean m35177L() {
        return (this.zzb & 32) != 0;
    }

    /* renamed from: M */
    public final double m35178M() {
        return this.zzi;
    }

    /* renamed from: O */
    public final /* synthetic */ void m35179O(long j11) {
        this.zzb |= 1;
        this.zzd = j11;
    }

    /* renamed from: P */
    public final /* synthetic */ void m35180P(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35181Q(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzf = str;
    }

    /* renamed from: R */
    public final /* synthetic */ void m35182R() {
        this.zzb &= -5;
        this.zzf = zzj.zzf;
    }

    /* renamed from: S */
    public final /* synthetic */ void m35183S(long j11) {
        this.zzb |= 8;
        this.zzg = j11;
    }

    /* renamed from: T */
    public final /* synthetic */ void m35184T() {
        this.zzb &= -9;
        this.zzg = 0L;
    }

    /* renamed from: U */
    public final /* synthetic */ void m35185U(double d11) {
        this.zzb |= 32;
        this.zzi = d11;
    }

    /* renamed from: V */
    public final /* synthetic */ void m35186V() {
        this.zzb &= -33;
        this.zzi = 0.0d;
    }
}
