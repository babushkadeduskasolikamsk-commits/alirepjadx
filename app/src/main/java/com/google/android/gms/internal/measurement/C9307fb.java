package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.fb */
/* loaded from: classes5.dex */
public final class C9307fb {

    /* renamed from: a */
    public final C9290eb f29048a;

    public C9307fb(zzos zzosVar, Object obj, zzos zzosVar2, Object obj2) {
        this.f29048a = new C9290eb(zzosVar, "", zzosVar2, "");
    }

    /* renamed from: a */
    public static C9307fb m34937a(zzos zzosVar, Object obj, zzos zzosVar2, Object obj2) {
        return new C9307fb(zzosVar, "", zzosVar2, "");
    }

    /* renamed from: b */
    public static void m34938b(AbstractC9607x9 abstractC9607x9, C9290eb c9290eb, Object obj, Object obj2) {
        C9340ha.m34994c(abstractC9607x9, c9290eb.f29018a, 1, obj);
        C9340ha.m34994c(abstractC9607x9, c9290eb.f29020c, 2, obj2);
    }

    /* renamed from: c */
    public static int m34939c(C9290eb c9290eb, Object obj, Object obj2) {
        return C9340ha.m34995d(c9290eb.f29018a, 1, obj) + C9340ha.m34995d(c9290eb.f29020c, 2, obj2);
    }

    /* renamed from: d */
    public final int m34940d(int i11, Object obj, Object obj2) {
        C9290eb c9290eb = this.f29048a;
        int iM36160E = AbstractC9607x9.m36160E(i11 << 3);
        int iM34939c = m34939c(c9290eb, obj, obj2);
        return iM36160E + AbstractC9607x9.m36160E(iM34939c) + iM34939c;
    }

    /* renamed from: e */
    public final C9290eb m34941e() {
        return this.f29048a;
    }
}
