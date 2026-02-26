package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class ECommerceOrder {

    /* renamed from: a */
    private final String f45799a;

    /* renamed from: b */
    private final List f45800b;

    /* renamed from: c */
    private Map f45801c;

    public ECommerceOrder(@NonNull String str, @NonNull List<ECommerceCartItem> list) {
        this.f45799a = str;
        this.f45800b = list;
    }

    @NonNull
    public List<ECommerceCartItem> getCartItems() {
        return this.f45800b;
    }

    @NonNull
    public String getIdentifier() {
        return this.f45799a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f45801c;
    }

    public ECommerceOrder setPayload(@Nullable Map<String, String> map) {
        this.f45801c = map;
        return this;
    }

    public String toString() {
        return "ECommerceOrder{identifier='" + this.f45799a + "', cartItems=" + this.f45800b + ", payload=" + this.f45801c + '}';
    }
}
