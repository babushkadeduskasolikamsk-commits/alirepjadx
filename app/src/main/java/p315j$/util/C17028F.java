package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.F */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17028F implements InterfaceC17030H {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfLong f49717a;

    public /* synthetic */ C17028F(Spliterator.OfLong ofLong) {
        this.f49717a = ofLong;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC17030H m56276a(Spliterator.OfLong ofLong) {
        if (ofLong == null) {
            return null;
        }
        return ofLong instanceof C17029G ? ((C17029G) ofLong).f49718a : new C17028F(ofLong);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49717a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfLong ofLong = this.f49717a;
        if (obj instanceof C17028F) {
            obj = ((C17028F) obj).f49717a;
        }
        return ofLong.equals(obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49717a.estimateSize();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49717a.forEachRemaining((Spliterator.OfLong) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49717a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // p315j$.util.InterfaceC17030H
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f49717a.forEachRemaining(longConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49717a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49717a.getExactSizeIfKnown();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49717a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49717a.hashCode();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f49717a.tryAdvance((Spliterator.OfLong) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49717a.tryAdvance((Consumer<? super Long>) consumer);
    }

    @Override // p315j$.util.InterfaceC17030H
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f49717a.tryAdvance(longConsumer);
    }

    @Override // p315j$.util.InterfaceC17030H, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17030H trySplit() {
        return m56276a(this.f49717a.trySplit());
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17033K trySplit() {
        return C17031I.m56278a(this.f49717a.trySplit());
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C17034L.m56280a(this.f49717a.trySplit());
    }
}
