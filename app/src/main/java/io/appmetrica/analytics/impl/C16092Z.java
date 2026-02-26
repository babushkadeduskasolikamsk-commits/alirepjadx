package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import java.math.BigDecimal;

/* renamed from: io.appmetrica.analytics.impl.Z */
/* loaded from: classes6.dex */
public final class C16092Z {

    /* renamed from: a */
    public final BigDecimal f47156a;

    /* renamed from: b */
    public final String f47157b;

    public C16092Z(ECommerceAmount eCommerceAmount) {
        this(eCommerceAmount.getAmount(), eCommerceAmount.getUnit());
    }

    public final String toString() {
        return "AmountWrapper{amount=" + this.f47156a + ", unit='" + this.f47157b + "'}";
    }

    public C16092Z(BigDecimal bigDecimal, String str) {
        this.f47156a = bigDecimal;
        this.f47157b = str;
    }
}
