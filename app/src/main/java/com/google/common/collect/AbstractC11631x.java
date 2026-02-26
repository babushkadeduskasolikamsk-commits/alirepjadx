package com.google.common.collect;

import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.x */
/* loaded from: classes5.dex */
public abstract class AbstractC11631x extends AbstractC11635z implements InterfaceC11602i0 {
    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        return delegate().containsEntry(obj, obj2);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsKey(@CheckForNull Object obj) {
        return delegate().containsKey(obj);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean containsValue(@CheckForNull Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.AbstractC11635z
    public abstract InterfaceC11602i0 delegate();

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public int hashCode() {
        return delegate().hashCode();
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    @Override // com.google.common.collect.InterfaceC11602i0
    public int size() {
        return delegate().size();
    }
}
