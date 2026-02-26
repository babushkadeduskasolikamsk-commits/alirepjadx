package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.Iterator;

/* renamed from: com.google.common.collect.c1 */
/* loaded from: classes5.dex */
public abstract class AbstractC11587c1 implements Iterator {

    /* renamed from: a */
    public final Iterator f35536a;

    public AbstractC11587c1(Iterator it) {
        this.f35536a = (Iterator) AbstractC11267o.m40615p(it);
    }

    /* renamed from: a */
    public abstract Object mo41086a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35536a.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo41086a(this.f35536a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f35536a.remove();
    }
}
