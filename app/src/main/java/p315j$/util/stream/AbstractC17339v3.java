package p315j$.util.stream;

import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.v3 */
/* loaded from: classes2.dex */
public abstract class AbstractC17339v3 {

    /* renamed from: a */
    public final long f50278a;

    /* renamed from: b */
    public final long f50279b;

    /* renamed from: c */
    public Spliterator f50280c;

    /* renamed from: d */
    public long f50281d;

    /* renamed from: e */
    public long f50282e;

    /* renamed from: a */
    public abstract Spliterator mo56487a(Spliterator spliterator, long j11, long j12, long j13, long j14);

    public AbstractC17339v3(Spliterator spliterator, long j11, long j12, long j13, long j14) {
        this.f50280c = spliterator;
        this.f50278a = j11;
        this.f50279b = j12;
        this.f50281d = j13;
        this.f50282e = j14;
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m74312trySplit() {
        long j11 = this.f50282e;
        if (this.f50278a >= j11 || this.f50281d >= j11) {
            return null;
        }
        while (true) {
            Spliterator spliteratorTrySplit = this.f50280c.trySplit();
            if (spliteratorTrySplit == null) {
                return null;
            }
            long jEstimateSize = spliteratorTrySplit.estimateSize() + this.f50281d;
            long jMin = Math.min(jEstimateSize, this.f50279b);
            long j12 = this.f50278a;
            if (j12 >= jMin) {
                this.f50281d = jMin;
            } else {
                long j13 = this.f50279b;
                if (jMin >= j13) {
                    this.f50280c = spliteratorTrySplit;
                    this.f50282e = jMin;
                } else {
                    long j14 = this.f50281d;
                    if (j14 >= j12 && jEstimateSize <= j13) {
                        this.f50281d = jMin;
                        return spliteratorTrySplit;
                    }
                    this.f50281d = jMin;
                    return mo56487a(spliteratorTrySplit, j12, j13, j14, jMin);
                }
            }
        }
    }

    public final long estimateSize() {
        long j11 = this.f50282e;
        long j12 = this.f50278a;
        if (j12 < j11) {
            return j11 - Math.max(j12, this.f50281d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f50280c.characteristics();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17033K m74311trySplit() {
        return (InterfaceC17033K) m74312trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17027E m74309trySplit() {
        return (InterfaceC17027E) m74312trySplit();
    }

    /* renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ InterfaceC17030H m74310trySplit() {
        return (InterfaceC17030H) m74312trySplit();
    }

    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) m74312trySplit();
    }
}
