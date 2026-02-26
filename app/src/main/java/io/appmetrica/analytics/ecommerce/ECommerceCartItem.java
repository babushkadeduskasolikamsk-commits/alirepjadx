package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.impl.AbstractC16391kn;
import java.math.BigDecimal;

/* loaded from: classes5.dex */
public class ECommerceCartItem {

    /* renamed from: a */
    private final ECommerceProduct f45795a;

    /* renamed from: b */
    private final BigDecimal f45796b;

    /* renamed from: c */
    private final ECommercePrice f45797c;

    /* renamed from: d */
    private ECommerceReferrer f45798d;

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, long j11) {
        this(eCommerceProduct, eCommercePrice, AbstractC16391kn.m55069a(j11));
    }

    @NonNull
    public ECommerceProduct getProduct() {
        return this.f45795a;
    }

    @NonNull
    public BigDecimal getQuantity() {
        return this.f45796b;
    }

    @Nullable
    public ECommerceReferrer getReferrer() {
        return this.f45798d;
    }

    @NonNull
    public ECommercePrice getRevenue() {
        return this.f45797c;
    }

    @NonNull
    public ECommerceCartItem setReferrer(@Nullable ECommerceReferrer eCommerceReferrer) {
        this.f45798d = eCommerceReferrer;
        return this;
    }

    public String toString() {
        return "ECommerceCartItem{product=" + this.f45795a + ", quantity=" + this.f45796b + ", revenue=" + this.f45797c + ", referrer=" + this.f45798d + '}';
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, double d11) {
        this(eCommerceProduct, eCommercePrice, new BigDecimal(AbstractC16391kn.m55067a(d11)));
    }

    public ECommerceCartItem(@NonNull ECommerceProduct eCommerceProduct, @NonNull ECommercePrice eCommercePrice, @NonNull BigDecimal bigDecimal) {
        this.f45795a = eCommerceProduct;
        this.f45796b = bigDecimal;
        this.f45797c = eCommercePrice;
    }
}
