package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.auth.g3 */
/* loaded from: classes5.dex */
public final class C9013g3 {

    /* renamed from: e */
    public static final C9013g3 f28632e = new C9013g3(0, new int[0], new Object[0], false);

    /* renamed from: a */
    public int f28633a;

    /* renamed from: b */
    public int[] f28634b;

    /* renamed from: c */
    public Object[] f28635c;

    /* renamed from: d */
    public boolean f28636d;

    public C9013g3(int i11, int[] iArr, Object[] objArr, boolean z11) {
        this.f28633a = i11;
        this.f28634b = iArr;
        this.f28635c = objArr;
        this.f28636d = z11;
    }

    /* renamed from: a */
    public static C9013g3 m34426a() {
        return f28632e;
    }

    /* renamed from: b */
    public static C9013g3 m34427b(C9013g3 c9013g3, C9013g3 c9013g32) {
        int i11 = c9013g3.f28633a + c9013g32.f28633a;
        int[] iArrCopyOf = Arrays.copyOf(c9013g3.f28634b, i11);
        System.arraycopy(c9013g32.f28634b, 0, iArrCopyOf, c9013g3.f28633a, c9013g32.f28633a);
        Object[] objArrCopyOf = Arrays.copyOf(c9013g3.f28635c, i11);
        System.arraycopy(c9013g32.f28635c, 0, objArrCopyOf, c9013g3.f28633a, c9013g32.f28633a);
        return new C9013g3(i11, iArrCopyOf, objArrCopyOf, true);
    }

    /* renamed from: c */
    public static C9013g3 m34428c() {
        return new C9013g3(0, new int[8], new Object[8], true);
    }

    /* renamed from: d */
    public final void m34429d() {
        this.f28636d = false;
    }

    /* renamed from: e */
    public final void m34430e(StringBuilder sb2, int i11) {
        for (int i12 = 0; i12 < this.f28633a; i12++) {
            AbstractC9072r2.m34521b(sb2, i11, String.valueOf(this.f28634b[i12] >>> 3), this.f28635c[i12]);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C9013g3)) {
            return false;
        }
        C9013g3 c9013g3 = (C9013g3) obj;
        int i11 = this.f28633a;
        if (i11 == c9013g3.f28633a) {
            int[] iArr = this.f28634b;
            int[] iArr2 = c9013g3.f28634b;
            int i12 = 0;
            while (true) {
                if (i12 >= i11) {
                    Object[] objArr = this.f28635c;
                    Object[] objArr2 = c9013g3.f28635c;
                    int i13 = this.f28633a;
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
    public final void m34431f(int i11, Object obj) {
        if (!this.f28636d) {
            throw new UnsupportedOperationException();
        }
        int i12 = this.f28633a;
        int[] iArr = this.f28634b;
        if (i12 == iArr.length) {
            int i13 = i12 + (i12 < 4 ? 8 : i12 >> 1);
            this.f28634b = Arrays.copyOf(iArr, i13);
            this.f28635c = Arrays.copyOf(this.f28635c, i13);
        }
        int[] iArr2 = this.f28634b;
        int i14 = this.f28633a;
        iArr2[i14] = i11;
        this.f28635c[i14] = obj;
        this.f28633a = i14 + 1;
    }

    public final int hashCode() {
        int i11 = this.f28633a;
        int i12 = (i11 + 527) * 31;
        int[] iArr = this.f28634b;
        int iHashCode = 17;
        int i13 = 17;
        for (int i14 = 0; i14 < i11; i14++) {
            i13 = (i13 * 31) + iArr[i14];
        }
        int i15 = (i12 + i13) * 31;
        Object[] objArr = this.f28635c;
        int i16 = this.f28633a;
        for (int i17 = 0; i17 < i16; i17++) {
            iHashCode = (iHashCode * 31) + objArr[i17].hashCode();
        }
        return i15 + iHashCode;
    }
}
