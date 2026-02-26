package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;

/* renamed from: j$.util.I */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17031I implements InterfaceC17033K {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfPrimitive f49719a;

    public /* synthetic */ C17031I(Spliterator.OfPrimitive ofPrimitive) {
        this.f49719a = ofPrimitive;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC17033K m56278a(Spliterator.OfPrimitive ofPrimitive) {
        if (ofPrimitive == null) {
            return null;
        }
        return ofPrimitive instanceof C17032J ? ((C17032J) ofPrimitive).f49720a : ofPrimitive instanceof Spliterator.OfDouble ? C17366z.m56544a((Spliterator.OfDouble) ofPrimitive) : ofPrimitive instanceof Spliterator.OfInt ? C17025C.m56273a((Spliterator.OfInt) ofPrimitive) : ofPrimitive instanceof Spliterator.OfLong ? C17028F.m56276a((Spliterator.OfLong) ofPrimitive) : new C17031I(ofPrimitive);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49719a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfPrimitive ofPrimitive = this.f49719a;
        if (obj instanceof C17031I) {
            obj = ((C17031I) obj).f49719a;
        }
        return ofPrimitive.equals(obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49719a.estimateSize();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49719a.forEachRemaining((Spliterator.OfPrimitive) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49719a.forEachRemaining(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49719a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49719a.getExactSizeIfKnown();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49719a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49719a.hashCode();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f49719a.tryAdvance((Spliterator.OfPrimitive) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49719a.tryAdvance(consumer);
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17033K trySplit() {
        return m56278a(this.f49719a.trySplit());
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C17034L.m56280a(this.f49719a.trySplit());
    }
}
