package androidx.datastore.preferences.protobuf;

import java.util.Iterator;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.z */
/* loaded from: classes3.dex */
public class C1939z implements Iterator {

    /* renamed from: a */
    public Iterator f6908a;

    public C1939z(Iterator it) {
        this.f6908a = it;
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Map.Entry next() {
        Map.Entry entry = (Map.Entry) this.f6908a.next();
        entry.getValue();
        return entry;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6908a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f6908a.remove();
    }
}
