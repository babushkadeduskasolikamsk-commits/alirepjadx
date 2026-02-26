package io.appmetrica.analytics.ecommerce;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class ECommerceProduct {

    /* renamed from: a */
    private final String f45804a;

    /* renamed from: b */
    private String f45805b;

    /* renamed from: c */
    private List f45806c;

    /* renamed from: d */
    private Map f45807d;

    /* renamed from: e */
    private ECommercePrice f45808e;

    /* renamed from: f */
    private ECommercePrice f45809f;

    /* renamed from: g */
    private List f45810g;

    public ECommerceProduct(@NonNull String str) {
        this.f45804a = str;
    }

    @Nullable
    public ECommercePrice getActualPrice() {
        return this.f45808e;
    }

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f45806c;
    }

    @Nullable
    public String getName() {
        return this.f45805b;
    }

    @Nullable
    public ECommercePrice getOriginalPrice() {
        return this.f45809f;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f45807d;
    }

    @Nullable
    public List<String> getPromocodes() {
        return this.f45810g;
    }

    @NonNull
    public String getSku() {
        return this.f45804a;
    }

    @NonNull
    public ECommerceProduct setActualPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f45808e = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setCategoriesPath(@Nullable List<String> list) {
        this.f45806c = list;
        return this;
    }

    @NonNull
    public ECommerceProduct setName(@Nullable String str) {
        this.f45805b = str;
        return this;
    }

    @NonNull
    public ECommerceProduct setOriginalPrice(@Nullable ECommercePrice eCommercePrice) {
        this.f45809f = eCommercePrice;
        return this;
    }

    @NonNull
    public ECommerceProduct setPayload(@Nullable Map<String, String> map) {
        this.f45807d = map;
        return this;
    }

    @NonNull
    public ECommerceProduct setPromocodes(@Nullable List<String> list) {
        this.f45810g = list;
        return this;
    }

    public String toString() {
        return "ECommerceProduct{sku='" + this.f45804a + "', name='" + this.f45805b + "', categoriesPath=" + this.f45806c + ", payload=" + this.f45807d + ", actualPrice=" + this.f45808e + ", originalPrice=" + this.f45809f + ", promocodes=" + this.f45810g + '}';
    }
}
