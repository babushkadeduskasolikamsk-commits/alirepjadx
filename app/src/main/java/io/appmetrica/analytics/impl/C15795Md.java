package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceCartItem;
import io.appmetrica.analytics.ecommerce.ECommerceOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* renamed from: io.appmetrica.analytics.impl.Md */
/* loaded from: classes6.dex */
public final class C15795Md {

    /* renamed from: a */
    public final String f46508a;

    /* renamed from: b */
    public final String f46509b;

    /* renamed from: c */
    public final List f46510c;

    /* renamed from: d */
    public final Map f46511d;

    public C15795Md(ECommerceOrder eCommerceOrder) {
        this(UUID.randomUUID().toString(), eCommerceOrder.getIdentifier(), m54013a(eCommerceOrder.getCartItems()), CollectionUtils.mapCopyOfNullableMap(eCommerceOrder.getPayload()));
    }

    /* renamed from: a */
    public static ArrayList m54013a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C15737K3((ECommerceCartItem) it.next()));
        }
        return arrayList;
    }

    public final String toString() {
        return "OrderWrapper{uuid='" + this.f46508a + "', identifier='" + this.f46509b + "', cartItems=" + this.f46510c + ", payload=" + this.f46511d + '}';
    }

    public C15795Md(String str, String str2, ArrayList arrayList, Map map) {
        this.f46508a = str;
        this.f46509b = str2;
        this.f46510c = arrayList;
        this.f46511d = map;
    }
}
