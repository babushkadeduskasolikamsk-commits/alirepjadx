package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.x7 */
/* loaded from: classes.dex */
public final class C9605x7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9605x7 zzj;
    private int zzb;
    private int zzd;
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();
    private String zzf = "";
    private String zzg = "";
    private boolean zzh;
    private double zzi;

    static {
        C9605x7 c9605x7 = new C9605x7();
        zzj = c9605x7;
        AbstractC9458oa.m35326s(C9605x7.class, c9605x7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzj, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zzb", "zzd", C9573v7.f29353a, "zze", C9605x7.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i12 == 3) {
            return new C9605x7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9557u7(bArr);
        }
        if (i12 == 5) {
            return zzj;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m36151C() {
        return this.zze;
    }

    /* renamed from: D */
    public final String m36152D() {
        return this.zzf;
    }

    /* renamed from: E */
    public final boolean m36153E() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: F */
    public final String m36154F() {
        return this.zzg;
    }

    /* renamed from: G */
    public final boolean m36155G() {
        return (this.zzb & 8) != 0;
    }

    /* renamed from: H */
    public final boolean m36156H() {
        return this.zzh;
    }

    /* renamed from: I */
    public final boolean m36157I() {
        return (this.zzb & 16) != 0;
    }

    /* renamed from: J */
    public final double m36158J() {
        return this.zzi;
    }

    /* renamed from: L */
    public final int m36159L() {
        int iM36107a = AbstractC9589w7.m36107a(this.zzd);
        if (iM36107a == 0) {
            return 1;
        }
        return iM36107a;
    }
}
