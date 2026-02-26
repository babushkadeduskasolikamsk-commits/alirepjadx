package com.google.zxing.qrcode.decoder;

/* renamed from: com.google.zxing.qrcode.decoder.e */
/* loaded from: classes5.dex */
public final class C12618e {

    /* renamed from: c */
    public static final int[][] f37775c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a */
    public final ErrorCorrectionLevel f37776a;

    /* renamed from: b */
    public final byte f37777b;

    public C12618e(int i11) {
        this.f37776a = ErrorCorrectionLevel.forBits((i11 >> 3) & 3);
        this.f37777b = (byte) (i11 & 7);
    }

    /* renamed from: a */
    public static C12618e m45770a(int i11, int i12) {
        C12618e c12618eM45771b = m45771b(i11, i12);
        return c12618eM45771b != null ? c12618eM45771b : m45771b(i11 ^ 21522, i12 ^ 21522);
    }

    /* renamed from: b */
    public static C12618e m45771b(int i11, int i12) {
        int iM45772e;
        int i13 = Integer.MAX_VALUE;
        int i14 = 0;
        for (int[] iArr : f37775c) {
            int i15 = iArr[0];
            if (i15 == i11 || i15 == i12) {
                return new C12618e(iArr[1]);
            }
            int iM45772e2 = m45772e(i11, i15);
            if (iM45772e2 < i13) {
                i14 = iArr[1];
                i13 = iM45772e2;
            }
            if (i11 != i12 && (iM45772e = m45772e(i12, i15)) < i13) {
                i14 = iArr[1];
                i13 = iM45772e;
            }
        }
        if (i13 <= 3) {
            return new C12618e(i14);
        }
        return null;
    }

    /* renamed from: e */
    public static int m45772e(int i11, int i12) {
        return Integer.bitCount(i11 ^ i12);
    }

    /* renamed from: c */
    public byte m45773c() {
        return this.f37777b;
    }

    /* renamed from: d */
    public ErrorCorrectionLevel m45774d() {
        return this.f37776a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C12618e)) {
            return false;
        }
        C12618e c12618e = (C12618e) obj;
        return this.f37776a == c12618e.f37776a && this.f37777b == c12618e.f37777b;
    }

    public int hashCode() {
        return (this.f37776a.ordinal() << 3) | this.f37777b;
    }
}
