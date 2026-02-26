package com.google.android.gms.internal.measurement;

import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.s5 */
/* loaded from: classes.dex */
public final class C9521s5 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9521s5 zzn;
    private int zzb;
    private long zzg;
    private long zzk;
    private zznf zzl = zznf.zza();
    private zznf zzm = zznf.zza();
    private String zzd = "";
    private String zze = "";
    private String zzf = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";

    static {
        C9521s5 c9521s5 = new C9521s5();
        zzn = c9521s5;
        AbstractC9458oa.m35326s(C9521s5.class, c9521s5);
    }

    /* renamed from: c0 */
    public static C9453o5 m35547c0() {
        return (C9453o5) zzn.m35341o();
    }

    /* renamed from: d0 */
    public static C9521s5 m35548d0() {
        return zzn;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzn, "\u0004\n\u0000\u0001\u0001\n\n\u0002\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007\t2\n2", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", AbstractC9470p5.f29244a, "zzm", AbstractC9487q5.f29277a});
        }
        if (i12 == 3) {
            return new C9521s5();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9453o5(bArr);
        }
        if (i12 == 5) {
            return zzn;
        }
        throw null;
    }

    /* renamed from: C */
    public final /* synthetic */ void m35549C(String str) {
        this.zzb |= 16;
        this.zzh = str;
    }

    /* renamed from: D */
    public final /* synthetic */ void m35550D() {
        this.zzb &= -17;
        this.zzh = zzn.zzh;
    }

    /* renamed from: E */
    public final /* synthetic */ void m35551E(String str) {
        this.zzb |= 32;
        this.zzi = str;
    }

    /* renamed from: F */
    public final /* synthetic */ void m35552F() {
        this.zzb &= -33;
        this.zzi = zzn.zzi;
    }

    /* renamed from: G */
    public final /* synthetic */ void m35553G(String str) {
        this.zzb |= 64;
        this.zzj = str;
    }

    /* renamed from: H */
    public final /* synthetic */ void m35554H() {
        this.zzb &= -65;
        this.zzj = zzn.zzj;
    }

    /* renamed from: I */
    public final /* synthetic */ void m35555I(long j11) {
        this.zzb |= 128;
        this.zzk = j11;
    }

    /* renamed from: J */
    public final /* synthetic */ Map m35556J() {
        if (!this.zzl.zze()) {
            this.zzl = this.zzl.zzc();
        }
        return this.zzl;
    }

    /* renamed from: K */
    public final /* synthetic */ Map m35557K() {
        if (!this.zzm.zze()) {
            this.zzm = this.zzm.zzc();
        }
        return this.zzm;
    }

    /* renamed from: M */
    public final boolean m35558M() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: N */
    public final String m35559N() {
        return this.zzd;
    }

    /* renamed from: O */
    public final boolean m35560O() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: P */
    public final String m35561P() {
        return this.zze;
    }

    /* renamed from: Q */
    public final boolean m35562Q() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: R */
    public final String m35563R() {
        return this.zzf;
    }

    /* renamed from: S */
    public final boolean m35564S() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: T */
    public final long m35565T() {
        return this.zzg;
    }

    /* renamed from: U */
    public final boolean m35566U() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: V */
    public final String m35567V() {
        return this.zzh;
    }

    /* renamed from: W */
    public final boolean m35568W() {
        return (this.zzb & 32) != 0;
    }

    /* renamed from: X */
    public final String m35569X() {
        return this.zzi;
    }

    /* renamed from: Y */
    public final boolean m35570Y() {
        return (this.zzb & 64) != 0;
    }

    /* renamed from: Z */
    public final String m35571Z() {
        return this.zzj;
    }

    /* renamed from: a0 */
    public final boolean m35572a0() {
        return (this.zzb & 128) != 0;
    }

    /* renamed from: b0 */
    public final long m35573b0() {
        return this.zzk;
    }

    /* renamed from: e0 */
    public final /* synthetic */ void m35574e0(String str) {
        this.zzb |= 1;
        this.zzd = str;
    }

    /* renamed from: f0 */
    public final /* synthetic */ void m35575f0() {
        this.zzb &= -2;
        this.zzd = zzn.zzd;
    }

    /* renamed from: g0 */
    public final /* synthetic */ void m35576g0(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* renamed from: h0 */
    public final /* synthetic */ void m35577h0() {
        this.zzb &= -3;
        this.zze = zzn.zze;
    }

    /* renamed from: i0 */
    public final /* synthetic */ void m35578i0(String str) {
        this.zzb |= 4;
        this.zzf = str;
    }

    /* renamed from: j0 */
    public final /* synthetic */ void m35579j0() {
        this.zzb &= -5;
        this.zzf = zzn.zzf;
    }

    /* renamed from: k0 */
    public final /* synthetic */ void m35580k0(long j11) {
        this.zzb |= 8;
        this.zzg = j11;
    }
}
