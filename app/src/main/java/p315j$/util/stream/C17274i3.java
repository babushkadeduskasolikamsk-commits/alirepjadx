package p315j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import p315j$.com.android.tools.p316r8.AbstractC16906a;
import p315j$.util.InterfaceC17024B;
import p315j$.util.InterfaceC17027E;
import p315j$.util.InterfaceC17030H;
import p315j$.util.InterfaceC17033K;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.i3 */
/* loaded from: classes2.dex */
public class C17274i3 implements Spliterator {

    /* renamed from: a */
    public final Supplier f50173a;

    /* renamed from: b */
    public Spliterator f50174b;

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return AbstractC16906a.m55961r(this, i11);
    }

    public C17274i3(Supplier supplier) {
        this.f50173a = supplier;
    }

    /* renamed from: a */
    public final Spliterator m56469a() {
        if (this.f50174b == null) {
            this.f50174b = (Spliterator) this.f50173a.get();
        }
        return this.f50174b;
    }

    @Override // p315j$.util.Spliterator
    public final Spliterator trySplit() {
        return m56469a().trySplit();
    }

    @Override // p315j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        return m56469a().tryAdvance(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        m56469a().forEachRemaining(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final long estimateSize() {
        return m56469a().estimateSize();
    }

    @Override // p315j$.util.Spliterator
    public final int characteristics() {
        return m56469a().characteristics();
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        return m56469a().getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final long getExactSizeIfKnown() {
        return m56469a().getExactSizeIfKnown();
    }

    public final String toString() {
        return getClass().getName() + "[" + m56469a() + "]";
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        return (InterfaceC17033K) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17027E trySplit() {
        return (InterfaceC17027E) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17030H trySplit() {
        return (InterfaceC17030H) trySplit();
    }

    @Override // p315j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return (InterfaceC17024B) trySplit();
    }
}
