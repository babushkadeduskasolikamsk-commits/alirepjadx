package p279hw;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: hw.d */
/* loaded from: classes.dex */
public final class C15214d {

    /* renamed from: a */
    public final String f45046a;

    /* renamed from: b */
    public final String f45047b;

    /* renamed from: c */
    public final Double f45048c;

    /* renamed from: d */
    public final Double f45049d;

    public C15214d(String moleculeName, String str, Double d11, Double d12) {
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        this.f45046a = moleculeName;
        this.f45047b = str;
        this.f45048c = d11;
        this.f45049d = d12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15214d)) {
            return false;
        }
        C15214d c15214d = (C15214d) obj;
        return Intrinsics.areEqual(this.f45046a, c15214d.f45046a) && Intrinsics.areEqual(this.f45047b, c15214d.f45047b) && Intrinsics.areEqual((Object) this.f45048c, (Object) c15214d.f45048c) && Intrinsics.areEqual((Object) this.f45049d, (Object) c15214d.f45049d);
    }

    public int hashCode() {
        int iHashCode = this.f45046a.hashCode() * 31;
        String str = this.f45047b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Double d11 = this.f45048c;
        int iHashCode3 = (iHashCode2 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.f45049d;
        return iHashCode3 + (d12 != null ? d12.hashCode() : 0);
    }

    public String toString() {
        return "ImageUpdatePerformanceMetrics(moleculeName=" + this.f45046a + ", url=" + this.f45047b + ", nodeHeight=" + this.f45048c + ", nodeWidth=" + this.f45049d + ")";
    }
}
