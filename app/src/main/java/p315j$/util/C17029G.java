package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.G */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17029G implements Spliterator.OfLong {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC17030H f49718a;

    public /* synthetic */ C17029G(InterfaceC17030H interfaceC17030H) {
        this.f49718a = interfaceC17030H;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfLong m56277a(InterfaceC17030H interfaceC17030H) {
        if (interfaceC17030H == null) {
            return null;
        }
        return interfaceC17030H instanceof C17028F ? ((C17028F) interfaceC17030H).f49717a : new C17029G(interfaceC17030H);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49718a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC17030H interfaceC17030H = this.f49718a;
        if (obj instanceof C17029G) {
            obj = ((C17029G) obj).f49718a;
        }
        return interfaceC17030H.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49718a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f49718a.forEachRemaining((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49718a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator.OfLong
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(LongConsumer longConsumer) {
        this.f49718a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49718a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49718a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49718a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49718a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return this.f49718a.tryAdvance((Object) longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49718a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfLong
    /* renamed from: tryAdvance, reason: avoid collision after fix types in other method */
    public final /* synthetic */ boolean tryAdvance2(LongConsumer longConsumer) {
        return this.f49718a.tryAdvance(longConsumer);
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfLong trySplit() {
        return m56277a(this.f49718a.trySplit());
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return C17032J.m56279a(this.f49718a.trySplit());
    }

    @Override // java.util.Spliterator.OfLong, java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f49718a.trySplit());
    }
}
