package p315j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* renamed from: j$.util.s */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17099s implements PrimitiveIterator$OfInt, InterfaceC17090j {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfInt f49892a;

    public /* synthetic */ C17099s(PrimitiveIterator.OfInt ofInt) {
        this.f49892a = ofInt;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfInt ofInt = this.f49892a;
        if (obj instanceof C17099s) {
            obj = ((C17099s) obj).f49892a;
        }
        return ofInt.equals(obj);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f49892a.forEachRemaining((PrimitiveIterator.OfInt) obj);
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f49892a.forEachRemaining((Consumer<? super Integer>) consumer);
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt
    public final /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        this.f49892a.forEachRemaining(intConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f49892a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f49892a.hashCode();
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt, java.util.Iterator
    public final /* synthetic */ Integer next() {
        return this.f49892a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f49892a.next();
    }

    @Override // p315j$.util.PrimitiveIterator$OfInt
    public final /* synthetic */ int nextInt() {
        return this.f49892a.nextInt();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f49892a.remove();
    }
}
