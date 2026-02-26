package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.Objects;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.u3 */
/* loaded from: classes2.dex */
public final class C17334u3 extends AbstractC17339v3 implements Spliterator {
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

    public C17334u3(Spliterator spliterator, long j11, long j12) {
        super(spliterator, j11, j12, 0L, Math.min(spliterator.estimateSize(), j12));
    }

    @Override // p315j$.util.stream.AbstractC17339v3
    /* renamed from: a */
    public final Spliterator mo56487a(Spliterator spliterator, long j11, long j12, long j13, long j14) {
        return new C17334u3(spliterator, j11, j12, j13, j14);
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        long j11;
        Objects.requireNonNull(consumer);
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
            this.f50280c.tryAdvance(new C17230a0(20));
            this.f50281d++;
        }
        if (j11 >= this.f50282e) {
            return false;
        }
        this.f50281d = j11 + 1;
        return this.f50280c.tryAdvance(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        long j11 = this.f50282e;
        long j12 = this.f50278a;
        if (j12 >= j11) {
            return;
        }
        long j13 = this.f50281d;
        if (j13 >= j11) {
            return;
        }
        if (j13 >= j12 && this.f50280c.estimateSize() + j13 <= this.f50279b) {
            this.f50280c.forEachRemaining(consumer);
            this.f50281d = this.f50282e;
            return;
        }
        while (j12 > this.f50281d) {
            this.f50280c.tryAdvance(new C17230a0(21));
            this.f50281d++;
        }
        while (this.f50281d < this.f50282e) {
            this.f50280c.tryAdvance(consumer);
            this.f50281d++;
        }
    }
}
