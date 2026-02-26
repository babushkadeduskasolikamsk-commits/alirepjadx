package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m4 */
/* loaded from: classes5.dex */
public final class C9418m4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9418m4 zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        C9418m4 c9418m4 = new C9418m4();
        zzf = c9418m4;
        AbstractC9458oa.m35326s(C9418m4.class, c9418m4);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            InterfaceC9509ra interfaceC9509ra = C9469p4.f29243a;
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001", new Object[]{"zzb", "zzd", interfaceC9509ra, "zze", interfaceC9509ra});
        }
        if (i12 == 3) {
            return new C9418m4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9401l4(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: D */
    public final int m35154D() {
        int iM35510a = AbstractC9503r4.m35510a(this.zzd);
        if (iM35510a == 0) {
            return 1;
        }
        return iM35510a;
    }

    /* renamed from: E */
    public final int m35155E() {
        int iM35510a = AbstractC9503r4.m35510a(this.zze);
        if (iM35510a == 0) {
            return 1;
        }
        return iM35510a;
    }
}
