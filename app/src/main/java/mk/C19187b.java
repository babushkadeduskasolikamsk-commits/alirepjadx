package mk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mk.b */
/* loaded from: classes4.dex */
public final class C19187b {

    /* renamed from: a */
    public final String f55924a;

    /* renamed from: b */
    public final List f55925b;

    public C19187b(String createdAt, List imageUrls) {
        Intrinsics.checkNotNullParameter(createdAt, "createdAt");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        this.f55924a = createdAt;
        this.f55925b = imageUrls;
    }

    /* renamed from: a */
    public final String m61502a() {
        return this.f55924a;
    }

    /* renamed from: b */
    public final List m61503b() {
        return this.f55925b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19187b)) {
            return false;
        }
        C19187b c19187b = (C19187b) obj;
        return Intrinsics.areEqual(this.f55924a, c19187b.f55924a) && Intrinsics.areEqual(this.f55925b, c19187b.f55925b);
    }

    public int hashCode() {
        return (this.f55924a.hashCode() * 31) + this.f55925b.hashCode();
    }

    public String toString() {
        return "LastOrder(createdAt=" + this.f55924a + ", imageUrls=" + this.f55925b + ")";
    }
}
