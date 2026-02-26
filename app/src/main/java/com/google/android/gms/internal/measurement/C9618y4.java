package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.y4 */
/* loaded from: classes5.dex */
public final class C9618y4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9618y4 zzg;
    private int zzb;
    private String zzd = "";
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();
    private boolean zzf;

    static {
        C9618y4 c9618y4 = new C9618y4();
        zzg = c9618y4;
        AbstractC9458oa.m35326s(C9618y4.class, c9618y4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zzb", "zzd", "zze", C9352i5.class, "zzf"});
        }
        if (i12 == 3) {
            return new C9618y4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9602x4(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m36172C() {
        return this.zzd;
    }
}
