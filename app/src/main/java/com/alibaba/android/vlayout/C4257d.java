package com.alibaba.android.vlayout;

import p315j$.util.Objects;

/* renamed from: com.alibaba.android.vlayout.d */
/* loaded from: classes4.dex */
public final class C4257d {

    /* renamed from: a */
    public final Comparable f14479a;

    /* renamed from: b */
    public final Comparable f14480b;

    public C4257d(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            throw new IllegalArgumentException("lower must not be null");
        }
        if (comparable2 == null) {
            throw new IllegalArgumentException("upper must not be null");
        }
        this.f14479a = comparable;
        this.f14480b = comparable2;
        if (comparable.compareTo(comparable2) > 0) {
            throw new IllegalArgumentException("lower must be less than or equal to upper");
        }
    }

    /* renamed from: c */
    public static C4257d m17959c(Comparable comparable, Comparable comparable2) {
        return new C4257d(comparable, comparable2);
    }

    /* renamed from: a */
    public boolean m17960a(C4257d c4257d) {
        if (c4257d != null) {
            return (c4257d.f14479a.compareTo(this.f14479a) >= 0) && (c4257d.f14480b.compareTo(this.f14480b) <= 0);
        }
        throw new IllegalArgumentException("value must not be null");
    }

    /* renamed from: b */
    public boolean m17961b(Comparable comparable) {
        if (comparable != null) {
            return (comparable.compareTo(this.f14479a) >= 0) && (comparable.compareTo(this.f14480b) <= 0);
        }
        throw new IllegalArgumentException("value must not be null");
    }

    /* renamed from: d */
    public Comparable m17962d() {
        return this.f14479a;
    }

    /* renamed from: e */
    public Comparable m17963e() {
        return this.f14480b;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4257d) {
            C4257d c4257d = (C4257d) obj;
            if (this.f14479a.equals(c4257d.f14479a) && this.f14480b.equals(c4257d.f14480b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f14479a, this.f14480b);
    }

    public String toString() {
        return String.format("[%s, %s]", this.f14479a, this.f14480b);
    }
}
