package p255h2;

import java.util.Arrays;

/* renamed from: h2.a */
/* loaded from: classes3.dex */
public class C15010a extends AbstractC15011b {

    /* renamed from: a */
    public final double[] f44363a;

    /* renamed from: b */
    public a[] f44364b;

    /* renamed from: h2.a$a */
    public static class a {

        /* renamed from: s */
        public static double[] f44365s = new double[91];

        /* renamed from: a */
        public double[] f44366a;

        /* renamed from: b */
        public double f44367b;

        /* renamed from: c */
        public double f44368c;

        /* renamed from: d */
        public double f44369d;

        /* renamed from: e */
        public double f44370e;

        /* renamed from: f */
        public double f44371f;

        /* renamed from: g */
        public double f44372g;

        /* renamed from: h */
        public double f44373h;

        /* renamed from: i */
        public double f44374i;

        /* renamed from: j */
        public double f44375j;

        /* renamed from: k */
        public double f44376k;

        /* renamed from: l */
        public double f44377l;

        /* renamed from: m */
        public double f44378m;

        /* renamed from: n */
        public double f44379n;

        /* renamed from: o */
        public double f44380o;

        /* renamed from: p */
        public double f44381p;

        /* renamed from: q */
        public boolean f44382q;

        /* renamed from: r */
        public boolean f44383r;

        public a(int i11, double d11, double d12, double d13, double d14, double d15, double d16) {
            this.f44383r = false;
            this.f44382q = i11 == 1;
            this.f44368c = d11;
            this.f44369d = d12;
            this.f44374i = 1.0d / (d12 - d11);
            if (3 == i11) {
                this.f44383r = true;
            }
            double d17 = d15 - d13;
            double d18 = d16 - d14;
            if (!this.f44383r && Math.abs(d17) >= 0.001d && Math.abs(d18) >= 0.001d) {
                this.f44366a = new double[101];
                boolean z11 = this.f44382q;
                this.f44375j = d17 * (z11 ? -1 : 1);
                this.f44376k = d18 * (z11 ? 1 : -1);
                this.f44377l = z11 ? d15 : d13;
                this.f44378m = z11 ? d14 : d16;
                m52453a(d13, d14, d15, d16);
                this.f44379n = this.f44367b * this.f44374i;
                return;
            }
            this.f44383r = true;
            this.f44370e = d13;
            this.f44371f = d15;
            this.f44372g = d14;
            this.f44373h = d16;
            double dHypot = Math.hypot(d18, d17);
            this.f44367b = dHypot;
            this.f44379n = dHypot * this.f44374i;
            double d19 = this.f44369d;
            double d21 = this.f44368c;
            this.f44377l = d17 / (d19 - d21);
            this.f44378m = d18 / (d19 - d21);
        }

        /* renamed from: a */
        public final void m52453a(double d11, double d12, double d13, double d14) {
            double d15 = d13 - d11;
            double d16 = d12 - d14;
            int i11 = 0;
            double dHypot = 0.0d;
            double d17 = 0.0d;
            double d18 = 0.0d;
            while (true) {
                if (i11 >= f44365s.length) {
                    break;
                }
                int i12 = i11;
                double radians = Math.toRadians((i11 * 90.0d) / (r15.length - 1));
                double dSin = Math.sin(radians) * d15;
                double dCos = Math.cos(radians) * d16;
                if (i12 > 0) {
                    dHypot += Math.hypot(dSin - d17, dCos - d18);
                    f44365s[i12] = dHypot;
                }
                i11 = i12 + 1;
                d17 = dSin;
                d18 = dCos;
            }
            this.f44367b = dHypot;
            int i13 = 0;
            while (true) {
                double[] dArr = f44365s;
                if (i13 >= dArr.length) {
                    break;
                }
                dArr[i13] = dArr[i13] / dHypot;
                i13++;
            }
            int i14 = 0;
            while (true) {
                if (i14 >= this.f44366a.length) {
                    return;
                }
                double length = i14 / (r1.length - 1);
                int iBinarySearch = Arrays.binarySearch(f44365s, length);
                if (iBinarySearch >= 0) {
                    this.f44366a[i14] = iBinarySearch / (f44365s.length - 1);
                } else if (iBinarySearch == -1) {
                    this.f44366a[i14] = 0.0d;
                } else {
                    int i15 = -iBinarySearch;
                    int i16 = i15 - 2;
                    double[] dArr2 = f44365s;
                    double d19 = dArr2[i16];
                    this.f44366a[i14] = (i16 + ((length - d19) / (dArr2[i15 - 1] - d19))) / (dArr2.length - 1);
                }
                i14++;
            }
        }

