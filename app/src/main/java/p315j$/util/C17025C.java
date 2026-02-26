package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.C */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17025C implements InterfaceC17027E {

    /* renamed from: a */
    public final /* synthetic */ Spliterator.OfInt f49710a;

    public /* synthetic */ C17025C(Spliterator.OfInt ofInt) {
        this.f49710a = ofInt;
    }

    /* renamed from: a */
    public static /* synthetic */ InterfaceC17027E m56273a(Spliterator.OfInt ofInt) {
        if (ofInt == null) {
            return null;
        }
        return ofInt instanceof C17026D ? ((C17026D) ofInt).f49711a : new C17025C(ofInt);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49710a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        Spliterator.OfInt ofInt = this.f49710a;
        if (obj instanceof C17025C) {
            obj = ((C17025C) obj).f49710a;
        }
        return ofInt.equals(obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49710a.estimateSize();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49710a.forEachRemaining((Spliterator.OfInt) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49710a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // p315j$.util.InterfaceC17027E
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f49710a.forEachRemaining(intConsumer);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49710a.getComparator();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49710a.getExactSizeIfKnown();
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49710a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49710a.hashCode();
    }

    @Override // p315j$.util.InterfaceC17033K
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f49710a.tryAdvance((Spliterator.OfInt) obj);
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49710a.tryAdvance((Consumer<? super Integer>) consumer);
    }

    @Override // p315j$.util.InterfaceC17027E
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f49710a.tryAdvance(intConsumer);
    }

    @Override // p315j$.util.InterfaceC17027E, p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17027E trySplit() {
        return m56273a(this.f49710a.trySplit());
    }

    @Override // p315j$.util.InterfaceC17033K, p315j$.util.Spliterator
    public final /* synthetic */ InterfaceC17033K trySplit() {
        return C17031I.m56278a(this.f49710a.trySplit());
    }

    @Override // p315j$.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return C17034L.m56280a(this.f49710a.trySplit());
    }
}
