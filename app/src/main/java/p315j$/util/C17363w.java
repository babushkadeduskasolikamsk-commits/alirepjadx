package p315j$.util;

import java.util.PrimitiveIterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* renamed from: j$.util.w */
/* loaded from: classes2.dex */
public final /* synthetic */ class C17363w implements PrimitiveIterator.OfLong {

    /* renamed from: a */
    public final /* synthetic */ PrimitiveIterator$OfLong f50309a;

    public final /* synthetic */ boolean equals(Object obj) {
        PrimitiveIterator$OfLong primitiveIterator$OfLong = this.f50309a;
        if (obj instanceof C17363w) {
            obj = ((C17363w) obj).f50309a;
        }
        return primitiveIterator$OfLong.equals(obj);
    }

    @Override // java.util.PrimitiveIterator
    public final /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        this.f50309a.forEachRemaining((Object) longConsumer);
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        this.f50309a.forEachRemaining(consumer);
    }

    @Override // java.util.PrimitiveIterator.OfLong
    /* renamed from: forEachRemaining, reason: avoid collision after fix types in other method */
    public final /* synthetic */ void forEachRemaining2(LongConsumer longConsumer) {
        this.f50309a.forEachRemaining(longConsumer);
    }

    @Override // java.util.Iterator
    public final /* synthetic */ boolean hasNext() {
        return this.f50309a.hasNext();
    }

    public final /* synthetic */ int hashCode() {
        return this.f50309a.hashCode();
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Long next() {
        return this.f50309a.next();
    }

    @Override // java.util.PrimitiveIterator.OfLong, java.util.Iterator
    public final /* synthetic */ Object next() {
        return this.f50309a.next();
    }

    @Override // java.util.PrimitiveIterator.OfLong
    public final /* synthetic */ long nextLong() {
        return this.f50309a.nextLong();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ void remove() {
        this.f50309a.remove();
    }
}