        /* renamed from: b */
        public double m52454b() {
            double d11 = this.f44375j * this.f44381p;
            double dHypot = this.f44379n / Math.hypot(d11, (-this.f44376k) * this.f44380o);
            return this.f44382q ? (-d11) * dHypot : d11 * dHypot;
        }

        /* renamed from: c */
        public double m52455c() {
            double d11 = this.f44375j * this.f44381p;
            double d12 = (-this.f44376k) * this.f44380o;
            double dHypot = this.f44379n / Math.hypot(d11, d12);
            return this.f44382q ? (-d12) * dHypot : d12 * dHypot;
        }

        /* renamed from: d */
        public double m52456d(double d11) {
            return this.f44377l;
        }

        /* renamed from: e */
        public double m52457e(double d11) {
            return this.f44378m;
        }

        /* renamed from: f */
        public double m52458f(double d11) {
            double d12 = (d11 - this.f44368c) * this.f44374i;
            double d13 = this.f44370e;
            return d13 + (d12 * (this.f44371f - d13));
        }

        /* renamed from: g */
        public double m52459g(double d11) {
            double d12 = (d11 - this.f44368c) * this.f44374i;
            double d13 = this.f44372g;
            return d13 + (d12 * (this.f44373h - d13));
        }

        /* renamed from: h */
        public double m52460h() {
            return this.f44377l + (this.f44375j * this.f44380o);
        }

        /* renamed from: i */
        public double m52461i() {
            return this.f44378m + (this.f44376k * this.f44381p);
        }

        /* renamed from: j */
        public double m52462j(double d11) {
            if (d11 <= 0.0d) {
                return 0.0d;
            }
            if (d11 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.f44366a;
            double length = d11 * (dArr.length - 1);
            int i11 = (int) length;
            double d12 = length - i11;
            double d13 = dArr[i11];
            return d13 + (d12 * (dArr[i11 + 1] - d13));
        }

        /* renamed from: k */
        public void m52463k(double d11) {
            double dM52462j = m52462j((this.f44382q ? this.f44369d - d11 : d11 - this.f44368c) * this.f44374i) * 1.5707963267948966d;
            this.f44380o = Math.sin(dM52462j);
            this.f44381p = Math.cos(dM52462j);
        }
    }

