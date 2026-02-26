package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.D */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17026D implements Spliterator.OfInt {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC17027E f49711a;

    public /* synthetic */ C17026D(InterfaceC17027E interfaceC17027E) {
        this.f49711a = interfaceC17027E;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfInt m56275a(InterfaceC17027E interfaceC17027E) {
        if (interfaceC17027E == null) {
            return null;
        }
        return interfaceC17027E instanceof C17025C ? ((C17025C) interfaceC17027E).f49710a : new C17026D(interfaceC17027E);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49711a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC17027E interfaceC17027E = this.f49711a;
        if (obj instanceof C17026D) {
            obj = ((C17026D) obj).f49711a;
        }
        return interfaceC17027E.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49711a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f49711a.forEachRemaining((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49711a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfInt
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(IntConsumer intConsumer) {
        this.f49711a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49711a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49711a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49711a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49711a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return this.f49711a.tryAdvance((Object) intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49711a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfInt
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(IntConsumer intConsumer) {
        return this.f49711a.tryAdvance(intConsumer);
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfInt trySplit() {
        return m56275a(this.f49711a.trySplit());
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C17032J.m56279a(this.f49711a.trySplit());
    }

    @Override // java.util.Spliterator.OfInt, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f49711a.trySplit());
    }
}
