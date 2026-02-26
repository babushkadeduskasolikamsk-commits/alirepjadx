package p287i3;

import p287i3.AbstractC15298b;

/* renamed from: i3.e */
/* loaded from: classes3.dex */
public final class C15301e {

    /* renamed from: a */
    public double f45283a;

    /* renamed from: b */
    public double f45284b;

    /* renamed from: c */
    public boolean f45285c;

    /* renamed from: d */
    public double f45286d;

    /* renamed from: e */
    public double f45287e;

    /* renamed from: f */
    public double f45288f;

    /* renamed from: g */
    public double f45289g;

    /* renamed from: h */
    public double f45290h;

    /* renamed from: i */
    public double f45291i;

    /* renamed from: j */
    public final AbstractC15298b.o f45292j;

    public C15301e() {
        this.f45283a = Math.sqrt(1500.0d);
        this.f45284b = 0.5d;
        this.f45285c = false;
        this.f45291i = Double.MAX_VALUE;
        this.f45292j = new AbstractC15298b.o();
    }

    /* renamed from: a */
    public float m53263a() {
        return (float) this.f45291i;
    }

    /* renamed from: b */
    public final void m53264b() {
        if (this.f45285c) {
            return;
        }
        if (this.f45291i == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d11 = this.f45284b;
        if (d11 > 1.0d) {
            double d12 = this.f45283a;
            this.f45288f = ((-d11) * d12) + (d12 * Math.sqrt((d11 * d11) - 1.0d));
            double d13 = this.f45284b;
            double d14 = this.f45283a;
            this.f45289g = ((-d13) * d14) - (d14 * Math.sqrt((d13 * d13) - 1.0d));
        } else if (d11 >= 0.0d && d11 < 1.0d) {
            this.f45290h = this.f45283a * Math.sqrt(1.0d - (d11 * d11));
        }
        this.f45285c = true;
    }

    /* renamed from: c */
    public boolean m53265c(float f11, float f12) {
        return ((double) Math.abs(f12)) < this.f45287e && ((double) Math.abs(f11 - m53263a())) < this.f45286d;
    }

    /* renamed from: d */
    public C15301e m53266d(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f45284b = f11;
        this.f45285c = false;
        return this;
    }

    /* renamed from: e */
    public C15301e m53267e(float f11) {
        this.f45291i = f11;
        return this;
    }

    /* renamed from: f */
    public C15301e m53268f(float f11) {
        if (f11 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f45283a = Math.sqrt(f11);
        this.f45285c = false;
        return this;
    }

    /* renamed from: g */
    public void m53269g(double d11) {
        double dAbs = Math.abs(d11);
        this.f45286d = dAbs;
        this.f45287e = dAbs * 62.5d;
    }

    /* renamed from: h */
    public AbstractC15298b.o m53270h(double d11, double d12, long j11) {
        double dPow;
        double dCos;
        m53264b();
        double d13 = j11 / 1000.0d;
        double d14 = d11 - this.f45291i;
        double d15 = this.f45284b;
        if (d15 > 1.0d) {
            double d16 = this.f45289g;
            double d17 = this.f45288f;
            double d18 = d14 - (((d16 * d14) - d12) / (d16 - d17));
            double d19 = ((d14 * d16) - d12) / (d16 - d17);
            dPow = (Math.pow(2.718281828459045d, d16 * d13) * d18) + (Math.pow(2.718281828459045d, this.f45288f * d13) * d19);
            double d21 = this.f45289g;
            double dPow2 = d18 * d21 * Math.pow(2.718281828459045d, d21 * d13);
            double d22 = this.f45288f;
            dCos = dPow2 + (d19 * d22 * Math.pow(2.718281828459045d, d22 * d13));
        } else if (d15 == 1.0d) {
            double d23 = this.f45283a;
            double d24 = d12 + (d23 * d14);
            double d25 = d14 + (d24 * d13);
            dPow = Math.pow(2.718281828459045d, (-d23) * d13) * d25;
            double dPow3 = d25 * Math.pow(2.718281828459045d, (-this.f45283a) * d13);
            double d26 = this.f45283a;
            dCos = (d24 * Math.pow(2.718281828459045d, (-d26) * d13)) + (dPow3 * (-d26));
        } else {
            double d27 = 1.0d / this.f45290h;
            double d28 = this.f45283a;
            double d29 = d27 * ((d15 * d28 * d14) + d12);
            dPow = Math.pow(2.718281828459045d, (-d15) * d28 * d13) * ((Math.cos(this.f45290h * d13) * d14) + (Math.sin(this.f45290h * d13) * d29));
            double d31 = this.f45283a;
            double d32 = this.f45284b;
            double d33 = (-d31) * dPow * d32;
            double dPow4 = Math.pow(2.718281828459045d, (-d32) * d31 * d13);
            double d34 = this.f45290h;
            double dSin = (-d34) * d14 * Math.sin(d34 * d13);
            double d35 = this.f45290h;
            dCos = d33 + (dPow4 * (dSin + (d29 * d35 * Math.cos(d35 * d13))));
        }
        AbstractC15298b.o oVar = this.f45292j;
        oVar.f45277a = (float) (dPow + this.f45291i);
        oVar.f45278b = (float) dCos;
        return oVar;
    }

    public C15301e(float f11) {
        this.f45283a = Math.sqrt(1500.0d);
        this.f45284b = 0.5d;
        this.f45285c = false;
        this.f45291i = Double.MAX_VALUE;
        this.f45292j = new AbstractC15298b.o();
        this.f45291i = f11;
    }
}
