package v50;

/* renamed from: v50.d */
/* loaded from: classes5.dex */
public abstract class AbstractC22405d {
    /* renamed from: a */
    public static int m71431a(C22403b c22403b) {
        return m71432b(c22403b, true) + m71432b(c22403b, false);
    }

    /* renamed from: b */
    public static int m71432b(C22403b c22403b, boolean z11) {
        int iM71405d = z11 ? c22403b.m71405d() : c22403b.m71406e();
        int iM71406e = z11 ? c22403b.m71406e() : c22403b.m71405d();
        byte[][] bArrM71404c = c22403b.m71404c();
        int i11 = 0;
        for (int i12 = 0; i12 < iM71405d; i12++) {
            byte b11 = -1;
            int i13 = 0;
            for (int i14 = 0; i14 < iM71406e; i14++) {
                byte b12 = z11 ? bArrM71404c[i12][i14] : bArrM71404c[i14][i12];
                if (b12 == b11) {
                    i13++;
                } else {
                    if (i13 >= 5) {
                        i11 += i13 - 2;
                    }
                    b11 = b12;
                    i13 = 1;
                }
            }
            if (i13 >= 5) {
                i11 += i13 - 2;
            }
        }
        return i11;
    }

    /* renamed from: c */
    public static int m71433c(C22403b c22403b) {
        byte[][] bArrM71404c = c22403b.m71404c();
        int iM71406e = c22403b.m71406e();
        int iM71405d = c22403b.m71405d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM71405d - 1; i12++) {
            byte[] bArr = bArrM71404c[i12];
            int i13 = 0;
            while (i13 < iM71406e - 1) {
                byte b11 = bArr[i13];
                int i14 = i13 + 1;
                if (b11 == bArr[i14]) {
                    byte[] bArr2 = bArrM71404c[i12 + 1];
                    if (b11 == bArr2[i13] && b11 == bArr2[i14]) {
                        i11++;
                    }
                }
                i13 = i14;
            }
        }
        return i11 * 3;
    }

    /* renamed from: d */
    public static int m71434d(C22403b c22403b) {
        byte[][] bArrM71404c = c22403b.m71404c();
        int iM71406e = c22403b.m71406e();
        int iM71405d = c22403b.m71405d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM71405d; i12++) {
            for (int i13 = 0; i13 < iM71406e; i13++) {
                byte[] bArr = bArrM71404c[i12];
                int i14 = i13 + 6;
                if (i14 < iM71406e && bArr[i13] == 1 && bArr[i13 + 1] == 0 && bArr[i13 + 2] == 1 && bArr[i13 + 3] == 1 && bArr[i13 + 4] == 1 && bArr[i13 + 5] == 0 && bArr[i14] == 1 && (m71437g(bArr, i13 - 4, i13) || m71437g(bArr, i13 + 7, i13 + 11))) {
                    i11++;
                }
                int i15 = i12 + 6;
                if (i15 < iM71405d && bArrM71404c[i12][i13] == 1 && bArrM71404c[i12 + 1][i13] == 0 && bArrM71404c[i12 + 2][i13] == 1 && bArrM71404c[i12 + 3][i13] == 1 && bArrM71404c[i12 + 4][i13] == 1 && bArrM71404c[i12 + 5][i13] == 0 && bArrM71404c[i15][i13] == 1 && (m71438h(bArrM71404c, i13, i12 - 4, i12) || m71438h(bArrM71404c, i13, i12 + 7, i12 + 11))) {
                    i11++;
                }
            }
        }
        return i11 * 40;
    }

    /* renamed from: e */
    public static int m71435e(C22403b c22403b) {
        byte[][] bArrM71404c = c22403b.m71404c();
        int iM71406e = c22403b.m71406e();
        int iM71405d = c22403b.m71405d();
        int i11 = 0;
        for (int i12 = 0; i12 < iM71405d; i12++) {
            byte[] bArr = bArrM71404c[i12];
            for (int i13 = 0; i13 < iM71406e; i13++) {
                if (bArr[i13] == 1) {
                    i11++;
                }
            }
        }
        int iM71405d2 = c22403b.m71405d() * c22403b.m71406e();
        return ((Math.abs((i11 << 1) - iM71405d2) * 10) / iM71405d2) * 10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003f A[RETURN] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m71436f(int r1, int r2, int r3) {
        /*
            r0 = 1
            switch(r1) {
                case 0: goto L32;
                case 1: goto L33;
                case 2: goto L3a;
                case 3: goto L36;
                case 4: goto L2e;
                case 5: goto L26;
                case 6: goto L1e;
                case 7: goto L14;
                default: goto L4;
            }
        L4:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid mask pattern: "
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r1 = r3.concat(r1)
            r2.<init>(r1)
            throw r2
        L14:
            int r1 = r3 * r2
            int r1 = r1 % 3
            int r3 = r3 + r2
            r2 = r3 & 1
            int r1 = r1 + r2
        L1c:
            r1 = r1 & r0
            goto L3c
        L1e:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L1c
        L26:
            int r3 = r3 * r2
            r1 = r3 & 1
            int r3 = r3 % 3
            int r1 = r1 + r3
            goto L3c
        L2e:
            int r3 = r3 / 2
            int r2 = r2 / 3
        L32:
            int r3 = r3 + r2
        L33:
            r1 = r3 & 1
            goto L3c
        L36:
            int r3 = r3 + r2
            int r1 = r3 % 3
            goto L3c
        L3a:
            int r1 = r2 % 3
        L3c:
            if (r1 != 0) goto L3f
            return r0
        L3f:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v50.AbstractC22405d.m71436f(int, int, int):boolean");
    }

    /* renamed from: g */
    public static boolean m71437g(byte[] bArr, int i11, int i12) {
        int iMin = Math.min(i12, bArr.length);
        for (int iMax = Math.max(i11, 0); iMax < iMin; iMax++) {
            if (bArr[iMax] == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static boolean m71438h(byte[][] bArr, int i11, int i12, int i13) {
        int iMin = Math.min(i13, bArr.length);
        for (int iMax = Math.max(i12, 0); iMax < iMin; iMax++) {
            if (bArr[iMax][i11] == 1) {
                return false;
            }
        }
        return true;
    }
}
