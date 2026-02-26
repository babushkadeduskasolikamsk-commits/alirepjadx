package h70;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.AbstractC19771z;

/* renamed from: h70.a */
/* loaded from: classes4.dex */
public final class C15053a {

    /* renamed from: a */
    public final Map f44573a;

    /* renamed from: b */
    public final AbstractC19771z f44574b;

    public C15053a(Map parameters, AbstractC19771z abstractC19771z) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.f44573a = parameters;
        this.f44574b = abstractC19771z;
    }

    /* renamed from: a */
    public final AbstractC19771z m52600a() {
        return this.f44574b;
    }

    /* renamed from: b */
    public final Map m52601b() {
        return this.f44573a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15053a)) {
            return false;
        }
        C15053a c15053a = (C15053a) obj;
        return Intrinsics.areEqual(this.f44573a, c15053a.f44573a) && Intrinsics.areEqual(this.f44574b, c15053a.f44574b);
    }

    public int hashCode() {
        int iHashCode = this.f44573a.hashCode() * 31;
        AbstractC19771z abstractC19771z = this.f44574b;
        return iHashCode + (abstractC19771z == null ? 0 : abstractC19771z.hashCode());
    }

    public String toString() {
        return "EncodedRequestParameters(parameters=" + this.f44573a + ", body=" + this.f44574b + ")";
    }

    public /* synthetic */ C15053a(Map map, AbstractC19771z abstractC19771z, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? MapsKt.emptyMap() : map, (i11 & 2) != 0 ? null : abstractC19771z);
    }
}
