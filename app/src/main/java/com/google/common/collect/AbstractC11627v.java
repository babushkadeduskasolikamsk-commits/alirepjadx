package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.AbstractC11264l;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.v */
/* loaded from: classes5.dex */
public abstract class AbstractC11627v extends AbstractC11635z implements Map {
    public void clear() {
        delegate().clear();
    }

    @Override // java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(@CheckForNull Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public abstract Map delegate();

    public Set<Map.Entry<Object, Object>> entrySet() {
        return delegate().entrySet();
    }

    @Override // java.util.Map
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        return delegate().get(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public Object put(@ParametricNullness Object obj, @ParametricNullness Object obj2) {
        return delegate().put(obj, obj2);
    }

    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    @CanIgnoreReturnValue
    @CheckForNull
    public Object remove(@CheckForNull Object obj) {
        return delegate().remove(obj);
    }

    @Override // java.util.Map
    public int size() {
        return delegate().size();
    }

    public void standardClear() {
        Iterators.m41065d(entrySet().iterator());
    }

    @Beta
    public boolean standardContainsKey(@CheckForNull Object obj) {
        return Maps.m41210g(this, obj);
    }

    public boolean standardContainsValue(@CheckForNull Object obj) {
        return Maps.m41211h(this, obj);
    }

    public boolean standardEquals(@CheckForNull Object obj) {
        return Maps.m41212i(this, obj);
    }

    public int standardHashCode() {
        return Sets.m41286b(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        Maps.m41223t(this, map);
    }

    @Beta
    @CheckForNull
    public Object standardRemove(@CheckForNull Object obj) {
        Iterator<Map.Entry<Object, Object>> it = entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Object, Object> next = it.next();
            if (AbstractC11264l.m40589a(next.getKey(), obj)) {
                Object value = next.getValue();
                it.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return Maps.m41228y(this);
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
