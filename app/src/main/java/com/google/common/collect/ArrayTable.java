package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.common.collect.InterfaceC11581a1;
import com.google.common.collect.Maps;
import com.google.common.collect.Tables;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@Beta
@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
public final class ArrayTable<R, C, V> extends AbstractC11601i implements Serializable {
    private static final long serialVersionUID = 0;
    private final V[][] array;
    private final ImmutableMap<C, Integer> columnKeyToIndex;
    private final ImmutableList<C> columnList;

    @CheckForNull
    private transient ArrayTable<R, C, V>.C11369f columnMap;
    private final ImmutableMap<R, Integer> rowKeyToIndex;
    private final ImmutableList<R> rowList;

    @CheckForNull
    private transient ArrayTable<R, C, V>.C11371h rowMap;

    /* renamed from: com.google.common.collect.ArrayTable$a */
    public class C11364a extends AbstractC11579a {
        public C11364a(int i11) {
            super(i11);
        }

        @Override // com.google.common.collect.AbstractC11579a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC11581a1.a mo40811a(int i11) {
            return ArrayTable.this.getCell(i11);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$b */
    public class C11365b extends Tables.AbstractC11562b {

        /* renamed from: a */
        public final int f35156a;

        /* renamed from: b */
        public final int f35157b;

        /* renamed from: c */
        public final /* synthetic */ int f35158c;

