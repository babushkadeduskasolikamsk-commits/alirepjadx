package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceProduct;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.cf */
/* loaded from: classes6.dex */
public final class C16183cf {

    /* renamed from: a */
    public final String f47472a;

    /* renamed from: b */
    public final String f47473b;

    /* renamed from: c */
    public final List f47474c;

    /* renamed from: d */
    public final Map f47475d;

    /* renamed from: e */
    public final C15987Ue f47476e;

    /* renamed from: f */
    public final C15987Ue f47477f;

    /* renamed from: g */
    public final List f47478g;

    public C16183cf(ECommerceProduct eCommerceProduct) {
        this(eCommerceProduct.getSku(), eCommerceProduct.getName(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceProduct.getPayload()), eCommerceProduct.getActualPrice() == null ? null : new C15987Ue(eCommerceProduct.getActualPrice()), eCommerceProduct.getOriginalPrice() != null ? new C15987Ue(eCommerceProduct.getOriginalPrice()) : null, CollectionUtils.arrayListCopyOfNullableCollection(eCommerceProduct.getPromocodes()));
    }

    public final String toString() {
        return "ProductWrapper{sku='" + this.f47472a + "', name='" + this.f47473b + "', categoriesPath=" + this.f47474c + ", payload=" + this.f47475d + ", actualPrice=" + this.f47476e + ", originalPrice=" + this.f47477f + ", promocodes=" + this.f47478g + '}';
    }

    public C16183cf(String str, String str2, List list, Map map, C15987Ue c15987Ue, C15987Ue c15987Ue2, List list2) {
        this.f47472a = str;
        this.f47473b = str2;
        this.f47474c = list;
        this.f47475d = map;
        this.f47476e = c15987Ue;
        this.f47477f = c15987Ue2;
        this.f47478g = list2;
    }
}
