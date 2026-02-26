package com.aliexpress.common.util;

import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.aliexpress.common.util.k */
/* loaded from: classes4.dex */
public final class C7869k {

    /* renamed from: a */
    public static final C7869k f24015a = new C7869k();

    /* renamed from: b */
    public static final List f24016b = CollectionsKt.listOf((Object[]) new String[]{"https://m.aliexpress.com/app/my_wallet.html", "https://m.aliexpress.com/app/suggestion.html", "https://sale.aliexpress.ru/coin_channel.htm", "https://m.aliexpress.com/orderList/orderList.htm", "https://sale.aliexpress.ru/member-center.htm", "https://m.aliexpress.com/app/my_account_settings.html"});

    /* renamed from: a */
    public final String m29455a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        List list = f24016b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return url;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt.startsWith$default(url, (String) it.next(), false, 2, (Object) null)) {
                String strM29456a = AbstractC7870l.m29456a(url, "_login", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
                Intrinsics.checkNotNullExpressionValue(strM29456a, "addParamToUrl(...)");
                return strM29456a;
            }
        }
        return url;
    }
}
