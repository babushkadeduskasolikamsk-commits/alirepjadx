package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.k4 */
/* loaded from: classes5.dex */
public final class C9384k4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9384k4 zzg;
    private int zzb;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        C9384k4 c9384k4 = new C9384k4();
        zzg = c9384k4;
        AbstractC9458oa.m35326s(C9384k4.class, c9384k4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zzd", C9469p4.f29243a, "zze", C9435n4.f29197a, "zzf", C9554u4.f29339a});
        }
        if (i12 == 3) {
            return new C9384k4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9367j4(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    /* renamed from: D */
    public final int m35078D() {
        int iM35510a = AbstractC9503r4.m35510a(this.zzd);
        if (iM35510a == 0) {
            return 1;
        }
        return iM35510a;
    }

    /* renamed from: E */
    public final int m35079E() {
        int iM35274a = AbstractC9452o4.m35274a(this.zze);
        if (iM35274a == 0) {
            return 1;
        }
        return iM35274a;
    }

    /* renamed from: F */
    public final int m35080F() {
        int iM35736a = AbstractC9570v4.m35736a(this.zzf);
        if (iM35736a == 0) {
            return 1;
        }
        return iM35736a;
    }
}
