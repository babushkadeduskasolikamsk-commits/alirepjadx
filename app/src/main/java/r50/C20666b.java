package r50;

import java.util.Arrays;

/* renamed from: r50.b */
/* loaded from: classes5.dex */
public final class C20666b implements Cloneable {

    /* renamed from: a */
    public final int f60850a;

    /* renamed from: b */
    public final int f60851b;

    /* renamed from: c */
    public final int f60852c;

    /* renamed from: d */
    public final int[] f60853d;

    public C20666b(int i11) {
        this(i11, i11);
    }

    /* renamed from: a */
    public final String m66125a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f60851b * (this.f60850a + 1));
        for (int i11 = 0; i11 < this.f60851b; i11++) {
            for (int i12 = 0; i12 < this.f60850a; i12++) {
                sb2.append(m66128e(i12, i11) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C20666b clone() {
        return new C20666b(this.f60850a, this.f60851b, this.f60852c, (int[]) this.f60853d.clone());
    }

    /* renamed from: d */
    public void m66127d(int i11, int i12) {
        int i13 = (i12 * this.f60852c) + (i11 / 32);
        int[] iArr = this.f60853d;
        iArr[i13] = (1 << (i11 & 31)) ^ iArr[i13];
    }

    /* renamed from: e */
    public boolean m66128e(int i11, int i12) {
        return ((this.f60853d[(i12 * this.f60852c) + (i11 / 32)] >>> (i11 & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20666b)) {
            return false;
        }
        C20666b c20666b = (C20666b) obj;
        return this.f60850a == c20666b.f60850a && this.f60851b == c20666b.f60851b && this.f60852c == c20666b.f60852c && Arrays.equals(this.f60853d, c20666b.f60853d);
    }

    /* renamed from: f */
    public int[] m66129f() {
        int length = this.f60853d.length - 1;
        while (length >= 0 && this.f60853d[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i11 = this.f60852c;
        int i12 = length / i11;
        int i13 = (length % i11) << 5;
        int i14 = 31;
        while ((this.f60853d[length] >>> i14) == 0) {
            i14--;
        }
        return new int[]{i13 + i14, i12};
    }

    /* renamed from: h */
    public int m66130h() {
        return this.f60851b;
    }

    public int hashCode() {
        int i11 = this.f60850a;
        return (((((((i11 * 31) + i11) * 31) + this.f60851b) * 31) + this.f60852c) * 31) + Arrays.hashCode(this.f60853d);
    }

    /* renamed from: j */
    public int[] m66131j() {
        int[] iArr;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            iArr = this.f60853d;
            if (i12 >= iArr.length || iArr[i12] != 0) {
                break;
            }
            i12++;
        }
        if (i12 == iArr.length) {
            return null;
        }
        int i13 = this.f60852c;
        int i14 = i12 / i13;
        int i15 = (i12 % i13) << 5;
        while ((iArr[i12] << (31 - i11)) == 0) {
            i11++;
        }
        return new int[]{i15 + i11, i14};
    }

    /* renamed from: l */
    public int m66132l() {
        return this.f60850a;
    }

    /* renamed from: m */
    public void m66133m(int i11, int i12) {
        int i13 = (i12 * this.f60852c) + (i11 / 32);
        int[] iArr = this.f60853d;
        iArr[i13] = (1 << (i11 & 31)) | iArr[i13];
    }

    /* renamed from: n */
    public void m66134n(int i11, int i12, int i13, int i14) {
        if (i12 < 0 || i11 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i14 <= 0 || i13 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i15 = i13 + i11;
        int i16 = i14 + i12;
        if (i16 > this.f60851b || i15 > this.f60850a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i12 < i16) {
            int i17 = this.f60852c * i12;
            for (int i18 = i11; i18 < i15; i18++) {
                int[] iArr = this.f60853d;
                int i19 = (i18 / 32) + i17;
                iArr[i19] = iArr[i19] | (1 << (i18 & 31));
            }
            i12++;
        }
    }

    /* renamed from: o */
    public String m66135o(String str, String str2) {
        return m66125a(str, str2, "\n");
    }

    public String toString() {
        return m66135o("X ", "  ");
    }

    public C20666b(int i11, int i12) {
        if (i11 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f60850a = i11;
        this.f60851b = i12;
        int i13 = (i11 + 31) / 32;
        this.f60852c = i13;
        this.f60853d = new int[i13 * i12];
    }

    public C20666b(int i11, int i12, int i13, int[] iArr) {
        this.f60850a = i11;
        this.f60851b = i12;
        this.f60852c = i13;
        this.f60853d = iArr;
    }
}
