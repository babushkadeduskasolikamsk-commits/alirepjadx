package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.T */
/* loaded from: classes2.dex */
public final class C17041T extends AbstractC16906a implements InterfaceC17024B {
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

    @Override // p315j$.com.android.tools.p316r8.AbstractC16906a, p315j$.util.InterfaceC17024B, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC17024B trySplit() {
        return null;
    }

    @Override // p315j$.com.android.tools.p316r8.AbstractC16906a, p315j$.util.InterfaceC17024B, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC17033K trySplit() {
        return null;
    }

    @Override // p315j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // p315j$.util.InterfaceC17024B
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
        return false;
    }

    @Override // p315j$.util.InterfaceC17024B
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        Objects.requireNonNull(doubleConsumer);
    }
}
