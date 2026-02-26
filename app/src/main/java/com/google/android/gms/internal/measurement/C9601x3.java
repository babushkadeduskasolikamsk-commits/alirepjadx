package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x3 */
/* loaded from: classes5.dex */
public final class C9601x3 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9601x3 zzh;
    private int zzb;
    private C9334h4 zzd;
    private C9232b4 zze;
    private boolean zzf;
    private String zzg = "";

    static {
        C9601x3 c9601x3 = new C9601x3();
        zzh = c9601x3;
        AbstractC9458oa.m35326s(C9601x3.class, c9601x3);
    }

    /* renamed from: K */
    public static C9601x3 m36134K() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new C9601x3();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9585w3(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m36136C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final C9334h4 m36137D() {
        C9334h4 c9334h4 = this.zzd;
        return c9334h4 == null ? C9334h4.m34975J() : c9334h4;
    }

    /* renamed from: E */
    public final boolean m36138E() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: F */
    public final C9232b4 m36139F() {
        C9232b4 c9232b4 = this.zze;
        return c9232b4 == null ? C9232b4.m34743L() : c9232b4;
    }

    /* renamed from: G */
    public final boolean m36140G() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: H */
    public final boolean m36141H() {
        return this.zzf;
    }

    /* renamed from: I */
    public final boolean m36142I() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: J */
    public final String m36143J() {
        return this.zzg;
    }

    /* renamed from: L */
    public final /* synthetic */ void m36144L(String str) {
        this.zzb |= 8;
        this.zzg = str;
    }
}
