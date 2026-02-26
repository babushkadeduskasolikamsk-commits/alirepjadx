package p255h2;

import java.util.Arrays;

/* renamed from: h2.f */
/* loaded from: classes3.dex */
public class C15015f {

    /* renamed from: c */
    public double[] f44403c;

    /* renamed from: d */
    public int f44404d;

    /* renamed from: a */
    public float[] f44401a = new float[0];

    /* renamed from: b */
    public double[] f44402b = new double[0];

    /* renamed from: e */
    public double f44405e = 6.283185307179586d;

    /* renamed from: f */
    public boolean f44406f = false;

    /* renamed from: a */
    public void m52473a(double d11, float f11) {
        int length = this.f44401a.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f44402b, d11);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f44402b = Arrays.copyOf(this.f44402b, length);
        this.f44401a = Arrays.copyOf(this.f44401a, length);
        this.f44403c = new double[length];
        double[] dArr = this.f44402b;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f44402b[iBinarySearch] = d11;
        this.f44401a[iBinarySearch] = f11;
        this.f44406f = false;
    }

    /* renamed from: b */
    public double m52474b(double d11) {
        if (d11 <= 0.0d) {
            d11 = 1.0E-5d;
        } else if (d11 >= 1.0d) {
            d11 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f44402b, d11);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i11 = -iBinarySearch;
        int i12 = i11 - 1;
        float[] fArr = this.f44401a;
        float f11 = fArr[i12];
        int i13 = i11 - 2;
        float f12 = fArr[i13];
        double[] dArr = this.f44402b;
        double d12 = dArr[i12];
        double d13 = dArr[i13];
        double d14 = (f11 - f12) / (d12 - d13);
        return (d11 * d14) + (f12 - (d14 * d13));
    }

    /* renamed from: c */
    public double m52475c(double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        } else if (d11 > 1.0d) {
            d11 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f44402b, d11);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i11 = -iBinarySearch;
        int i12 = i11 - 1;
        float[] fArr = this.f44401a;
        float f11 = fArr[i12];
        int i13 = i11 - 2;
        float f12 = fArr[i13];
        double[] dArr = this.f44402b;
        double d12 = dArr[i12];
        double d13 = dArr[i13];
        double d14 = (f11 - f12) / (d12 - d13);
        return this.f44403c[i13] + ((f12 - (d14 * d13)) * (d11 - d13)) + ((d14 * ((d11 * d11) - (d13 * d13))) / 2.0d);
    }

    /* renamed from: d */
    public double m52476d(double d11) {
        double dM52474b;
        double dSignum;
        double dM52474b2;
        double dM52474b3;
        double dSin;
        switch (this.f44404d) {
            case 1:
                return 0.0d;
            case 2:
                dM52474b = m52474b(d11) * 4.0d;
                dSignum = Math.signum((((m52475c(d11) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return dM52474b * dSignum;
            case 3:
                dM52474b2 = m52474b(d11);
                return dM52474b2 * 2.0d;
            case 4:
                dM52474b2 = -m52474b(d11);
                return dM52474b2 * 2.0d;
            case 5:
                dM52474b3 = (-this.f44405e) * m52474b(d11);
                dSin = Math.sin(this.f44405e * m52475c(d11));
                return dM52474b3 * dSin;
            case 6:
                dM52474b = m52474b(d11) * 4.0d;
                dSignum = (((m52475c(d11) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return dM52474b * dSignum;
            default:
                dM52474b3 = this.f44405e * m52474b(d11);
                dSin = Math.cos(this.f44405e * m52475c(d11));
                return dM52474b3 * dSin;
        }
    }

    /* renamed from: e */
    public double m52477e(double d11) {
        double dAbs;
        switch (this.f44404d) {
            case 1:
                return Math.signum(0.5d - (m52475c(d11) % 1.0d));
            case 2:
                dAbs = Math.abs((((m52475c(d11) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((m52475c(d11) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((m52475c(d11) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f44405e * m52475c(d11));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((m52475c(d11) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(this.f44405e * m52475c(d11));
        }
        return 1.0d - dAbs;
    }

    /* renamed from: f */
    public void m52478f() {
        double d11 = 0.0d;
        int i11 = 0;
        while (true) {
            if (i11 >= this.f44401a.length) {
                break;
            }
            d11 += r7[i11];
            i11++;
        }
        double d12 = 0.0d;
        int i12 = 1;
        while (true) {
            float[] fArr = this.f44401a;
            if (i12 >= fArr.length) {
                break;
            }
            int i13 = i12 - 1;
            float f11 = (fArr[i13] + fArr[i12]) / 2.0f;
            double[] dArr = this.f44402b;
            d12 += (dArr[i12] - dArr[i13]) * f11;
            i12++;
        }
        int i14 = 0;
        while (true) {
            float[] fArr2 = this.f44401a;
            if (i14 >= fArr2.length) {
                break;
            }
            fArr2[i14] = (float) (fArr2[i14] * (d11 / d12));
            i14++;
        }
        this.f44403c[0] = 0.0d;
        int i15 = 1;
        while (true) {
            float[] fArr3 = this.f44401a;
            if (i15 >= fArr3.length) {
                this.f44406f = true;
                return;
            }
            int i16 = i15 - 1;
            float f12 = (fArr3[i16] + fArr3[i15]) / 2.0f;
            double[] dArr2 = this.f44402b;
            double d13 = dArr2[i15] - dArr2[i16];
            double[] dArr3 = this.f44403c;
            dArr3[i15] = dArr3[i16] + (d13 * f12);
            i15++;
        }
    }

    /* renamed from: g */
    public void m52479g(int i11) {
        this.f44404d = i11;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.f44402b) + " period=" + Arrays.toString(this.f44401a);
    }
}
