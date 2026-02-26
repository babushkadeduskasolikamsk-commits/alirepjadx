package t50;

/* renamed from: t50.b */
/* loaded from: classes5.dex */
public final class C21769b {

    /* renamed from: a */
    public final C21768a f64204a;

    /* renamed from: b */
    public final int[] f64205b;

    public C21769b(C21768a c21768a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f64204a = c21768a;
        int length = iArr.length;
        int i11 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f64205b = iArr;
            return;
        }
        while (i11 < length && iArr[i11] == 0) {
            i11++;
        }
        if (i11 == length) {
            this.f64205b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i11];
        this.f64205b = iArr2;
        System.arraycopy(iArr, i11, iArr2, 0, iArr2.length);
    }

    /* renamed from: a */
    public C21769b m69610a(C21769b c21769b) {
        if (!this.f64204a.equals(c21769b.f64204a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m69616g()) {
            return c21769b;
        }
        if (c21769b.m69616g()) {
            return this;
        }
        int[] iArr = this.f64205b;
        int[] iArr2 = c21769b.f64205b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i11 = length; i11 < iArr.length; i11++) {
            iArr3[i11] = C21768a.m69600a(iArr2[i11 - length], iArr[i11]);
        }
        return new C21769b(this.f64204a, iArr3);
    }

    /* renamed from: b */
    public C21769b[] m69611b(C21769b c21769b) {
        if (!this.f64204a.equals(c21769b.f64204a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c21769b.m69616g()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C21769b c21769bM69606g = this.f64204a.m69606g();
        int iM69607h = this.f64204a.m69607h(c21769b.m69613d(c21769b.m69615f()));
        C21769b c21769bM69610a = this;
        while (c21769bM69610a.m69615f() >= c21769b.m69615f() && !c21769bM69610a.m69616g()) {
            int iM69615f = c21769bM69610a.m69615f() - c21769b.m69615f();
            int iM69609j = this.f64204a.m69609j(c21769bM69610a.m69613d(c21769bM69610a.m69615f()), iM69607h);
            C21769b c21769bM69619j = c21769b.m69619j(iM69615f, iM69609j);
            c21769bM69606g = c21769bM69606g.m69610a(this.f64204a.m69601b(iM69615f, iM69609j));
            c21769bM69610a = c21769bM69610a.m69610a(c21769bM69619j);
        }
        return new C21769b[]{c21769bM69606g, c21769bM69610a};
    }

    /* renamed from: c */
    public int m69612c(int i11) {
        if (i11 == 0) {
            return m69613d(0);
        }
        if (i11 == 1) {
            int iM69600a = 0;
            for (int i12 : this.f64205b) {
                iM69600a = C21768a.m69600a(iM69600a, i12);
            }
            return iM69600a;
        }
        int[] iArr = this.f64205b;
        int iM69600a2 = iArr[0];
        int length = iArr.length;
        for (int i13 = 1; i13 < length; i13++) {
            iM69600a2 = C21768a.m69600a(this.f64204a.m69609j(i11, iM69600a2), this.f64205b[i13]);
        }
        return iM69600a2;
    }

    /* renamed from: d */
    public int m69613d(int i11) {
        return this.f64205b[(r0.length - 1) - i11];
    }

    /* renamed from: e */
    public int[] m69614e() {
        return this.f64205b;
    }

    /* renamed from: f */
    public int m69615f() {
        return this.f64205b.length - 1;
    }

    /* renamed from: g */
    public boolean m69616g() {
        return this.f64205b[0] == 0;
    }

    /* renamed from: h */
    public C21769b m69617h(int i11) {
        if (i11 == 0) {
            return this.f64204a.m69606g();
        }
        if (i11 == 1) {
            return this;
        }
        int length = this.f64205b.length;
        int[] iArr = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f64204a.m69609j(this.f64205b[i12], i11);
        }
        return new C21769b(this.f64204a, iArr);
    }

    /* renamed from: i */
    public C21769b m69618i(C21769b c21769b) {
        if (!this.f64204a.equals(c21769b.f64204a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m69616g() || c21769b.m69616g()) {
            return this.f64204a.m69606g();
        }
        int[] iArr = this.f64205b;
        int length = iArr.length;
        int[] iArr2 = c21769b.f64205b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = iArr[i11];
            for (int i13 = 0; i13 < length2; i13++) {
                int i14 = i11 + i13;
                iArr3[i14] = C21768a.m69600a(iArr3[i14], this.f64204a.m69609j(i12, iArr2[i13]));
            }
        }
        return new C21769b(this.f64204a, iArr3);
    }

    /* renamed from: j */
    public C21769b m69619j(int i11, int i12) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        if (i12 == 0) {
            return this.f64204a.m69606g();
        }
        int length = this.f64205b.length;
        int[] iArr = new int[i11 + length];
        for (int i13 = 0; i13 < length; i13++) {
            iArr[i13] = this.f64204a.m69609j(this.f64205b[i13], i12);
        }
        return new C21769b(this.f64204a, iArr);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m69615f() * 8);
        for (int iM69615f = m69615f(); iM69615f >= 0; iM69615f--) {
            int iM69613d = m69613d(iM69615f);
            if (iM69613d != 0) {
                if (iM69613d < 0) {
                    sb2.append(" - ");
                    iM69613d = -iM69613d;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM69615f == 0 || iM69613d != 1) {
                    int iM69608i = this.f64204a.m69608i(iM69613d);
                    if (iM69608i == 0) {
                        sb2.append('1');
                    } else if (iM69608i == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM69608i);
                    }
                }
                if (iM69615f != 0) {
                    if (iM69615f == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM69615f);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
