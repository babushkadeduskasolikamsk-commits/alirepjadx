package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11262j;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.AbstractC11624t0;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ImmutableSortedSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import com.google.j2objc.annotations.Weak;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements InterfaceC11626u0 {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSet<Map.Entry<K, V>> entries;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableSetMultimap<V, K> inverse;

    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {

        @Weak
        private final transient ImmutableSetMultimap<K, V> multimap;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.multimap = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(@CheckForNull Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.multimap.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.multimap.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public AbstractC11593e1 iterator() {
            return this.multimap.entryIterator();
        }
    }

    /* renamed from: com.google.common.collect.ImmutableSetMultimap$a */
    public static final class C11430a extends ImmutableMultimap.C11418c {
        @Override // com.google.common.collect.ImmutableMultimap.C11418c
        /* renamed from: b */
        public Collection mo40938b() {
            return AbstractC11616p0.m41528g();
        }

        /* renamed from: f */
        public ImmutableSetMultimap m40983f() {
            Collection collectionEntrySet = this.f35243a.entrySet();
            Comparator comparator = this.f35244b;
            if (comparator != null) {
                collectionEntrySet = Ordering.from(comparator).onKeys().immutableSortedCopy(collectionEntrySet);
            }
            return ImmutableSetMultimap.fromMapEntries(collectionEntrySet, this.f35245c);
        }

        @Override // com.google.common.collect.ImmutableMultimap.C11418c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C11430a mo40909c(Object obj, Object obj2) {
            super.mo40909c(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.C11418c
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C11430a mo40910d(Map.Entry entry) {
            super.mo40910d(entry);
            return this;
        }

        /* renamed from: i */
        public C11430a m40986i(Iterable iterable) {
            super.m40939e(iterable);
            return this;
        }
    }

    /* renamed from: com.google.common.collect.ImmutableSetMultimap$b */
    public static final class C11431b {

        /* renamed from: a */
        public static final AbstractC11624t0.b f35264a = AbstractC11624t0.m41539a(ImmutableSetMultimap.class, "emptySet");
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i11, @CheckForNull Comparator<? super V> comparator) {
        super(immutableMap, i11);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> C11430a builder() {
        return new C11430a();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(InterfaceC11602i0 interfaceC11602i0) {
        return copyOf(interfaceC11602i0, null);
    }

    private static <V> ImmutableSet<V> emptySet(@CheckForNull Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.m40965of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m40977of();
        }
        ImmutableMap.C11413b c11413b = new ImmutableMap.C11413b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, entry.getValue());
            if (!immutableSetValueSet.isEmpty()) {
                c11413b.mo40863d(key, immutableSetValueSet);
                size += immutableSetValueSet.size();
            }
        }
        return new ImmutableSetMultimap<>(c11413b.mo40861a(), size, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableSetMultimap<V, K> invert() {
        C11430a c11430aBuilder = builder();
        AbstractC11593e1 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c11430aBuilder.mo40909c(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapM40983f = c11430aBuilder.m40983f();
        immutableSetMultimapM40983f.inverse = this;
        return immutableSetMultimapM40983f;
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40977of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i11 = objectInputStream.readInt();
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Invalid key count ");
            sb2.append(i11);
            throw new InvalidObjectException(sb2.toString());
        }
        ImmutableMap.C11413b c11413bBuilder = ImmutableMap.builder();
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object object = objectInputStream.readObject();
            int i14 = objectInputStream.readInt();
            if (i14 <= 0) {
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Invalid value count ");
                sb3.append(i14);
                throw new InvalidObjectException(sb3.toString());
            }
            ImmutableSet.C11429a c11429aValuesBuilder = valuesBuilder(comparator);
            for (int i15 = 0; i15 < i14; i15++) {
                c11429aValuesBuilder.mo40883a(objectInputStream.readObject());
            }
            ImmutableSet immutableSetMo40976m = c11429aValuesBuilder.mo40976m();
            if (immutableSetMo40976m.size() != i14) {
                String strValueOf = String.valueOf(object);
                StringBuilder sb4 = new StringBuilder(strValueOf.length() + 40);
                sb4.append("Duplicate key-value pairs exist for key ");
                sb4.append(strValueOf);
                throw new InvalidObjectException(sb4.toString());
            }
            c11413bBuilder.mo40863d(object, immutableSetMo40976m);
            i12 += i14;
        }
        try {
            ImmutableMultimap.C11419d.f35246a.m41551b(this, c11413bBuilder.mo40861a());
            ImmutableMultimap.C11419d.f35247b.m41550a(this, i12);
            C11431b.f35264a.m41551b(this, emptySet(comparator));
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    private static <V> ImmutableSet<V> valueSet(@CheckForNull Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf((Collection) collection) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> ImmutableSet.C11429a valuesBuilder(@CheckForNull Comparator<? super V> comparator) {
        return comparator == null ? new ImmutableSet.C11429a() : new ImmutableSortedSet.C11436a(comparator);
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        AbstractC11624t0.m41548j(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    @CheckForNull
    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(InterfaceC11602i0 interfaceC11602i0, @CheckForNull Comparator<? super V> comparator) {
        AbstractC11267o.m40615p(interfaceC11602i0);
        if (interfaceC11602i0.isEmpty() && comparator == null) {
            return m40977of();
        }
        if (interfaceC11602i0 instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) interfaceC11602i0;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(interfaceC11602i0.asMap().entrySet(), comparator);
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40978of(K k11, V v11) {
        C11430a c11430aBuilder = builder();
        c11430aBuilder.mo40909c(k11, v11);
        return c11430aBuilder.m40983f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.inverse;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapInvert = invert();
        this.inverse = immutableSetMultimapInvert;
        return immutableSetMultimapInvert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Set get(Object obj) {
        return get((ImmutableSetMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Set replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableSetMultimap<K, V>) obj, iterable);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.AbstractC11585c, com.google.common.collect.InterfaceC11602i0
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entries;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.entries = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public ImmutableSet<V> get(K k11) {
        return (ImmutableSet) AbstractC11262j.m40575a((ImmutableSet) this.map.get(k11), this.emptySet);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableSet<V> removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableSet<V> replaceValues(K k11, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40979of(K k11, V v11, K k12, V v12) {
        C11430a c11430aBuilder = builder();
        c11430aBuilder.mo40909c(k11, v11);
        c11430aBuilder.mo40909c(k12, v12);
        return c11430aBuilder.m40983f();
    }

    @Beta
    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new C11430a().m40986i(iterable).m40983f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40980of(K k11, V v11, K k12, V v12, K k13, V v13) {
        C11430a c11430aBuilder = builder();
        c11430aBuilder.mo40909c(k11, v11);
        c11430aBuilder.mo40909c(k12, v12);
        c11430aBuilder.mo40909c(k13, v13);
        return c11430aBuilder.m40983f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40981of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        C11430a c11430aBuilder = builder();
        c11430aBuilder.mo40909c(k11, v11);
        c11430aBuilder.mo40909c(k12, v12);
        c11430aBuilder.mo40909c(k13, v13);
        c11430aBuilder.mo40909c(k14, v14);
        return c11430aBuilder.m40983f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableSetMultimap<K, V> m40982of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        C11430a c11430aBuilder = builder();
        c11430aBuilder.mo40909c(k11, v11);
        c11430aBuilder.mo40909c(k12, v12);
        c11430aBuilder.mo40909c(k13, v13);
        c11430aBuilder.mo40909c(k14, v14);
        c11430aBuilder.mo40909c(k15, v15);
        return c11430aBuilder.m40983f();
    }
}
