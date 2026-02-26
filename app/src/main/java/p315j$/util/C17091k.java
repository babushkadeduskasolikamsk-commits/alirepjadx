package p315j$.util;

import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import kotlin.jvm.internal.LongCompanionObject;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.k */
/* loaded from: classes2.dex */
public final class C17091k implements LongConsumer, IntConsumer {
    private long count;
    private long sum;
    private long min = LongCompanionObject.MAX_VALUE;
    private long max = Long.MIN_VALUE;

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC16906a.m55949f(this, intConsumer);
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC16906a.m55950g(this, longConsumer);
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i11) {
        accept(i11);
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j11) {
        this.count++;
        this.sum += j11;
        this.min = Math.min(this.min, j11);
        this.max = Math.max(this.max, j11);
    }

    /* renamed from: a */
    public final void m56333a(C17091k c17091k) {
        this.count += c17091k.count;
        this.sum += c17091k.sum;
        this.min = Math.min(this.min, c17091k.min);
        this.max = Math.max(this.max, c17091k.max);
    }

    public final String toString() {
        String simpleName = C17091k.class.getSimpleName();
        Long lValueOf = Long.valueOf(this.count);
        Long lValueOf2 = Long.valueOf(this.sum);
        Long lValueOf3 = Long.valueOf(this.min);
        long j11 = this.count;
        return String.format("%s{count=%d, sum=%d, min=%d, average=%f, max=%d}", simpleName, lValueOf, lValueOf2, lValueOf3, Double.valueOf(j11 > 0 ? this.sum / j11 : 0.0d), Long.valueOf(this.max));
    }
}
