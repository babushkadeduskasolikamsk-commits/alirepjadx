package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* renamed from: com.google.common.collect.b0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11583b0 extends AbstractC11621s implements Set {
    @Override // com.google.common.collect.AbstractC11621s, com.google.common.collect.AbstractC11635z
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(@CheckForNull Object obj) {
        return Sets.m41285a(this, obj);
    }

    public int standardHashCode() {
        return Sets.m41286b(this);
    }

    @Override // com.google.common.collect.AbstractC11621s
    public boolean standardRemoveAll(Collection<?> collection) {
        return Sets.m41290f(this, (Collection) AbstractC11267o.m40615p(collection));
    }
}
