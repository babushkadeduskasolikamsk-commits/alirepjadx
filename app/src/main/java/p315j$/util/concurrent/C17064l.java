package p315j$.util.concurrent;

import java.util.Map;
import p315j$.com.android.tools.p316r8.AbstractC16906a;

/* renamed from: j$.util.concurrent.l */
/* loaded from: classes2.dex */
public class C17064l implements Map.Entry {

    /* renamed from: a */
    public final int f49809a;

    /* renamed from: b */
    public final Object f49810b;

    /* renamed from: c */
    public volatile Object f49811c;

    /* renamed from: d */
    public volatile C17064l f49812d;

    public C17064l(int i11, Object obj, Object obj2) {
        this.f49809a = i11;
        this.f49810b = obj;
        this.f49811c = obj2;
    }

    public C17064l(int i11, Object obj, Object obj2, C17064l c17064l) {
        this(i11, obj, obj2);
        this.f49812d = c17064l;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f49810b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f49811c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f49810b.hashCode() ^ this.f49811c.hashCode();
    }

    public final String toString() {
        return AbstractC16906a.m55941X(this.f49810b, this.f49811c);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        Map.Entry entry;
        Object key;
        Object value;
        if (!(obj instanceof Map.Entry) || (key = (entry = (Map.Entry) obj).getKey()) == null || (value = entry.getValue()) == null) {
            return false;
        }
        Object obj2 = this.f49810b;
        if (key != obj2 && !key.equals(obj2)) {
            return false;
        }
        Object obj3 = this.f49811c;
        return value == obj3 || value.equals(obj3);
    }

    /* renamed from: a */
    public C17064l mo56308a(Object obj, int i11) {
        Object obj2;
        C17064l c17064l = this;
        do {
            if (c17064l.f49809a == i11 && ((obj2 = c17064l.f49810b) == obj || (obj2 != null && obj.equals(obj2)))) {
                return c17064l;
            }
            c17064l = c17064l.f49812d;
        } while (c17064l != null);
        return null;
    }
}
