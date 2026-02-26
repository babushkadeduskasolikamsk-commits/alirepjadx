package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w5 */
/* loaded from: classes.dex */
public final class C9587w5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9587w5 zzk;
    private int zzb;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private boolean zzj;

    static {
        C9587w5 c9587w5 = new C9587w5();
        zzk = c9587w5;
        AbstractC9458oa.m35326s(C9587w5.class, c9587w5);
    }

    /* renamed from: J */
    public static C9571v5 m35932J() {
        return (C9571v5) zzk.m35341o();
    }

    /* renamed from: K */
    public static C9587w5 m35933K() {
        return zzk;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzk, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i12 == 3) {
            return new C9587w5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9571v5(bArr);
        }
        if (i12 == 5) {
            return zzk;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35935C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final boolean m35936D() {
        return this.zze;
    }

    /* renamed from: E */
    public final boolean m35937E() {
        return this.zzf;
    }

    /* renamed from: F */
    public final boolean m35938F() {
        return this.zzg;
    }

    /* renamed from: G */
    public final boolean m35939G() {
        return this.zzh;
    }

    /* renamed from: H */
    public final boolean m35940H() {
        return this.zzi;
    }

    /* renamed from: I */
    public final boolean m35941I() {
        return this.zzj;
    }

    /* renamed from: L */
    public final /* synthetic */ void m35942L(boolean z11) {
        this.zzb |= 1;
        this.zzd = z11;
    }

    /* renamed from: M */
    public final /* synthetic */ void m35943M(boolean z11) {
        this.zzb |= 2;
        this.zze = z11;
    }

    /* renamed from: N */
    public final /* synthetic */ void m35944N(boolean z11) {
        this.zzb |= 4;
        this.zzf = z11;
    }

    /* renamed from: O */
    public final /* synthetic */ void m35945O(boolean z11) {
        this.zzb |= 8;
        this.zzg = z11;
    }

    /* renamed from: P */
    public final /* synthetic */ void m35946P(boolean z11) {
        this.zzb |= 16;
        this.zzh = z11;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35947Q(boolean z11) {
        this.zzb |= 32;
        this.zzi = z11;
    }

    /* renamed from: R */
    public final /* synthetic */ void m35948R(boolean z11) {
        this.zzb |= 64;
        this.zzj = z11;
    }
}
