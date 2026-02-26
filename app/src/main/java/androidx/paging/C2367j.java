package androidx.paging;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.paging.j */
/* loaded from: classes3.dex */
public final class C2367j {

    /* renamed from: a */
    public final int f8526a;

    /* renamed from: b */
    public final AbstractC2396o1 f8527b;

    public C2367j(int i11, AbstractC2396o1 hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        this.f8526a = i11;
        this.f8527b = hint;
    }

    /* renamed from: a */
    public final int m11213a() {
        return this.f8526a;
    }

    /* renamed from: b */
    public final AbstractC2396o1 m11214b() {
        return this.f8527b;
    }

    /* renamed from: c */
    public final int m11215c(LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        int i11 = AbstractC2364i.f8525a[loadType.ordinal()];
        if (i11 == 1) {
            throw new IllegalArgumentException("Cannot get presentedItems for loadType: REFRESH");
        }
        if (i11 == 2) {
            return this.f8527b.m11303d();
        }
        if (i11 == 3) {
            return this.f8527b.m11302c();
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2367j)) {
            return false;
        }
        C2367j c2367j = (C2367j) obj;
        return this.f8526a == c2367j.f8526a && Intrinsics.areEqual(this.f8527b, c2367j.f8527b);
    }

    public int hashCode() {
        int i11 = this.f8526a * 31;
        AbstractC2396o1 abstractC2396o1 = this.f8527b;
        return i11 + (abstractC2396o1 != null ? abstractC2396o1.hashCode() : 0);
    }

    public String toString() {
        return "GenerationalViewportHint(generationId=" + this.f8526a + ", hint=" + this.f8527b + ")";
    }
}
