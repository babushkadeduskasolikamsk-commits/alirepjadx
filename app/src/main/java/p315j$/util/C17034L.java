package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.L */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17034L implements Spliterator {

    /* renamed from: a */
    public final /* synthetic */ Spliterator f49721a;

    public /* synthetic */ C17034L(Spliterator spliterator) {
        this.f49721a = spliterator;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator m56280a(Spliterator spliterator) {
        if (spliterator == null) {
            return null;
        }
        return spliterator instanceof Spliterator.Wrapper ? Spliterator.this : spliterator instanceof Spliterator.OfPrimitive ? C17031I.m56278a((Spliterator.OfPrimitive) spliterator) : new C17034L(spliterator);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49721a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        java.util.Spliterator spliterator = this.f49721a;
        if (obj instanceof C17034L) {
            obj = ((C17034L) obj).f49721a;
        }
        return spliterator.equals(obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49721a.estimateSize();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49721a.forEachRemaining(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49721a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49721a.getExactSizeIfKnown();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49721a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49721a.hashCode();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49721a.tryAdvance(consumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return m56280a(this.f49721a.trySplit());
    }
}