        public C11365b(int i11) {
            this.f35158c = i11;
            this.f35156a = i11 / ArrayTable.this.columnList.size();
            this.f35157b = i11 % ArrayTable.this.columnList.size();
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        public Object getColumnKey() {
            return ArrayTable.this.columnList.get(this.f35157b);
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        public Object getRowKey() {
            return ArrayTable.this.rowList.get(this.f35156a);
        }

        @Override // com.google.common.collect.InterfaceC11581a1.a
        public Object getValue() {
            return ArrayTable.this.m40810at(this.f35156a, this.f35157b);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$c */
    public class C11366c extends AbstractC11579a {
        public C11366c(int i11) {
            super(i11);
        }

        @Override // com.google.common.collect.AbstractC11579a
        /* renamed from: a */
        public Object mo40811a(int i11) {
            return ArrayTable.this.getValue(i11);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$d */
    public static abstract class AbstractC11367d extends Maps.AbstractC11500l {

        /* renamed from: a */
        public final ImmutableMap f35161a;

        /* renamed from: com.google.common.collect.ArrayTable$d$a */
        public class a extends AbstractC11582b {

            /* renamed from: a */
            public final /* synthetic */ int f35162a;

            public a(int i11) {
                this.f35162a = i11;
            }

            @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
            public Object getKey() {
                return AbstractC11367d.this.m40815c(this.f35162a);
            }

            @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
            public Object getValue() {
                return AbstractC11367d.this.mo40817e(this.f35162a);
            }

            @Override // com.google.common.collect.AbstractC11582b, java.util.Map.Entry
            public Object setValue(Object obj) {
                return AbstractC11367d.this.mo40818f(this.f35162a, obj);
            }
        }

        /* renamed from: com.google.common.collect.ArrayTable$d$b */
        public class b extends AbstractC11579a {
            public b(int i11) {
                super(i11);
            }

            @Override // com.google.common.collect.AbstractC11579a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Map.Entry mo40811a(int i11) {
                return AbstractC11367d.this.m40814b(i11);
            }
        }

        public /* synthetic */ AbstractC11367d(ImmutableMap immutableMap, C11364a c11364a) {
            this(immutableMap);
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l
        /* renamed from: a */
        public Iterator mo40813a() {
            return new b(size());
        }

        /* renamed from: b */
        public Map.Entry m40814b(int i11) {
            AbstractC11267o.m40613n(i11, size());
            return new a(i11);
        }

        /* renamed from: c */
        public Object m40815c(int i11) {
            return this.f35161a.keySet().asList().get(i11);
        }

        @Override // com.google.common.collect.Maps.AbstractC11500l, java.util.AbstractMap, java.util.Map
        public void clear() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.f35161a.containsKey(obj);
        }

        /* renamed from: d */
        public abstract String mo40816d();

        /* renamed from: e */
        public abstract Object mo40817e(int i11);

        /* renamed from: f */
        public abstract Object mo40818f(int i11, Object obj);

        @Override // java.util.AbstractMap, java.util.Map
        public Object get(Object obj) {
            Integer num = (Integer) this.f35161a.get(obj);
            if (num == null) {
                return null;
            }
            return mo40817e(num.intValue());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.f35161a.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set keySet() {
            return this.f35161a.keySet();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object put(Object obj, Object obj2) {
            Integer num = (Integer) this.f35161a.get(obj);
            if (num != null) {
                return mo40818f(num.intValue(), obj2);
            }
            String strMo40816d = mo40816d();
            String strValueOf = String.valueOf(obj);
            String strValueOf2 = String.valueOf(this.f35161a.keySet());
            StringBuilder sb2 = new StringBuilder(String.valueOf(strMo40816d).length() + 9 + strValueOf.length() + strValueOf2.length());
            sb2.append(strMo40816d);
            sb2.append(" ");
            sb2.append(strValueOf);
            sb2.append(" not in ");
            sb2.append(strValueOf2);
            throw new IllegalArgumentException(sb2.toString());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Object remove(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.f35161a.size();
        }

        public AbstractC11367d(ImmutableMap immutableMap) {
            this.f35161a = immutableMap;
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$e */
    public class C11368e extends AbstractC11367d {

        /* renamed from: b */
        public final int f35165b;

        public C11368e(int i11) {
            super(ArrayTable.this.rowKeyToIndex, null);
            this.f35165b = i11;
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: d */
        public String mo40816d() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: e */
        public Object mo40817e(int i11) {
            return ArrayTable.this.m40810at(i11, this.f35165b);
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: f */
        public Object mo40818f(int i11, Object obj) {
            return ArrayTable.this.set(i11, this.f35165b, obj);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$f */
    public class C11369f extends AbstractC11367d {
        public /* synthetic */ C11369f(ArrayTable arrayTable, C11364a c11364a) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: d */
        public String mo40816d() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map mo40817e(int i11) {
            return new C11368e(i11);
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d, java.util.AbstractMap, java.util.Map
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map mo40818f(int i11, Map map) {
            throw new UnsupportedOperationException();
        }

        public C11369f() {
            super(ArrayTable.this.columnKeyToIndex, null);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$g */
    public class C11370g extends AbstractC11367d {

        /* renamed from: b */
        public final int f35168b;

        public C11370g(int i11) {
            super(ArrayTable.this.columnKeyToIndex, null);
            this.f35168b = i11;
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: d */
        public String mo40816d() {
            return "Column";
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: e */
        public Object mo40817e(int i11) {
            return ArrayTable.this.m40810at(this.f35168b, i11);
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: f */
        public Object mo40818f(int i11, Object obj) {
            return ArrayTable.this.set(this.f35168b, i11, obj);
        }
    }

    /* renamed from: com.google.common.collect.ArrayTable$h */
    public class C11371h extends AbstractC11367d {
        public /* synthetic */ C11371h(ArrayTable arrayTable, C11364a c11364a) {
            this();
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: d */
        public String mo40816d() {
            return "Row";
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Map mo40817e(int i11) {
            return new C11370g(i11);
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d, java.util.AbstractMap, java.util.Map
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Map put(Object obj, Map map) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.common.collect.ArrayTable.AbstractC11367d
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Map mo40818f(int i11, Map map) {
            throw new UnsupportedOperationException();
        }

        public C11371h() {
            super(ArrayTable.this.rowKeyToIndex, null);
        }
    }

    private ArrayTable(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        ImmutableList<R> immutableListCopyOf = ImmutableList.copyOf(iterable);
        this.rowList = immutableListCopyOf;
        ImmutableList<C> immutableListCopyOf2 = ImmutableList.copyOf(iterable2);
        this.columnList = immutableListCopyOf2;
        AbstractC11267o.m40603d(immutableListCopyOf.isEmpty() == immutableListCopyOf2.isEmpty());
        this.rowKeyToIndex = Maps.m41214k(immutableListCopyOf);
        this.columnKeyToIndex = Maps.m41214k(immutableListCopyOf2);
        this.array = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableListCopyOf.size(), immutableListCopyOf2.size()));
        eraseAll();
    }

    public static <R, C, V> ArrayTable<R, C, V> create(Iterable<? extends R> iterable, Iterable<? extends C> iterable2) {
        return new ArrayTable<>(iterable, iterable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC11581a1.a getCell(int i11) {
        return new C11365b(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @CheckForNull
    public V getValue(int i11) {
        return m40810at(i11 / this.columnList.size(), i11 % this.columnList.size());
    }

    @CheckForNull
    /* renamed from: at */
    public V m40810at(int i11, int i12) {
        AbstractC11267o.m40613n(i11, this.rowList.size());
        AbstractC11267o.m40613n(i12, this.columnList.size());
        return this.array[i11][i12];
    }

    @Override // com.google.common.collect.AbstractC11601i
    public Iterator<InterfaceC11581a1.a> cellIterator() {
        return new C11364a(size());
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public Set<InterfaceC11581a1.a> cellSet() {
        return super.cellSet();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @DoNotCall
    @Deprecated
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<R, V> column(C c11) {
        AbstractC11267o.m40615p(c11);
        Integer num = this.columnKeyToIndex.get(c11);
        return num == null ? Collections.EMPTY_MAP : new C11368e(num.intValue());
    }

    public ImmutableList<C> columnKeyList() {
        return this.columnList;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<C, Map<R, V>> columnMap() {
        ArrayTable<R, C, V>.C11369f c11369f = this.columnMap;
        if (c11369f != null) {
            return c11369f;
        }
        ArrayTable<R, C, V>.C11369f c11369f2 = new C11369f(this, null);
        this.columnMap = c11369f2;
        return c11369f2;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return containsRow(obj) && containsColumn(obj2);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsColumn(@CheckForNull Object obj) {
        return this.columnKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsRow(@CheckForNull Object obj) {
        return this.rowKeyToIndex.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean containsValue(@CheckForNull Object obj) {
        for (V[] vArr : this.array) {
            for (V v11 : vArr) {
                if (AbstractC11264l.m40589a(obj, v11)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ boolean equals(@CheckForNull Object obj) {
        return super.equals(obj);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V erase(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return set(num.intValue(), num2.intValue(), null);
    }

    public void eraseAll() {
        for (V[] vArr : this.array) {
            Arrays.fill(vArr, (Object) null);
        }
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    public V get(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Integer num = this.rowKeyToIndex.get(obj);
        Integer num2 = this.columnKeyToIndex.get(obj2);
        if (num == null || num2 == null) {
            return null;
        }
        return m40810at(num.intValue(), num2.intValue());
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public boolean isEmpty() {
        return this.rowList.isEmpty() || this.columnList.isEmpty();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(R r11, C c11, @CheckForNull V v11) {
        AbstractC11267o.m40615p(r11);
        AbstractC11267o.m40615p(c11);
        Integer num = this.rowKeyToIndex.get(r11);
        AbstractC11267o.m40611l(num != null, "Row %s not in %s", r11, this.rowList);
        Integer num2 = this.columnKeyToIndex.get(c11);
        AbstractC11267o.m40611l(num2 != null, "Column %s not in %s", c11, this.columnList);
        return set(num.intValue(), num2.intValue(), v11);
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public void putAll(InterfaceC11581a1 interfaceC11581a1) {
        super.putAll(interfaceC11581a1);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    @DoNotCall
    @Deprecated
    @CanIgnoreReturnValue
    public V remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<C, V> row(R r11) {
        AbstractC11267o.m40615p(r11);
        Integer num = this.rowKeyToIndex.get(r11);
        return num == null ? Collections.EMPTY_MAP : new C11370g(num.intValue());
    }

    public ImmutableList<R> rowKeyList() {
        return this.rowList;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public Map<R, Map<C, V>> rowMap() {
        ArrayTable<R, C, V>.C11371h c11371h = this.rowMap;
        if (c11371h != null) {
            return c11371h;
        }
        ArrayTable<R, C, V>.C11371h c11371h2 = new C11371h(this, null);
        this.rowMap = c11371h2;
        return c11371h2;
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public V set(int i11, int i12, @CheckForNull V v11) {
        AbstractC11267o.m40613n(i11, this.rowList.size());
        AbstractC11267o.m40613n(i12, this.columnList.size());
        V[] vArr = this.array[i11];
        V v12 = vArr[i12];
        vArr[i12] = v11;
        return v12;
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public int size() {
        return this.rowList.size() * this.columnList.size();
    }

    @GwtIncompatible
    public V[][] toArray(Class<V> cls) {
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) cls, this.rowList.size(), this.columnList.size()));
        for (int i11 = 0; i11 < this.rowList.size(); i11++) {
            V[] vArr2 = this.array[i11];
            System.arraycopy(vArr2, 0, vArr[i11], 0, vArr2.length);
        }
        return vArr;
    }

    @Override // com.google.common.collect.AbstractC11601i
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // com.google.common.collect.AbstractC11601i, com.google.common.collect.InterfaceC11581a1
    public Collection<V> values() {
        return super.values();
    }

    @Override // com.google.common.collect.AbstractC11601i
    public Iterator<V> valuesIterator() {
        return new C11366c(size());
    }

    public static <R, C, V> ArrayTable<R, C, V> create(InterfaceC11581a1 interfaceC11581a1) {
        return interfaceC11581a1 instanceof ArrayTable ? new ArrayTable<>((ArrayTable) interfaceC11581a1) : new ArrayTable<>(interfaceC11581a1);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableSet<C> columnKeySet() {
        return this.columnKeyToIndex.keySet();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public ImmutableSet<R> rowKeySet() {
        return this.rowKeyToIndex.keySet();
    }

    private ArrayTable(InterfaceC11581a1 interfaceC11581a1) {
        this(interfaceC11581a1.rowKeySet(), interfaceC11581a1.columnKeySet());
        putAll(interfaceC11581a1);
    }

    private ArrayTable(ArrayTable<R, C, V> arrayTable) {
        ImmutableList<R> immutableList = arrayTable.rowList;
        this.rowList = immutableList;
        ImmutableList<C> immutableList2 = arrayTable.columnList;
        this.columnList = immutableList2;
        this.rowKeyToIndex = arrayTable.rowKeyToIndex;
        this.columnKeyToIndex = arrayTable.columnKeyToIndex;
        V[][] vArr = (V[][]) ((Object[][]) Array.newInstance((Class<?>) Object.class, immutableList.size(), immutableList2.size()));
        this.array = vArr;
        for (int i11 = 0; i11 < this.rowList.size(); i11++) {
            V[] vArr2 = arrayTable.array[i11];
            System.arraycopy(vArr2, 0, vArr[i11], 0, vArr2.length);
        }
    }
}
