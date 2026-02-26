package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.g6 */
/* loaded from: classes.dex */
public final class C9319g6 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9319g6 zzd;
    private InterfaceC9560ua zzb = AbstractC9458oa.m35332y();

    static {
        C9319g6 c9319g6 = new C9319g6();
        zzd = c9319g6;
        AbstractC9458oa.m35326s(C9319g6.class, c9319g6);
    }

    /* renamed from: D */
    public static C9635z5 m34950D() {
        return (C9635z5) zzd.m35341o();
    }

    /* renamed from: E */
    public static C9319g6 m34951E() {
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
            return AbstractC9458oa.m35327t(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", C9268d6.class});
        }
        if (i12 == 3) {
            return new C9319g6();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9635z5(bArr);
        }
        if (i12 == 5) {
            return zzd;
        }
        throw null;
    }

    /* renamed from: C */
    public final List m34953C() {
        return this.zzb;
    }

    /* renamed from: F */
    public final /* synthetic */ void m34954F(Iterable iterable) {
        InterfaceC9560ua interfaceC9560ua = this.zzb;
        if (!interfaceC9560ua.zza()) {
            this.zzb = AbstractC9458oa.m35333z(interfaceC9560ua);
        }
        AbstractC9356i9.m35035g(iterable, this.zzb);
    }
}
