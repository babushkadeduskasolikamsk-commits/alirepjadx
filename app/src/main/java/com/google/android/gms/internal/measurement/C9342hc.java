package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.measurement.hc */
/* loaded from: classes.dex */
public final class C9342hc {

    /* renamed from: f */
    public static final C9342hc f29088f = new C9342hc(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f29089a;

    /* renamed from: b */
    public int[] f29090b;

    /* renamed from: c */
    public Object[] f29091c;

    /* renamed from: d */
    public int f29092d = -1;

    /* renamed from: e */
    public boolean f29093e;

    public C9342hc(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f29089a = i11;
        this.f29090b = iArr;
        this.f29091c = objArr;
        this.f29093e = z11;
    }

    /* renamed from: a */
    public static C9342hc m35001a() {
        return f29088f;
    }

    /* renamed from: b */
    public static C9342hc m35002b() {
        return new C9342hc(0, new int[8], new Object[8], true);
    }

    /* renamed from: c */
    public static C9342hc m35003c(C9342hc c9342hc, C9342hc c9342hc2) {
        int i11 = c9342hc.f29089a + c9342hc2.f29089a;
        int[] iArrCopyOf = Arrays.copyOf(c9342hc.f29090b, i11);
        System.arraycopy(c9342hc2.f29090b, 0, iArrCopyOf, c9342hc.f29089a, c9342hc2.f29089a);
        Object[] objArrCopyOf = Arrays.copyOf(c9342hc.f29091c, i11);
        System.arraycopy(c9342hc2.f29091c, 0, objArrCopyOf, c9342hc.f29089a, c9342hc2.f29089a);
        return new C9342hc(i11, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: d */
    public final void m35004d() {
        if (this.f29093e) {
            this.f29093e = false;
        }
    }

    /* renamed from: e */
    public final void m35005e() {
        if (!this.f29093e) {
            throw new UnsupportedOperationException();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9342hc)) {
            return false;
        }
        C9342hc c9342hc = (C9342hc) obj;
        int i11 = this.f29089a;
        if (i11 == c9342hc.f29089a) {
            int[] iArr = this.f29090b;
            int[] iArr2 = c9342hc.f29090b;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    Object[] objArr = this.f29091c;
                    Object[] objArr2 = c9342hc.f29091c;
                    int i13 = this.f29089a;
                    for (int i14 = 0; i14 < i13; i14++) {
                        if (objArr[i14].equals(objArr2[i14])) {
                        }
                    }
                    return true;
                }
                if (iArr[i12] != iArr2[i12]) {
                    break;
                }
                i12++;
            }
        }
        return false;
    }

    /* renamed from: f */
    public final void m35006f(InterfaceC9494qc interfaceC9494qc) {
        if (this.f29089a != 0) {
            for (int i11 = 0; i11 < this.f29089a; i11++) {
                int i12 = this.f29090b[i11];
                Object obj = this.f29091c[i11];
                int i13 = i12 & 7;
                int i14 = i12 >>> 3;
                if (i13 == 0) {
                    interfaceC9494qc.mo35447d(i14, ((Long) obj).longValue());
                } else if (i13 == 1) {
                    interfaceC9494qc.mo35460q(i14, ((Long) obj).longValue());
                } else if (i13 == 2) {
                    interfaceC9494qc.mo35462s(i14, (zzlg) obj);
                } else if (i13 == 3) {
                    interfaceC9494qc.mo35450g(i14);
                    ((C9342hc) obj).m35006f(interfaceC9494qc);
                    interfaceC9494qc.mo35451h(i14);
                } else {
                    if (i13 != 5) {
                        throw new RuntimeException(new zzmp("Protocol message tag had invalid wire type."));
                    }
                    interfaceC9494qc.mo35464u(i14, ((Integer) obj).intValue());
                }
            }
        }
    }

    /* renamed from: g */
    public final int m35007g() {
        int i11 = this.f29092d;
        if (i11 != -1) {
            return i11;
        }
        int iM36160E = 0;
        for (int i12 = 0; i12 < this.f29089a; i12++) {
            int i13 = this.f29090b[i12] >>> 3;
            zzlg zzlgVar = (zzlg) this.f29091c[i12];
            int iM36160E2 = AbstractC9607x9.m36160E(8);
            int iM36160E3 = AbstractC9607x9.m36160E(16) + AbstractC9607x9.m36160E(i13);
            int iM36160E4 = AbstractC9607x9.m36160E(24);
            int iZzc = zzlgVar.zzc();
            iM36160E += iM36160E2 + iM36160E2 + iM36160E3 + iM36160E4 + AbstractC9607x9.m36160E(iZzc) + iZzc;
        }
        this.f29092d = iM36160E;
        return iM36160E;
    }

