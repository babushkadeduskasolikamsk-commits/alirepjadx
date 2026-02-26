package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.v3 */
/* loaded from: classes5.dex */
public final class C9569v3 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9569v3 zzl;
    private int zzb;
    private int zzd;
    private String zze = "";
    private InterfaceC9560ua zzf = AbstractC9458oa.m35332y();
    private boolean zzg;
    private C9232b4 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static {
        C9569v3 c9569v3 = new C9569v3();
        zzl = c9569v3;
        AbstractC9458oa.m35326s(C9569v3.class, c9569v3);
    }

    /* renamed from: O */
    public static C9553u3 m35720O() {
        return (C9553u3) zzl.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzl, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zzb", "zzd", "zze", "zzf", C9601x3.class, "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i12 == 3) {
            return new C9569v3();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9553u3(bArr);
        }
        if (i12 == 5) {
            return zzl;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35722C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m35723D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final String m35724E() {
        return this.zze;
    }

    /* renamed from: F */
    public final List m35725F() {
        return this.zzf;
    }

    /* renamed from: G */
    public final int m35726G() {
        return this.zzf.size();
    }

    /* renamed from: H */
    public final C9601x3 m35727H(int i11) {
        return (C9601x3) this.zzf.get(i11);
    }

    /* renamed from: I */
    public final boolean m35728I() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: J */
    public final C9232b4 m35729J() {
        C9232b4 c9232b4 = this.zzh;
        return c9232b4 == null ? C9232b4.m34743L() : c9232b4;
    }

    /* renamed from: K */
    public final boolean m35730K() {
        return this.zzi;
    }

    /* renamed from: L */
    public final boolean m35731L() {
        return this.zzj;
    }

    /* renamed from: M */
    public final boolean m35732M() {
        return (this.zzb & 64) != 0;
    }

    /* renamed from: N */
    public final boolean m35733N() {
        return this.zzk;
    }

    /* renamed from: P */
    public final /* synthetic */ void m35734P(String str) {
        this.zzb |= 2;
        this.zze = str;
    }

    /* renamed from: Q */
    public final /* synthetic */ void m35735Q(int i11, C9601x3 c9601x3) {
        c9601x3.getClass();
        InterfaceC9560ua interfaceC9560ua = this.zzf;
        if (!interfaceC9560ua.zza()) {
            this.zzf = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        this.zzf.set(i11, c9601x3);
    }
}
