package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements InterfaceC11600h0 {

    @GwtIncompatible
    private static final long serialVersionUID = 0;

    @RetainedWith
    @CheckForNull
    @LazyInit
    private transient ImmutableListMultimap<V, K> inverse;

    /* renamed from: com.google.common.collect.ImmutableListMultimap$a */
    public static final class C11410a extends ImmutableMultimap.C11418c {
        /* renamed from: f */
        public ImmutableListMultimap m40911f() {
            return (ImmutableListMultimap) super.m40937a();
        }

        @Override // com.google.common.collect.ImmutableMultimap.C11418c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public C11410a mo40909c(Object obj, Object obj2) {
            super.mo40909c(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMultimap.C11418c
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public C11410a mo40910d(Map.Entry entry) {
            super.mo40910d(entry);
            return this;
        }

        /* renamed from: i */
        public C11410a m40914i(Iterable iterable) {
            super.m40939e(iterable);
            return this;
        }
    }

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i11) {
        super(immutableMap, i11);
    }

    public static <K, V> C11410a builder() {
        return new C11410a();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(InterfaceC11602i0 interfaceC11602i0) {
        if (interfaceC11602i0.isEmpty()) {
            return m40903of();
        }
        if (interfaceC11602i0 instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) interfaceC11602i0;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(interfaceC11602i0.asMap().entrySet(), null);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return m40903of();
        }
        ImmutableMap.C11413b c11413b = new ImmutableMap.C11413b(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            ImmutableList immutableListCopyOf = comparator == null ? ImmutableList.copyOf((Collection) value) : ImmutableList.sortedCopyOf(comparator, value);
            if (!immutableListCopyOf.isEmpty()) {
                c11413b.mo40863d(key, immutableListCopyOf);
                size += immutableListCopyOf.size();
            }
        }
        return new ImmutableListMultimap<>(c11413b.mo40861a(), size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableListMultimap<V, K> invert() {
        C11410a c11410aBuilder = builder();
        AbstractC11593e1 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c11410aBuilder.mo40909c(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapM40911f = c11410aBuilder.m40911f();
        immutableListMultimapM40911f.inverse = this;
        return immutableListMultimapM40911f;
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40903of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }

    @GwtIncompatible
    private void readObject(ObjectInputStream objectInputStream) throws IllegalAccessException, ClassNotFoundException, IOException, IllegalArgumentException {
        objectInputStream.defaultReadObject();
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
            ImmutableList.C11408a c11408aBuilder = ImmutableList.builder();
            for (int i15 = 0; i15 < i14; i15++) {
                c11408aBuilder.mo40883a(objectInputStream.readObject());
            }
            c11413bBuilder.mo40863d(object, c11408aBuilder.m40902l());
            i12 += i14;
        }
        try {
            ImmutableMultimap.C11419d.f35246a.m41551b(this, c11413bBuilder.mo40861a());
            ImmutableMultimap.C11419d.f35247b.m41550a(this, i12);
        } catch (IllegalArgumentException e11) {
            throw ((InvalidObjectException) new InvalidObjectException(e11.getMessage()).initCause(e11));
        }
    }

    @GwtIncompatible
    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        AbstractC11624t0.m41548j(this, objectOutputStream);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ ImmutableCollection get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ ImmutableCollection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40904of(K k11, V v11) {
        C11410a c11410aBuilder = builder();
        c11410aBuilder.mo40909c(k11, v11);
        return c11410aBuilder.m40911f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ Collection get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> immutableListMultimapInvert = invert();
        this.inverse = immutableListMultimapInvert;
        return immutableListMultimapInvert;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ Collection replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public /* bridge */ /* synthetic */ List get(Object obj) {
        return get((ImmutableListMultimap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public /* bridge */ /* synthetic */ List replaceValues(Object obj, Iterable iterable) {
        return replaceValues((ImmutableListMultimap<K, V>) obj, iterable);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    public ImmutableList<V> get(K k11) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k11);
        return immutableList == null ? ImmutableList.m40886of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableList<V> removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.InterfaceC11602i0
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final ImmutableList<V> replaceValues(K k11, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40905of(K k11, V v11, K k12, V v12) {
        C11410a c11410aBuilder = builder();
        c11410aBuilder.mo40909c(k11, v11);
        c11410aBuilder.mo40909c(k12, v12);
        return c11410aBuilder.m40911f();
    }

    @Beta
    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new C11410a().m40914i(iterable).m40911f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40906of(K k11, V v11, K k12, V v12, K k13, V v13) {
        C11410a c11410aBuilder = builder();
        c11410aBuilder.mo40909c(k11, v11);
        c11410aBuilder.mo40909c(k12, v12);
        c11410aBuilder.mo40909c(k13, v13);
        return c11410aBuilder.m40911f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40907of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        C11410a c11410aBuilder = builder();
        c11410aBuilder.mo40909c(k11, v11);
        c11410aBuilder.mo40909c(k12, v12);
        c11410aBuilder.mo40909c(k13, v13);
        c11410aBuilder.mo40909c(k14, v14);
        return c11410aBuilder.m40911f();
    }

    /* renamed from: of */
    public static <K, V> ImmutableListMultimap<K, V> m40908of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        C11410a c11410aBuilder = builder();
        c11410aBuilder.mo40909c(k11, v11);
        c11410aBuilder.mo40909c(k12, v12);
        c11410aBuilder.mo40909c(k13, v13);
        c11410aBuilder.mo40909c(k14, v14);
        c11410aBuilder.mo40909c(k15, v15);
        return c11410aBuilder.m40911f();
    }
}
