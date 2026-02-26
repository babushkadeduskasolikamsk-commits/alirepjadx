package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.impl.AbstractC16391kn;
import java.math.BigDecimal;

/* loaded from: classes5.dex */
public class ECommerceAmount {

    /* renamed from: a */
    private final BigDecimal f45793a;

    /* renamed from: b */
    private final String f45794b;

    public ECommerceAmount(long j11, @NonNull String str) {
        this(AbstractC16391kn.m55069a(j11), str);
    }

    @NonNull
    public BigDecimal getAmount() {
        return this.f45793a;
    }

    @NonNull
    public String getUnit() {
        return this.f45794b;
    }

    @NonNull
    public String toString() {
        return "ECommerceAmount{amount=" + this.f45793a + ", unit='" + this.f45794b + "'}";
    }

    public ECommerceAmount(double d11, @NonNull String str) {
        this(new BigDecimal(AbstractC16391kn.m55067a(d11)), str);
    }

    public ECommerceAmount(@NonNull BigDecimal bigDecimal, @NonNull String str) {
        this.f45793a = bigDecimal;
        this.f45794b = str;
    }
}
