package androidx.privacysandbox.ads.adservices.adid;

import androidx.paging.AbstractC2394o;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.privacysandbox.ads.adservices.adid.a */
/* loaded from: classes3.dex */
public final class C2448a {

    /* renamed from: a */
    public final String f8912a;

    /* renamed from: b */
    public final boolean f8913b;

    public C2448a(String adId, boolean z11) {
        Intrinsics.checkNotNullParameter(adId, "adId");
        this.f8912a = adId;
        this.f8913b = z11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2448a)) {
            return false;
        }
        C2448a c2448a = (C2448a) obj;
        return Intrinsics.areEqual(this.f8912a, c2448a.f8912a) && this.f8913b == c2448a.f8913b;
    }

    public int hashCode() {
        return (this.f8912a.hashCode() * 31) + AbstractC2394o.m11299a(this.f8913b);
    }

    public String toString() {
        return "AdId: adId=" + this.f8912a + ", isLimitAdTrackingEnabled=" + this.f8913b;
    }
}
