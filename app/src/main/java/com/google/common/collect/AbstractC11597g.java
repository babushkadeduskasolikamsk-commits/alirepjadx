package com.google.common.collect;

import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.g */
/* loaded from: classes5.dex */
public abstract class AbstractC11597g extends AbstractC11593e1 {

    /* renamed from: a */
    public Object f35540a;

    public AbstractC11597g(Object obj) {
        this.f35540a = obj;
    }

    /* renamed from: a */
    public abstract Object mo40734a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f35540a != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.f35540a;
        if (obj == null) {
            throw new NoSuchElementException();
        }
        this.f35540a = mo40734a(obj);
        return obj;
    }
}
