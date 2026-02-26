package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d4 */
/* loaded from: classes5.dex */
public final class C9266d4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9266d4 zzj;
    private int zzb;
    private int zzd;
    private String zze = "";
    private C9601x3 zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        C9266d4 c9266d4 = new C9266d4();
        zzj = c9266d4;
        AbstractC9458oa.m35326s(C9266d4.class, c9266d4);
    }

    /* renamed from: K */
    public static C9249c4 m34843K() {
        return (C9249c4) zzj.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new C9266d4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9249c4(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m34845C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m34846D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final String m34847E() {
        return this.zze;
    }

    /* renamed from: F */
    public final C9601x3 m34848F() {
        C9601x3 c9601x3 = this.zzf;
        return c9601x3 == null ? C9601x3.m36134K() : c9601x3;
    }

    /* renamed from: G */
    public final boolean m34849G() {
        return this.zzg;
    }

    /* renamed from: H */
    public final boolean m34850H() {
        return this.zzh;
    }

    /* renamed from: I */
    public final boolean m34851I() {
        return (this.zzb & 32) != 0;
    }

    /* renamed from: J */
    public final boolean m34852J() {
        return this.zzi;
    }

    /* renamed from: L */
    public final /* synthetic */ void m34853L(String str) {
        this.zzb |= 2;
        this.zze = str;
    }
}
