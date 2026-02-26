package com.aliexpress.module.shopcart;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.AbstractC4960b;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.aliexpress.aer.core.utils.C5294f;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.android.aer_shopcart.C7661a;
import com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl;
import com.aliexpress.module.shopcart.CartCoordinator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.C19103a;
import nd0.InterfaceC19430a;
import p518qg.AbstractC20474b;
import p554rg.InterfaceC20810b;
import p554rg.InterfaceC20813e;

@Metadata(m57990d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R(\u0010\u001d\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00180\u00170\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u001a\u0010%\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m57991d2 = {"Lcom/aliexpress/module/shopcart/CartCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lcom/aliexpress/aer/core/navigation/presenter/m;", "screenCloseCallback", "", "b", "(Landroid/net/Uri;Ljava/util/Map;Lcom/aliexpress/aer/core/navigation/presenter/d;Lcom/aliexpress/aer/core/navigation/presenter/m;)Z", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Lrg/d;", "a", "filters", "g", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "defaultBackstackTag", "Lcom/aliexpress/android/aerShopcartService/AerShopcartService;", "Lkotlin/Lazy;", "r", "()Lcom/aliexpress/android/aerShopcartService/AerShopcartService;", "cartService", "module-shopcart_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nCartCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartCoordinator.kt\ncom/aliexpress/module/shopcart/CartCoordinator\n+ 2 LoginUtils.kt\nru/aliexpress/buyer/aer/navigation/LoginUtilsKt\n*L\n1#1,72:1\n16#2,12:73\n*S KotlinDebug\n*F\n+ 1 CartCoordinator.kt\ncom/aliexpress/module/shopcart/CartCoordinator\n*L\n68#1:73,12\n*E\n"})
/* loaded from: classes.dex */
public final class CartCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(ShopingCartActivity.class);

    /* renamed from: f, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: ut.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CartCoordinator.m30341p((InterfaceC20813e) obj);
        }
    });

    /* renamed from: g, reason: from kotlin metadata */
    public final String defaultBackstackTag = "cart";

    /* renamed from: h, reason: from kotlin metadata */
    public final Lazy cartService = LazyKt.lazy(new Function0() { // from class: ut.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CartCoordinator.m30340o();
        }
    });

    /* renamed from: o */
    public static final AerShopcartServiceImpl m30340o() {
        return new AerShopcartServiceImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final Unit m30341p(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: ut.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CartCoordinator.m30342q((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final Unit m30342q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66656a("(.+\\.)*aliexpress\\.(ru|com)");
        filter.mo66657b("/shopcart/.*");
        return Unit.INSTANCE;
    }

    @Override // p518qg.InterfaceC20473a
    /* renamed from: a, reason: from getter */
    public List getFilters() {
        return this.filters;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator, p518qg.InterfaceC20473a
    /* renamed from: b */
    public boolean mo17443b(Uri uri, Map params, InterfaceC5141d presenter, InterfaceC5178m screenCloseCallback) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        boolean addToCartNeedLogin = m30343r().getAddToCartNeedLogin();
        Object obj = params.get("loginData");
        C19103a c19103a = obj instanceof C19103a ? (C19103a) obj : null;
        if (c19103a == null) {
            return super.mo17443b(uri, params, presenter, screenCloseCallback);
        }
        c19103a.m61436b(addToCartNeedLogin);
        if (addToCartNeedLogin) {
            return false;
        }
        return super.mo17443b(uri, params, presenter, screenCloseCallback);
    }

    @Override // nd0.InterfaceC19430a
    /* renamed from: c, reason: from getter */
    public List getActivitiesClassList() {
        return this.activitiesClassList;
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: f */
    public Fragment mo17403f(Uri uri, Map params) {
        String queryParameter;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(params, "params");
        MixerArgs.Builder builder = new MixerArgs.Builder("/mobile-layout/" + C5294f.m21560m().m21517b());
        builder.m20727h(new MixerArgs.Builder.C4989a("Cart", true));
        MixerArgs mixerArgsM20722b = builder.m20722b();
        boolean zAreEqual = Intrinsics.areEqual(params.get("openType"), "switchBackstack");
        if (zAreEqual) {
            queryParameter = "mainTab";
        } else {
            queryParameter = uri.getQueryParameter("from");
            if (queryParameter == null) {
                queryParameter = "other";
            }
        }
        C7661a.Companion companion = C7661a.INSTANCE;
        Bundle bundle = new Bundle();
        AbstractC4960b.m20546c(bundle, mixerArgsM20722b);
        bundle.putString("from", queryParameter);
        bundle.putBoolean("enterShopCartFromHomeTab", zAreEqual);
        return companion.m29082a(bundle);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: h, reason: from getter */
    public String getDefaultBackstackTag() {
        return this.defaultBackstackTag;
    }

    /* renamed from: r */
    public final AerShopcartService m30343r() {
        return (AerShopcartService) this.cartService.getValue();
    }
}
