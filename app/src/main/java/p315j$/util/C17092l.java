package p315j$.util;

/* renamed from: j$.util.l */
/* loaded from: classes2.dex */
public final class C17092l {

    /* renamed from: c */
    public static final C17092l f49877c = new C17092l();

    /* renamed from: a */
    public final boolean f49878a;

    /* renamed from: b */
    public final double f49879b;

    public C17092l() {
        this.f49878a = false;
        this.f49879b = Double.NaN;
    }

    public C17092l(double d11) {
        this.f49878a = true;
        this.f49879b = d11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17092l)) {
            return false;
        }
        C17092l c17092l = (C17092l) obj;
        boolean z11 = c17092l.f49878a;
        boolean z12 = this.f49878a;
        return (z12 && z11) ? Double.compare(this.f49879b, c17092l.f49879b) == 0 : z12 == z11;
    }

    public final int hashCode() {
        if (!this.f49878a) {
            return 0;
        }
        long jDoubleToLongBits = Double.doubleToLongBits(this.f49879b);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    public final String toString() {
        if (this.f49878a) {
            return "OptionalDouble[" + this.f49879b + "]";
        }
        return "OptionalDouble.empty";
    }
}
