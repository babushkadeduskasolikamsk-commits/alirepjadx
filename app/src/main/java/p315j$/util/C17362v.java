package p315j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.v */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17362v implements PrimitiveIterator$OfLong, InterfaceC17090j {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator.OfLong f50308a;

    public /* synthetic */ C17362v(PrimitiveIterator.OfLong ofLong) {
        this.f50308a = ofLong;
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator.OfLong ofLong = this.f50308a;
        if (obj instanceof C17362v) {
            obj = ((C17362v) obj).f50308a;
        }
        return ofLong.equals(obj);
    }

    @Override // p315j$.util.InterfaceC17364x
    public final /* synthetic */ void forEachRemaining(Object obj) {
        this.f50308a.forEachRemaining((PrimitiveIterator.OfLong) obj);
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong, java.util.Iterator, p315j$.util.InterfaceC17090j
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f50308a.forEachRemaining((Consumer<? super Long>) consumer);
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f50308a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f50308a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f50308a.hashCode();
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f50308a.next();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f50308a.next();
    }

    @Override // p315j$.util.PrimitiveIterator$OfLong
    public final /* synthetic */ long nextLong() {
        return this.f50308a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f50308a.remove();
    }
}
