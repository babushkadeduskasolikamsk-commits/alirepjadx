package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.AbstractC11264l;
import com.google.common.base.AbstractC11267o;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.RetainedWith;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@GwtCompatible
@ElementTypesAreNonnullByDefault
/* loaded from: classes5.dex */
abstract class AbstractBiMap<K, V> extends AbstractC11627v implements InterfaceC11605k, Serializable {

    @GwtIncompatible
    private static final long serialVersionUID = 0;
    private transient Map<K, V> delegate;

    @CheckForNull
    private transient Set<Map.Entry<K, V>> entrySet;

    @RetainedWith
    transient AbstractBiMap<V, K> inverse;

    @CheckForNull
    private transient Set<K> keySet;

    @CheckForNull
    private transient Set<V> valueSet;

    public static class Inverse<K, V> extends AbstractBiMap<K, V> {

        @GwtIncompatible
        private static final long serialVersionUID = 0;

        public Inverse(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
            super(map, abstractBiMap, null);
        }

        @GwtIncompatible
        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            setInverse((AbstractBiMap) objectInputStream.readObject());
        }

        @GwtIncompatible
        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            objectOutputStream.writeObject(inverse());
        }

        @Override // com.google.common.collect.AbstractBiMap
        @ParametricNullness
        public K checkKey(@ParametricNullness K k11) {
            return this.inverse.checkValue(k11);
        }

        @Override // com.google.common.collect.AbstractBiMap
        @ParametricNullness
        public V checkValue(@ParametricNullness V v11) {
            return this.inverse.checkKey(v11);
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.AbstractC11635z
        public /* bridge */ /* synthetic */ Object delegate() {
            return super.delegate();
        }

        @GwtIncompatible
        public Object readResolve() {
            return inverse().inverse();
        }

        @Override // com.google.common.collect.AbstractBiMap, com.google.common.collect.AbstractC11627v, java.util.Map
        public /* bridge */ /* synthetic */ Collection values() {
            return super.values();
        }
    }

    /* renamed from: com.google.common.collect.AbstractBiMap$a */
    public class C11340a implements Iterator {

        /* renamed from: a */
        public Map.Entry f35103a;

        /* renamed from: b */
        public final /* synthetic */ Iterator f35104b;

        public C11340a(Iterator it) {
            this.f35104b = it;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry next() {
            Map.Entry entry = (Map.Entry) this.f35104b.next();
            this.f35103a = entry;
            return new C11341b(entry);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f35104b.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            Map.Entry entry = this.f35103a;
            if (entry == null) {
                throw new IllegalStateException("no calls to next() since the last call to remove()");
            }
            Object value = entry.getValue();
            this.f35104b.remove();
            AbstractBiMap.this.removeFromInverseMap(value);
            this.f35103a = null;
        }
    }

    /* renamed from: com.google.common.collect.AbstractBiMap$b */
    public class C11341b extends AbstractC11629w {

        /* renamed from: a */
        public final Map.Entry f35106a;

        public C11341b(Map.Entry entry) {
            this.f35106a = entry;
        }

        @Override // com.google.common.collect.AbstractC11635z
        /* renamed from: b */
        public Map.Entry delegate() {
            return this.f35106a;
        }

        @Override // com.google.common.collect.AbstractC11629w, java.util.Map.Entry
        public Object setValue(Object obj) {
            AbstractBiMap.this.checkValue(obj);
            AbstractC11267o.m40621v(AbstractBiMap.this.entrySet().contains(this), "entry no longer in map");
            if (AbstractC11264l.m40589a(obj, getValue())) {
                return obj;
            }
            AbstractC11267o.m40610k(!AbstractBiMap.this.containsValue(obj), "value already present: %s", obj);
            Object value = this.f35106a.setValue(obj);
            AbstractC11267o.m40621v(AbstractC11264l.m40589a(obj, AbstractBiMap.this.get(getKey())), "entry no longer in map");
            AbstractBiMap.this.updateInverseMap(getKey(), true, value, obj);
            return value;
        }
    }

    /* renamed from: com.google.common.collect.AbstractBiMap$c */
    public class C11342c extends AbstractC11583b0 {

        /* renamed from: a */
        public final Set f35108a;

        public C11342c() {
            this.f35108a = AbstractBiMap.this.delegate.entrySet();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return Maps.m41209f(delegate(), obj);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean containsAll(Collection collection) {
            return standardContainsAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return AbstractBiMap.this.entrySetIterator();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!this.f35108a.contains(obj) || !(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            ((AbstractBiMap) AbstractBiMap.this.inverse).delegate.remove(entry.getValue());
            this.f35108a.remove(entry);
            return true;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return standardRetainAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        public /* synthetic */ C11342c(AbstractBiMap abstractBiMap, C11340a c11340a) {
            this();
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set delegate() {
            return this.f35108a;
        }
    }

    /* renamed from: com.google.common.collect.AbstractBiMap$d */
    public class C11343d extends AbstractC11583b0 {
        public C11343d() {
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public void clear() {
            AbstractBiMap.this.clear();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m41216m(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!contains(obj)) {
                return false;
            }
            AbstractBiMap.this.removeFromBothMaps(obj);
            return true;
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean removeAll(Collection collection) {
            return standardRemoveAll(collection);
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public boolean retainAll(Collection collection) {
            return standardRetainAll(collection);
        }

        public /* synthetic */ C11343d(AbstractBiMap abstractBiMap, C11340a c11340a) {
            this();
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set delegate() {
            return AbstractBiMap.this.delegate.keySet();
        }
    }

    /* renamed from: com.google.common.collect.AbstractBiMap$e */
    public class C11344e extends AbstractC11583b0 {

        /* renamed from: a */
        public final Set f35111a;

        public C11344e() {
            this.f35111a = AbstractBiMap.this.inverse.keySet();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            return Maps.m41201K(AbstractBiMap.this.entrySet().iterator());
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray() {
            return standardToArray();
        }

        @Override // com.google.common.collect.AbstractC11635z
        public String toString() {
            return standardToString();
        }

        @Override // com.google.common.collect.AbstractC11621s, java.util.Collection, java.util.Set
        public Object[] toArray(Object[] objArr) {
            return standardToArray(objArr);
        }

        public /* synthetic */ C11344e(AbstractBiMap abstractBiMap, C11340a c11340a) {
            this();
        }

        @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
        public Set delegate() {
            return this.f35111a;
        }
    }

    public /* synthetic */ AbstractBiMap(Map map, AbstractBiMap abstractBiMap, C11340a c11340a) {
        this(map, abstractBiMap);
    }

    @CheckForNull
    private V putInBothMaps(@ParametricNullness K k11, @ParametricNullness V v11, boolean z11) {
        checkKey(k11);
        checkValue(v11);
        boolean zContainsKey = containsKey(k11);
        if (zContainsKey && AbstractC11264l.m40589a(v11, get(k11))) {
            return v11;
        }
        if (z11) {
            inverse().remove(v11);
        } else {
            AbstractC11267o.m40610k(!containsValue(v11), "value already present: %s", v11);
        }
        V vPut = this.delegate.put(k11, v11);
        updateInverseMap(k11, zContainsKey, vPut, v11);
        return vPut;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @ParametricNullness
    @CanIgnoreReturnValue
    public V removeFromBothMaps(@CheckForNull Object obj) {
        V v11 = (V) AbstractC11606k0.m41447a(this.delegate.remove(obj));
        removeFromInverseMap(v11);
        return v11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFromInverseMap(@ParametricNullness V v11) {
        this.inverse.delegate.remove(v11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void updateInverseMap(@ParametricNullness K k11, boolean z11, @CheckForNull V v11, @ParametricNullness V v12) {
        if (z11) {
            removeFromInverseMap(AbstractC11606k0.m41447a(v11));
        }
        this.inverse.delegate.put(v12, k11);
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    public K checkKey(@ParametricNullness K k11) {
        return k11;
    }

    @ParametricNullness
    @CanIgnoreReturnValue
    public V checkValue(@ParametricNullness V v11) {
        return v11;
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public void clear() {
        this.delegate.clear();
        this.inverse.delegate.clear();
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        return this.inverse.containsKey(obj);
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        C11342c c11342c = new C11342c(this, null);
        this.entrySet = c11342c;
        return c11342c;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        return new C11340a(this.delegate.entrySet().iterator());
    }

    @Override // com.google.common.collect.InterfaceC11605k
    @CanIgnoreReturnValue
    @CheckForNull
    public V forcePut(@ParametricNullness K k11, @ParametricNullness V v11) {
        return putInBothMaps(k11, v11, true);
    }

    @Override // com.google.common.collect.InterfaceC11605k
    public InterfaceC11605k inverse() {
        return this.inverse;
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        C11343d c11343d = new C11343d(this, null);
        this.keySet = c11343d;
        return c11343d;
    }

    public AbstractBiMap<V, K> makeInverse(Map<V, K> map) {
        return new Inverse(map, this);
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V put(@ParametricNullness K k11, @ParametricNullness V v11) {
        return putInBothMaps(k11, v11, false);
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    @CanIgnoreReturnValue
    @CheckForNull
    public V remove(@CheckForNull Object obj) {
        if (containsKey(obj)) {
            return removeFromBothMaps(obj);
        }
        return null;
    }

    public void setDelegates(Map<K, V> map, Map<V, K> map2) {
        AbstractC11267o.m40620u(this.delegate == null);
        AbstractC11267o.m40620u(this.inverse == null);
        AbstractC11267o.m40603d(map.isEmpty());
        AbstractC11267o.m40603d(map2.isEmpty());
        AbstractC11267o.m40603d(map != map2);
        this.delegate = map;
        this.inverse = makeInverse(map2);
    }

    public void setInverse(AbstractBiMap<V, K> abstractBiMap) {
        this.inverse = abstractBiMap;
    }

    public AbstractBiMap(Map<K, V> map, Map<V, K> map2) {
        setDelegates(map, map2);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public Map<K, V> delegate() {
        return this.delegate;
    }

    @Override // com.google.common.collect.AbstractC11627v, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        C11344e c11344e = new C11344e(this, null);
        this.valueSet = c11344e;
        return c11344e;
    }

    private AbstractBiMap(Map<K, V> map, AbstractBiMap<V, K> abstractBiMap) {
        this.delegate = map;
        this.inverse = abstractBiMap;
    }
}
