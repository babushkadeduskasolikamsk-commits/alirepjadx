package p315j$.util;

import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.function.Consumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.a */
/* loaded from: classes2.dex */
public final class C17048a implements Spliterator {

    /* renamed from: a */
    public final List f49768a;

    /* renamed from: b */
    public int f49769b;

    /* renamed from: c */
    public int f49770c;

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return 16464;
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
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    public C17048a(List list) {
        this.f49768a = list;
        this.f49769b = 0;
        this.f49770c = -1;
    }

    public C17048a(C17048a c17048a, int i11, int i12) {
        this.f49768a = c17048a.f49768a;
        this.f49769b = i11;
        this.f49770c = i12;
    }

    /* renamed from: a */
    public final int m56283a() {
        List list = this.f49768a;
        int i11 = this.f49770c;
        if (i11 >= 0) {
            return i11;
        }
        int size = list.size();
        this.f49770c = size;
        return size;
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        int iM56283a = m56283a();
        int i11 = this.f49769b;
        int i12 = (iM56283a + i11) >>> 1;
        if (i11 >= i12) {
            return null;
        }
        this.f49769b = i12;
        return new C17048a(this, i11, i12);
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int iM56283a = m56283a();
        int i11 = this.f49769b;
        if (i11 >= iM56283a) {
            return false;
        }
        this.f49769b = i11 + 1;
        try {
            consumer.accept(this.f49768a.get(i11));
            return true;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        List list = this.f49768a;
        int iM56283a = m56283a();
        this.f49769b = iM56283a;
        for (int i11 = this.f49769b; i11 < iM56283a; i11++) {
            try {
                consumer.accept(list.get(i11));
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return m56283a() - this.f49769b;
    }
}
