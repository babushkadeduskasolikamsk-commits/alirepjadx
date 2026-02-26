package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* loaded from: classes5.dex */
public class ECommercePrice {

    /* renamed from: a */
    private final ECommerceAmount f45802a;

    /* renamed from: b */
    private List f45803b;

    public ECommercePrice(@NonNull ECommerceAmount eCommerceAmount) {
        this.f45802a = eCommerceAmount;
    }

    @NonNull
    public ECommerceAmount getFiat() {
        return this.f45802a;
    }

    @Nullable
    public List<ECommerceAmount> getInternalComponents() {
        return this.f45803b;
    }

    public ECommercePrice setInternalComponents(@Nullable List<ECommerceAmount> list) {
        this.f45803b = list;
        return this;
    }

    public String toString() {
        return "ECommercePrice{fiat=" + this.f45802a + ", internalComponents=" + this.f45803b + '}';
    }
}
