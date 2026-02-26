package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.X */
/* loaded from: classes2.dex */
public final class C17045X implements InterfaceC17027E {

    /* renamed from: a */
    public final int[] f49755a;

    /* renamed from: b */
    public int f49756b;

    /* renamed from: c */
    public final int f49757c;

    /* renamed from: d */
    public final int f49758d;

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

    public C17045X(int[] iArr, int i11, int i12, int i13) {
        this.f49755a = iArr;
        this.f49756b = i11;
        this.f49757c = i12;
        this.f49758d = i13 | 16448;
    }

    @Override // p315j$.util.Spliterator
    public final InterfaceC17027E trySplit() {
        int i11 = this.f49756b;
        int i12 = (this.f49757c + i11) >>> 1;
        if (i11 >= i12) {
            return null;
        }
        this.f49756b = i12;
        return new C17045X(this.f49755a, i11, i12, this.f49758d);
    }

    @Override // p315j$.util.InterfaceC17033K
    public final void forEachRemaining(IntConsumer intConsumer) {
        int i11;
        intConsumer.getClass();
        int[] iArr = this.f49755a;
        int length = iArr.length;
        int i12 = this.f49757c;
        if (length < i12 || (i11 = this.f49756b) < 0) {
            return;
        }
        this.f49756b = i12;
        if (i11 < i12) {
            do {
                intConsumer.accept(iArr[i11]);
                i11++;
            } while (i11 < i12);
        }
    }

    @Override // p315j$.util.InterfaceC17033K
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        int i11 = this.f49756b;
        if (i11 < 0 || i11 >= this.f49757c) {
            return false;
        }
        this.f49756b = i11 + 1;
        intConsumer.accept(this.f49755a[i11]);
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49757c - this.f49756b;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f49758d;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
