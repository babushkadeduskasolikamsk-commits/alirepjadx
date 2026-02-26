package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.t3 */
/* loaded from: classes5.dex */
public final class C9536t3 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9536t3 zzi;
    private int zzb;
    private int zzd;
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzf = AbstractC9458oa.m35332y();
    private boolean zzg;
    private boolean zzh;

    static {
        C9536t3 c9536t3 = new C9536t3();
        zzi = c9536t3;
        AbstractC9458oa.m35326s(C9536t3.class, c9536t3);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zzb", "zzd", "zze", C9266d4.class, "zzf", C9569v3.class, "zzg", "zzh"});
        }
        if (i12 == 3) {
            return new C9536t3();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9519s3(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m35588C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m35589D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final List m35590E() {
        return this.zze;
    }

    /* renamed from: F */
    public final int m35591F() {
        return this.zze.size();
    }

    /* renamed from: G */
    public final C9266d4 m35592G(int i11) {
        return (C9266d4) this.zze.get(i11);
    }

    /* renamed from: H */
    public final List m35593H() {
        return this.zzf;
    }

    /* renamed from: I */
    public final int m35594I() {
        return this.zzf.size();
    }

    /* renamed from: J */
    public final C9569v3 m35595J(int i11) {
        return (C9569v3) this.zzf.get(i11);
    }

    /* renamed from: K */
    public final /* synthetic */ void m35596K(int i11, C9266d4 c9266d4) {
        c9266d4.getClass();
        InterfaceC9560ua interfaceC9560ua = this.zze;
        if (!interfaceC9560ua.zza()) {
            this.zze = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        this.zze.set(i11, c9266d4);
    }

    /* renamed from: L */
    public final /* synthetic */ void m35597L(int i11, C9569v3 c9569v3) {
        c9569v3.getClass();
        InterfaceC9560ua interfaceC9560ua = this.zzf;
        if (!interfaceC9560ua.zza()) {
            this.zzf = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        this.zzf.set(i11, c9569v3);
    }
}
