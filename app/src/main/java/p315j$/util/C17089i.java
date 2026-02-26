package p315j$.util;

import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.i */
/* loaded from: classes2.dex */
public final class C17089i implements IntConsumer {
    private long count;
    private long sum;
    private int min = Integer.MAX_VALUE;
    private int max = Integer.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        this.count++;
        this.sum += i11;
        this.min = Math.min(this.min, i11);
        this.max = Math.max(this.max, i11);
    }

    /* renamed from: a */
    public final void m56332a(C17089i c17089i) {
        this.count += c17089i.count;
        this.sum += c17089i.sum;
        this.min = Math.min(this.min, c17089i.min);
        this.max = Math.max(this.max, c17089i.max);
    }

    public final String toString() {
        String simpleName = C17089i.class.getSimpleName();
        Long lValueOf = Long.valueOf(this.count);
        Long lValueOf2 = Long.valueOf(this.sum);
        Integer numValueOf = Integer.valueOf(this.min);
        long j11 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, lValueOf, lValueOf2, numValueOf, Double.valueOf(j11 > 0 ? this.sum / j11 : 0.0d), Integer.valueOf(this.max));
    }
}
