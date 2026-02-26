package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.k6 */
/* loaded from: classes.dex */
public final class C9386k6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9386k6 zzi;
    private int zzb;
    private InterfaceC9560ua zzd = AbstractC9458oa.m35332y();
    private String zze = "";
    private long zzf;
    private long zzg;
    private int zzh;

    static {
        C9386k6 c9386k6 = new C9386k6();
        zzi = c9386k6;
        AbstractC9458oa.m35326s(C9386k6.class, c9386k6);
    }

    /* renamed from: M */
    public static C9369j6 m35084M() {
        return (C9369j6) zzi.m35341o();
    }

    /* renamed from: W */
    private final void m35086W() {
        InterfaceC9560ua interfaceC9560ua = this.zzd;
        if (interfaceC9560ua.zza()) {
            return;
        }
        this.zzd = AbstractC9458oa.m35333z(interfaceC9560ua);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zzb", "zzd", C9454o6.class, "zze", "zzf", "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new C9386k6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9369j6(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m35087C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final int m35088D() {
        return this.zzd.size();
    }

    /* renamed from: E */
    public final C9454o6 m35089E(int i11) {
        return (C9454o6) this.zzd.get(i11);
    }

    /* renamed from: F */
    public final String m35090F() {
        return this.zze;
    }

    /* renamed from: G */
    public final boolean m35091G() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: H */
    public final long m35092H() {
        return this.zzf;
    }

    /* renamed from: I */
    public final boolean m35093I() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: J */
    public final long m35094J() {
        return this.zzg;
    }

    /* renamed from: K */
    public final boolean m35095K() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: L */
    public final int m35096L() {
        return this.zzh;
    }

    /* renamed from: N */
    public final /* synthetic */ void m35097N(int i11, C9454o6 c9454o6) {
        c9454o6.getClass();
        m35086W();
        this.zzd.set(i11, c9454o6);
    }

    /* renamed from: O */
    public final /* synthetic */ void m35098O(C9454o6 c9454o6) {
        c9454o6.getClass();
        m35086W();
        this.zzd.add(c9454o6);
    }

    /* renamed from: P */
    public final /* synthetic */ void m35099P(Iterable iterable) {
        m35086W();
        AbstractC9356i9.m35035g(iterable, this.zzd);
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35100Q() {
        this.zzd = AbstractC9458oa.m35332y();
    }

    /* renamed from: R */
    public final /* synthetic */ void m35101R(int i11) {
        m35086W();
        this.zzd.remove(i11);
    }

    /* renamed from: S */
    public final /* synthetic */ void m35102S(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }

    /* renamed from: T */
    public final /* synthetic */ void m35103T(long j11) {
        this.zzb |= 2;
        this.zzf = j11;
    }

    /* renamed from: U */
    public final /* synthetic */ void m35104U(long j11) {
        this.zzb |= 4;
        this.zzg = j11;
    }
}
