package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Objects;

/* renamed from: j$.util.stream.t3 */
/* loaded from: classes2.dex */
public abstract class AbstractC17329t3 extends AbstractC17339v3 implements InterfaceC17033K {
    /* renamed from: b */
    public abstract Object mo56488b();

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public AbstractC17329t3(InterfaceC17033K interfaceC17033K, long j11, long j12) {
        super(interfaceC17033K, j11, j12, 0L, Math.min(interfaceC17033K.estimateSize(), j12));
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(Object obj) {
        long j11;
        Objects.requireNonNull(obj);
        long j12 = this.f50282e;
        long j13 = this.f50278a;
        if (j13 >= j12) {
            return false;
        }
        while (true) {
            j11 = this.f50281d;
            if (j13 <= j11) {
                break;
            }
            ((InterfaceC17033K) this.f50280c).tryAdvance(mo56488b());
            this.f50281d++;
        }
        if (j11 >= this.f50282e) {
            return false;
        }
        this.f50281d = j11 + 1;
        return ((InterfaceC17033K) this.f50280c).tryAdvance(obj);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        long j11 = this.f50282e;
        long j12 = this.f50278a;
        if (j12 >= j11) {
            return;
        }
        long j13 = this.f50281d;
        if (j13 >= j11) {
            return;
        }
        if (j13 >= j12 && ((InterfaceC17033K) this.f50280c).estimateSize() + j13 <= this.f50279b) {
            ((InterfaceC17033K) this.f50280c).forEachRemaining(obj);
            this.f50281d = this.f50282e;
            return;
        }
        while (j12 > this.f50281d) {
            ((InterfaceC17033K) this.f50280c).tryAdvance(mo56488b());
            this.f50281d++;
        }
        while (this.f50281d < this.f50282e) {
            ((InterfaceC17033K) this.f50280c).tryAdvance(obj);
            this.f50281d++;
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
