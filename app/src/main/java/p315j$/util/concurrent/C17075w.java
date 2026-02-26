package p315j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17027E;

/* renamed from: j$.util.concurrent.w */
/* loaded from: classes2.dex */
public final class C17075w implements InterfaceC17027E {

    /* renamed from: a */
    public long f49842a;

    /* renamed from: b */
    public final long f49843b;

    /* renamed from: c */
    public final int f49844c;

    /* renamed from: d */
    public final int f49845d;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55955l(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC16906a.m55920C(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C17075w(long j11, long j12, int i11, int i12) {
        this.f49842a = j11;
        this.f49843b = j12;
        this.f49844c = i11;
        this.f49845d = i12;
    }

    @Override // p315j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C17075w trySplit() {
        long j11 = this.f49842a;
        long j12 = (this.f49843b + j11) >>> 1;
        if (j12 <= j11) {
            return null;
        }
        this.f49842a = j12;
        return new C17075w(j11, j12, this.f49844c, this.f49845d);
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49843b - this.f49842a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j11 = this.f49842a;
        if (j11 >= this.f49843b) {
            return false;
        }
        intConsumer.accept(ThreadLocalRandom.current().m56305b(this.f49844c, this.f49845d));
        this.f49842a = j11 + 1;
        return true;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j11 = this.f49842a;
        long j12 = this.f49843b;
        if (j11 < j12) {
            this.f49842a = j12;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                intConsumer.accept(threadLocalRandomCurrent.m56305b(this.f49844c, this.f49845d));
                j11++;
            } while (j11 < j12);
        }
    }
}
