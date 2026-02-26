package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.m6 */
/* loaded from: classes.dex */
public final class C9420m6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9420m6 zzf;
    private int zzb;
    private String zzd = "";
    private long zze;

    static {
        C9420m6 c9420m6 = new C9420m6();
        zzf = c9420m6;
        AbstractC9458oa.m35326s(C9420m6.class, c9420m6);
    }

    /* renamed from: C */
    public static C9403l6 m35162C() {
        return (C9403l6) zzf.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new C9420m6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9403l6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: D */
    public final /* synthetic */ void m35164D(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zzd = str;
    }

    /* renamed from: E */
    public final /* synthetic */ void m35165E(long j11) {
        this.zzb |= 2;
        this.zze = j11;
    }
}
