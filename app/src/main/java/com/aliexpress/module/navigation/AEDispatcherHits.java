package com.aliexpress.module.navigation;

import android.app.Activity;
import com.aliexpress.common.util.AbstractC7863e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p317j0.InterfaceC17370c;

@Metadata(m57990d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m57991d2 = {"Lcom/aliexpress/module/navigation/AEDispatcherHits;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "", "url", "", "l", "(Lj0/c;Landroid/app/Activity;Ljava/lang/String;)V", "e", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAEDispatcherHits.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEDispatcherHits.kt\ncom/aliexpress/module/navigation/AEDispatcherHits\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,73:1\n490#2,7:74\n*S KotlinDebug\n*F\n+ 1 AEDispatcherHits.kt\ncom/aliexpress/module/navigation/AEDispatcherHits\n*L\n18#1:74,7\n*E\n"})
/* loaded from: classes.dex */
public final class AEDispatcherHits extends AEDispatcher {
    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: l */
    public void mo30092l(InterfaceC17370c webView, Activity activity, String url) {
        Map map;
        String str;
        Map mapM29441c = AbstractC7863e.m29441c(url);
        if (mapM29441c == null) {
            mapM29441c = MapsKt.emptyMap();
        }
        if (mapM29441c.containsKey("category")) {
            String str2 = (String) mapM29441c.get("category");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapM29441c.entrySet()) {
                if (!Intrinsics.areEqual((String) entry.getKey(), "category")) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            str = "HitsWaterfall/" + str2;
            map = linkedHashMap;
        } else {
            map = mapM29441c;
            str = "hits/HitsShelves";
        }
        if (activity != null) {
            AbstractC8025c.m30195d(activity, url, str, map);
        }
    }
}
