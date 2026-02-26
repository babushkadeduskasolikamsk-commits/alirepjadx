package r50;

import java.util.Arrays;

/* renamed from: r50.a */
/* loaded from: classes5.dex */
public final class C20665a implements Cloneable {

    /* renamed from: a */
    public int[] f60848a;

    /* renamed from: b */
    public int f60849b;

    public C20665a() {
        this.f60849b = 0;
        this.f60848a = new int[1];
    }

    /* renamed from: m */
    public static int[] m66114m(int i11) {
        return new int[(i11 + 31) / 32];
    }

    /* renamed from: a */
    public void m66115a(boolean z11) {
        m66119f(this.f60849b + 1);
        if (z11) {
            int[] iArr = this.f60848a;
            int i11 = this.f60849b;
            int i12 = i11 / 32;
            iArr[i12] = (1 << (i11 & 31)) | iArr[i12];
        }
        this.f60849b++;
    }

    /* renamed from: c */
    public void m66116c(C20665a c20665a) {
        int i11 = c20665a.f60849b;
        m66119f(this.f60849b + i11);
        for (int i12 = 0; i12 < i11; i12++) {
            m66115a(c20665a.m66120h(i12));
        }
    }

    /* renamed from: d */
    public void m66117d(int i11, int i12) {
        if (i12 < 0 || i12 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        m66119f(this.f60849b + i12);
        while (i12 > 0) {
            boolean z11 = true;
            if (((i11 >> (i12 - 1)) & 1) != 1) {
                z11 = false;
            }
            m66115a(z11);
            i12--;
        }
    }

    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C20665a clone() {
        return new C20665a((int[]) this.f60848a.clone(), this.f60849b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C20665a)) {
            return false;
        }
        C20665a c20665a = (C20665a) obj;
        return this.f60849b == c20665a.f60849b && Arrays.equals(this.f60848a, c20665a.f60848a);
    }

    /* renamed from: f */
    public final void m66119f(int i11) {
        if (i11 > (this.f60848a.length << 5)) {
            int[] iArrM66114m = m66114m(i11);
            int[] iArr = this.f60848a;
            System.arraycopy(iArr, 0, iArrM66114m, 0, iArr.length);
            this.f60848a = iArrM66114m;
        }
    }

    /* renamed from: h */
    public boolean m66120h(int i11) {
        return ((1 << (i11 & 31)) & this.f60848a[i11 / 32]) != 0;
    }

    public int hashCode() {
        return (this.f60849b * 31) + Arrays.hashCode(this.f60848a);
    }

    /* renamed from: j */
    public int m66121j() {
        return this.f60849b;
    }

    /* renamed from: l */
    public int m66122l() {
        return (this.f60849b + 7) / 8;
    }

    /* renamed from: n */
    public void m66123n(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            int i15 = 0;
            for (int i16 = 0; i16 < 8; i16++) {
                if (m66120h(i11)) {
                    i15 |= 1 << (7 - i16);
                }
                i11++;
            }
            bArr[i12 + i14] = (byte) i15;
        }
    }

    /* renamed from: o */
    public void m66124o(C20665a c20665a) {
        if (this.f60849b != c20665a.f60849b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i11 = 0;
        while (true) {
            int[] iArr = this.f60848a;
            if (i11 >= iArr.length) {
                return;
            }
            iArr[i11] = iArr[i11] ^ c20665a.f60848a[i11];
            i11++;
        }
    }

    public String toString() {
        int i11 = this.f60849b;
        StringBuilder sb2 = new StringBuilder(i11 + (i11 / 8) + 1);
        for (int i12 = 0; i12 < this.f60849b; i12++) {
            if ((i12 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(m66120h(i12) ? 'X' : '.');
        }
        return sb2.toString();
    }

    public C20665a(int[] iArr, int i11) {
        this.f60848a = iArr;
        this.f60849b = i11;
    }
}
