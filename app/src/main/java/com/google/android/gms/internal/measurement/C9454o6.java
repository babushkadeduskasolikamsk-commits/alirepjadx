package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.o6 */
/* loaded from: classes.dex */
public final class C9454o6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9454o6 zzj;
    private int zzb;
    private long zzf;
    private float zzg;
    private double zzh;
    private String zzd = "";
    private String zze = "";
    private InterfaceC9560ua zzi = AbstractC9458oa.m35332y();

    static {
        C9454o6 c9454o6 = new C9454o6();
        zzj = c9454o6;
        AbstractC9458oa.m35326s(C9454o6.class, c9454o6);
    }

    /* renamed from: O */
    public static C9437n6 m35295O() {
        return (C9437n6) zzj.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", C9454o6.class});
        }
        if (i12 == 3) {
            return new C9454o6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9437n6(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35297C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final String m35298D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final boolean m35299E() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: F */
    public final String m35300F() {
        return this.zze;
    }

    /* renamed from: G */
    public final boolean m35301G() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: H */
    public final long m35302H() {
        return this.zzf;
    }

    /* renamed from: I */
    public final boolean m35303I() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: J */
    public final float m35304J() {
        return this.zzg;
    }

    /* renamed from: K */
    public final boolean m35305K() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: L */
    public final double m35306L() {
        return this.zzh;
    }

    /* renamed from: M */
    public final List m35307M() {
        return this.zzi;
    }

    /* renamed from: N */
    public final int m35308N() {
        return this.zzi.size();
    }

    /* renamed from: P */
    public final /* synthetic */ void m35309P(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35310Q(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zze = str;
    }

    /* renamed from: R */
    public final /* synthetic */ void m35311R() {
        this.zzb &= -3;
        this.zze = zzj.zze;
    }

    /* renamed from: S */
    public final /* synthetic */ void m35312S(long j11) {
        this.zzb |= 4;
        this.zzf = j11;
    }

    /* renamed from: T */
    public final /* synthetic */ void m35313T() {
        this.zzb &= -5;
        this.zzf = 0L;
    }

    /* renamed from: U */
    public final /* synthetic */ void m35314U(double d11) {
        this.zzb |= 16;
        this.zzh = d11;
    }

    /* renamed from: V */
    public final /* synthetic */ void m35315V() {
        this.zzb &= -17;
        this.zzh = 0.0d;
    }

    /* renamed from: W */
    public final /* synthetic */ void m35316W(C9454o6 c9454o6) {
        c9454o6.getClass();
        m35319a0();
        this.zzi.add(c9454o6);
    }

    /* renamed from: X */
    public final /* synthetic */ void m35317X(Iterable iterable) {
        m35319a0();
        AbstractC9356i9.m35035g(iterable, this.zzi);
    }

    /* renamed from: Y */
    public final /* synthetic */ void m35318Y() {
        this.zzi = AbstractC9458oa.m35332y();
    }

    /* renamed from: a0 */
    public final void m35319a0() {
        InterfaceC9560ua interfaceC9560ua = this.zzi;
        if (interfaceC9560ua.zza()) {
            return;
        }
        this.zzi = AbstractC9458oa.m35333z(interfaceC9560ua);
    }
}