    public C15010a(int[] iArr, double[] dArr, double[][] dArr2) {
        this.f44363a = dArr;
        this.f44364b = new a[dArr.length - 1];
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            a[] aVarArr = this.f44364b;
            if (i11 >= aVarArr.length) {
                return;
            }
            int i14 = iArr[i11];
            int i15 = 3;
            if (i14 != 0) {
                if (i14 == 1) {
                    i12 = 1;
                    i15 = 1;
                } else if (i14 == 2) {
                    i12 = 2;
                    i15 = 2;
                } else if (i14 != 3) {
                    i15 = i13;
                } else {
                    i12 = i12 == 1 ? 2 : 1;
                    i15 = i12;
                }
            }
            double d11 = dArr[i11];
            int i16 = i11 + 1;
            double d12 = dArr[i16];
            double[] dArr3 = dArr2[i11];
            double d13 = dArr3[0];
            double d14 = dArr3[1];
            double[] dArr4 = dArr2[i16];
            aVarArr[i11] = new a(i15, d11, d12, d13, d14, dArr4[0], dArr4[1]);
            i11 = i16;
            i13 = i15;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: c */
    public double mo52447c(double d11, int i11) {
        a[] aVarArr = this.f44364b;
        int i12 = 0;
        double d12 = aVarArr[0].f44368c;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > aVarArr[aVarArr.length - 1].f44369d) {
            d11 = aVarArr[aVarArr.length - 1].f44369d;
        }
        while (true) {
            a[] aVarArr2 = this.f44364b;
            if (i12 >= aVarArr2.length) {
                return Double.NaN;
            }
            a aVar = aVarArr2[i12];
            if (d11 <= aVar.f44369d) {
                if (aVar.f44383r) {
                    return i11 == 0 ? aVar.m52458f(d11) : aVar.m52459g(d11);
                }
                aVar.m52463k(d11);
                return i11 == 0 ? this.f44364b[i12].m52460h() : this.f44364b[i12].m52461i();
            }
            i12++;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: d */
    public void mo52448d(double d11, double[] dArr) {
        a[] aVarArr = this.f44364b;
        double d12 = aVarArr[0].f44368c;
        if (d11 < d12) {
            d11 = d12;
        }
        if (d11 > aVarArr[aVarArr.length - 1].f44369d) {
            d11 = aVarArr[aVarArr.length - 1].f44369d;
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr2 = this.f44364b;
            if (i11 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i11];
            if (d11 <= aVar.f44369d) {
                if (aVar.f44383r) {
                    dArr[0] = aVar.m52458f(d11);
                    dArr[1] = this.f44364b[i11].m52459g(d11);
                    return;
                } else {
                    aVar.m52463k(d11);
                    dArr[0] = this.f44364b[i11].m52460h();
                    dArr[1] = this.f44364b[i11].m52461i();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: e */
    public void mo52449e(double d11, float[] fArr) {
        a[] aVarArr = this.f44364b;
        double d12 = aVarArr[0].f44368c;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > aVarArr[aVarArr.length - 1].f44369d) {
            d11 = aVarArr[aVarArr.length - 1].f44369d;
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr2 = this.f44364b;
            if (i11 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i11];
            if (d11 <= aVar.f44369d) {
                if (aVar.f44383r) {
                    fArr[0] = (float) aVar.m52458f(d11);
                    fArr[1] = (float) this.f44364b[i11].m52459g(d11);
                    return;
                } else {
                    aVar.m52463k(d11);
                    fArr[0] = (float) this.f44364b[i11].m52460h();
                    fArr[1] = (float) this.f44364b[i11].m52461i();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: f */
    public double mo52450f(double d11, int i11) {
        a[] aVarArr = this.f44364b;
        int i12 = 0;
        double d12 = aVarArr[0].f44368c;
        if (d11 < d12) {
            d11 = d12;
        }
        if (d11 > aVarArr[aVarArr.length - 1].f44369d) {
            d11 = aVarArr[aVarArr.length - 1].f44369d;
        }
        while (true) {
            a[] aVarArr2 = this.f44364b;
            if (i12 >= aVarArr2.length) {
                return Double.NaN;
            }
            a aVar = aVarArr2[i12];
            if (d11 <= aVar.f44369d) {
                if (aVar.f44383r) {
                    return i11 == 0 ? aVar.m52456d(d11) : aVar.m52457e(d11);
                }
                aVar.m52463k(d11);
                return i11 == 0 ? this.f44364b[i12].m52454b() : this.f44364b[i12].m52455c();
            }
            i12++;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: g */
    public void mo52451g(double d11, double[] dArr) {
        a[] aVarArr = this.f44364b;
        double d12 = aVarArr[0].f44368c;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > aVarArr[aVarArr.length - 1].f44369d) {
            d11 = aVarArr[aVarArr.length - 1].f44369d;
        }
        int i11 = 0;
        while (true) {
            a[] aVarArr2 = this.f44364b;
            if (i11 >= aVarArr2.length) {
                return;
            }
            a aVar = aVarArr2[i11];
            if (d11 <= aVar.f44369d) {
                if (aVar.f44383r) {
                    dArr[0] = aVar.m52456d(d11);
                    dArr[1] = this.f44364b[i11].m52457e(d11);
                    return;
                } else {
                    aVar.m52463k(d11);
                    dArr[0] = this.f44364b[i11].m52454b();
                    dArr[1] = this.f44364b[i11].m52455c();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // p255h2.AbstractC15011b
    /* renamed from: h */
    public double[] mo52452h() {
        return this.f44363a;
    }
}
