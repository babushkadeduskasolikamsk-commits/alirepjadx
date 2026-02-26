package q80;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: q80.a */
/* loaded from: classes4.dex */
public final class C20401a {

    /* renamed from: a */
    public final String f60069a;

    /* renamed from: b */
    public final int f60070b;

    /* renamed from: c */
    public final int f60071c;

    public C20401a(String packageName, int i11, int i12) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.f60069a = packageName;
        this.f60070b = i11;
        this.f60071c = i12;
    }

    /* renamed from: a */
    public final String m65309a() {
        return this.f60069a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20401a)) {
            return false;
        }
        C20401a c20401a = (C20401a) obj;
        return Intrinsics.areEqual(this.f60069a, c20401a.f60069a) && this.f60070b == c20401a.f60070b && this.f60071c == c20401a.f60071c;
    }

    public int hashCode() {
        return (((this.f60069a.hashCode() * 31) + this.f60070b) * 31) + this.f60071c;
    }

    public String toString() {
        return "AmHostInfo(packageName=" + this.f60069a + ", amVersion=" + this.f60070b + ", priority=" + this.f60071c + ")";
    }
}
