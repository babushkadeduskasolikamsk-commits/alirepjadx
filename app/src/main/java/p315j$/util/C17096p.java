package p315j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* renamed from: j$.util.p */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17096p implements PrimitiveIterator$OfDouble, InterfaceC17090j {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfDouble f49888a;

    public /* synthetic */ C17096p(PrimitiveIterator.OfDouble ofDouble) {
        this.f49888a = ofDouble;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfDouble ofDouble = this.f49888a;
        if (obj instanceof C17096p) {
            obj = ((C17096p) obj).f49888a;
        }
        return ofDouble.equals(obj);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49888a.forEachRemaining((PrimitiveIterator.OfDouble) obj);
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49888a.forEachRemaining((Consumer<? super Double>) consumer);
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble
    public final /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        this.f49888a.forEachRemaining(doubleConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f49888a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f49888a.hashCode();
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble, java.util.Iterator
    public final /* synthetic */ Double next() {
        return this.f49888a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f49888a.next();
    }

    @Override // p315j$.util.PrimitiveIterator$OfDouble
    public final /* synthetic */ double nextDouble() {
        return this.f49888a.nextDouble();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f49888a.remove();
    }
}
