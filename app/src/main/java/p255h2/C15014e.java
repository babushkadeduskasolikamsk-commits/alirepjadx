package p255h2;

import java.lang.reflect.Array;

/* renamed from: h2.e */
/* loaded from: classes3.dex */
public class C15014e extends AbstractC15011b {

    /* renamed from: a */
    public double[] f44398a;

    /* renamed from: b */
    public double[][] f44399b;

    /* renamed from: c */
    public double[][] f44400c;

    public C15014e(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        int i11 = length - 1;
        Class cls = Double.TYPE;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) cls, i11, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) cls, length, length2);
        for (int i12 = 0; i12 < length2; i12++) {
            int i13 = 0;
            while (i13 < i11) {
                int i14 = i13 + 1;
                double d11 = dArr[i14] - dArr[i13];
                double[] dArr5 = dArr3[i13];
                double d12 = (dArr2[i14][i12] - dArr2[i13][i12]) / d11;
                dArr5[i12] = d12;
                if (i13 == 0) {
                    dArr4[i13][i12] = d12;
                } else {
                    dArr4[i13][i12] = (dArr3[i13 - 1][i12] + d12) * 0.5d;
                }
                i13 = i14;
            }
            dArr4[i11][i12] = dArr3[length - 2][i12];
        }
        for (int i15 = 0; i15 < i11; i15++) {
            for (int i16 = 0; i16 < length2; i16++) {
                double d13 = dArr3[i15][i16];
                if (d13 == 0.0d) {
                    dArr4[i15][i16] = 0.0d;
                    dArr4[i15 + 1][i16] = 0.0d;
                } else {
                    double d14 = dArr4[i15][i16] / d13;
                    int i17 = i15 + 1;
                    double d15 = dArr4[i17][i16] / d13;
                    double dHypot = Math.hypot(d14, d15);
                    if (dHypot > 9.0d) {
                        double d16 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i15];
                        double[] dArr7 = dArr3[i15];
                        dArr6[i16] = d14 * d16 * dArr7[i16];
                        dArr4[i17][i16] = d16 * d15 * dArr7[i16];
                    }
                }
            }
        }
        this.f44398a = dArr;
        this.f44399b = dArr2;
        this.f44400c = dArr4;
    }

    /* renamed from: i */
    public static double m52471i(double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d12 * d12;
        double d18 = d12 * 6.0d;
        double d19 = (((((-6.0d) * d17) * d14) + (d18 * d14)) + ((6.0d * d17) * d13)) - (d18 * d13);
        double d21 = 3.0d * d11;
        return ((((d19 + ((d21 * d16) * d17)) + ((d21 * d15) * d17)) - (((2.0d * d11) * d16) * d12)) - (((4.0d * d11) * d15) * d12)) + (d11 * d15);
    }

    /* renamed from: j */
    public static double m52472j(double d11, double d12, double d13, double d14, double d15, double d16) {
        double d17 = d12 * d12;
        double d18 = d17 * d12;
        double d19 = 3.0d * d17;
        double d21 = ((((((-2.0d) * d18) * d14) + (d19 * d14)) + ((d18 * 2.0d) * d13)) - (d19 * d13)) + d13;
        double d22 = d11 * d16;
        double d23 = d11 * d15;
        return ((((d21 + (d22 * d18)) + (d18 * d23)) - (d22 * d17)) - (((d11 * 2.0d) * d15) * d17)) + (d23 * d12);
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: c */
    public double mo52447c(double d11, int i11) {
        double[] dArr = this.f44398a;
        int length = dArr.length;
        int i12 = 0;
        if (d11 <= dArr[0]) {
            return this.f44399b[0][i11];
        }
        int i13 = length - 1;
        if (d11 >= dArr[i13]) {
            return this.f44399b[i13][i11];
        }
        while (i12 < i13) {
            double[] dArr2 = this.f44398a;
            double d12 = dArr2[i12];
            if (d11 == d12) {
                return this.f44399b[i12][i11];
            }
            int i14 = i12 + 1;
            double d13 = dArr2[i14];
            if (d11 < d13) {
                double d14 = d13 - d12;
                double d15 = (d11 - d12) / d14;
                double[][] dArr3 = this.f44399b;
                double d16 = dArr3[i12][i11];
                double d17 = dArr3[i14][i11];
                double[][] dArr4 = this.f44400c;
                return m52472j(d14, d15, d16, d17, dArr4[i12][i11], dArr4[i14][i11]);
            }
            i12 = i14;
        }
        return 0.0d;
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: d */
    public void mo52448d(double d11, double[] dArr) {
        double[] dArr2 = this.f44398a;
        int length = dArr2.length;
        int i11 = 0;
        int length2 = this.f44399b[0].length;
        if (d11 <= dArr2[0]) {
            for (int i12 = 0; i12 < length2; i12++) {
                dArr[i12] = this.f44399b[0][i12];
            }
            return;
        }
        int i13 = length - 1;
        if (d11 >= dArr2[i13]) {
            while (i11 < length2) {
                dArr[i11] = this.f44399b[i13][i11];
                i11++;
            }
            return;
        }
        int i14 = 0;
        while (i14 < i13) {
            if (d11 == this.f44398a[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    dArr[i15] = this.f44399b[i14][i15];
                }
            }
            double[] dArr3 = this.f44398a;
            int i16 = i14 + 1;
            double d12 = dArr3[i16];
            if (d11 < d12) {
                double d13 = dArr3[i14];
                double d14 = d12 - d13;
                double d15 = (d11 - d13) / d14;
                while (i11 < length2) {
                    double[][] dArr4 = this.f44399b;
                    double d16 = dArr4[i14][i11];
                    double d17 = dArr4[i16][i11];
                    double[][] dArr5 = this.f44400c;
                    dArr[i11] = m52472j(d14, d15, d16, d17, dArr5[i14][i11], dArr5[i16][i11]);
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
        double[] dArr = this.f44398a;
        int length = dArr.length;
        int i11 = 0;
        int length2 = this.f44399b[0].length;
        if (d11 <= dArr[0]) {
            for (int i12 = 0; i12 < length2; i12++) {
                fArr[i12] = (float) this.f44399b[0][i12];
            }
            return;
        }
        int i13 = length - 1;
        if (d11 >= dArr[i13]) {
            while (i11 < length2) {
                fArr[i11] = (float) this.f44399b[i13][i11];
                i11++;
            }
            return;
        }
        int i14 = 0;
        while (i14 < i13) {
            if (d11 == this.f44398a[i14]) {
                for (int i15 = 0; i15 < length2; i15++) {
                    fArr[i15] = (float) this.f44399b[i14][i15];
                }
            }
            double[] dArr2 = this.f44398a;
            int i16 = i14 + 1;
            double d12 = dArr2[i16];
            if (d11 < d12) {
                double d13 = dArr2[i14];
                double d14 = d12 - d13;
                double d15 = (d11 - d13) / d14;
                while (i11 < length2) {
                    double[][] dArr3 = this.f44399b;
                    double d16 = dArr3[i14][i11];
                    double d17 = dArr3[i16][i11];
                    double[][] dArr4 = this.f44400c;
                    fArr[i11] = (float) m52472j(d14, d15, d16, d17, dArr4[i14][i11], dArr4[i16][i11]);
                    i11++;
                }
                return;
            }
            i14 = i16;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: f */
    public double mo52450f(double d11, int i11) {
        double[] dArr = this.f44398a;
        int length = dArr.length;
        int i12 = 0;
        double d12 = dArr[0];
        if (d11 >= d12) {
            d12 = dArr[length - 1];
            if (d11 < d12) {
                d12 = d11;
            }
        }
        while (i12 < length - 1) {
            double[] dArr2 = this.f44398a;
            int i13 = i12 + 1;
            double d13 = dArr2[i13];
            if (d12 <= d13) {
                double d14 = dArr2[i12];
                double d15 = d13 - d14;
                double[][] dArr3 = this.f44399b;
                double d16 = dArr3[i12][i11];
                double d17 = dArr3[i13][i11];
                double[][] dArr4 = this.f44400c;
                return m52471i(d15, (d12 - d14) / d15, d16, d17, dArr4[i12][i11], dArr4[i13][i11]) / d15;
            }
            i12 = i13;
        }
        return 0.0d;
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: g */
    public void mo52451g(double d11, double[] dArr) {
        double[] dArr2 = this.f44398a;
        int length = dArr2.length;
        int length2 = this.f44399b[0].length;
        double d12 = dArr2[0];
        if (d11 > d12) {
            d12 = dArr2[length - 1];
            if (d11 < d12) {
                d12 = d11;
            }
        }
        int i11 = 0;
        while (i11 < length - 1) {
            double[] dArr3 = this.f44398a;
            int i12 = i11 + 1;
            double d13 = dArr3[i12];
            if (d12 <= d13) {
                double d14 = dArr3[i11];
                double d15 = d13 - d14;
                double d16 = (d12 - d14) / d15;
                for (int i13 = 0; i13 < length2; i13++) {
                    double[][] dArr4 = this.f44399b;
                    double d17 = dArr4[i11][i13];
                    double d18 = dArr4[i12][i13];
                    double[][] dArr5 = this.f44400c;
                    dArr[i13] = m52471i(d15, d16, d17, d18, dArr5[i11][i13], dArr5[i12][i13]) / d15;
                }
                return;
            }
            i11 = i12;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: h */
    public double[] mo52452h() {
        return this.f44398a;
    }
}
