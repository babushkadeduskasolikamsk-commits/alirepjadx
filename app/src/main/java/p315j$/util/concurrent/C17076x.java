package p315j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17030H;

/* renamed from: j$.util.concurrent.x */
/* loaded from: classes2.dex */
public final class C17076x implements InterfaceC17030H {

    /* renamed from: a */
    public long f49846a;

    /* renamed from: b */
    public final long f49847b;

    /* renamed from: c */
    public final long f49848c;

    /* renamed from: d */
    public final long f49849d;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55956m(this, consumer);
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
        return AbstractC16906a.m55921D(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C17076x(long j11, long j12, long j13, long j14) {
        this.f49846a = j11;
        this.f49847b = j12;
        this.f49848c = j13;
        this.f49849d = j14;
    }

    @Override // p315j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C17076x trySplit() {
        long j11 = this.f49846a;
        long j12 = (this.f49847b + j11) >>> 1;
        if (j12 <= j11) {
            return null;
        }
        this.f49846a = j12;
        return new C17076x(j11, j12, this.f49848c, this.f49849d);
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49847b - this.f49846a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j11 = this.f49846a;
        if (j11 >= this.f49847b) {
            return false;
        }
        longConsumer.accept(ThreadLocalRandom.current().m56306c(this.f49848c, this.f49849d));
        this.f49846a = j11 + 1;
        return true;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j11 = this.f49846a;
        long j12 = this.f49847b;
        if (j11 < j12) {
            this.f49846a = j12;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                longConsumer.accept(threadLocalRandomCurrent.m56306c(this.f49848c, this.f49849d));
                j11++;
            } while (j11 < j12);
        }
    }
}
