package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.V */
/* loaded from: classes2.dex */
public final class C17043V extends AbstractC16906a implements InterfaceC17030H {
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

    @Override // p315j$.com.android.tools.p316r8.AbstractC16906a, p315j$.util.InterfaceC17024B, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC17030H trySplit() {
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

    @Override // p315j$.util.InterfaceC17030H
    public final boolean tryAdvance(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
        return false;
    }

    @Override // p315j$.util.InterfaceC17030H
    public final void forEachRemaining(LongConsumer longConsumer) {
        Objects.requireNonNull(longConsumer);
    }
}
