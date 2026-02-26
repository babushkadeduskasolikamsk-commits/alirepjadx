package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.q7 */
/* loaded from: classes.dex */
public final class C9489q7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9489q7 zzf;
    private int zzb;
    private String zzd = "";
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();

    static {
        C9489q7 c9489q7 = new C9489q7();
        zzf = c9489q7;
        AbstractC9458oa.m35326s(C9489q7.class, c9489q7);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzb", "zzd", "zze", C9605x7.class});
        }
        if (i12 == 3) {
            return new C9489q7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9472p7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m35430C() {
        return this.zzd;
    }

    /* renamed from: D */
    public final List m35431D() {
        return this.zze;
    }
}
