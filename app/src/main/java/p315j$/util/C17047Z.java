package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.Z */
/* loaded from: classes2.dex */
public final class C17047Z implements InterfaceC17030H {

    /* renamed from: a */
    public final long[] f49764a;

    /* renamed from: b */
    public int f49765b;

    /* renamed from: c */
    public final int f49766c;

    /* renamed from: d */
    public final int f49767d;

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

    public C17047Z(long[] jArr, int i11, int i12, int i13) {
        this.f49764a = jArr;
        this.f49765b = i11;
        this.f49766c = i12;
        this.f49767d = i13 | 16448;
    }

    @Override // p315j$.util.Spliterator
    public final InterfaceC17030H trySplit() {
        int i11 = this.f49765b;
        int i12 = (this.f49766c + i11) >>> 1;
        if (i11 >= i12) {
            return null;
        }
        this.f49765b = i12;
        return new C17047Z(this.f49764a, i11, i12, this.f49767d);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i11;
        longConsumer.getClass();
        long[] jArr = this.f49764a;
        int length = jArr.length;
        int i12 = this.f49766c;
        if (length < i12 || (i11 = this.f49765b) < 0) {
            return;
        }
        this.f49765b = i12;
        if (i11 < i12) {
            do {
                longConsumer.accept(jArr[i11]);
                i11++;
            } while (i11 < i12);
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        int i11 = this.f49765b;
        if (i11 < 0 || i11 >= this.f49766c) {
            return false;
        }
        this.f49765b = i11 + 1;
        longConsumer.accept(this.f49764a[i11]);
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49766c - this.f49765b;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f49767d;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
