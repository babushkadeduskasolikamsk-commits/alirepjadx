package io.appmetrica.analytics.ecommerce;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public class ECommerceScreen {

    /* renamed from: a */
    private String f45814a;

    /* renamed from: b */
    private List f45815b;

    /* renamed from: c */
    private String f45816c;

    /* renamed from: d */
    private Map f45817d;

    @Nullable
    public List<String> getCategoriesPath() {
        return this.f45815b;
    }

    @Nullable
    public String getName() {
        return this.f45814a;
    }

    @Nullable
    public Map<String, String> getPayload() {
        return this.f45817d;
    }

    @Nullable
    public String getSearchQuery() {
        return this.f45816c;
    }

    public ECommerceScreen setCategoriesPath(@Nullable List<String> list) {
        this.f45815b = list;
        return this;
    }

    public ECommerceScreen setName(@Nullable String str) {
        this.f45814a = str;
        return this;
    }

    public ECommerceScreen setPayload(@Nullable Map<String, String> map) {
        this.f45817d = map;
        return this;
    }

    public ECommerceScreen setSearchQuery(@Nullable String str) {
        this.f45816c = str;
        return this;
    }

    public String toString() {
        return "ECommerceScreen{name='" + this.f45814a + "', categoriesPath=" + this.f45815b + ", searchQuery='" + this.f45816c + "', payload=" + this.f45817d + '}';
    }
}
