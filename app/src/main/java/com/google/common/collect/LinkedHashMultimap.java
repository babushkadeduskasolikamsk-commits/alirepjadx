package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.Sets;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;
import p315j$.util.Objects;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {
    private static final int DEFAULT_KEY_CAPACITY = 16;
    private static final int DEFAULT_VALUE_SET_CAPACITY = 2;

    @VisibleForTesting
    static final double VALUE_SET_LOAD_FACTOR = 1.0d;

    @GwtIncompatible
    private static final long serialVersionUID = 1;
    private transient ValueEntry<K, V> multimapHeaderEntry;

    @VisibleForTesting
    transient int valueSetCapacity;

    @VisibleForTesting
    public static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements InterfaceC11449c {

        @CheckForNull
        ValueEntry<K, V> nextInValueBucket;

        @CheckForNull
        ValueEntry<K, V> predecessorInMultimap;

        @CheckForNull
        InterfaceC11449c predecessorInValueSet;
        final int smearedValueHash;

        @CheckForNull
        ValueEntry<K, V> successorInMultimap;

        @CheckForNull
        InterfaceC11449c successorInValueSet;

        public ValueEntry(@ParametricNullness K k11, @ParametricNullness V v11, int i11, @CheckForNull ValueEntry<K, V> valueEntry) {
            super(k11, v11);
            this.smearedValueHash = i11;
            this.nextInValueBucket = valueEntry;
        }

        public static <K, V> ValueEntry<K, V> newHeader() {
            return new ValueEntry<>(null, null, 0, null);
        }

        public ValueEntry<K, V> getPredecessorInMultimap() {
            ValueEntry<K, V> valueEntry = this.predecessorInMultimap;
            Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public InterfaceC11449c getPredecessorInValueSet() {
            InterfaceC11449c interfaceC11449c = this.predecessorInValueSet;
            Objects.requireNonNull(interfaceC11449c);
            return interfaceC11449c;
        }

        public ValueEntry<K, V> getSuccessorInMultimap() {
            ValueEntry<K, V> valueEntry = this.successorInMultimap;
            Objects.requireNonNull(valueEntry);
            return valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public InterfaceC11449c getSuccessorInValueSet() {
            InterfaceC11449c interfaceC11449c = this.successorInValueSet;
            Objects.requireNonNull(interfaceC11449c);
            return interfaceC11449c;
        }

        public boolean matchesValue(@CheckForNull Object obj, int i11) {
            return this.smearedValueHash == i11 && AbstractC11264l.m40589a(getValue(), obj);
        }

        public void setPredecessorInMultimap(ValueEntry<K, V> valueEntry) {
            this.predecessorInMultimap = valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public void setPredecessorInValueSet(InterfaceC11449c interfaceC11449c) {
            this.predecessorInValueSet = interfaceC11449c;
        }

        public void setSuccessorInMultimap(ValueEntry<K, V> valueEntry) {
            this.successorInMultimap = valueEntry;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public void setSuccessorInValueSet(InterfaceC11449c interfaceC11449c) {
            this.successorInValueSet = interfaceC11449c;
        }
    }

    /* renamed from: com.google.common.collect.LinkedHashMultimap$a */
    public class C11447a implements Iterator {

        /* renamed from: a */
        public ValueEntry f35296a;

        /* renamed from: b */
        public ValueEntry f35297b;

        public C11447a() {
            this.f35296a = LinkedHashMultimap.this.multimapHeaderEntry.getSuccessorInMultimap();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            ValueEntry valueEntry = this.f35296a;
            this.f35297b = valueEntry;
            this.f35296a = valueEntry.getSuccessorInMultimap();
            return valueEntry;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35296a != LinkedHashMultimap.this.multimapHeaderEntry;
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC11267o.m40621v(this.f35297b != null, "no calls to next() since the last call to remove()");
            LinkedHashMultimap.this.remove(this.f35297b.getKey(), this.f35297b.getValue());
            this.f35297b = null;
        }
    }

    /* renamed from: com.google.common.collect.LinkedHashMultimap$b */
    public final class C11448b extends Sets.AbstractC11534b implements InterfaceC11449c {

        /* renamed from: a */
        public final Object f35299a;

        /* renamed from: b */
        public ValueEntry[] f35300b;

        /* renamed from: c */
        public int f35301c = 0;

        /* renamed from: d */
        public int f35302d = 0;

        /* renamed from: e */
        public InterfaceC11449c f35303e = this;

        /* renamed from: f */
        public InterfaceC11449c f35304f = this;

        /* renamed from: com.google.common.collect.LinkedHashMultimap$b$a */
        public class a implements Iterator {

            /* renamed from: a */
            public InterfaceC11449c f35306a;

            /* renamed from: b */
            public ValueEntry f35307b;

            /* renamed from: c */
            public int f35308c;

            public a() {
                this.f35306a = C11448b.this.f35303e;
                this.f35308c = C11448b.this.f35302d;
            }

            /* renamed from: a */
            public final void m41094a() {
                if (C11448b.this.f35302d != this.f35308c) {
                    throw new ConcurrentModificationException();
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                m41094a();
                return this.f35306a != C11448b.this;
            }

            @Override // java.util.Iterator
            public Object next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                ValueEntry valueEntry = (ValueEntry) this.f35306a;
                V value = valueEntry.getValue();
                this.f35307b = valueEntry;
                this.f35306a = valueEntry.getSuccessorInValueSet();
                return value;
            }

            @Override // java.util.Iterator
            public void remove() {
                m41094a();
                AbstractC11267o.m40621v(this.f35307b != null, "no calls to next() since the last call to remove()");
                C11448b.this.remove(this.f35307b.getValue());
                this.f35308c = C11448b.this.f35302d;
                this.f35307b = null;
            }
        }

        public C11448b(Object obj, int i11) {
            this.f35299a = obj;
            this.f35300b = new ValueEntry[AbstractC11595f0.m41426a(i11, LinkedHashMultimap.VALUE_SET_LOAD_FACTOR)];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(Object obj) {
            int iM41429d = AbstractC11595f0.m41429d(obj);
            int iM41092f = m41092f() & iM41429d;
            ValueEntry<K, V> valueEntry = this.f35300b[iM41092f];
            for (ValueEntry<K, V> valueEntry2 = valueEntry; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
                if (valueEntry2.matchesValue(obj, iM41429d)) {
                    return false;
                }
            }
            ValueEntry valueEntry3 = new ValueEntry(this.f35299a, obj, iM41429d, valueEntry);
            LinkedHashMultimap.succeedsInValueSet(this.f35304f, valueEntry3);
            LinkedHashMultimap.succeedsInValueSet(valueEntry3, this);
            LinkedHashMultimap.succeedsInMultimap(LinkedHashMultimap.this.multimapHeaderEntry.getPredecessorInMultimap(), valueEntry3);
            LinkedHashMultimap.succeedsInMultimap(valueEntry3, LinkedHashMultimap.this.multimapHeaderEntry);
            this.f35300b[iM41092f] = valueEntry3;
            this.f35301c++;
            this.f35302d++;
            m41093i();
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Arrays.fill(this.f35300b, (Object) null);
            this.f35301c = 0;
            for (InterfaceC11449c successorInValueSet = this.f35303e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                LinkedHashMultimap.deleteFromMultimap((ValueEntry) successorInValueSet);
            }
            LinkedHashMultimap.succeedsInValueSet(this, this);
            this.f35302d++;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            int iM41429d = AbstractC11595f0.m41429d(obj);
            for (ValueEntry<K, V> valueEntry = this.f35300b[m41092f() & iM41429d]; valueEntry != null; valueEntry = valueEntry.nextInValueBucket) {
                if (valueEntry.matchesValue(obj, iM41429d)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: f */
        public final int m41092f() {
            return this.f35300b.length - 1;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public InterfaceC11449c getPredecessorInValueSet() {
            return this.f35304f;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public InterfaceC11449c getSuccessorInValueSet() {
            return this.f35303e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v1, types: [com.google.common.collect.LinkedHashMultimap$c] */
        /* renamed from: i */
        public final void m41093i() {
            if (AbstractC11595f0.m41427b(this.f35301c, this.f35300b.length, LinkedHashMultimap.VALUE_SET_LOAD_FACTOR)) {
                int length = this.f35300b.length * 2;
                ValueEntry<K, V>[] valueEntryArr = new ValueEntry[length];
                this.f35300b = valueEntryArr;
                int i11 = length - 1;
                for (C11448b successorInValueSet = this.f35303e; successorInValueSet != this; successorInValueSet = successorInValueSet.getSuccessorInValueSet()) {
                    ValueEntry<K, V> valueEntry = (ValueEntry) successorInValueSet;
                    int i12 = valueEntry.smearedValueHash & i11;
                    valueEntry.nextInValueBucket = valueEntryArr[i12];
                    valueEntryArr[i12] = valueEntry;
                }
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return new a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            int iM41429d = AbstractC11595f0.m41429d(obj);
            int iM41092f = m41092f() & iM41429d;
            ValueEntry<K, V> valueEntry = null;
            for (ValueEntry<K, V> valueEntry2 = this.f35300b[iM41092f]; valueEntry2 != null; valueEntry2 = valueEntry2.nextInValueBucket) {
                if (valueEntry2.matchesValue(obj, iM41429d)) {
                    if (valueEntry == null) {
                        this.f35300b[iM41092f] = valueEntry2.nextInValueBucket;
                    } else {
                        valueEntry.nextInValueBucket = valueEntry2.nextInValueBucket;
                    }
                    LinkedHashMultimap.deleteFromValueSet(valueEntry2);
                    LinkedHashMultimap.deleteFromMultimap(valueEntry2);
                    this.f35301c--;
                    this.f35302d++;
                    return true;
                }
                valueEntry = valueEntry2;
            }
            return false;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public void setPredecessorInValueSet(InterfaceC11449c interfaceC11449c) {
            this.f35304f = interfaceC11449c;
        }

        @Override // com.google.common.collect.LinkedHashMultimap.InterfaceC11449c
        public void setSuccessorInValueSet(InterfaceC11449c interfaceC11449c) {
            this.f35303e = interfaceC11449c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f35301c;
        }
    }

    /* renamed from: com.google.common.collect.LinkedHashMultimap$c */
    public interface InterfaceC11449c {
        InterfaceC11449c getPredecessorInValueSet();

        InterfaceC11449c getSuccessorInValueSet();

        void setPredecessorInValueSet(InterfaceC11449c interfaceC11449c);

        void setSuccessorInValueSet(InterfaceC11449c interfaceC11449c);
    }

    private LinkedHashMultimap(int i11, int i12) {
        super(AbstractC11616p0.m41526e(i11));
        this.valueSetCapacity = 2;
        AbstractC11609m.m41460b(i12, "expectedValuesPerKey");
        this.valueSetCapacity = i12;
        ValueEntry<K, V> valueEntryNewHeader = ValueEntry.newHeader();
        this.multimapHeaderEntry = valueEntryNewHeader;
        succeedsInMultimap(valueEntryNewHeader, valueEntryNewHeader);
    }

    public static <K, V> LinkedHashMultimap<K, V> create() {
        return new LinkedHashMultimap<>(16, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromMultimap(ValueEntry<K, V> valueEntry) {
        succeedsInMultimap(valueEntry.getPredecessorInMultimap(), valueEntry.getSuccessorInMultimap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void deleteFromValueSet(InterfaceC11449c interfaceC11449c) {
        succeedsInValueSet(interfaceC11449c.getPredecessorInValueSet(), interfaceC11449c.getSuccessorInValueSet());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        ValueEntry<K, V> valueEntryNewHeader = ValueEntry.newHeader();
        this.multimapHeaderEntry = valueEntryNewHeader;
        succeedsInMultimap(valueEntryNewHeader, valueEntryNewHeader);
        this.valueSetCapacity = 2;
        int i11 = objectInputStream.readInt();
        Map mapM41526e = AbstractC11616p0.m41526e(12);
        for (int i12 = 0; i12 < i11; i12++) {
            Object object = objectInputStream.readObject();
            mapM41526e.put(object, createCollection(object));
        }
        int i13 = objectInputStream.readInt();
        for (int i14 = 0; i14 < i13; i14++) {
            Object object2 = objectInputStream.readObject();
            Object object3 = objectInputStream.readObject();
            Collection collection = (Collection) mapM41526e.get(object2);
            Objects.requireNonNull(collection);
            collection.add(object3);
        }
        setMap(mapM41526e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInMultimap(ValueEntry<K, V> valueEntry, ValueEntry<K, V> valueEntry2) {
        valueEntry.setSuccessorInMultimap(valueEntry2);
        valueEntry2.setPredecessorInMultimap(valueEntry);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <K, V> void succeedsInValueSet(InterfaceC11449c interfaceC11449c, InterfaceC11449c interfaceC11449c2) {
        interfaceC11449c.setSuccessorInValueSet(interfaceC11449c2);
        interfaceC11449c2.setPredecessorInValueSet(interfaceC11449c);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(keySet().size());
        Iterator<K> it = keySet().iterator();
        while (it.hasNext()) {
            objectOutputStream.writeObject(it.next());
        }
        objectOutputStream.writeInt(size());
        for (Map.Entry<K, V> entry : entries()) {
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Map asMap() {
        return super.asMap();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    public void clear() {
        super.clear();
        ValueEntry<K, V> valueEntry = this.multimapHeaderEntry;
        succeedsInMultimap(valueEntry, valueEntry);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return super.containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean containsKey(@CheckForNull Object obj) {
        return super.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean containsValue(@CheckForNull Object obj) {
        return super.containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
    public Iterator<Map.Entry<K, V>> entryIterator() {
        return new C11447a();
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Set get(@ParametricNullness Object obj) {
        return super.get((LinkedHashMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public Set<K> keySet() {
        return (Set<K>) super.keySet();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ InterfaceC11604j0 keys() {
        return super.keys();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean put(@ParametricNullness Object obj, @ParametricNullness Object obj2) {
        return super.put(obj, obj2);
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

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Set removeAll(@CheckForNull Object obj) {
        return super.removeAll(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ Collection replaceValues(@ParametricNullness Object obj, Iterable iterable) {
        return replaceValues((LinkedHashMultimap<K, V>) obj, iterable);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ int size() {
        return super.size();
    }

    @Override // com.google.common.collect.AbstractC11585c
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c
    public Iterator<V> valueIterator() {
        return Maps.m41201K(entryIterator());
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public Collection<V> values() {
        return super.values();
    }

    public static <K, V> LinkedHashMultimap<K, V> create(int i11, int i12) {
        return new LinkedHashMultimap<>(Maps.m41208e(i11), Maps.m41208e(i12));
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap
    public Set<V> createCollection() {
        return AbstractC11616p0.m41527f(this.valueSetCapacity);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public Set<Map.Entry<K, V>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public /* bridge */ /* synthetic */ boolean putAll(@ParametricNullness Object obj, Iterable iterable) {
        return super.putAll(obj, iterable);
    }

    @Override // com.google.common.collect.AbstractSetMultimap, com.google.common.collect.AbstractMapBasedMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    public Set<V> replaceValues(@ParametricNullness K k11, Iterable<? extends V> iterable) {
        return super.replaceValues((LinkedHashMultimap<K, V>) k11, (Iterable) iterable);
    }

    @Override // com.google.common.collect.AbstractMapBasedMultimap
    public Collection<V> createCollection(@ParametricNullness K k11) {
        return new C11448b(k11, this.valueSetCapacity);
    }

    public static <K, V> LinkedHashMultimap<K, V> create(InterfaceC11602i0 interfaceC11602i0) {
        LinkedHashMultimap<K, V> linkedHashMultimapCreate = create(interfaceC11602i0.keySet().size(), 2);
        linkedHashMultimapCreate.putAll(interfaceC11602i0);
        return linkedHashMultimapCreate;
    }
}
