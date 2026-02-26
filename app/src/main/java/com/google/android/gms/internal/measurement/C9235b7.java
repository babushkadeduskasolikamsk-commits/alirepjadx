package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.b7 */
/* loaded from: classes.dex */
public final class C9235b7 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9235b7 zzg;
    private InterfaceC9543ta zzb = AbstractC9458oa.m35330w();
    private InterfaceC9543ta zzd = AbstractC9458oa.m35330w();
    private InterfaceC9560ua zze = AbstractC9458oa.m35332y();
    private InterfaceC9560ua zzf = AbstractC9458oa.m35332y();

    static {
        C9235b7 c9235b7 = new C9235b7();
        zzg = c9235b7;
        AbstractC9458oa.m35326s(C9235b7.class, c9235b7);
    }

    /* renamed from: K */
    public static C9218a7 m34764K() {
        return (C9218a7) zzg.m35341o();
    }

    /* renamed from: L */
    public static C9235b7 m34765L() {
        return zzg;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzg, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zzb", "zzd", "zze", C9353i6.class, "zzf", C9269d7.class});
        }
        if (i12 == 3) {
            return new C9235b7();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9218a7(bArr);
        }
        if (i12 == 5) {
            return zzg;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m34767C() {
        return this.zzb;
    }

    /* renamed from: D */
    public final int m34768D() {
        return this.zzb.size();
    }

    /* renamed from: E */
    public final List m34769E() {
        return this.zzd;
    }

    /* renamed from: F */
    public final int m34770F() {
        return this.zzd.size();
    }

    /* renamed from: G */
    public final List m34771G() {
        return this.zze;
    }

    /* renamed from: H */
    public final int m34772H() {
        return this.zze.size();
    }

    /* renamed from: I */
    public final List m34773I() {
        return this.zzf;
    }

    /* renamed from: J */
    public final int m34774J() {
        return this.zzf.size();
    }

    /* renamed from: M */
    public final /* synthetic */ void m34775M(Iterable iterable) {
        InterfaceC9543ta interfaceC9543ta = this.zzb;
        if (!interfaceC9543ta.zza()) {
            this.zzb = AbstractC9458oa.m35331x(interfaceC9543ta);
        }
        AbstractC9356i9.m35035g(iterable, this.zzb);
    }

    /* renamed from: N */
    public final /* synthetic */ void m34776N() {
        this.zzb = AbstractC9458oa.m35330w();
    }

    /* renamed from: O */
    public final /* synthetic */ void m34777O(Iterable iterable) {
        InterfaceC9543ta interfaceC9543ta = this.zzd;
        if (!interfaceC9543ta.zza()) {
            this.zzd = AbstractC9458oa.m35331x(interfaceC9543ta);
        }
        AbstractC9356i9.m35035g(iterable, this.zzd);
    }

    /* renamed from: P */
    public final /* synthetic */ void m34778P() {
        this.zzd = AbstractC9458oa.m35330w();
    }

    /* renamed from: Q */
    public final /* synthetic */ void m34779Q(Iterable iterable) {
        InterfaceC9560ua interfaceC9560ua = this.zze;
        if (!interfaceC9560ua.zza()) {
            this.zze = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        AbstractC9356i9.m35035g(iterable, this.zze);
    }

    /* renamed from: R */
    public final /* synthetic */ void m34780R() {
        this.zze = AbstractC9458oa.m35332y();
    }

    /* renamed from: S */
    public final /* synthetic */ void m34781S(Iterable iterable) {
        InterfaceC9560ua interfaceC9560ua = this.zzf;
        if (!interfaceC9560ua.zza()) {
            this.zzf = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        AbstractC9356i9.m35035g(iterable, this.zzf);
    }

    /* renamed from: T */
    public final /* synthetic */ void m34782T() {
        this.zzf = AbstractC9458oa.m35332y();
    }
}
