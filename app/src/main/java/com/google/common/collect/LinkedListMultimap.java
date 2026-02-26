package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.Multimaps;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.Collection;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class LinkedListMultimap<K, V> extends AbstractC11585c implements InterfaceC11600h0, Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;

    @CheckForNull
    private transient C11456g head;
    private transient Map<K, C11455f> keyToKeyList;
    private transient int modCount;
    private transient int size;

    @CheckForNull
    private transient C11456g tail;

    /* renamed from: com.google.common.collect.LinkedListMultimap$a */
    public class C11450a extends AbstractSequentialList {

        /* renamed from: a */
        public final /* synthetic */ Object f35310a;

        public C11450a(Object obj) {
            this.f35310a = obj;
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i11) {
            return new C11458i(this.f35310a, i11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            C11455f c11455f = (C11455f) LinkedListMultimap.this.keyToKeyList.get(this.f35310a);
            if (c11455f == null) {
                return 0;
            }
            return c11455f.f35323c;
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$b */
    public class C11451b extends AbstractSequentialList {
        public C11451b() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i11) {
            return new C11457h(i11);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$c */
    public class C11452c extends Sets.AbstractC11534b {
        public C11452c() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return LinkedListMultimap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new C11454e(LinkedListMultimap.this, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return !LinkedListMultimap.this.removeAll(obj).isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedListMultimap.this.keyToKeyList.size();
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$d */
    public class C11453d extends AbstractSequentialList {

        /* renamed from: com.google.common.collect.LinkedListMultimap$d$a */
        public class a extends AbstractC11590d1 {

            /* renamed from: b */
            public final /* synthetic */ C11457h f35315b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C11453d c11453d, ListIterator listIterator, C11457h c11457h) {
                super(listIterator);
                this.f35315b = c11457h;
            }

            @Override // com.google.common.collect.AbstractC11587c1
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public Object mo41086a(Map.Entry entry) {
                return entry.getValue();
            }

            @Override // com.google.common.collect.AbstractC11590d1, java.util.ListIterator
            public void set(Object obj) {
                this.f35315b.m41102f(obj);
            }
        }

        public C11453d() {
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator listIterator(int i11) {
            C11457h c11457h = new C11457h(i11);
            return new a(this, c11457h, c11457h);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return LinkedListMultimap.this.size;
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$f */
    public static class C11455f {

        /* renamed from: a */
        public C11456g f35321a;

        /* renamed from: b */
        public C11456g f35322b;

        /* renamed from: c */
        public int f35323c;

        public C11455f(C11456g c11456g) {
            this.f35321a = c11456g;
            this.f35322b = c11456g;
            c11456g.f35329f = null;
            c11456g.f35328e = null;
            this.f35323c = 1;
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$g */
    public static final class C11456g extends AbstractC11582b {

        /* renamed from: a */
        public final Object f35324a;

        /* renamed from: b */
        public Object f35325b;

        /* renamed from: c */
        public C11456g f35326c;

        /* renamed from: d */
        public C11456g f35327d;

        /* renamed from: e */
        public C11456g f35328e;

        /* renamed from: f */
        public C11456g f35329f;

        public C11456g(Object obj, Object obj2) {
            this.f35324a = obj;
            this.f35325b = obj2;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getKey() {
            return this.f35324a;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object getValue() {
            return this.f35325b;
        }

        @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
        public Object setValue(Object obj) {
            Object obj2 = this.f35325b;
            this.f35325b = obj;
            return obj2;
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$h */
    public class C11457h implements ListIterator {

        /* renamed from: a */
        public int f35330a;

        /* renamed from: b */
        public C11456g f35331b;

        /* renamed from: c */
        public C11456g f35332c;

        /* renamed from: d */
        public C11456g f35333d;

        /* renamed from: e */
        public int f35334e;

        public C11457h(int i11) {
            this.f35334e = LinkedListMultimap.this.modCount;
            int size = LinkedListMultimap.this.size();
            AbstractC11267o.m40617r(i11, size);
            if (i11 < size / 2) {
                this.f35331b = LinkedListMultimap.this.head;
                while (true) {
                    int i12 = i11 - 1;
                    if (i11 <= 0) {
                        break;
                    }
                    next();
                    i11 = i12;
                }
            } else {
                this.f35333d = LinkedListMultimap.this.tail;
                this.f35330a = size;
                while (true) {
                    int i13 = i11 + 1;
                    if (i11 >= size) {
                        break;
                    }
                    previous();
                    i11 = i13;
                }
            }
            this.f35332c = null;
        }

        @Override // java.util.ListIterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: b */
        public final void m41098b() {
            if (LinkedListMultimap.this.modCount != this.f35334e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C11456g next() {
            m41098b();
            C11456g c11456g = this.f35331b;
            if (c11456g == null) {
                throw new NoSuchElementException();
            }
            this.f35332c = c11456g;
            this.f35333d = c11456g;
            this.f35331b = c11456g.f35326c;
            this.f35330a++;
            return c11456g;
        }

        @Override // java.util.ListIterator
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C11456g previous() {
            m41098b();
            C11456g c11456g = this.f35333d;
            if (c11456g == null) {
                throw new NoSuchElementException();
            }
            this.f35332c = c11456g;
            this.f35331b = c11456g;
            this.f35333d = c11456g.f35327d;
            this.f35330a--;
            return c11456g;
        }

        @Override // java.util.ListIterator
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void set(Map.Entry entry) {
            throw new UnsupportedOperationException();
        }

        /* renamed from: f */
        public void m41102f(Object obj) {
            AbstractC11267o.m40620u(this.f35332c != null);
            this.f35332c.f35325b = obj;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            m41098b();
            return this.f35331b != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            m41098b();
            return this.f35333d != null;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f35330a;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f35330a - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            m41098b();
            AbstractC11267o.m40621v(this.f35332c != null, "no calls to next() since the last call to remove()");
            C11456g c11456g = this.f35332c;
            if (c11456g != this.f35331b) {
                this.f35333d = c11456g.f35327d;
                this.f35330a--;
            } else {
                this.f35331b = c11456g.f35326c;
            }
            LinkedListMultimap.this.removeNode(c11456g);
            this.f35332c = null;
            this.f35334e = LinkedListMultimap.this.modCount;
        }
    }

    public LinkedListMultimap() {
        this(12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CanIgnoreReturnValue
    public C11456g addNode(@ParametricNullness K k11, @ParametricNullness V v11, @CheckForNull C11456g c11456g) {
        C11456g c11456g2 = new C11456g(k11, v11);
        if (this.head == null) {
            this.tail = c11456g2;
            this.head = c11456g2;
            this.keyToKeyList.put(k11, new C11455f(c11456g2));
            this.modCount++;
        } else if (c11456g == null) {
            C11456g c11456g3 = this.tail;
            Objects.requireNonNull(c11456g3);
            c11456g3.f35326c = c11456g2;
            c11456g2.f35327d = this.tail;
            this.tail = c11456g2;
            C11455f c11455f = this.keyToKeyList.get(k11);
            if (c11455f == null) {
                this.keyToKeyList.put(k11, new C11455f(c11456g2));
                this.modCount++;
            } else {
                c11455f.f35323c++;
                C11456g c11456g4 = c11455f.f35322b;
                c11456g4.f35328e = c11456g2;
                c11456g2.f35329f = c11456g4;
                c11455f.f35322b = c11456g2;
            }
        } else {
            C11455f c11455f2 = this.keyToKeyList.get(k11);
            Objects.requireNonNull(c11455f2);
            c11455f2.f35323c++;
            c11456g2.f35327d = c11456g.f35327d;
            c11456g2.f35329f = c11456g.f35329f;
            c11456g2.f35326c = c11456g;
            c11456g2.f35328e = c11456g;
            C11456g c11456g5 = c11456g.f35329f;
            if (c11456g5 == null) {
                c11455f2.f35321a = c11456g2;
            } else {
                c11456g5.f35328e = c11456g2;
            }
            C11456g c11456g6 = c11456g.f35327d;
            if (c11456g6 == null) {
                this.head = c11456g2;
            } else {
                c11456g6.f35326c = c11456g2;
            }
            c11456g.f35327d = c11456g2;
            c11456g.f35329f = c11456g2;
        }
        this.size++;
        return c11456g2;
    }

    public static <K, V> LinkedListMultimap<K, V> create() {
        return new LinkedListMultimap<>();
    }

    private List<V> getCopy(@ParametricNullness K k11) {
        return Collections.unmodifiableList(Lists.m41113k(new C11458i(k11)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.keyToKeyList = CompactLinkedHashMap.create();
        int i11 = objectInputStream.readInt();
        for (int i12 = 0; i12 < i11; i12++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAllNodes(@ParametricNullness K k11) {
        Iterators.m41065d(new C11458i(k11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeNode(C11456g c11456g) {
        C11456g c11456g2 = c11456g.f35327d;
        if (c11456g2 != null) {
            c11456g2.f35326c = c11456g.f35326c;
        } else {
            this.head = c11456g.f35326c;
        }
        C11456g c11456g3 = c11456g.f35326c;
        if (c11456g3 != null) {
            c11456g3.f35327d = c11456g2;
        } else {
            this.tail = c11456g2;
        }
        if (c11456g.f35329f == null && c11456g.f35328e == null) {
            C11455f c11455fRemove = this.keyToKeyList.remove(c11456g.f35324a);
            Objects.requireNonNull(c11455fRemove);
            c11455fRemove.f35323c = 0;
            this.modCount++;
        } else {
            C11455f c11455f = this.keyToKeyList.get(c11456g.f35324a);
            Objects.requireNonNull(c11455f);
            c11455f.f35323c--;
            C11456g c11456g4 = c11456g.f35329f;
            if (c11456g4 == null) {
                C11456g c11456g5 = c11456g.f35328e;
                Objects.requireNonNull(c11456g5);
                c11455f.f35321a = c11456g5;
            } else {
                c11456g4.f35328e = c11456g.f35328e;
            }
            C11456g c11456g6 = c11456g.f35328e;
            if (c11456g6 == null) {
                C11456g c11456g7 = c11456g.f35329f;
                Objects.requireNonNull(c11456g7);
                c11455f.f35322b = c11456g7;
            } else {
                c11456g6.f35329f = c11456g.f35329f;
            }
        }
        this.size--;
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public void clear() {
        this.head = null;
        this.tail = null;
        this.keyToKeyList.clear();
        this.size = 0;
        this.modCount++;
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsKey(@CheckForNull Object obj) {
        return this.keyToKeyList.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Map<K, Collection<V>> createAsMap() {
        return new Multimaps.C11512a(this);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Set<K> createKeySet() {
        return new C11452c();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public InterfaceC11604j0 createKeys() {
        return new Multimaps.C11514c(this);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public Iterator<Map.Entry<K, V>> entryIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Collection get(@ParametricNullness Object obj) {
        return get((LinkedListMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public boolean isEmpty() {
        return this.head == null;
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Set keySet() {
        return super.keySet();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ InterfaceC11604j0 keys() {
        return super.keys();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public boolean put(@ParametricNullness K k11, @ParametricNullness V v11) {
        addNode(k11, v11, null);
        return true;
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(InterfaceC11602i0 interfaceC11602i0) {
        return super.putAll(interfaceC11602i0);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.remove(obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
        return replaceValues((LinkedListMultimap<K, V>) obj, iterable);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.AbstractC11585c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private LinkedListMultimap(int i11) {
        this.keyToKeyList = AbstractC11616p0.m41524c(i11);
    }

    public static <K, V> LinkedListMultimap<K, V> create(int i11) {
        return new LinkedListMultimap<>(i11);
    }

    @Override // com.google.common.collect.AbstractC11585c
    public List<Map.Entry<K, V>> createEntries() {
        return new C11451b();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public List<V> createValues() {
        return new C11453d();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public List<Map.Entry<K, V>> entries() {
        return (List) super.entries();
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public List<V> get(@ParametricNullness K k11) {
        return new C11450a(k11);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(@ParametricNullness Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public List<V> removeAll(Object obj) {
        List<V> copy = getCopy(obj);
        removeAllNodes(obj);
        return copy;
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public List<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
        List<V> copy = getCopy(k11);
        C11458i c11458i = new C11458i(k11);
        Iterator<? extends V> it = iterable.iterator();
        while (c11458i.hasNext() && it.hasNext()) {
            c11458i.next();
            c11458i.set(it.next());
        }
        while (c11458i.hasNext()) {
            c11458i.next();
            c11458i.remove();
        }
        while (it.hasNext()) {
            c11458i.add(it.next());
        }
        return copy;
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public List<V> values() {
        return (List) super.values();
    }

    public static <K, V> LinkedListMultimap<K, V> create(InterfaceC11602i0 interfaceC11602i0) {
        return new LinkedListMultimap<>(interfaceC11602i0);
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$e */
    public class C11454e implements Iterator {

        /* renamed from: a */
        public final Set f35316a;

        /* renamed from: b */
        public C11456g f35317b;

        /* renamed from: c */
        public C11456g f35318c;

        /* renamed from: d */
        public int f35319d;

        public C11454e() {
            this.f35316a = Sets.m41288d(LinkedListMultimap.this.keySet().size());
            this.f35317b = LinkedListMultimap.this.head;
            this.f35319d = LinkedListMultimap.this.modCount;
        }

        /* renamed from: a */
        public final void m41096a() {
            if (LinkedListMultimap.this.modCount != this.f35319d) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m41096a();
            return this.f35317b != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            C11456g c11456g;
            m41096a();
            C11456g c11456g2 = this.f35317b;
            if (c11456g2 == null) {
                throw new NoSuchElementException();
            }
            this.f35318c = c11456g2;
            this.f35316a.add(c11456g2.f35324a);
            do {
                c11456g = this.f35317b.f35326c;
                this.f35317b = c11456g;
                if (c11456g == null) {
                    break;
                }
            } while (!this.f35316a.add(c11456g.f35324a));
            return this.f35318c.f35324a;
        }

        @Override // java.util.Iterator
        public void remove() {
            m41096a();
            AbstractC11267o.m40621v(this.f35318c != null, "no calls to next() since the last call to remove()");
            LinkedListMultimap.this.removeAllNodes(this.f35318c.f35324a);
            this.f35318c = null;
            this.f35319d = LinkedListMultimap.this.modCount;
        }

        public /* synthetic */ C11454e(LinkedListMultimap linkedListMultimap, C11450a c11450a) {
            this();
        }
    }

    /* renamed from: com.google.common.collect.LinkedListMultimap$i */
    public class C11458i implements ListIterator {

        /* renamed from: a */
        public final Object f35336a;

        /* renamed from: b */
        public int f35337b;

        /* renamed from: c */
        public C11456g f35338c;

        /* renamed from: d */
        public C11456g f35339d;

        /* renamed from: e */
        public C11456g f35340e;

        public C11458i(Object obj) {
            this.f35336a = obj;
            C11455f c11455f = (C11455f) LinkedListMultimap.this.keyToKeyList.get(obj);
            this.f35338c = c11455f == null ? null : c11455f.f35321a;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f35340e = LinkedListMultimap.this.addNode(this.f35336a, obj, this.f35338c);
            this.f35337b++;
            this.f35339d = null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f35338c != null;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f35340e != null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            C11456g c11456g = this.f35338c;
            if (c11456g == null) {
                throw new NoSuchElementException();
            }
            this.f35339d = c11456g;
            this.f35340e = c11456g;
            this.f35338c = c11456g.f35328e;
            this.f35337b++;
            return c11456g.f35325b;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f35337b;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            C11456g c11456g = this.f35340e;
            if (c11456g == null) {
                throw new NoSuchElementException();
            }
            this.f35339d = c11456g;
            this.f35338c = c11456g;
            this.f35340e = c11456g.f35329f;
            this.f35337b--;
            return c11456g.f35325b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f35337b - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(this.f35339d != null, "no calls to next() since the last call to remove()");
            C11456g c11456g = this.f35339d;
            if (c11456g != this.f35338c) {
                this.f35340e = c11456g.f35329f;
                this.f35337b--;
            } else {
                this.f35338c = c11456g.f35328e;
            }
            LinkedListMultimap.this.removeNode(c11456g);
            this.f35339d = null;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            AbstractC11267o.m40620u(this.f35339d != null);
            this.f35339d.f35325b = obj;
        }

        public C11458i(Object obj, int i11) {
            C11455f c11455f = (C11455f) LinkedListMultimap.this.keyToKeyList.get(obj);
            int i12 = c11455f == null ? 0 : c11455f.f35323c;
            AbstractC11267o.m40617r(i11, i12);
            if (i11 >= i12 / 2) {
                this.f35340e = c11455f == null ? null : c11455f.f35322b;
                this.f35337b = i12;
                while (true) {
                    int i13 = i11 + 1;
                    if (i11 >= i12) {
                        break;
                    }
                    previous();
                    i11 = i13;
                }
            } else {
                this.f35338c = c11455f == null ? null : c11455f.f35321a;
                while (true) {
                    int i14 = i11 - 1;
                    if (i11 <= 0) {
                        break;
                    }
                    next();
                    i11 = i14;
                }
            }
            this.f35336a = obj;
            this.f35339d = null;
        }
    }

    private LinkedListMultimap(InterfaceC11602i0 interfaceC11602i0) {
        this(interfaceC11602i0.keySet().size());
        putAll(interfaceC11602i0);
    }
}
