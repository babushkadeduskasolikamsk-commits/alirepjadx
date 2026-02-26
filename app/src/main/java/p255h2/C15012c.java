package p255h2;

import android.util.Log;
import java.util.Arrays;

/* renamed from: h2.c */
/* loaded from: classes3.dex */
public class C15012c {

    /* renamed from: b */
    public static C15012c f44386b = new C15012c();

    /* renamed from: c */
    public static String[] f44387c = {"standard", "accelerate", "decelerate", "linear"};

    /* renamed from: a */
    public String f44388a = "identity";

    /* renamed from: h2.c$a */
    public static class a extends C15012c {

        /* renamed from: h */
        public static double f44389h = 0.01d;

        /* renamed from: i */
        public static double f44390i = 1.0E-4d;

        /* renamed from: d */
        public double f44391d;

        /* renamed from: e */
        public double f44392e;

        /* renamed from: f */
        public double f44393f;

        /* renamed from: g */
        public double f44394g;

        public a(String str) {
            this.f44388a = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f44391d = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i11 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i11);
            this.f44392e = Double.parseDouble(str.substring(i11, iIndexOf3).trim());
            int i12 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i12);
            this.f44393f = Double.parseDouble(str.substring(i12, iIndexOf4).trim());
            int i13 = iIndexOf4 + 1;
            this.f44394g = Double.parseDouble(str.substring(i13, str.indexOf(41, i13)).trim());
        }

        @Override // p255h2.C15012c
        /* renamed from: a */
        public double mo52467a(double d11) {
            if (d11 <= 0.0d) {
                return 0.0d;
            }
            if (d11 >= 1.0d) {
                return 1.0d;
            }
            double d12 = 0.5d;
            double d13 = 0.5d;
            while (d12 > f44389h) {
                d12 *= 0.5d;
                d13 = m52469d(d13) < d11 ? d13 + d12 : d13 - d12;
            }
            double d14 = d13 - d12;
            double dM52469d = m52469d(d14);
            double d15 = d13 + d12;
            double dM52469d2 = m52469d(d15);
            double dM52470e = m52470e(d14);
            return (((m52470e(d15) - dM52470e) * (d11 - dM52469d)) / (dM52469d2 - dM52469d)) + dM52470e;
        }

        @Override // p255h2.C15012c
        /* renamed from: b */
        public double mo52468b(double d11) {
            double d12 = 0.5d;
            double d13 = 0.5d;
            while (d12 > f44390i) {
                d12 *= 0.5d;
                d13 = m52469d(d13) < d11 ? d13 + d12 : d13 - d12;
            }
            double d14 = d13 - d12;
            double d15 = d13 + d12;
            return (m52470e(d15) - m52470e(d14)) / (m52469d(d15) - m52469d(d14));
        }

        /* renamed from: d */
        public final double m52469d(double d11) {
            double d12 = 1.0d - d11;
            double d13 = 3.0d * d12;
            return (this.f44391d * d12 * d13 * d11) + (this.f44393f * d13 * d11 * d11) + (d11 * d11 * d11);
        }

        /* renamed from: e */
        public final double m52470e(double d11) {
            double d12 = 1.0d - d11;
            double d13 = 3.0d * d12;
            return (this.f44392e * d12 * d13 * d11) + (this.f44394g * d13 * d11 * d11) + (d11 * d11 * d11);
        }
    }

    /* renamed from: c */
    public static C15012c m52466c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        switch (str) {
            case "accelerate":
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case "decelerate":
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case "linear":
                return new a("cubic(1, 1, 0, 0)");
            case "standard":
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f44387c));
                return f44386b;
        }
    }

    /* renamed from: b */
    public double mo52468b(double d11) {
        return 1.0d;
    }

    public String toString() {
        return this.f44388a;
    }

    /* renamed from: a */
    public double mo52467a(double d11) {
        return d11;
    }
}
