package p315j$.util.concurrent;

import java.util.Iterator;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p315j$.util.Collection;
import p315j$.util.Spliterator;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.concurrent.i */
/* loaded from: classes2.dex */
public final class C17061i extends AbstractC17054b implements Set, Collection {
    private static final long serialVersionUID = 7249069246763182397L;

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream parallelStream() {
        return Stream.Wrapper.convert(Collection.CC.$default$parallelStream(this));
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ boolean removeIf(Predicate predicate) {
        return Collection.CC.$default$removeIf(this, predicate);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Spliterator spliterator() {
        return Spliterator.Wrapper.convert(spliterator());
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ Stream stream() {
        return Collection.CC.$default$stream(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream stream() {
        return Stream.Wrapper.convert(Collection.CC.$default$stream(this));
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ Object[] toArray(IntFunction intFunction) {
        return toArray((Object[]) intFunction.apply(0));
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f49799a.containsKey(obj);
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f49799a.remove(obj) != null;
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17060h(c17064lArr, length, length, concurrentHashMap, 0);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        Object it = iterator();
        int iHashCode = 0;
        while (((AbstractC17053a) it).hasNext()) {
            iHashCode += ((C17060h) it).next().hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        if (set != this) {
            return containsAll(set) && set.containsAll(this);
        }
        return true;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set, p315j$.util.Collection
    public final p315j$.util.Spliterator spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        long jM56297j = concurrentHashMap.m56297j();
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17062j(c17064lArr, length, 0, length, jM56297j < 0 ? 0L : jM56297j, 0);
    }

    @Override // java.lang.Iterable, p315j$.util.Collection
    public final void forEach(Consumer consumer) {
        consumer.getClass();
        C17064l[] c17064lArr = this.f49799a.f49784a;
        if (c17064lArr == null) {
            return;
        }
        C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
        while (true) {
            C17064l c17064lM56309a = c17068p.m56309a();
            if (c17064lM56309a == null) {
                return;
            } else {
                consumer.m56376n(c17064lM56309a.f49810b);
            }
        }
    }
}
