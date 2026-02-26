package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.Q */
/* loaded from: classes2.dex */
public final class C17039Q implements Spliterator {

    /* renamed from: a */
    public final Object[] f49736a;

    /* renamed from: b */
    public int f49737b;

    /* renamed from: c */
    public final int f49738c;

    /* renamed from: d */
    public final int f49739d;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC16906a.m55959p(this);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public C17039Q(Object[] objArr, int i11, int i12, int i13) {
        this.f49736a = objArr;
        this.f49737b = i11;
        this.f49738c = i12;
        this.f49739d = i13 | 16448;
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        int i11 = this.f49737b;
        int i12 = (this.f49738c + i11) >>> 1;
        if (i11 >= i12) {
            return null;
        }
        this.f49737b = i12;
        return new C17039Q(this.f49736a, i11, i12, this.f49739d);
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i11;
        consumer.getClass();
        Object[] objArr = this.f49736a;
        int length = objArr.length;
        int i12 = this.f49738c;
        if (length < i12 || (i11 = this.f49737b) < 0) {
            return;
        }
        this.f49737b = i12;
        if (i11 < i12) {
            do {
                consumer.m56376n(objArr[i11]);
                i11++;
            } while (i11 < i12);
        }
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int i11 = this.f49737b;
        if (i11 < 0 || i11 >= this.f49738c) {
            return false;
        }
        this.f49737b = i11 + 1;
        consumer.m56376n(this.f49736a[i11]);
        return true;
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return this.f49738c - this.f49737b;
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return this.f49739d;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        if (AbstractC16906a.m55961r(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
