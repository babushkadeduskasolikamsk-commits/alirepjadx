package uy;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: uy.h */
/* loaded from: classes.dex */
public final class C22304h {

    /* renamed from: a */
    public final String f66343a;

    /* renamed from: b */
    public final String f66344b;

    public C22304h(String str, String str2) {
        this.f66343a = str;
        this.f66344b = str2;
    }

    /* renamed from: a */
    public final String m71186a() {
        return this.f66344b;
    }

    /* renamed from: b */
    public final String m71187b() {
        return this.f66343a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22304h)) {
            return false;
        }
        C22304h c22304h = (C22304h) obj;
        return Intrinsics.areEqual(this.f66343a, c22304h.f66343a) && Intrinsics.areEqual(this.f66344b, c22304h.f66344b);
    }

    public int hashCode() {
        String str = this.f66343a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f66344b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "FusionSemantics(uniqueId=" + this.f66343a + ", contentDescription=" + this.f66344b + ")";
    }
}
