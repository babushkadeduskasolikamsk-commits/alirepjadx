package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.collect.InterfaceC11581a1;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

/* loaded from: classes5.dex */
public abstract class Tables {

    /* renamed from: a */
    public static final InterfaceC11259g f35473a = new C11561a();

    public static final class ImmutableCell<R, C, V> extends AbstractC11562b implements Serializable {
        private static final long serialVersionUID = 0;

        @ParametricNullness
        private final C columnKey;

        @ParametricNullness
        private final R rowKey;

        @ParametricNullness
        private final V value;

        public ImmutableCell(@ParametricNullness R r11, @ParametricNullness C c11, @ParametricNullness V v11) {
            this.rowKey = r11;
            this.columnKey = c11;
            this.value = v11;
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        @ParametricNullness
        public C getColumnKey() {
            return this.columnKey;
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        @ParametricNullness
        public R getRowKey() {
            return this.rowKey;
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        @ParametricNullness
        public V getValue() {
            return this.value;
        }
    }

    public static final class UnmodifiableRowSortedMap<R, C, V> extends UnmodifiableTable<R, C, V> implements InterfaceC11622s0 {
        private static final long serialVersionUID = 0;

        public UnmodifiableRowSortedMap(InterfaceC11622s0 interfaceC11622s0) {
            super(interfaceC11622s0);
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public SortedSet<R> rowKeySet() {
            return Collections.unmodifiableSortedSet(delegate().rowKeySet());
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public SortedMap<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableSortedMap(Maps.m41194D(delegate().rowMap(), Tables.m41340d()));
        }

        @Override // com.google.common.collect.Tables.UnmodifiableTable, com.google.common.collect.AbstractC11635z
        public InterfaceC11622s0 delegate() {
            return (InterfaceC11622s0) super.delegate();
        }
    }

    public static class UnmodifiableTable<R, C, V> extends AbstractC11592e0 implements Serializable {
        private static final long serialVersionUID = 0;
        final InterfaceC11581a1 delegate;

        public UnmodifiableTable(InterfaceC11581a1 interfaceC11581a1) {
            this.delegate = (InterfaceC11581a1) AbstractC11267o.m40615p(interfaceC11581a1);
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Set<InterfaceC11581a1.a> cellSet() {
            return Collections.unmodifiableSet(super.cellSet());
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Map<R, V> column(@ParametricNullness C c11) {
            return Collections.unmodifiableMap(super.column(c11));
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Set<C> columnKeySet() {
            return Collections.unmodifiableSet(super.columnKeySet());
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Map<C, Map<R, V>> columnMap() {
            return Collections.unmodifiableMap(Maps.m41193C(super.columnMap(), Tables.m41340d()));
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        @CheckForNull
        public V put(@ParametricNullness R r11, @ParametricNullness C c11, @ParametricNullness V v11) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        public void putAll(InterfaceC11581a1 interfaceC11581a1) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.InterfaceC11581a1
        @CheckForNull
        public V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Map<C, V> row(@ParametricNullness R r11) {
            return Collections.unmodifiableMap(super.row(r11));
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Set<R> rowKeySet() {
            return Collections.unmodifiableSet(super.rowKeySet());
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Map<R, Map<C, V>> rowMap() {
            return Collections.unmodifiableMap(Maps.m41193C(super.rowMap(), Tables.m41340d()));
        }

        @Override // com.google.common.collect.AbstractC11592e0, com.google.common.collect.InterfaceC11581a1
        public Collection<V> values() {
            return Collections.unmodifiableCollection(super.values());
        }

        @Override // com.google.common.collect.AbstractC11635z
        public InterfaceC11581a1 delegate() {
            return this.delegate;
        }
    }

    /* renamed from: com.google.common.collect.Tables$a */
    public class C11561a implements InterfaceC11259g {
        @Override // com.google.common.base.InterfaceC11259g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map apply(Map map) {
            return Collections.unmodifiableMap(map);
        }
    }

    /* renamed from: com.google.common.collect.Tables$b */
    public static abstract class AbstractC11562b implements InterfaceC11581a1.a {
        public boolean equals(@CheckForNull Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof InterfaceC11581a1.a) {
                InterfaceC11581a1.a aVar = (InterfaceC11581a1.a) obj;
                if (AbstractC11264l.m40589a(getRowKey(), aVar.getRowKey()) && AbstractC11264l.m40589a(getColumnKey(), aVar.getColumnKey()) && AbstractC11264l.m40589a(getValue(), aVar.getValue())) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return AbstractC11264l.m40590b(getRowKey(), getColumnKey(), getValue());
        }

        public String toString() {
            String strValueOf = String.valueOf(getRowKey());
            String strValueOf2 = String.valueOf(getColumnKey());
            String strValueOf3 = String.valueOf(getValue());
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 4 + strValueOf2.length() + strValueOf3.length());
            sb2.append("(");
            sb2.append(strValueOf);
            sb2.append(",");
            sb2.append(strValueOf2);
            sb2.append(")=");
            sb2.append(strValueOf3);
            return sb2.toString();
        }
    }

    /* renamed from: b */
    public static boolean m41338b(InterfaceC11581a1 interfaceC11581a1, Object obj) {
        if (obj == interfaceC11581a1) {
            return true;
        }
        if (obj instanceof InterfaceC11581a1) {
            return interfaceC11581a1.cellSet().equals(((InterfaceC11581a1) obj).cellSet());
        }
        return false;
    }

    /* renamed from: c */
    public static InterfaceC11581a1.a m41339c(Object obj, Object obj2, Object obj3) {
        return new ImmutableCell(obj, obj2, obj3);
    }

    /* renamed from: d */
    public static InterfaceC11259g m41340d() {
        return f35473a;
    }
}
