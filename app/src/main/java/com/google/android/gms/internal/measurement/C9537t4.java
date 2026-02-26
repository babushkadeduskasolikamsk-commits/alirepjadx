package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.t4 */
/* loaded from: classes5.dex */
public final class C9537t4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9537t4 zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        C9537t4 c9537t4 = new C9537t4();
        zzf = c9537t4;
        AbstractC9458oa.m35326s(C9537t4.class, c9537t4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new C9537t4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9520s4(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final String m35599C() {
        return this.zzd;
    }
}
