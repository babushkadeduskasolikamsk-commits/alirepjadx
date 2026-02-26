package p315j$.util.concurrent;

import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.concurrent.k */
/* loaded from: classes2.dex */
public final class C17063k implements Map.Entry {

    /* renamed from: a */
    public final Object f49806a;

    /* renamed from: b */
    public Object f49807b;

    /* renamed from: c */
    public final ConcurrentHashMap f49808c;

    public C17063k(Object obj, Object obj2, ConcurrentHashMap concurrentHashMap) {
        this.f49806a = obj;
        this.f49807b = obj2;
        this.f49808c = concurrentHashMap;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f49806a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f49807b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f49806a.hashCode() ^ this.f49807b.hashCode();
    }

    public final String toString() {
        return AbstractC16906a.m55941X(this.f49806a, this.f49807b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f49806a;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f49807b;
        return value == obj3 || value.equals(obj3);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        obj.getClass();
        Object obj2 = this.f49807b;
        this.f49807b = obj;
        this.f49808c.put(this.f49806a, obj);
        return obj2;
    }
}
