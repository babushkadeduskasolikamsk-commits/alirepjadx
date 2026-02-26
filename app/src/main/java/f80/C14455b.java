package f80;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f80.b */
/* loaded from: classes4.dex */
public final class C14455b {

    /* renamed from: a */
    public final Set f42786a;

    /* renamed from: b */
    public final List f42787b;

    /* renamed from: c */
    public final Boolean f42788c;

    public C14455b(Set requiredFeatureFlags, List hostApps, Boolean bool) {
        Intrinsics.checkNotNullParameter(requiredFeatureFlags, "requiredFeatureFlags");
        Intrinsics.checkNotNullParameter(hostApps, "hostApps");
        this.f42786a = requiredFeatureFlags;
        this.f42787b = hostApps;
        this.f42788c = bool;
    }

    /* renamed from: a */
    public final Boolean m50890a() {
        return this.f42788c;
    }

    /* renamed from: b */
    public final List m50891b() {
        return this.f42787b;
    }

    /* renamed from: c */
    public final Set m50892c() {
        return this.f42786a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14455b)) {
            return false;
        }
        C14455b c14455b = (C14455b) obj;
        return Intrinsics.areEqual(this.f42786a, c14455b.f42786a) && Intrinsics.areEqual(this.f42787b, c14455b.f42787b) && Intrinsics.areEqual(this.f42788c, c14455b.f42788c);
    }

    public int hashCode() {
        int iHashCode = ((this.f42786a.hashCode() * 31) + this.f42787b.hashCode()) * 31;
        Boolean bool = this.f42788c;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public String toString() {
        return "RedirectionConfigData(requiredFeatureFlags=" + this.f42786a + ", hostApps=" + this.f42787b + ", chromeTabEnabled=" + this.f42788c + ")";
    }
}
