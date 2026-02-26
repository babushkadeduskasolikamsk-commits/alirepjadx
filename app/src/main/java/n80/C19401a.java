package n80;

import com.yandex.pay.data.network.pay.models.redirect.SimplifiedPaymentStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n80.a */
/* loaded from: classes4.dex */
public final class C19401a {

    /* renamed from: a */
    public final String f56899a;

    /* renamed from: b */
    public final String f56900b;

    /* renamed from: c */
    public final String f56901c;

    /* renamed from: d */
    public final String f56902d;

    /* renamed from: e */
    public final SimplifiedPaymentStatus f56903e;

    /* renamed from: f */
    public final SimplifiedPaymentStatus f56904f;

    public C19401a(String orderToken, String merchantId, String longUrl, String str, SimplifiedPaymentStatus orderStatus, SimplifiedPaymentStatus simplifiedPaymentStatus) {
        Intrinsics.checkNotNullParameter(orderToken, "orderToken");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(longUrl, "longUrl");
        Intrinsics.checkNotNullParameter(orderStatus, "orderStatus");
        this.f56899a = orderToken;
        this.f56900b = merchantId;
        this.f56901c = longUrl;
        this.f56902d = str;
        this.f56903e = orderStatus;
        this.f56904f = simplifiedPaymentStatus;
    }

    /* renamed from: a */
    public final SimplifiedPaymentStatus m62162a() {
        return this.f56904f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19401a)) {
            return false;
        }
        C19401a c19401a = (C19401a) obj;
        return Intrinsics.areEqual(this.f56899a, c19401a.f56899a) && Intrinsics.areEqual(this.f56900b, c19401a.f56900b) && Intrinsics.areEqual(this.f56901c, c19401a.f56901c) && Intrinsics.areEqual(this.f56902d, c19401a.f56902d) && this.f56903e == c19401a.f56903e && this.f56904f == c19401a.f56904f;
    }

    public int hashCode() {
        int iHashCode = ((((this.f56899a.hashCode() * 31) + this.f56900b.hashCode()) * 31) + this.f56901c.hashCode()) * 31;
        String str = this.f56902d;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f56903e.hashCode()) * 31;
        SimplifiedPaymentStatus simplifiedPaymentStatus = this.f56904f;
        return iHashCode2 + (simplifiedPaymentStatus != null ? simplifiedPaymentStatus.hashCode() : 0);
    }

    public String toString() {
        return "PaymentUrlMetaInfo(orderToken=" + this.f56899a + ", merchantId=" + this.f56900b + ", longUrl=" + this.f56901c + ", returnUrl=" + this.f56902d + ", orderStatus=" + this.f56903e + ", lastTransactionStatus=" + this.f56904f + ")";
    }
}
