package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.a5 */
/* loaded from: classes5.dex */
public final class C9216a5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9216a5 zzh;
    private int zzb;
    private String zzd = "";
    private boolean zze;
    private boolean zzf;
    private int zzg;

    static {
        C9216a5 c9216a5 = new C9216a5();
        zzh = c9216a5;
        AbstractC9458oa.m35326s(C9216a5.class, c9216a5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new C9216a5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9634z4(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m34708C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final boolean m34709D() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: E */
    public final boolean m34710E() {
        return this.zze;
    }

    /* renamed from: F */
    public final boolean m34711F() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: G */
    public final boolean m34712G() {
        return this.zzf;
    }

    /* renamed from: H */
    public final boolean m34713H() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: I */
    public final int m34714I() {
        return this.zzg;
    }

    /* renamed from: J */
    public final /* synthetic */ void m34715J(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }
}
