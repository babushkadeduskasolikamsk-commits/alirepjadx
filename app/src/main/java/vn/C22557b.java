package vn;

import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: vn.b */
/* loaded from: classes4.dex */
public final class C22557b implements Comparable {

    /* renamed from: a */
    public final String f67093a;

    /* renamed from: b */
    public final String f67094b;

    /* renamed from: c */
    public final long f67095c;

    public C22557b(String key, String str, long j11) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f67093a = key;
        this.f67094b = str;
        this.f67095c = j11;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C22557b other) {
        Intrinsics.checkNotNullParameter(other, "other");
        long j11 = this.f67095c;
        long j12 = other.f67095c;
        if (j11 > j12) {
            return 1;
        }
        return j11 < j12 ? -1 : 0;
    }

    /* renamed from: b */
    public final String m71914b() {
        return this.f67093a;
    }

    /* renamed from: c */
    public final String m71915c() {
        return this.f67094b;
    }

    /* renamed from: e */
    public final String m71916e() {
        return this.f67093a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22557b)) {
            return false;
        }
        C22557b c22557b = (C22557b) obj;
        return Intrinsics.areEqual(this.f67093a, c22557b.f67093a) && Intrinsics.areEqual(this.f67094b, c22557b.f67094b) && this.f67095c == c22557b.f67095c;
    }

    public int hashCode() {
        int iHashCode = this.f67093a.hashCode() * 31;
        String str = this.f67094b;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + AbstractC0051k.m126a(this.f67095c);
    }

    /* renamed from: i */
    public final String m71917i() {
        return this.f67094b;
    }

    public String toString() {
        return "CacheObject(key=" + this.f67093a + ", value=" + this.f67094b + ", cacheTime=" + this.f67095c + ")";
    }
}
