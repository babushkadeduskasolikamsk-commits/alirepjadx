package androidx.appcompat.app;

/* renamed from: androidx.appcompat.app.t */
/* loaded from: classes3.dex */
public class C0533t {

    /* renamed from: d */
    public static C0533t f1545d;

    /* renamed from: a */
    public long f1546a;

    /* renamed from: b */
    public long f1547b;

    /* renamed from: c */
    public int f1548c;

    /* renamed from: b */
    public static C0533t m1585b() {
        if (f1545d == null) {
            f1545d = new C0533t();
        }
        return f1545d;
    }

    /* renamed from: a */
    public void m1586a(long j11, double d11, double d12) {
        double d13 = (0.01720197f * ((j11 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double dSin = (Math.sin(d13) * 0.03341960161924362d) + d13 + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + 1.796593063d + 3.141592653589793d;
        double dRound = Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d12) / 360.0d) + (Math.sin(d13) * 0.0053d) + (Math.sin(2.0d * dSin) * (-0.0069d));
        double dAsin = Math.asin(Math.sin(dSin) * Math.sin(0.4092797040939331d));
        double d14 = 0.01745329238474369d * d11;
        double dSin2 = (Math.sin(-0.10471975803375244d) - (Math.sin(d14) * Math.sin(dAsin))) / (Math.cos(d14) * Math.cos(dAsin));
        if (dSin2 >= 1.0d) {
            this.f1548c = 1;
            this.f1546a = -1L;
            this.f1547b = -1L;
        } else {
            if (dSin2 <= -1.0d) {
                this.f1548c = 0;
                this.f1546a = -1L;
                this.f1547b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin2) / 6.283185307179586d);
            this.f1546a = Math.round((dRound + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dRound - dAcos) * 8.64E7d) + 946728000000L;
            this.f1547b = jRound;
            if (jRound >= j11 || this.f1546a <= j11) {
                this.f1548c = 1;
            } else {
                this.f1548c = 0;
            }
        }
    }
}
