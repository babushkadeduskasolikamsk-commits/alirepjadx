package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.d7 */
/* loaded from: classes.dex */
public final class C9269d7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9269d7 zzf;
    private int zzb;
    private int zzd;
    private InterfaceC9543ta zze = AbstractC9458oa.m35330w();

    static {
        C9269d7 c9269d7 = new C9269d7();
        zzf = c9269d7;
        AbstractC9458oa.m35326s(C9269d7.class, c9269d7);
    }

    /* renamed from: H */
    public static C9252c7 m34860H() {
        return (C9252c7) zzf.m35341o();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i12 == 3) {
            return new C9269d7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9252c7(bArr);
        }
        if (i12 == 5) {
            return zzf;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m34862C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final int m34863D() {
        return this.zzd;
    }

    /* renamed from: E */
    public final List m34864E() {
        return this.zze;
    }

    /* renamed from: F */
    public final int m34865F() {
        return this.zze.size();
    }

    /* renamed from: G */
    public final long m34866G(int i11) {
        return this.zze.mo35605c0(i11);
    }

    /* renamed from: I */
    public final /* synthetic */ void m34867I(int i11) {
        this.zzb |= 1;
        this.zzd = i11;
    }

    /* renamed from: J */
    public final /* synthetic */ void m34868J(Iterable iterable) {
        InterfaceC9543ta interfaceC9543ta = this.zze;
        if (!interfaceC9543ta.zza()) {
            this.zze = AbstractC9458oa.m35331x(interfaceC9543ta);
        }
        AbstractC9356i9.m35035g(iterable, this.zze);
    }
}
