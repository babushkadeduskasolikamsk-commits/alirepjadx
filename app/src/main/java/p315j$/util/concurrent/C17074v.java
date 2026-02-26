package p315j$.util.concurrent;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;

/* renamed from: j$.util.concurrent.v */
/* loaded from: classes2.dex */
public final class C17074v implements InterfaceC17024B {

    /* renamed from: a */
    public long f49838a;

    /* renamed from: b */
    public final long f49839b;

    /* renamed from: c */
    public final double f49840c;

    /* renamed from: d */
    public final double f49841d;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC16906a.m55954k(this, consumer);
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
        return AbstractC16906a.m55919B(this, consumer);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C17074v(long j11, long j12, double d11, double d12) {
        this.f49838a = j11;
        this.f49839b = j12;
        this.f49840c = d11;
        this.f49841d = d12;
    }

    @Override // p315j$.util.Spliterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C17074v trySplit() {
        long j11 = this.f49838a;
        long j12 = (this.f49839b + j11) >>> 1;
        if (j12 <= j11) {
            return null;
        }
        this.f49838a = j12;
        return new C17074v(j11, j12, this.f49840c, this.f49841d);
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49839b - this.f49838a;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j11 = this.f49838a;
        if (j11 >= this.f49839b) {
            return false;
        }
        doubleConsumer.accept(ThreadLocalRandom.current().m56304a(this.f49840c, this.f49841d));
        this.f49838a = j11 + 1;
        return true;
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j11 = this.f49838a;
        long j12 = this.f49839b;
        if (j11 < j12) {
            this.f49838a = j12;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                doubleConsumer.accept(threadLocalRandomCurrent.m56304a(this.f49840c, this.f49841d));
                j11++;
            } while (j11 < j12);
        }
    }
}
