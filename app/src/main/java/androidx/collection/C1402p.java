package androidx.collection;

import java.util.Map;
import kotlin.jvm.internal.markers.KMappedMarker;

/* renamed from: androidx.collection.p */
/* loaded from: classes3.dex */
public final class C1402p implements Map.Entry, KMappedMarker {

    /* renamed from: a */
    public final Object f4838a;

    /* renamed from: b */
    public final Object f4839b;

    public C1402p(Object obj, Object obj2) {
        this.f4838a = obj;
        this.f4839b = obj2;
    }

    @Override // java.util.Map.Entry
    public Object getKey() {
        return this.f4838a;
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        return this.f4839b;
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
