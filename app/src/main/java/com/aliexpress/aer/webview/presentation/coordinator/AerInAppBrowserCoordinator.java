package com.aliexpress.aer.webview.presentation.coordinator;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.webview.presentation.activity.AerInAppBrowserActivity;
import com.aliexpress.aer.webview.presentation.coordinator.AerInAppBrowserCoordinator;
import com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00150\u00148\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/coordinator/AerInAppBrowserCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "e", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "a", "filters", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class AerInAppBrowserCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* renamed from: f, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(AerInAppBrowserActivity.class);

    /* renamed from: p */
    public static final Unit m28641p(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: lo.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserCoordinator.m28642q((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: lo.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserCoordinator.m28643r((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: lo.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserCoordinator.m28644s((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: q */
    public static final Unit m28642q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("app", "https");
        filter.mo66656a("m.aliexpress.ru", "aliexpress.ru", "wapi.aliexpress.ru");
        filter.mo66657b("/new_inapp_browser/");
        return Unit.INSTANCE;
    }

    /* renamed from: r */
    public static final Unit m28643r(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("mixer-dev.aliexpress.ru", "aliexpress.ru", "wapi.aliexpress.ru");
        filter.mo66657b("/chat");
        filter.mo66657b("/chat/.*");
        filter.mo66657b("/bx-mixer-api/customs-form.*");
        return Unit.INSTANCE;
    }

    /* renamed from: s */
    public static final Unit m28644s(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a("wapi.aliexpress.ru");
        filter.mo66657b("/shop/.*", "/store/.*");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a */
    public List getFilters() {
        return AbstractC20474b.m65471a(this, new Function1() { // from class: lo.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AerInAppBrowserCoordinator.m28641p((InterfaceC20813e) obj);
            }
        });
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        AerInAppBrowserFragment.Companion companion = AerInAppBrowserFragment.INSTANCE;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return companion.m28770a(string);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
