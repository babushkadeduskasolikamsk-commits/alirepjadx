package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.z */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17366z implements InterfaceC17024B {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfDouble f50311a;

    public /* synthetic */ C17366z(Spliterator.OfDouble ofDouble) {
        this.f50311a = ofDouble;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC17024B m56544a(Spliterator.OfDouble ofDouble) {
        if (ofDouble == null) {
            return null;
        }
        return ofDouble instanceof C17023A ? ((C17023A) ofDouble).f49709a : new C17366z(ofDouble);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f50311a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfDouble ofDouble = this.f50311a;
        if (obj instanceof C17366z) {
            obj = ((C17366z) obj).f50311a;
        }
        return ofDouble.equals(obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f50311a.estimateSize();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f50311a.forEachRemaining((Spliterator.OfDouble) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f50311a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // p315j$.util.InterfaceC17024B
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f50311a.forEachRemaining(doubleConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f50311a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f50311a.getExactSizeIfKnown();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f50311a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f50311a.hashCode();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f50311a.tryAdvance((Spliterator.OfDouble) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f50311a.tryAdvance((Consumer<? super Double>) consumer);
    }

    @Override // p315j$.util.InterfaceC17024B
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f50311a.tryAdvance(doubleConsumer);
    }

    @Override // p315j$.util.InterfaceC17024B, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17024B trySplit() {
        return m56544a(this.f50311a.trySplit());
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17033K trySplit() {
        return C17031I.m56278a(this.f50311a.trySplit());
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C17034L.m56280a(this.f50311a.trySplit());
    }
}
