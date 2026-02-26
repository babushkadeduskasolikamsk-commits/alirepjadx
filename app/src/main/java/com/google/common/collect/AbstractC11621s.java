package com.google.common.collect;

import com.google.common.base.AbstractC11264l;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.s */
/* loaded from: classes5.dex */
public abstract class AbstractC11621s extends AbstractC11635z implements Collection {
    @CanIgnoreReturnValue
    public boolean add(@ParametricNullness Object obj) {
        return delegate().add(obj);
    }

    @CanIgnoreReturnValue
    public boolean addAll(Collection<Object> collection) {
        return delegate().addAll(collection);
    }

    public void clear() {
        delegate().clear();
    }

    public boolean contains(@CheckForNull Object obj) {
        return delegate().contains(obj);
    }

    public boolean containsAll(Collection<?> collection) {
        return delegate().containsAll(collection);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public abstract Collection delegate();

    @Override // java.util.Collection
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Iterator<Object> iterator() {
        return delegate().iterator();
    }

    @CanIgnoreReturnValue
    public boolean remove(@CheckForNull Object obj) {
        return delegate().remove(obj);
    }

    @CanIgnoreReturnValue
    public boolean removeAll(Collection<?> collection) {
        return delegate().removeAll(collection);
    }

    @CanIgnoreReturnValue
    public boolean retainAll(Collection<?> collection) {
        return delegate().retainAll(collection);
    }

    @Override // java.util.Collection
    public int size() {
        return delegate().size();
    }

    public boolean standardAddAll(Collection<Object> collection) {
        return Iterators.m41062a(this, collection.iterator());
    }

    public void standardClear() {
        Iterators.m41065d(iterator());
    }

    public boolean standardContains(@CheckForNull Object obj) {
        return Iterators.m41067f(iterator(), obj);
    }

    public boolean standardContainsAll(Collection<?> collection) {
        return AbstractC11611n.m41495a(this, collection);
    }

    public boolean standardIsEmpty() {
        return !iterator().hasNext();
    }

    public boolean standardRemove(@CheckForNull Object obj) {
        Iterator<Object> it = iterator();
        while (it.hasNext()) {
            if (AbstractC11264l.m40589a(it.next(), obj)) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        return Iterators.m41079r(iterator(), collection);
    }

    public boolean standardRetainAll(Collection<?> collection) {
        return Iterators.m41080s(iterator(), collection);
    }

    public Object[] standardToArray() {
        return toArray(new Object[size()]);
    }

    public String standardToString() {
        return AbstractC11611n.m41499e(this);
    }

    public Object[] toArray() {
        return delegate().toArray();
    }

    @CanIgnoreReturnValue
    public <T> T[] toArray(T[] tArr) {
        return (T[]) delegate().toArray(tArr);
    }

    public <T> T[] standardToArray(T[] tArr) {
        return (T[]) AbstractC11608l0.m41457g(this, tArr);
    }
}
