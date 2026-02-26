package com.google.common.collect;

import java.util.Iterator;

/* renamed from: com.google.common.collect.u */
/* loaded from: classes5.dex */
public abstract class AbstractC11625u extends AbstractC11635z implements Iterator {
    /* renamed from: b */
    public abstract Iterator mo40834b();

    @Override // java.util.Iterator
    public boolean hasNext() {
        return mo40834b().hasNext();
    }

    public Object next() {
        return mo40834b().next();
    }
}
