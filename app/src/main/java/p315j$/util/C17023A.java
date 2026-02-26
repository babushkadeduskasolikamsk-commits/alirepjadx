package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.A */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17023A implements Spliterator.OfDouble {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC17024B f49709a;

    public /* synthetic */ C17023A(InterfaceC17024B interfaceC17024B) {
        this.f49709a = interfaceC17024B;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfDouble m56272a(InterfaceC17024B interfaceC17024B) {
        if (interfaceC17024B == null) {
            return null;
        }
        return interfaceC17024B instanceof C17366z ? ((C17366z) interfaceC17024B).f50311a : new C17023A(interfaceC17024B);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49709a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC17024B interfaceC17024B = this.f49709a;
        if (obj instanceof C17023A) {
            obj = ((C17023A) obj).f49709a;
        }
        return interfaceC17024B.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49709a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f49709a.forEachRemaining((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49709a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(DoubleConsumer doubleConsumer) {
        this.f49709a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49709a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49709a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49709a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49709a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return this.f49709a.tryAdvance((Object) doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49709a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfDouble
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(DoubleConsumer doubleConsumer) {
        return this.f49709a.tryAdvance(doubleConsumer);
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfDouble trySplit() {
        return m56272a(this.f49709a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C17032J.m56279a(this.f49709a.trySplit());
    }

    @Override // java.util.Spliterator.OfDouble, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f49709a.trySplit());
    }
}
