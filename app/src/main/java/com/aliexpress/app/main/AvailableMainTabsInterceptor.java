package com.aliexpress.app.main;

import android.net.Uri;
import android.view.Menu;
import android.view.MenuItem;
import androidx.core.view.AbstractC1690m;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import sg.AbstractC21537d;
import sg.InterfaceC21534a;
import sg.InterfaceC21536c;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JE\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u0013*\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010 \u001a\u00020\u001c8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/app/main/AvailableMainTabsInterceptor;", "Lsg/a;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "tabPresenter", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "bottomNavigation", "<init>", "(Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "Lsg/c;", "chain", "Landroid/net/Uri;", "uri", "", "", "", "params", "presenter", "Lsg/c$a;", "screenCloseCallbackList", "", "b", "(Lsg/c;Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lsg/c$a;)Z", "e", "(Lcom/aliexpress/aer/core/navigation/presenter/d;)Z", "c", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "d", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Lrg/d;", "Ljava/util/List;", "a", "()Ljava/util/List;", "filters", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class AvailableMainTabsInterceptor implements InterfaceC21534a {

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceC5141d tabPresenter;

    /* renamed from: d, reason: from kotlin metadata */
    public final BottomNavigationView bottomNavigation;

    /* renamed from: e, reason: from kotlin metadata */
    public final List filters;

    public AvailableMainTabsInterceptor(InterfaceC5141d tabPresenter, BottomNavigationView bottomNavigation) {
        Intrinsics.checkNotNullParameter(tabPresenter, "tabPresenter");
        Intrinsics.checkNotNullParameter(bottomNavigation, "bottomNavigation");
        this.tabPresenter = tabPresenter;
        this.bottomNavigation = bottomNavigation;
        this.filters = AbstractC21537d.m69133a(this);
    }

    /* renamed from: d */
    public static final String m29263d(MenuItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC7791l.m29338a(it);
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // sg.InterfaceC21534a
    /* renamed from: b */
    public boolean mo16852b(InterfaceC21536c chain, Uri uri, Map params, InterfaceC5141d presenter, InterfaceC21536c.a screenCloseCallbackList) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(screenCloseCallbackList, "screenCloseCallbackList");
        if (m29264e(presenter)) {
            Menu menu = this.bottomNavigation.getMenu();
            Intrinsics.checkNotNullExpressionValue(menu, "getMenu(...)");
            params = MapsKt.plus(params, MapsKt.mapOf(TuplesKt.m57998to("availableBackstacks", SequencesKt.toList(SequencesKt.map(AbstractC1690m.m7657a(menu), new Function1() { // from class: com.aliexpress.app.main.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AvailableMainTabsInterceptor.m29263d((MenuItem) obj);
                }
            })))));
        }
        return chain.mo69127a(uri, params, presenter, screenCloseCallbackList);
    }

    /* renamed from: e */
    public final boolean m29264e(InterfaceC5141d interfaceC5141d) {
        return PresenterExtensionsKt.m20984j(interfaceC5141d) == PresenterExtensionsKt.m20984j(this.tabPresenter);
    }
}
