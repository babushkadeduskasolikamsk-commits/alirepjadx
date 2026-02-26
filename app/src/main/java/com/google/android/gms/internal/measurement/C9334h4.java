package com.google.android.gms.internal.measurement;

import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.h4 */
/* loaded from: classes5.dex */
public final class C9334h4 extends AbstractC9458oa implements InterfaceC9425mb {
    private static final C9334h4 zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private InterfaceC9560ua zzg = AbstractC9458oa.m35332y();

    static {
        C9334h4 c9334h4 = new C9334h4();
        zzh = c9334h4;
        AbstractC9458oa.m35326s(C9334h4.class, c9334h4);
    }

    /* renamed from: J */
    public static C9334h4 m34975J() {
        return zzh;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9458oa
    /* renamed from: B */
    public final Object mo34707B(int i11, Object obj, Object obj2) {
        int i12 = i11 - 1;
        if (i12 == 0) {
            return (byte) 1;
        }
        if (i12 == 2) {
            return AbstractC9458oa.m35327t(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", C9300f4.f29042a, "zze", "zzf", "zzg"});
        }
        if (i12 == 3) {
            return new C9334h4();
        }
        byte[] bArr = null;
        if (i12 == 4) {
            return new C9283e4(bArr);
        }
        if (i12 == 5) {
            return zzh;
        }
        throw null;
    }

    /* renamed from: C */
    public final boolean m34977C() {
        return (this.zzb & 1) != 0;
    }

    /* renamed from: D */
    public final boolean m34978D() {
        return (this.zzb & 2) != 0;
    }

    /* renamed from: E */
    public final String m34979E() {
        return this.zze;
    }

    /* renamed from: F */
    public final boolean m34980F() {
        return (this.zzb & 4) != 0;
    }

    /* renamed from: G */
    public final boolean m34981G() {
        return this.zzf;
    }

    /* renamed from: H */
    public final List m34982H() {
        return this.zzg;
    }

    /* renamed from: I */
    public final int m34983I() {
        return this.zzg.size();
    }

    /* renamed from: L */
    public final int m34984L() {
        int iM34948a = AbstractC9317g4.m34948a(this.zzd);
        if (iM34948a == 0) {
            return 1;
        }
        return iM34948a;
    }
}
