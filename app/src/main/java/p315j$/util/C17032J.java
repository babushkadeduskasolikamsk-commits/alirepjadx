package p315j$.util;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import p315j$.util.Spliterator;

/* renamed from: j$.util.J */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17032J implements Spliterator.OfPrimitive {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC17033K f49720a;

    public /* synthetic */ C17032J(InterfaceC17033K interfaceC17033K) {
        this.f49720a = interfaceC17033K;
    }

    /* renamed from: a */
    public static /* synthetic */ Spliterator.OfPrimitive m56279a(InterfaceC17033K interfaceC17033K) {
        if (interfaceC17033K == null) {
            return null;
        }
        return interfaceC17033K instanceof C17031I ? ((C17031I) interfaceC17033K).f49719a : interfaceC17033K instanceof InterfaceC17024B ? C17023A.m56272a((InterfaceC17024B) interfaceC17033K) : interfaceC17033K instanceof InterfaceC17027E ? C17026D.m56275a((InterfaceC17027E) interfaceC17033K) : interfaceC17033K instanceof InterfaceC17030H ? C17029G.m56277a((InterfaceC17030H) interfaceC17033K) : new C17032J(interfaceC17033K);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ int characteristics() {
        return this.f49720a.characteristics();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        InterfaceC17033K interfaceC17033K = this.f49720a;
        if (obj instanceof C17032J) {
            obj = ((C17032J) obj).f49720a;
        }
        return interfaceC17033K.equals(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long estimateSize() {
        return this.f49720a.estimateSize();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49720a.forEachRemaining(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49720a.forEachRemaining(consumer);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return this.f49720a.getComparator();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return this.f49720a.getExactSizeIfKnown();
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i11) {
        return this.f49720a.hasCharacteristics(i11);
    }

    public final /* synthetic */ int hashCode() {
        return this.f49720a.hashCode();
    }

    @Override // java.util.Spliterator.OfPrimitive
    public final /* synthetic */ boolean tryAdvance(Object obj) {
        return this.f49720a.tryAdvance(obj);
    }

    @Override // java.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return this.f49720a.tryAdvance(consumer);
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return m56279a(this.f49720a.trySplit());
    }

    @Override // java.util.Spliterator.OfPrimitive, java.util.Spliterator
    public final /* synthetic */ Spliterator trySplit() {
        return Spliterator.Wrapper.convert(this.f49720a.trySplit());
    }
}
