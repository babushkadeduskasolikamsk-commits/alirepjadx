package p315j$.util.concurrent;

import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p315j$.util.Collection;
import p315j$.util.Spliterator;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.concurrent.e */
/* loaded from: classes2.dex */
public final class C17057e extends AbstractC17054b implements Set, Collection {
    private static final long serialVersionUID = 2249069246763182397L;

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream parallelStream() {
        return Stream.Wrapper.convert(Collection.CC.$default$parallelStream(this));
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

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        return this.f49799a.m56295f(entry.getKey(), entry.getValue(), false) == null;
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean contains(Object obj) {
        Map.Entry entry;
        Object key;
        Object obj2;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (obj2 = this.f49799a.get(key)) == null || (value = entry.getValue()) == null) {
            return false;
        }
        return value == obj2 || value.equals(obj2);
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean remove(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        return (obj instanceof Map.Entry) && (key = (entry = (Map.Entry) obj).getKey()) != null && (value = entry.getValue()) != null && this.f49799a.remove(key, value);
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17056d(c17064lArr, length, length, concurrentHashMap);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(java.util.Collection collection) {
        Iterator it = collection.iterator();
        boolean z11 = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (this.f49799a.m56295f(entry.getKey(), entry.getValue(), false) == null) {
                z11 = true;
            }
        }
        return z11;
    }

    @Override // java.util.Collection, p315j$.util.Collection
    public final boolean removeIf(Predicate predicate) {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        predicate.getClass();
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        boolean z11 = false;
        if (c17064lArr != null) {
            C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
            while (true) {
                C17064l c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                Object obj = c17064lM56309a.f49810b;
                Object obj2 = c17064lM56309a.f49811c;
                if (predicate.test(new AbstractMap.SimpleImmutableEntry(obj, obj2)) && concurrentHashMap.m56296g(obj, null, obj2) != null) {
                    z11 = true;
                }
            }
        }
        return z11;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        C17064l[] c17064lArr = this.f49799a.f49784a;
        int iHashCode = 0;
        if (c17064lArr != null) {
            C17068p c17068p = new C17068p(c17064lArr, c17064lArr.length, 0, c17064lArr.length);
            while (true) {
                C17064l c17064lM56309a = c17068p.m56309a();
                if (c17064lM56309a == null) {
                    break;
                }
                iHashCode += c17064lM56309a.hashCode();
            }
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
        return new C17058f(c17064lArr, length, 0, length, jM56297j >= 0 ? jM56297j : 0L, concurrentHashMap);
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
                consumer.m56376n(new C17063k(c17064lM56309a.f49810b, c17064lM56309a.f49811c, this.f49799a));
            }
        }
    }
}
