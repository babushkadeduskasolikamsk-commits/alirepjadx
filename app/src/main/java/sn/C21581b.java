package sn;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: sn.b */
/* loaded from: classes4.dex */
public final class C21581b {

    /* renamed from: a */
    public final String f63922a;

    /* renamed from: b */
    public final String f63923b;

    public C21581b(String str, String str2) {
        this.f63922a = str;
        this.f63923b = str2;
    }

    /* renamed from: a */
    public final String m69222a() {
        return this.f63922a;
    }

    /* renamed from: b */
    public final String m69223b() {
        return this.f63923b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21581b)) {
            return false;
        }
        C21581b c21581b = (C21581b) obj;
        return Intrinsics.areEqual(this.f63922a, c21581b.f63922a) && Intrinsics.areEqual(this.f63923b, c21581b.f63923b);
    }

    public int hashCode() {
        String str = this.f63922a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f63923b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "StaticParams(q=" + this.f63922a + ", searchVariant=" + this.f63923b + ")";
    }
}
