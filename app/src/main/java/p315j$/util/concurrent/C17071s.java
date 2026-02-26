package p315j$.util.concurrent;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p315j$.util.Collection;
import p315j$.util.Spliterator;
import p315j$.util.stream.Stream;

/* renamed from: j$.util.concurrent.s */
/* loaded from: classes2.dex */
public final class C17071s extends AbstractC17054b implements Collection {
    private static final long serialVersionUID = 2249069246763182397L;

    @Override // java.util.Collection, p315j$.util.Collection
    public final /* synthetic */ Stream parallelStream() {
        return Collection.CC.$default$parallelStream(this);
    }

    @Override // java.util.Collection
    public final /* synthetic */ java.util.stream.Stream parallelStream() {
        return Stream.Wrapper.convert(Collection.CC.$default$parallelStream(this));
    }

    @Override // java.util.Collection, java.lang.Iterable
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
        return this.f49799a.containsValue(obj);
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean remove(Object obj) {
        AbstractC17053a abstractC17053a;
        if (obj == null) {
            return false;
        }
        Object it = iterator();
        do {
            abstractC17053a = (AbstractC17053a) it;
            if (!abstractC17053a.hasNext()) {
                return false;
            }
        } while (!obj.equals(((C17060h) it).next()));
        abstractC17053a.remove();
        return true;
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17060h(c17064lArr, length, length, concurrentHashMap, 1);
    }

    @Override // java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public final boolean addAll(java.util.Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // p315j$.util.concurrent.AbstractC17054b, java.util.Collection
    public final boolean removeAll(java.util.Collection collection) {
        collection.getClass();
        Object it = iterator();
        boolean z11 = false;
        while (true) {
            AbstractC17053a abstractC17053a = (AbstractC17053a) it;
            if (!abstractC17053a.hasNext()) {
                return z11;
            }
            if (collection.contains(((C17060h) it).next())) {
                abstractC17053a.remove();
                z11 = true;
            }
        }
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
                if (predicate.test(obj2) && concurrentHashMap.m56296g(obj, null, obj2) != null) {
                    z11 = true;
                }
            }
        }
        return z11;
    }

    @Override // java.util.Collection, java.lang.Iterable, p315j$.util.Collection
    public final p315j$.util.Spliterator spliterator() {
        ConcurrentHashMap concurrentHashMap = this.f49799a;
        long jM56297j = concurrentHashMap.m56297j();
        C17064l[] c17064lArr = concurrentHashMap.f49784a;
        int length = c17064lArr == null ? 0 : c17064lArr.length;
        return new C17062j(c17064lArr, length, 0, length, jM56297j < 0 ? 0L : jM56297j, 1);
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
                consumer.m56376n(c17064lM56309a.f49811c);
            }
        }
    }
}
