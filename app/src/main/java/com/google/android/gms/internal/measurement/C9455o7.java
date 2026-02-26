package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.o7 */
/* loaded from: classes.dex */
public final class C9455o7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9455o7 zzd;
    private InterfaceC9560ua zzb = AbstractC9458oa.m35332y();

    static {
        C9455o7 c9455o7 = new C9455o7();
        zzd = c9455o7;
        AbstractC9458oa.m35326s(C9455o7.class, c9455o7);
    }

    /* renamed from: E */
    public static C9455o7 m35320E() {
        return zzd;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C9489q7.class});
        }
        if (i12 == 3) {
            return new C9455o7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9438n7(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m35322C() {
        return this.zzb;
    }

    /* renamed from: D */
    public final int m35323D() {
        return this.zzb.size();
    }
}
