package com.aliexpress.aer.delivery.address.navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.aliexpress.aer.delivery.address.navigation.MapDeliveryAddressCoordinator;
import com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressActivity;
import com.aliexpress.aer.delivery.address.presentation.view.MapDeliveryAddressFragment;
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

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\r\u001a\u00060\u000bj\u0002`\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0014¢\u0006\u0004\b\r\u0010\u000eR(\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u00100\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\b8\u0016X\u0096D¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/navigation/MapDeliveryAddressCoordinator;", "Lcom/aliexpress/aer/core/navigation/coordinator/SimpleScreenCoordinator;", "Lnd0/a;", "<init>", "()V", "Landroid/net/Uri;", "uri", "", "", "", "params", "Landroidx/fragment/app/Fragment;", "Lcom/aliexpress/aer/core/navigation/presenter/Screen;", "f", "(Landroid/net/Uri;Ljava/util/Map;)Landroidx/fragment/app/Fragment;", "", "Ljava/lang/Class;", "Landroid/app/Activity;", "e", "Ljava/util/List;", "c", "()Ljava/util/List;", "activitiesClassList", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "defaultOpenType", "Lrg/d;", "g", "a", "filters", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MapDeliveryAddressCoordinator extends SimpleScreenCoordinator implements InterfaceC19430a {

    /* renamed from: e, reason: from kotlin metadata */
    public final List activitiesClassList = CollectionsKt.listOf(MapDeliveryAddressActivity.class);

    /* renamed from: f, reason: from kotlin metadata */
    public final String defaultOpenType = "fullscreen_migration";

    /* renamed from: g, reason: from kotlin metadata */
    public final List filters = AbstractC20474b.m65471a(this, new Function1() { // from class: wi.d
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return MapDeliveryAddressCoordinator.m21816o((InterfaceC20813e) obj);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public static final Unit m21816o(InterfaceC20813e filters) {
        Intrinsics.checkNotNullParameter(filters, "$this$filters");
        filters.filter(new Function1() { // from class: wi.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressCoordinator.m21817p((InterfaceC20810b) obj);
            }
        });
        filters.filter(new Function1() { // from class: wi.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MapDeliveryAddressCoordinator.m21818q((InterfaceC20810b) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public static final Unit m21817p(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("https");
        filter.mo66656a(".*aliexpress\\.ru");
        filter.mo66657b("/delivery/address/map\\.html");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q */
    public static final Unit m21818q(InterfaceC20810b filter) {
        Intrinsics.checkNotNullParameter(filter, "$this$filter");
        filter.mo66658c("aliexpress");
        filter.mo66656a("delivery");
        filter.mo66657b("/address/map");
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
        MapDeliveryAddressFragment.Companion companion = MapDeliveryAddressFragment.INSTANCE;
        Bundle bundle = new Bundle();
        Object obj = params.get("screenSource");
        bundle.putString("screenSource", obj instanceof String ? (String) obj : null);
        Object obj2 = params.get(AddressConverterKt.EXTRA_ADDRESS_ID);
        bundle.putString(AddressConverterKt.EXTRA_ADDRESS_ID, obj2 instanceof String ? (String) obj2 : null);
        Object obj3 = params.get(AddressConverterKt.EXTRA_LATITUDE);
        bundle.putString(AddressConverterKt.EXTRA_LATITUDE, obj3 instanceof String ? (String) obj3 : null);
        Object obj4 = params.get(AddressConverterKt.EXTRA_LONGITUDE);
        bundle.putString(AddressConverterKt.EXTRA_LONGITUDE, obj4 instanceof String ? (String) obj4 : null);
        Object obj5 = params.get(AddressConverterKt.EXTRA_ZIP_CODE);
        bundle.putString(AddressConverterKt.EXTRA_ZIP_CODE, obj5 instanceof String ? (String) obj5 : null);
        Object obj6 = params.get(AddressConverterKt.EXTRA_APARTMENT);
        bundle.putString(AddressConverterKt.EXTRA_APARTMENT, obj6 instanceof String ? (String) obj6 : null);
        return companion.m21890a(bundle);
    }

    @Override // com.aliexpress.aer.core.navigation.coordinator.SimpleScreenCoordinator
    /* renamed from: j, reason: from getter */
    public String getDefaultOpenType() {
        return this.defaultOpenType;
    }
}
