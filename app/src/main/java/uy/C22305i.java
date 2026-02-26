package uy;

import p005a1.AbstractC0051k;
import p780yg.AbstractC23211a;

/* renamed from: uy.i */
/* loaded from: classes4.dex */
public final class C22305i {

    /* renamed from: a */
    public final double f66345a;

    /* renamed from: b */
    public final double f66346b;

    /* renamed from: c */
    public final long f66347c;

    public C22305i(double d11, double d12, long j11) {
        this.f66345a = d11;
        this.f66346b = d12;
        this.f66347c = j11;
    }

    /* renamed from: a */
    public final long m71188a() {
        return this.f66347c;
    }

    /* renamed from: b */
    public final double m71189b() {
        return this.f66345a;
    }

    /* renamed from: c */
    public final double m71190c() {
        return this.f66346b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22305i)) {
            return false;
        }
        C22305i c22305i = (C22305i) obj;
        return Double.compare(this.f66345a, c22305i.f66345a) == 0 && Double.compare(this.f66346b, c22305i.f66346b) == 0 && this.f66347c == c22305i.f66347c;
    }

    public int hashCode() {
        return (((AbstractC23211a.m73543a(this.f66345a) * 31) + AbstractC23211a.m73543a(this.f66346b)) * 31) + AbstractC0051k.m126a(this.f66347c);
    }

    public String toString() {
        return "GradientPoint(x=" + this.f66345a + ", y=" + this.f66346b + ", color=" + this.f66347c + ")";
    }
}
