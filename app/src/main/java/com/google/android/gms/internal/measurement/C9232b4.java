package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b4 */
/* loaded from: classes5.dex */
public final class C9232b4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9232b4 zzi;
    private int zzb;
    private int zzd;
    private boolean zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        C9232b4 c9232b4 = new C9232b4();
        zzi = c9232b4;
        AbstractC9458oa.m35326s(C9232b4.class, c9232b4);
    }

    /* renamed from: L */
    public static C9232b4 m34743L() {
        return zzi;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzb", "zzd", C9633z3.f29482a, "zze", "zzf", "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new C9232b4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9617y3(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m34745C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final boolean m34746D() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: E */
    public final boolean m34747E() {
        return this.zze;
    }

    /* renamed from: F */
    public final boolean m34748F() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: G */
    public final String m34749G() {
        return this.zzf;
    }

    /* renamed from: H */
    public final boolean m34750H() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: I */
    public final String m34751I() {
        return this.zzg;
    }

    /* renamed from: J */
    public final boolean m34752J() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: K */
    public final String m34753K() {
        return this.zzh;
    }

    /* renamed from: N */
    public final int m34754N() {
        int iM34705a = AbstractC9215a4.m34705a(this.zzd);
        if (iM34705a == 0) {
            return 1;
        }
        return iM34705a;
    }
}
