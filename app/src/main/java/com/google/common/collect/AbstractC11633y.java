package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.base.AbstractC11264l;
import com.google.common.collect.InterfaceC11604j0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.y */
/* loaded from: classes5.dex */
public abstract class AbstractC11633y extends AbstractC11621s implements InterfaceC11604j0 {
    public int add(Object obj, int i11) {
        return delegate().add(obj, i11);
    }

    @Override // com.google.common.collect.InterfaceC11604j0
    public int count(@CheckForNull Object obj) {
        return delegate().count(obj);
    }

    @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
    public abstract InterfaceC11604j0 delegate();

    public abstract Set entrySet();

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, com.google.common.collect.InterfaceC11604j0
    public int hashCode() {
        return delegate().hashCode();
    }

    public int remove(Object obj, int i11) {
        return delegate().remove(obj, i11);
    }

    public int setCount(Object obj, int i11) {
        return delegate().setCount(obj, i11);
    }

    public boolean standardAdd(@ParametricNullness Object obj) {
        add(obj, 1);
        return true;
    }

    @Override // com.google.common.collect.AbstractC11621s
    @Beta
    public boolean standardAddAll(Collection<Object> collection) {
        return Multisets.m41261c(this, collection);
    }

    @Override // com.google.common.collect.AbstractC11621s
    public void standardClear() {
        Iterators.m41065d(entrySet().iterator());
    }

    @Override // com.google.common.collect.AbstractC11621s
    public boolean standardContains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Beta
    public int standardCount(@CheckForNull Object obj) {
        for (InterfaceC11604j0.a aVar : entrySet()) {
            if (AbstractC11264l.m40589a(aVar.getElement(), obj)) {
                return aVar.getCount();
            }
        }
        return 0;
    }

    public boolean standardEquals(@CheckForNull Object obj) {
        return Multisets.m41264f(this, obj);
    }

    public int standardHashCode() {
        return entrySet().hashCode();
    }

    public Iterator<Object> standardIterator() {
        return Multisets.m41267i(this);
    }

    @Override // com.google.common.collect.AbstractC11621s
    public boolean standardRemove(@CheckForNull Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // com.google.common.collect.AbstractC11621s
    public boolean standardRemoveAll(Collection<?> collection) {
        return Multisets.m41269k(this, collection);
    }

    @Override // com.google.common.collect.AbstractC11621s
    public boolean standardRetainAll(Collection<?> collection) {
        return Multisets.m41270l(this, collection);
    }

    public int standardSetCount(@ParametricNullness Object obj, int i11) {
        return Multisets.m41271m(this, obj, i11);
    }

    public int standardSize() {
        return Multisets.m41268j(this);
    }

    @Override // com.google.common.collect.AbstractC11621s
    public String standardToString() {
        return entrySet().toString();
    }

    public boolean setCount(Object obj, int i11, int i12) {
        return delegate().setCount(obj, i11, i12);
    }

    public boolean standardSetCount(@ParametricNullness Object obj, int i11, int i12) {
        return Multisets.m41272n(this, obj, i11, i12);
    }
}
