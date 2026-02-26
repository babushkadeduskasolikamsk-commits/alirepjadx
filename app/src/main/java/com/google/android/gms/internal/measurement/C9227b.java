package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.b */
/* loaded from: classes5.dex */
public final class C9227b {

    /* renamed from: d */
    public static final ImmutableSet f28938d = ImmutableSet.m40968of("_syn", "_err", "_el");

    /* renamed from: a */
    public String f28939a;

    /* renamed from: b */
    public final long f28940b;

    /* renamed from: c */
    public final Map f28941c;

    public C9227b(String str, long j11, Map map) {
        this.f28939a = str;
        this.f28940b = j11;
        HashMap map2 = new HashMap();
        this.f28941c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    /* renamed from: h */
    public static Object m34730h(String str, Object obj, Object obj2) {
        if (f28938d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else if (!(obj instanceof Double)) {
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    /* renamed from: a */
    public final long m34731a() {
        return this.f28940b;
    }

    /* renamed from: b */
    public final String m34732b() {
        return this.f28939a;
    }

    /* renamed from: c */
    public final void m34733c(String str) {
        this.f28939a = str;
    }

    /* renamed from: d */
    public final void m34734d(String str, Object obj) {
        if (obj == null) {
            this.f28941c.remove(str);
        } else {
            Map map = this.f28941c;
            map.put(str, m34730h(str, map.get(str), obj));
        }
    }

    /* renamed from: e */
    public final Object m34735e(String str) {
        Map map = this.f28941c;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9227b)) {
            return false;
        }
        C9227b c9227b = (C9227b) obj;
        if (this.f28940b == c9227b.f28940b && this.f28939a.equals(c9227b.f28939a)) {
            return this.f28941c.equals(c9227b.f28941c);
        }
        return false;
    }

    /* renamed from: f */
    public final Map m34736f() {
        return this.f28941c;
    }

    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public final C9227b clone() {
        return new C9227b(this.f28939a, this.f28940b, new HashMap(this.f28941c));
    }

    public final int hashCode() {
        int iHashCode = this.f28939a.hashCode() * 31;
        long j11 = this.f28940b;
        return ((iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f28941c.hashCode();
    }

    public final String toString() {
        String str = this.f28939a;
        String string = this.f28941c.toString();
        int length = String.valueOf(str).length();
        long j11 = this.f28940b;
        StringBuilder sb2 = new StringBuilder(length + 25 + String.valueOf(j11).length() + 9 + string.length() + 1);
        sb2.append("Event{name='");
        sb2.append(str);
        sb2.append("', timestamp=");
        sb2.append(j11);
        sb2.append(", params=");
        sb2.append(string);
        sb2.append("}");
        return sb2.toString();
    }
}
