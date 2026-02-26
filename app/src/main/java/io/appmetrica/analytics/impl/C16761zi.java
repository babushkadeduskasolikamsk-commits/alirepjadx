package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceScreen;
import java.util.List;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.zi */
/* loaded from: classes6.dex */
public final class C16761zi {

    /* renamed from: a */
    public final String f48931a;

    /* renamed from: b */
    public final List f48932b;

    /* renamed from: c */
    public final String f48933c;

    /* renamed from: d */
    public final Map f48934d;

    public C16761zi(ECommerceScreen eCommerceScreen) {
        this(eCommerceScreen.getName(), eCommerceScreen.getSearchQuery(), CollectionUtils.arrayListCopyOfNullableCollection(eCommerceScreen.getCategoriesPath()), CollectionUtils.mapCopyOfNullableMap(eCommerceScreen.getPayload()));
    }

    public final String toString() {
        return "ScreenWrapper{name='" + this.f48931a + "', categoriesPath=" + this.f48932b + ", searchQuery='" + this.f48933c + "', payload=" + this.f48934d + '}';
    }

    public C16761zi(String str, String str2, List list, Map map) {
        this.f48931a = str;
        this.f48932b = list;
        this.f48933c = str2;
        this.f48934d = map;
    }
}
