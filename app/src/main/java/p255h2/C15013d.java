package p255h2;

/* renamed from: h2.d */
/* loaded from: classes3.dex */
public class C15013d extends AbstractC15011b {

    /* renamed from: a */
    public double[] f44395a;

    /* renamed from: b */
    public double[][] f44396b;

    /* renamed from: c */
    public double f44397c;

    public C15013d(double[] dArr, double[][] dArr2) {
        this.f44397c = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f44395a = dArr;
        this.f44396b = dArr2;
        if (length2 <= 2) {
            return;
        }
        double d11 = 0.0d;
        int i11 = 0;
        while (true) {
            double d12 = d11;
            if (i11 >= dArr.length) {
                this.f44397c = 0.0d;
                return;
            }
            double d13 = dArr2[i11][0];
            if (i11 > 0) {
                Math.hypot(d13 - d11, d13 - d12);
            }
            i11++;
            d11 = d13;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: c */
    public double mo52447c(double d11, int i11) {
        double[] dArr = this.f44395a;
        int length = dArr.length;
        int i12 = 0;
        if (d11 <= dArr[0]) {
            return this.f44396b[0][i11];
        }
        int i13 = length - 1;
        if (d11 >= dArr[i13]) {
            return this.f44396b[i13][i11];
        }
        while (i12 < i13) {
            double[] dArr2 = this.f44395a;
            double d12 = dArr2[i12];
            if (d11 == d12) {
                return this.f44396b[i12][i11];
            }
            int i14 = i12 + 1;
            double d13 = dArr2[i14];
            if (d11 < d13) {
                double d14 = (d11 - d12) / (d13 - d12);
                double[][] dArr3 = this.f44396b;
                return (dArr3[i12][i11] * (1.0d - d14)) + (dArr3[i14][i11] * d14);
            }
            i12 = i14;
        }
        return 0.0d;
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: d */
    public void mo52448d(double d11, double[] dArr) {
        double[] dArr2 = this.f44395a;
        int length = dArr2.length;
        int i11 = 0;
        int length2 = this.f44396b[0].length;
        if (d11 <= dArr2[0]) {
            for (int i12 = 0; i12 < length2; i12++) {
                dArr[i12] = this.f44396b[0][i12];
            }
            return;
        }
        int i13 = length - 1;
        if (d11 >= dArr2[i13]) {
            while (i11 < length2) {
                dArr[i11] = this.f44396b[i13][i11];
                i11++;
            }
            return;
        }
        int i14 = 0;
        while (i14 < i13) {
            if (d11 == this.f44395a[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f44396b[i14][i15];
                }
            }
            double[] dArr3 = this.f44395a;
            int i16 = i14 + 1;
            double d12 = dArr3[i16];
            if (d11 < d12) {
                double d13 = dArr3[i14];
                double d14 = (d11 - d13) / (d12 - d13);
                while (i11 < length2) {
                    double[][] dArr4 = this.f44396b;
                    dArr[i11] = (dArr4[i14][i11] * (1.0d - d14)) + (dArr4[i16][i11] * d14);
                    i11++;
                }
                return;
            }
            i14 = i16;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: e */
    public void mo52449e(double d11, float[] fArr) {
        double[] dArr = this.f44395a;
        int length = dArr.length;
        int i11 = 0;
        int length2 = this.f44396b[0].length;
        if (d11 <= dArr[0]) {
            for (int i12 = 0; i12 < length2; i12++) {
                fArr[i12] = (float) this.f44396b[0][i12];
            }
            return;
        }
        int i13 = length - 1;
        if (d11 >= dArr[i13]) {
            while (i11 < length2) {
                fArr[i11] = (float) this.f44396b[i13][i11];
                i11++;
            }
            return;
        }
        int i14 = 0;
        while (i14 < i13) {
            if (d11 == this.f44395a[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) this.f44396b[i14][i15];
                }
            }
            double[] dArr2 = this.f44395a;
            int i16 = i14 + 1;
            double d12 = dArr2[i16];
            if (d11 < d12) {
                double d13 = dArr2[i14];
                double d14 = (d11 - d13) / (d12 - d13);
                while (i11 < length2) {
                    double[][] dArr3 = this.f44396b;
                    fArr[i11] = (float) ((dArr3[i14][i11] * (1.0d - d14)) + (dArr3[i16][i11] * d14));
                    i11++;
                }
                return;
            }
            i14 = i16;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p255h2.AbstractC15011b
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double mo52450f(double r8, int r10) {
        /*
            r7 = this;
            double[] r0 = r7.f44395a
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r8 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            int r0 = r1 + (-1)
            if (r2 >= r0) goto L35
            double[] r0 = r7.f44395a
            int r3 = r2 + 1
            r4 = r0[r3]
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 > 0) goto L33
            r8 = r0[r2]
            double r4 = r4 - r8
            double[][] r8 = r7.f44396b
            r9 = r8[r2]
            r0 = r9[r10]
            r8 = r8[r3]
            r9 = r8[r10]
            double r9 = r9 - r0
            double r9 = r9 / r4
            return r9
        L33:
            r2 = r3
            goto L15
        L35:
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p255h2.C15013d.mo52450f(double, int):double");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p255h2.AbstractC15011b
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo52451g(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.f44395a
            int r1 = r0.length
            double[][] r2 = r12.f44396b
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = 0
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L41
            double[] r4 = r12.f44395a
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L3f
            r13 = r4[r0]
            double r6 = r6 - r13
        L2c:
            if (r3 >= r2) goto L41
            double[][] r13 = r12.f44396b
            r14 = r13[r0]
            r8 = r14[r3]
            r13 = r13[r5]
            r10 = r13[r3]
            double r10 = r10 - r8
            double r10 = r10 / r6
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2c
        L3f:
            r0 = r5
            goto L1b
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p255h2.C15013d.mo52451g(double, double[]):void");
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: h */
    public double[] mo52452h() {
        return this.f44395a;
    }
}
