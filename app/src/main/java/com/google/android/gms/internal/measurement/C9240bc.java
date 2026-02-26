package com.google.android.gms.internal.measurement;

import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.bc */
/* loaded from: classes5.dex */
public final class C9240bc implements Map.Entry, Comparable {

    /* renamed from: a */
    public final Comparable f28949a;

    /* renamed from: b */
    public Object f28950b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC9291ec f28951c;

    public C9240bc(AbstractC9291ec abstractC9291ec, Comparable comparable, Object obj) {
        Objects.requireNonNull(abstractC9291ec);
        this.f28951c = abstractC9291ec;
        this.f28949a = comparable;
        this.f28950b = obj;
    }

    /* renamed from: b */
    public static final boolean m34787b(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: a */
    public final Comparable m34788a() {
        return this.f28949a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f28949a.compareTo(((C9240bc) obj).f28949a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m34787b(this.f28949a, entry.getKey()) && m34787b(this.f28950b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f28949a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f28950b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f28949a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f28950b;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f28951c.m34902h();
        Object obj2 = this.f28950b;
        this.f28950b = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f28949a);
        String strValueOf2 = String.valueOf(this.f28950b);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb2.append(strValueOf);
        sb2.append("=");
        sb2.append(strValueOf2);
        return sb2.toString();
    }
}
