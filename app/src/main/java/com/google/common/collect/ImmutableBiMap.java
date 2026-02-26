package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;
import p315j$.util.Map;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements InterfaceC11605k, Map {

    public static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        public SerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            super(immutableBiMap);
        }

        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public C11401a makeBuilder(int i11) {
            return new C11401a(i11);
        }
    }

    /* renamed from: com.google.common.collect.ImmutableBiMap$a */
    public static final class C11401a extends ImmutableMap.C11413b {
        public C11401a() {
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo40861a() {
            return mo40862b();
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public ImmutableBiMap mo40862b() {
            if (this.f35232c == 0) {
                return ImmutableBiMap.m40850of();
            }
            m40929h();
            this.f35233d = true;
            return new RegularImmutableBiMap(this.f35231b, this.f35232c);
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: k, reason: merged with bridge method [inline-methods] */
        public C11401a mo40863d(Object obj, Object obj2) {
            super.mo40863d(obj, obj2);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public C11401a mo40864e(Map.Entry entry) {
            super.mo40864e(entry);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public C11401a mo40865f(Iterable iterable) {
            super.mo40865f(iterable);
            return this;
        }

        @Override // com.google.common.collect.ImmutableMap.C11413b
        /* renamed from: n, reason: merged with bridge method [inline-methods] */
        public C11401a mo40866g(java.util.Map map) {
            super.mo40866g(map);
            return this;
        }

        public C11401a(int i11) {
            super(i11);
        }
    }

    public static <K, V> C11401a builder() {
        return new C11401a();
    }

    @Beta
    public static <K, V> C11401a builderWithExpectedSize(int i11) {
        AbstractC11609m.m41460b(i11, "expectedSize");
        return new C11401a(i11);
    }

    public static <K, V> ImmutableBiMap<K, V> copyOf(java.util.Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40850of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf((Iterable) Arrays.asList(entryArr));
    }

    @Override // com.google.common.collect.InterfaceC11605k
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public final V forcePut(K k11, V v11) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11605k
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40851of(K k11, V v11) {
        AbstractC11609m.m41459a(k11, v11);
        return new RegularImmutableBiMap(new Object[]{k11, v11}, 1);
    }

    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40852of(K k11, V v11, K k12, V v12) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12}, 2);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    @Beta
    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new C11401a(iterable instanceof Collection ? ((Collection) iterable).size() : 4).mo40865f(iterable).mo40861a();
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40853of(K k11, V v11, K k12, V v12, K k13, V v13) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13}, 3);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40854of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14}, 4);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40855of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15}, 5);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40856of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16}, 6);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40857of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17}, 7);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40858of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18}, 8);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40859of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        AbstractC11609m.m41459a(k19, v19);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19}, 9);
    }

    /* renamed from: of */
    public static <K, V> ImmutableBiMap<K, V> m40860of(K k11, V v11, K k12, V v12, K k13, V v13, K k14, V v14, K k15, V v15, K k16, V v16, K k17, V v17, K k18, V v18, K k19, V v19, K k21, V v21) {
        AbstractC11609m.m41459a(k11, v11);
        AbstractC11609m.m41459a(k12, v12);
        AbstractC11609m.m41459a(k13, v13);
        AbstractC11609m.m41459a(k14, v14);
        AbstractC11609m.m41459a(k15, v15);
        AbstractC11609m.m41459a(k16, v16);
        AbstractC11609m.m41459a(k17, v17);
        AbstractC11609m.m41459a(k18, v18);
        AbstractC11609m.m41459a(k19, v19);
        AbstractC11609m.m41459a(k21, v21);
        return new RegularImmutableBiMap(new Object[]{k11, v11, k12, v12, k13, v13, k14, v14, k15, v15, k16, v16, k17, v17, k18, v18, k19, v19, k21, v21}, 10);
    }
}
