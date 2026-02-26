package p315j$.util;

import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.h */
/* loaded from: classes2.dex */
public final class C17088h implements DoubleConsumer {

    /* renamed from: a */
    public double f49875a;

    /* renamed from: b */
    public double f49876b;
    private long count;
    private double sum;
    private double min = Double.POSITIVE_INFINITY;
    private double max = Double.NEGATIVE_INFINITY;

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC16906a.m55948e(this, doubleConsumer);
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d11) {
        this.count++;
        this.f49876b += d11;
        m56331b(d11);
        this.min = Math.min(this.min, d11);
        this.max = Math.max(this.max, d11);
    }

    /* renamed from: a */
    public final void m56330a(C17088h c17088h) {
        this.count += c17088h.count;
        this.f49876b += c17088h.f49876b;
        m56331b(c17088h.sum);
        m56331b(c17088h.f49875a);
        this.min = Math.min(this.min, c17088h.min);
        this.max = Math.max(this.max, c17088h.max);
    }

    /* renamed from: b */
    public final void m56331b(double d11) {
        double d12 = d11 - this.f49875a;
        double d13 = this.sum;
        double d14 = d13 + d12;
        this.f49875a = (d14 - d13) - d12;
        this.sum = d14;
    }

    public final String toString() {
        double d11;
        String simpleName = C17088h.class.getSimpleName();
        Long lValueOf = Long.valueOf(this.count);
        double d12 = this.sum + this.f49875a;
        if (Double.isNaN(d12) && Double.isInfinite(this.f49876b)) {
            d12 = this.f49876b;
        }
        Double dValueOf = Double.valueOf(d12);
        Double dValueOf2 = Double.valueOf(this.min);
        if (this.count > 0) {
            double d13 = this.sum + this.f49875a;
            if (Double.isNaN(d13) && Double.isInfinite(this.f49876b)) {
                d13 = this.f49876b;
            }
            d11 = d13 / this.count;
        } else {
            d11 = 0.0d;
        }
        return String.format("%s{count=%d, sum=%f, min=%f, average=%f, max=%f}", simpleName, lValueOf, dValueOf, dValueOf2, Double.valueOf(d11), Double.valueOf(this.max));
    }
}
