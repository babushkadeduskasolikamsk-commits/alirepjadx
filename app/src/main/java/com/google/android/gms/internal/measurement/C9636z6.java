package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.z6 */
/* loaded from: classes5.dex */
public final class C9636z6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9636z6 zzf;
    private int zzb;
    private int zzd = 1;
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();

    static {
        C9636z6 c9636z6 = new C9636z6();
        zzf = c9636z6;
        AbstractC9458oa.m35326s(C9636z6.class, c9636z6);
    }

    /* renamed from: C */
    public static C9604x6 m36240C() {
        return (C9604x6) zzf.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zzb", "zzd", C9620y6.f29465a, "zze", C9420m6.class});
        }
        if (i12 == 3) {
            return new C9636z6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9604x6(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: D */
    public final /* synthetic */ void m36242D(C9420m6 c9420m6) {
        c9420m6.getClass();
        InterfaceC9560ua interfaceC9560ua = this.zze;
        if (!interfaceC9560ua.zza()) {
            this.zze = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        this.zze.add(c9420m6);
    }
}
