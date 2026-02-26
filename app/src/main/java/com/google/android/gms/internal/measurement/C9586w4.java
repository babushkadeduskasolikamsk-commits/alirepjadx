package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w4 */
/* loaded from: classes5.dex */
public final class C9586w4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9586w4 zzi;
    private int zzb;
    private boolean zzg;
    private InterfaceC9560ua zzd = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzf = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzh = AbstractC9458oa.m35332y();

    static {
        C9586w4 c9586w4 = new C9586w4();
        zzi = c9586w4;
        AbstractC9458oa.m35326s(C9586w4.class, c9586w4);
    }

    /* renamed from: I */
    public static C9586w4 m35924I() {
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
            return AbstractC9458oa.m35327t(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0004\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဇ\u0000\u0005\u001b", new Object[]{"zzb", "zzd", C9384k4.class, "zze", C9418m4.class, "zzf", C9537t4.class, "zzg", "zzh", C9384k4.class});
        }
        if (i12 == 3) {
            return new C9586w4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9351i4(bArr);
        }
        if (i12 == 5) {
            return zzi;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m35926C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final List m35927D() {
        return this.zze;
    }

    /* renamed from: E */
    public final List m35928E() {
        return this.zzf;
    }

    /* renamed from: F */
    public final boolean m35929F() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: G */
    public final boolean m35930G() {
        return this.zzg;
    }

    /* renamed from: H */
    public final List m35931H() {
        return this.zzh;
    }
}
