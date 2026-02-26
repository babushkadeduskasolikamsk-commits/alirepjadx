package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.S */
/* loaded from: classes2.dex */
public final class C17040S implements InterfaceC17024B {

    /* renamed from: a */
    public final double[] f49740a;

    /* renamed from: b */
    public int f49741b;

    /* renamed from: c */
    public final int f49742c;

    /* renamed from: d */
    public final int f49743d;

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

    public C17040S(double[] dArr, int i11, int i12, int i13) {
        this.f49740a = dArr;
        this.f49741b = i11;
        this.f49742c = i12;
        this.f49743d = i13 | 16448;
    }

    @Override // p315j$.util.Spliterator
    public final InterfaceC17024B trySplit() {
        int i11 = this.f49741b;
        int i12 = (this.f49742c + i11) >>> 1;
        if (i11 >= i12) {
            return null;
        }
        this.f49741b = i12;
        return new C17040S(this.f49740a, i11, i12, this.f49743d);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i11;
        doubleConsumer.getClass();
        double[] dArr = this.f49740a;
        int length = dArr.length;
        int i12 = this.f49742c;
        if (length < i12 || (i11 = this.f49741b) < 0) {
            return;
        }
        this.f49741b = i12;
        if (i11 < i12) {
            do {
                doubleConsumer.accept(dArr[i11]);
                i11++;
            } while (i11 < i12);
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        int i11 = this.f49741b;
        if (i11 < 0 || i11 >= this.f49742c) {
            return false;
        }
        this.f49741b = i11 + 1;
        doubleConsumer.accept(this.f49740a[i11]);
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49742c - this.f49741b;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f49743d;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
