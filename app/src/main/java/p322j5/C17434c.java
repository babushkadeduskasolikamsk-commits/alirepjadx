package p322j5;

/* renamed from: j5.c */
/* loaded from: classes.dex */
public class C17434c {

    /* renamed from: b */
    public double f50439b;

    /* renamed from: c */
    public double f50440c;

    /* renamed from: d */
    public double f50441d;

    /* renamed from: e */
    public double f50442e;

    /* renamed from: f */
    public double f50443f;

    /* renamed from: g */
    public double f50444g;

    /* renamed from: h */
    public double f50445h;

    /* renamed from: a */
    public long f50438a = 0;

    /* renamed from: i */
    public double f50446i = 0.0d;

    /* renamed from: j */
    public double f50447j = 0.0d;

    /* renamed from: k */
    public double f50448k = 0.0d;

    /* renamed from: a */
    public void m56972a() {
        this.f50438a = 0L;
        this.f50448k = 0.0d;
    }

    /* renamed from: b */
    public double m56973b(double d11, double d12) {
        char c11;
        double d13 = d11 / d12;
        if (d13 < 8.0d) {
            if (this.f50438a != 0) {
                return this.f50448k;
            }
            this.f50448k = d13;
            return d13;
        }
        long j11 = this.f50438a;
        if (j11 == 0) {
            this.f50446i = d13;
            this.f50445h = d13;
            this.f50441d = d13 * 0.1d;
            this.f50440c = 0.02d * d13;
            this.f50442e = 0.1d * d13 * d13;
        } else if (j11 == 1) {
            this.f50447j = d13;
            this.f50445h = d13;
        } else {
            double d14 = this.f50447j;
            double d15 = d13 - d14;
            this.f50446i = d14;
            this.f50447j = d13;
            double d16 = d13 / 0.95d;
            this.f50439b = d16;
            this.f50444g = d16 - (this.f50445h * 0.95d);
            double dSqrt = Math.sqrt(this.f50441d);
            double d17 = this.f50444g;
            if (d17 >= 4.0d * dSqrt) {
                this.f50444g = (d17 * 0.75d) + (dSqrt * 2.0d);
                c11 = 1;
            } else if (d17 <= (-4.0d) * dSqrt) {
                this.f50444g = (dSqrt * (-1.0d)) + (d17 * 0.75d);
                c11 = 2;
            } else {
                c11 = 0;
            }
            double d18 = this.f50441d * 1.05d;
            double d19 = this.f50444g;
            double dMin = Math.min(Math.max(Math.abs(d18 - ((0.0025d * d19) * d19)), this.f50441d * 0.8d), this.f50441d * 1.25d);
            this.f50441d = dMin;
            double d21 = this.f50442e;
            double d22 = d21 / ((0.9025d * d21) + dMin);
            this.f50443f = d22;
            double d23 = this.f50445h + (1.0526315789473684d * d15) + (d22 * this.f50444g);
            this.f50445h = d23;
            if (c11 == 1) {
                this.f50445h = Math.min(d23, this.f50439b);
            } else if (c11 == 2) {
                this.f50445h = Math.max(d23, this.f50439b);
            }
            this.f50442e = (1.0d - (0.95d * this.f50443f)) * (this.f50442e + this.f50440c);
        }
        double d24 = this.f50445h;
        if (d24 < 0.0d) {
            double d25 = this.f50447j * 0.7d;
            this.f50448k = d25;
            this.f50445h = d25;
        } else {
            this.f50448k = d24;
        }
        return this.f50448k;
    }
}
