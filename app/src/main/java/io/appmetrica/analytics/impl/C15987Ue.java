package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceAmount;
import io.appmetrica.analytics.ecommerce.ECommercePrice;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Ue */
/* loaded from: classes6.dex */
public final class C15987Ue {

    /* renamed from: a */
    public final C16092Z f46931a;

    /* renamed from: b */
    public final List f46932b;

    public C15987Ue(ECommercePrice eCommercePrice) {
        this(new C16092Z(eCommercePrice.getFiat()), m54319a(eCommercePrice.getInternalComponents()));
    }

    /* renamed from: a */
    public static LinkedList m54319a(List list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ECommerceAmount eCommerceAmount = (ECommerceAmount) it.next();
            linkedList.add(new C16092Z(eCommerceAmount.getAmount(), eCommerceAmount.getUnit()));
        }
        return linkedList;
    }

    public final String toString() {
        return "PriceWrapper{fiat=" + this.f46931a + ", internalComponents=" + this.f46932b + '}';
    }

    public C15987Ue(C16092Z c16092z, LinkedList linkedList) {
        this.f46931a = c16092z;
        this.f46932b = linkedList;
    }
}