    /* renamed from: h */
    public final int m35008h() {
        int iM36160E;
        int iM36161a;
        int iM36160E2;
        int i11 = this.f29092d;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f29089a; i13++) {
            int i14 = this.f29090b[i13];
            int i15 = i14 >>> 3;
            int i16 = i14 & 7;
            if (i16 != 0) {
                if (i16 == 1) {
                    ((Long) this.f29091c[i13]).getClass();
                    iM36160E2 = AbstractC9607x9.m36160E(i15 << 3) + 8;
                } else if (i16 == 2) {
                    int i17 = i15 << 3;
                    zzlg zzlgVar = (zzlg) this.f29091c[i13];
                    int iM36160E3 = AbstractC9607x9.m36160E(i17);
                    int iZzc = zzlgVar.zzc();
                    iM36160E2 = iM36160E3 + AbstractC9607x9.m36160E(iZzc) + iZzc;
                } else if (i16 == 3) {
                    int iM36160E4 = AbstractC9607x9.m36160E(i15 << 3);
                    iM36160E = iM36160E4 + iM36160E4;
                    iM36161a = ((C9342hc) this.f29091c[i13]).m35008h();
                } else {
                    if (i16 != 5) {
                        throw new IllegalStateException(new zzmp("Protocol message tag had invalid wire type."));
                    }
                    ((Integer) this.f29091c[i13]).getClass();
                    iM36160E2 = AbstractC9607x9.m36160E(i15 << 3) + 4;
                }
                i12 += iM36160E2;
            } else {
                int i18 = i15 << 3;
                long jLongValue = ((Long) this.f29091c[i13]).longValue();
                iM36160E = AbstractC9607x9.m36160E(i18);
                iM36161a = AbstractC9607x9.m36161a(jLongValue);
            }
            iM36160E2 = iM36160E + iM36161a;
            i12 += iM36160E2;
        }
        this.f29092d = i12;
        return i12;
    }

    public final int hashCode() {
        int i11 = this.f29089a;
        int i12 = i11 + 527;
        int[] iArr = this.f29090b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = ((i12 * 31) + i13) * 31;
        Object[] objArr = this.f29091c;
        int i16 = this.f29089a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }

    /* renamed from: i */
    public final void m35009i(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f29089a; i12++) {
            AbstractC9442nb.m35229b(sb2, i11, String.valueOf(this.f29090b[i12] >>> 3), this.f29091c[i12]);
        }
    }

    /* renamed from: j */
    public final void m35010j(int i11, Object obj) {
        m35005e();
        m35012l(this.f29089a + 1);
        int[] iArr = this.f29090b;
        int i12 = this.f29089a;
        iArr[i12] = i11;
        this.f29091c[i12] = obj;
        this.f29089a = i12 + 1;
    }

    /* renamed from: k */
    public final C9342hc m35011k(C9342hc c9342hc) {
        if (c9342hc.equals(f29088f)) {
            return this;
        }
        m35005e();
        int i11 = this.f29089a + c9342hc.f29089a;
        m35012l(i11);
        System.arraycopy(c9342hc.f29090b, 0, this.f29090b, this.f29089a, c9342hc.f29089a);
        System.arraycopy(c9342hc.f29091c, 0, this.f29091c, this.f29089a, c9342hc.f29089a);
        this.f29089a = i11;
        return this;
    }

    /* renamed from: l */
    public final void m35012l(int i11) {
        int[] iArr = this.f29090b;
        if (i11 > iArr.length) {
            int i12 = this.f29089a;
            int i13 = i12 + (i12 / 2);
            if (i13 >= i11) {
                i11 = i13;
            }
            if (i11 < 8) {
                i11 = 8;
            }
            this.f29090b = Arrays.copyOf(iArr, i11);
            this.f29091c = Arrays.copyOf(this.f29091c, i11);
        }
    }
}
