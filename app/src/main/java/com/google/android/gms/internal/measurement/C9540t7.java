package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.t7 */
/* loaded from: classes.dex */
public final class C9540t7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9540t7 zzf;
    private int zzb;
    private InterfaceC9560ua zzd = AbstractC9458oa.m35332y();
    private C9455o7 zze;

    static {
        C9540t7 c9540t7 = new C9540t7();
        zzf = c9540t7;
        AbstractC9458oa.m35326s(C9540t7.class, c9540t7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zzd", C9605x7.class, "zze"});
        }
        if (i12 == 3) {
            return new C9540t7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9506r7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m35601C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final C9455o7 m35602D() {
        C9455o7 c9455o7 = this.zze;
        return c9455o7 == null ? C9455o7.m35320E() : c9455o7;
    }
}
