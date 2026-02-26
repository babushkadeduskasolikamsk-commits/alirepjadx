package p255h2;

/* renamed from: h2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC15011b {

    /* renamed from: h2.b$a */
    public static class a extends AbstractC15011b {

        /* renamed from: a */
        public double f44384a;

        /* renamed from: b */
        public double[] f44385b;

        public a(double d11, double[] dArr) {
            this.f44384a = d11;
            this.f44385b = dArr;
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: c */
        public double mo52447c(double d11, int i11) {
            return this.f44385b[i11];
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: d */
        public void mo52448d(double d11, double[] dArr) {
            double[] dArr2 = this.f44385b;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: e */
        public void mo52449e(double d11, float[] fArr) {
            int i11 = 0;
            while (true) {
                double[] dArr = this.f44385b;
                if (i11 >= dArr.length) {
                    return;
                }
                fArr[i11] = (float) dArr[i11];
                i11++;
            }
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: f */
        public double mo52450f(double d11, int i11) {
            return 0.0d;
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: g */
        public void mo52451g(double d11, double[] dArr) {
            for (int i11 = 0; i11 < this.f44385b.length; i11++) {
                dArr[i11] = 0.0d;
            }
        }

        @Override // p255h2.AbstractC15011b
        /* renamed from: h */
        public double[] mo52452h() {
            return new double[]{this.f44384a};
        }
    }

    /* renamed from: a */
    public static AbstractC15011b m52464a(int i11, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i11 = 2;
        }
        return i11 != 0 ? i11 != 2 ? new C15013d(dArr, dArr2) : new a(dArr[0], dArr2[0]) : new C15014e(dArr, dArr2);
    }

    /* renamed from: b */
    public static AbstractC15011b m52465b(int[] iArr, double[] dArr, double[][] dArr2) {
        return new C15010a(iArr, dArr, dArr2);
    }

    /* renamed from: c */
    public abstract double mo52447c(double d11, int i11);

    /* renamed from: d */
    public abstract void mo52448d(double d11, double[] dArr);

    /* renamed from: e */
    public abstract void mo52449e(double d11, float[] fArr);

    /* renamed from: f */
    public abstract double mo52450f(double d11, int i11);

    /* renamed from: g */
    public abstract void mo52451g(double d11, double[] dArr);

    /* renamed from: h */
    public abstract double[] mo52452h();
}
