package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.AbstractC11588d;
import com.google.common.collect.AbstractC11624t0;
import com.google.common.collect.InterfaceC11604j0;
import com.google.common.math.AbstractC11681c;
import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;
import p315j$.util.concurrent.ConcurrentHashMap;

@GwtIncompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class ConcurrentHashMultiset<E> extends AbstractC11588d implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient ConcurrentMap<E, AtomicInteger> countMap;

    /* renamed from: com.google.common.collect.ConcurrentHashMultiset$b */
    public class C11382b extends AbstractIterator {

        /* renamed from: c */
        public final Iterator f35189c;

        public C11382b() {
            this.f35189c = ConcurrentHashMultiset.this.countMap.entrySet().iterator();
        }

        @Override // com.google.common.collect.AbstractIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a mo40768a() {
            while (this.f35189c.hasNext()) {
                Map.Entry entry = (Map.Entry) this.f35189c.next();
                int i11 = ((AtomicInteger) entry.getValue()).get();
                if (i11 != 0) {
                    return Multisets.m41265g(entry.getKey(), i11);
                }
            }
            return (InterfaceC11604j0.a) m40769b();
        }
    }

    /* renamed from: com.google.common.collect.ConcurrentHashMultiset$c */
    public class C11383c extends AbstractC11625u {

        /* renamed from: a */
        public InterfaceC11604j0.a f35191a;

        /* renamed from: b */
        public final /* synthetic */ Iterator f35192b;

        public C11383c(Iterator it) {
            this.f35192b = it;
        }

        @Override // com.google.common.collect.AbstractC11635z
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Iterator delegate() {
            return this.f35192b;
        }

        @Override // com.google.common.collect.AbstractC11625u, java.util.Iterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public InterfaceC11604j0.a next() {
            InterfaceC11604j0.a aVar = (InterfaceC11604j0.a) super.next();
            this.f35191a = aVar;
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(this.f35191a != null, "no calls to next() since the last call to remove()");
            ConcurrentHashMultiset.this.setCount(this.f35191a.getElement(), 0);
            this.f35191a = null;
        }
    }

    /* renamed from: com.google.common.collect.ConcurrentHashMultiset$d */
    public class C11384d extends AbstractC11588d.b {
        public C11384d() {
            super();
        }

        @Override // com.google.common.collect.AbstractC11588d.b, com.google.common.collect.Multisets.AbstractC11518d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public ConcurrentHashMultiset mo40836b() {
            return ConcurrentHashMultiset.this;
        }

        /* renamed from: f */
        public final List m40838f() {
            ArrayList arrayListM41115m = Lists.m41115m(size());
            Iterators.m41062a(arrayListM41115m, iterator());
            return arrayListM41115m;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return m40838f().toArray();
        }

        public /* synthetic */ C11384d(ConcurrentHashMultiset concurrentHashMultiset, C11381a c11381a) {
            this();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return m40838f().toArray(objArr);
        }
    }

    /* renamed from: com.google.common.collect.ConcurrentHashMultiset$e */
    public static class C11385e {

        /* renamed from: a */
        public static final AbstractC11624t0.b f35195a = AbstractC11624t0.m41539a(ConcurrentHashMultiset.class, "countMap");
    }

    @VisibleForTesting
    public ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        AbstractC11267o.m40610k(concurrentMap.isEmpty(), "the backing map (%s) must be empty", concurrentMap);
        this.countMap = concurrentMap;
    }

    public static <E> ConcurrentHashMultiset<E> create() {
        return new ConcurrentHashMultiset<>(new ConcurrentHashMap());
    }

    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        C11385e.f35195a.m41551b(this, (ConcurrentMap) objectInputStream.readObject());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<E> snapshot() {
        ArrayList arrayListM41115m = Lists.m41115m(size());
        for (InterfaceC11604j0.a aVar : entrySet()) {
            Object element = aVar.getElement();
            for (int count = aVar.getCount(); count > 0; count--) {
                arrayListM41115m.add(element);
            }
        }
        return arrayListM41115m;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.countMap);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int add(E e11, int i11) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i12;
        AtomicInteger atomicInteger;
        AbstractC11267o.m40615p(e11);
        if (i11 == 0) {
            return count(e11);
        }
        AbstractC11609m.m41462d(i11, "occurrences");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) Maps.m41226w(this.countMap, e11);
            if (atomicIntegerPutIfAbsent == null && (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e11, new AtomicInteger(i11))) == null) {
                return 0;
            }
            do {
                i12 = atomicIntegerPutIfAbsent.get();
                if (i12 == 0) {
                    atomicInteger = new AtomicInteger(i11);
                    if (this.countMap.putIfAbsent(e11, atomicInteger) == null) {
                        break;
                    }
                } else {
                    try {
                    } catch (ArithmeticException unused) {
                        StringBuilder sb2 = new StringBuilder(65);
                        sb2.append("Overflow adding ");
                        sb2.append(i11);
                        sb2.append(" occurrences to a count of ");
                        sb2.append(i12);
                        throw new IllegalArgumentException(sb2.toString());
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i12, AbstractC11681c.m41622a(i12, i11)));
            return i12;
        } while (!this.countMap.replace(e11, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.countMap.clear();
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ boolean contains(@CheckForNull Object obj) {
        return super.contains(obj);
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public int count(@CheckForNull Object obj) {
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m41226w(this.countMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Set<E> createElementSet() {
        return new C11381a(this, this.countMap.keySet());
    }

    @Override // com.google.common.collect.AbstractC11588d
    @Deprecated
    public Set<InterfaceC11604j0.a> createEntrySet() {
        return new C11384d(this, null);
    }

    @Override // com.google.common.collect.AbstractC11588d
    public int distinctElements() {
        return this.countMap.size();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<E> elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return super.elementSet();
    }

    @Override // com.google.common.collect.AbstractC11588d
    public Iterator<InterfaceC11604j0.a> entryIterator() {
        return new C11383c(new C11382b());
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // com.google.common.collect.AbstractC11588d, java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.countMap.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, com.google.common.collect.InterfaceC11604j0
    public Iterator<E> iterator() {
        return Multisets.m41267i(this);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int remove(@CheckForNull Object obj, int i11) {
        int i12;
        int iMax;
        if (i11 == 0) {
            return count(obj);
        }
        AbstractC11609m.m41462d(i11, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m41226w(this.countMap, obj);
        if (atomicInteger == null) {
            return 0;
        }
        do {
            i12 = atomicInteger.get();
            if (i12 == 0) {
                return 0;
            }
            iMax = Math.max(0, i12 - i11);
        } while (!atomicInteger.compareAndSet(i12, iMax));
        if (iMax == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return i12;
    }

    @CanIgnoreReturnValue
    public boolean removeExactly(@CheckForNull Object obj, int i11) {
        int i12;
        int i13;
        if (i11 == 0) {
            return true;
        }
        AbstractC11609m.m41462d(i11, "occurrences");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m41226w(this.countMap, obj);
        if (atomicInteger == null) {
            return false;
        }
        do {
            i12 = atomicInteger.get();
            if (i12 < i11) {
                return false;
            }
            i13 = i12 - i11;
        } while (!atomicInteger.compareAndSet(i12, i13));
        if (i13 == 0) {
            this.countMap.remove(obj, atomicInteger);
        }
        return true;
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public int setCount(E e11, int i11) {
        AtomicInteger atomicIntegerPutIfAbsent;
        int i12;
        AtomicInteger atomicInteger;
        AbstractC11267o.m40615p(e11);
        AbstractC11609m.m41460b(i11, "count");
        do {
            atomicIntegerPutIfAbsent = (AtomicInteger) Maps.m41226w(this.countMap, e11);
            if (atomicIntegerPutIfAbsent == null && (i11 == 0 || (atomicIntegerPutIfAbsent = this.countMap.putIfAbsent(e11, new AtomicInteger(i11))) == null)) {
                return 0;
            }
            do {
                i12 = atomicIntegerPutIfAbsent.get();
                if (i12 == 0) {
                    if (i11 != 0) {
                        atomicInteger = new AtomicInteger(i11);
                        if (this.countMap.putIfAbsent(e11, atomicInteger) == null) {
                            break;
                        }
                    } else {
                        return 0;
                    }
                }
            } while (!atomicIntegerPutIfAbsent.compareAndSet(i12, i11));
            if (i11 == 0) {
                this.countMap.remove(e11, atomicIntegerPutIfAbsent);
            }
            return i12;
        } while (!this.countMap.replace(e11, atomicIntegerPutIfAbsent, atomicInteger));
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public int size() {
        long j11 = 0;
        while (this.countMap.values().iterator().hasNext()) {
            j11 += r0.next().get();
        }
        return Ints.m41727k(j11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return snapshot().toArray();
    }

    /* renamed from: com.google.common.collect.ConcurrentHashMultiset$a */
    public class C11381a extends AbstractC11583b0 {

        /* renamed from: a */
        public final /* synthetic */ Set f35188a;

        public C11381a(ConcurrentHashMultiset concurrentHashMultiset, Set set) {
            this.f35188a = set;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return obj != null && AbstractC11611n.m41497c(this.f35188a, obj);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return standardContainsAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return obj != null && AbstractC11611n.m41498d(this.f35188a, obj);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set delegate() {
            return this.f35188a;
        }
    }

    public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> iterable) {
        ConcurrentHashMultiset<E> concurrentHashMultisetCreate = create();
        AbstractC11598g0.m41430a(concurrentHashMultisetCreate, iterable);
        return concurrentHashMultisetCreate;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) snapshot().toArray(tArr);
    }

    @Beta
    public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> concurrentMap) {
        return new ConcurrentHashMultiset<>(concurrentMap);
    }

    @Override // com.google.common.collect.AbstractC11588d, com.google.common.collect.InterfaceC11604j0
    @CanIgnoreReturnValue
    public boolean setCount(E e11, int i11, int i12) {
        AbstractC11267o.m40615p(e11);
        AbstractC11609m.m41460b(i11, "oldCount");
        AbstractC11609m.m41460b(i12, "newCount");
        AtomicInteger atomicInteger = (AtomicInteger) Maps.m41226w(this.countMap, e11);
        if (atomicInteger == null) {
            if (i11 != 0) {
                return false;
            }
            return i12 == 0 || this.countMap.putIfAbsent(e11, new AtomicInteger(i12)) == null;
        }
        int i13 = atomicInteger.get();
        if (i13 == i11) {
            if (i13 == 0) {
                if (i12 == 0) {
                    this.countMap.remove(e11, atomicInteger);
                    return true;
                }
                AtomicInteger atomicInteger2 = new AtomicInteger(i12);
                return this.countMap.putIfAbsent(e11, atomicInteger2) == null || this.countMap.replace(e11, atomicInteger, atomicInteger2);
            }
            if (atomicInteger.compareAndSet(i13, i12)) {
                if (i12 == 0) {
                    this.countMap.remove(e11, atomicInteger);
                }
                return true;
            }
        }
        return false;
    }
}
