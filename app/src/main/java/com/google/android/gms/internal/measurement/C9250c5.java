package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.c5 */
/* loaded from: classes5.dex */
public final class C9250c5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9250c5 zzu;
    private int zzb;
    private long zzd;
    private int zzf;
    private boolean zzk;
    private C9586w4 zzp;
    private C9318g5 zzq;
    private C9419m5 zzr;
    private C9352i5 zzs;
    private C9284e5 zzt;
    private String zze = "";
    private InterfaceC9560ua zzg = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzh = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzi = AbstractC9458oa.m35332y();
    private String zzj = "";
    private InterfaceC9560ua zzl = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzm = AbstractC9458oa.m35332y();
    private String zzn = "";
    private String zzo = "";

    static {
        C9250c5 c9250c5 = new C9250c5();
        zzu = c9250c5;
        AbstractC9458oa.m35326s(C9250c5.class, c9250c5);
    }

    /* renamed from: S */
    public static C9233b5 m34804S() {
        return (C9233b5) zzu.m35341o();
    }

    /* renamed from: T */
    public static C9250c5 m34805T() {
        return zzu;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzu, "\u0004\u0011\u0000\u0001\u0001\u0013\u0011\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005\u000eဈ\u0006\u000fဉ\u0007\u0010ဉ\b\u0011ဉ\t\u0012ဉ\n\u0013ဉ\u000b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", C9385k5.class, "zzh", C9216a5.class, "zzi", C9536t3.class, "zzj", "zzk", "zzl", C9540t7.class, "zzm", C9618y4.class, "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i12 == 3) {
            return new C9250c5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9233b5(bArr);
        }
        if (i12 == 5) {
            return zzu;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m34807C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final long m34808D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final boolean m34809E() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: F */
    public final String m34810F() {
        return this.zze;
    }

    /* renamed from: G */
    public final List m34811G() {
        return this.zzg;
    }

    /* renamed from: H */
    public final int m34812H() {
        return this.zzh.size();
    }

    /* renamed from: I */
    public final C9216a5 m34813I(int i11) {
        return (C9216a5) this.zzh.get(i11);
    }

    /* renamed from: J */
    public final List m34814J() {
        return this.zzi;
    }

    /* renamed from: K */
    public final List m34815K() {
        return this.zzl;
    }

    /* renamed from: L */
    public final int m34816L() {
        return this.zzl.size();
    }

    /* renamed from: M */
    public final List m34817M() {
        return this.zzm;
    }

    /* renamed from: N */
    public final String m34818N() {
        return this.zzn;
    }

    /* renamed from: O */
    public final boolean m34819O() {
        return (this.zzb & 128) != 0;
    }

    /* renamed from: P */
    public final C9586w4 m34820P() {
        C9586w4 c9586w4 = this.zzp;
        return c9586w4 == null ? C9586w4.m35924I() : c9586w4;
    }

    /* renamed from: Q */
    public final boolean m34821Q() {
        return (this.zzb & 512) != 0;
    }

    /* renamed from: R */
    public final C9419m5 m34822R() {
        C9419m5 c9419m5 = this.zzr;
        return c9419m5 == null ? C9419m5.m35156G() : c9419m5;
    }

    /* renamed from: U */
    public final /* synthetic */ void m34823U(int i11, C9216a5 c9216a5) {
        c9216a5.getClass();
        InterfaceC9560ua interfaceC9560ua = this.zzh;
        if (!interfaceC9560ua.zza()) {
            this.zzh = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        this.zzh.set(i11, c9216a5);
    }

    /* renamed from: V */
    public final /* synthetic */ void m34824V() {
        this.zzi = AbstractC9458oa.m35332y();
    }

    /* renamed from: W */
    public final /* synthetic */ void m34825W() {
        this.zzl = AbstractC9458oa.m35332y();
    }
}
