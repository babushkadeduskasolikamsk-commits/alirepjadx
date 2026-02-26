package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y5 */
/* loaded from: classes5.dex */
public final class C9619y5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9619y5 zzh;
    private int zzb;
    private int zzd;
    private C9235b7 zze;
    private C9235b7 zzf;
    private boolean zzg;

    static {
        C9619y5 c9619y5 = new C9619y5();
        zzh = c9619y5;
        AbstractC9458oa.m35326s(C9619y5.class, c9619y5);
    }

    /* renamed from: J */
    public static C9603x5 m36173J() {
        return (C9603x5) zzh.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new C9619y5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9603x5(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m36175C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m36176D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final C9235b7 m36177E() {
        C9235b7 c9235b7 = this.zze;
        return c9235b7 == null ? C9235b7.m34765L() : c9235b7;
    }

    /* renamed from: F */
    public final boolean m36178F() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: G */
    public final C9235b7 m36179G() {
        C9235b7 c9235b7 = this.zzf;
        return c9235b7 == null ? C9235b7.m34765L() : c9235b7;
    }

    /* renamed from: H */
    public final boolean m36180H() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: I */
    public final boolean m36181I() {
        return this.zzg;
    }

    /* renamed from: K */
    public final /* synthetic */ void m36182K(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    /* renamed from: L */
    public final /* synthetic */ void m36183L(C9235b7 c9235b7) {
        c9235b7.getClass();
        this.zze = c9235b7;
        this.zzb |= 2;
    }

    /* renamed from: M */
    public final /* synthetic */ void m36184M(C9235b7 c9235b7) {
        this.zzf = c9235b7;
        this.zzb |= 4;
    }

    /* renamed from: N */
    public final /* synthetic */ void m36185N(boolean z11) {
        this.zzb |= 8;
        this.zzg = z11;
    }
}
