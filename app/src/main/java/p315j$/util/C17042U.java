package p315j$.util;

import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.U */
/* loaded from: classes2.dex */
public final class C17042U extends AbstractC16906a implements InterfaceC17027E {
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

    @Override // p315j$.com.android.tools.p316r8.AbstractC16906a, p315j$.util.InterfaceC17024B, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* bridge */ /* synthetic */ InterfaceC17027E trySplit() {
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

    @Override // p315j$.util.InterfaceC17027E
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        return false;
    }

    @Override // p315j$.util.InterfaceC17027E
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
    }
}
