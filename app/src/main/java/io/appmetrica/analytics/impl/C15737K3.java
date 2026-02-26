package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import java.math.BigDecimal;

/* renamed from: io.appmetrica.analytics.impl.K3 */
/* loaded from: classes6.dex */
public final class C15737K3 {

    /* renamed from: a */
    public final C16183cf f46376a;

    /* renamed from: b */
    public final BigDecimal f46377b;

    /* renamed from: c */
    public final C15987Ue f46378c;

    /* renamed from: d */
    public final C16036Wf f46379d;

    public C15737K3(ECommerceCartItem eCommerceCartItem) {
        this(new C16183cf(eCommerceCartItem.getProduct()), eCommerceCartItem.getQuantity(), new C15987Ue(eCommerceCartItem.getRevenue()), eCommerceCartItem.getReferrer() == null ? null : new C16036Wf(eCommerceCartItem.getReferrer()));
    }

    public final String toString() {
        return "CartItemWrapper{product=" + this.f46376a + ", quantity=" + this.f46377b + ", revenue=" + this.f46378c + ", referrer=" + this.f46379d + '}';
    }

    public C15737K3(C16183cf c16183cf, BigDecimal bigDecimal, C15987Ue c15987Ue, C16036Wf c16036Wf) {
        this.f46376a = c16183cf;
        this.f46377b = bigDecimal;
        this.f46378c = c15987Ue;
        this.f46379d = c16036Wf;
    }
}
