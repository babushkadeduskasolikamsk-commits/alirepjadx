package com.aliexpress.aer.core.redirect;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.module.module_store.StoreDispatcherActivity;
import com.aliexpress.module.navigation.service.UrlPreProcessUtil;
import com.taobao.orange.OConstant;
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

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R(\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00140\u00138\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019¨\u0006\u001e"}, m57991d2 = {"Lcom/aliexpress/aer/core/redirect/NetworkRedirectCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lrg/e;", "", "p", "(Lrg/e;)V", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "a", "filters", "redirect_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class NetworkRedirectCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf((Object[]) new Class[]{NetworkRedirectActivity.class, StoreDispatcherActivity.class});

    /* renamed from: f, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: com.aliexpress.aer.core.redirect.c
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return NetworkRedirectCoordinator.m21368q(this.f18188a, (InterfaceC20813e) obj);
        }
    });

    /* renamed from: q */
    public static final Unit m21368q(NetworkRedirectCoordinator networkRedirectCoordinator, InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: com.aliexpress.aer.core.redirect.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkRedirectCoordinator.m21369r((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: com.aliexpress.aer.core.redirect.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkRedirectCoordinator.m21370s((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: com.aliexpress.aer.core.redirect.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NetworkRedirectCoordinator.m21371t((InterfaceC20810b) obj);
            }
        });
        networkRedirectCoordinator.m21372p(filters);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public static final Unit m21369r(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a(UrlPreProcessUtil.S_CLICK_ALIEXPRESS_HOST, "sl.aliexpress.ru", "aliclick.shop", "ali.click", "aliexprus.ru");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public static final Unit m21370s(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a("aliexpress.ru", "pre-wapi.aliexpress.ru", "mixer-dev.aliexpress.ru");
        filter.mo66657b("/np-api-push-tracker/api/v1/push/move-to-open-state", "/aer-api/proxy/api/v1/push/move-to-open-state");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public static final Unit m21371t(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c(OConstant.HTTP, "https");
        filter.mo66656a("m.aliexpress.ru");
        filter.mo66657b("/app/storeHome.html", "/store/v3/home.html");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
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
        return NetworkRedirectFragment2.INSTANCE.m21405a(uri);
    }

    /* renamed from: p */
    public final void m21372p(InterfaceC20813e interfaceC20813e) {
    }
}
