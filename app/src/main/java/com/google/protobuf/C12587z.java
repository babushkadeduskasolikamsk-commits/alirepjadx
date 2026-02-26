package com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.protobuf.z */
/* loaded from: classes5.dex */
public class C12587z implements Iterator {

    /* renamed from: a */
    public Iterator f37738a;

    public C12587z(Iterator it) {
        this.f37738a = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f37738a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f37738a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f37738a.remove();
    }
}
