package p279hw;

import p780yg.AbstractC23211a;

/* renamed from: hw.a */
/* loaded from: classes4.dex */
public final class C15211a {

    /* renamed from: a */
    public final double f45038a;

    /* renamed from: b */
    public final double f45039b;

    /* renamed from: c */
    public final int f45040c;

    /* renamed from: d */
    public final int f45041d;

    /* renamed from: e */
    public final double f45042e;

    public C15211a(double d11, double d12, int i11, int i12, double d13) {
        this.f45038a = d11;
        this.f45039b = d12;
        this.f45040c = i11;
        this.f45041d = i12;
        this.f45042e = d13;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15211a)) {
            return false;
        }
        C15211a c15211a = (C15211a) obj;
        return Double.compare(this.f45038a, c15211a.f45038a) == 0 && Double.compare(this.f45039b, c15211a.f45039b) == 0 && this.f45040c == c15211a.f45040c && this.f45041d == c15211a.f45041d && Double.compare(this.f45042e, c15211a.f45042e) == 0;
    }

    public int hashCode() {
        return (((((((AbstractC23211a.m73543a(this.f45038a) * 31) + AbstractC23211a.m73543a(this.f45039b)) * 31) + this.f45040c) * 31) + this.f45041d) * 31) + AbstractC23211a.m73543a(this.f45042e);
    }

    public String toString() {
        return "ImageDisplayingPerformanceMetrics(viewHeight=" + this.f45038a + ", viewWidth=" + this.f45039b + ", imageHeight=" + this.f45040c + ", imageWidth=" + this.f45041d + ", visibleImageArea=" + this.f45042e + ")";
    }
}
