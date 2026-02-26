package com.google.common.collect;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.e0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11592e0 extends AbstractC11635z implements InterfaceC11581a1 {
    public Set cellSet() {
        return delegate().cellSet();
    }

    public Map column(Object obj) {
        return delegate().column(obj);
    }

    public Set columnKeySet() {
        return delegate().columnKeySet();
    }

    public Map columnMap() {
        return delegate().columnMap();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean contains(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return delegate().contains(obj, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsColumn(@CheckForNull Object obj) {
        return delegate().containsColumn(obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsRow(@CheckForNull Object obj) {
        return delegate().containsRow(obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean containsValue(@CheckForNull Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public abstract InterfaceC11581a1 delegate();

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    @CheckForNull
    public Object get(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return delegate().get(obj, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Map row(Object obj) {
        return delegate().row(obj);
    }

    public Set rowKeySet() {
        return delegate().rowKeySet();
    }

    public Map rowMap() {
        return delegate().rowMap();
    }

    @Override // com.google.common.collect.InterfaceC11581a1
    public int size() {
        return delegate().size();
    }

    public Collection values() {
        return delegate().values();
    }
}
