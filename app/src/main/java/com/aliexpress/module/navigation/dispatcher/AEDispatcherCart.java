package com.aliexpress.module.navigation.dispatcher;

import android.app.Activity;
import com.aliexpress.aer.core.utils.C5296h;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.module.navigation.AEDispatcher;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p317j0.InterfaceC17370c;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/module/navigation/dispatcher/AEDispatcherCart;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "e", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAEDispatcherCart.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEDispatcherCart.kt\ncom/aliexpress/module/navigation/dispatcher/AEDispatcherCart\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,42:1\n216#2,2:43\n*S KotlinDebug\n*F\n+ 1 AEDispatcherCart.kt\ncom/aliexpress/module/navigation/dispatcher/AEDispatcherCart\n*L\n27#1:43,2\n*E\n"})
/* loaded from: classes.dex */
public final class AEDispatcherCart extends AEDispatcher {
    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        Map mapM29443e;
        C5296h c5296h = new C5296h("https://m.aliexpress.com/shopcart/detail.htm");
        Nav navM30740h = Nav.m30740h(activity);
        try {
            mapM29443e = AbstractC7863e.m29443e(url);
            if (mapM29443e == null) {
                mapM29443e = MapsKt.emptyMap();
            }
        } catch (Exception e11) {
            AbstractC8190i.m30864b("Route.AEDispatcher", "on Goto Cart", e11, new Object[0]);
        }
        if (Boolean.parseBoolean((String) mapM29443e.get("dropBackstack"))) {
            Intrinsics.checkNotNull(navM30740h);
            AbstractC19846b.m64086a(navM30740h, new AbstractC19845a.b(url));
            return;
        }
        for (Map.Entry entry : mapM29443e.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                Object key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                Object value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                C5296h.m21563b(c5296h, (String) key, (String) value, false, 4, null);
            }
        }
        navM30740h.m30750D(c5296h.m21565c());
    }
}
