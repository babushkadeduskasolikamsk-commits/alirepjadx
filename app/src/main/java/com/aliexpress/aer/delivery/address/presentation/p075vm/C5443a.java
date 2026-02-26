package com.aliexpress.aer.delivery.address.presentation.p075vm;

import cf.C3675a;
import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.domain.model.GeoAddress;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import com.taobao.process.interaction.utils.MonitorContants;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p645ue.AbstractC22210a;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.a */
/* loaded from: classes4.dex */
public final class C5443a implements MapDeliveryAddressAnalytics {

    /* renamed from: b */
    public static final a f18700b = new a(null);

    /* renamed from: a */
    public final String f18701a = "ShippingAddress";

    /* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: a */
    public void mo21937a() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("GeoMap", "shipping_address_popup", "click", MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("ae_page_type", "shipping_address"), TuplesKt.m57998to("ae_page_area", "shipping_address_popup"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to(ShareConstants.SHARE_TITLE, "get_auto_location")))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: b */
    public void mo21938b() {
        m22020m("first");
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: c */
    public void mo21939c(MapDeliveryAddressAnalytics.AddressField field, String str) {
        Intrinsics.checkNotNullParameter(field, "field");
        String lowerCase = field.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to(ShareConstants.SHARE_TITLE, lowerCase));
        if (str != null) {
            mapMutableMapOf.put("old_value", str);
        }
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("GeoMap", "shipping_address_popup", "click", MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("ae_page_type", "shipping_address"), TuplesKt.m57998to("ae_page_area", "shipping_address_and_map"), TuplesKt.m57998to("ae_object_type", "input_line"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", mapMutableMapOf)));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: d */
    public void mo21940d(Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "GeoMap", "shipping_address_popup", null, MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("exp_page", "shipping_address"), TuplesKt.m57998to("exp_page_area", "shipping_address_popup"), TuplesKt.m57998to("exp_type", "map"), TuplesKt.m57998to("exp_attribute", m22018k(MapsKt.mutableMapOf(TuplesKt.m57998to("input_address_step", "general"), TuplesKt.m57998to("is_map_shown", "Y")), address))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: e */
    public void mo21941e() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("GeoMap", "shipping_address_popup", "edit", MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("ae_page_type", "shipping_address"), TuplesKt.m57998to("ae_page_area", "shipping_address_popup"), TuplesKt.m57998to("ae_object_type", "international_address"), TuplesKt.m57998to("ae_button_type", "edit")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: f */
    public void mo21942f() {
        m22020m("non_jv");
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: g */
    public void mo21943g() {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("GeoMap", "shipping_address_popup", "save_changes", MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("ae_page_type", "shipping_address"), TuplesKt.m57998to("ae_page_area", "shipping_address_popup"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_button_type", "save_changes")));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    public String getPageName() {
        return this.f18701a;
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: h */
    public void mo21944h(boolean z11) {
        m22019l("map_get_auto_location", z11);
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: i */
    public void mo21945i() {
        m22019l("map_non_jv_country", false);
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics
    /* renamed from: j */
    public void mo21946j(boolean z11) {
        m22019l("map_get_postcode", z11);
    }

    /* renamed from: k */
    public final Map m22018k(Map map, Address address) {
        String zipCode = address.getGeoAddress().getZipCode();
        if (zipCode != null) {
        }
        String country = address.getGeoAddress().getCountry();
        if (country != null) {
        }
        String city = address.getGeoAddress().getCity();
        if (city != null) {
        }
        String strM22022o = m22022o(address.getGeoAddress());
        if (strM22022o != null) {
        }
        return map;
    }

    /* renamed from: l */
    public final void m22019l(String str, boolean z11) {
        C3675a c3675aM15900e = C3675a.a.m15900e(C3675a.f12542e, "GeoActionStatus", "shipping_address_popup", null, MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("exp_page", "shipping_address"), TuplesKt.m57998to("exp_page_area", "shipping_address_popup"), TuplesKt.m57998to("exp_type", "status"), TuplesKt.m57998to("exp_attribute", MapsKt.mutableMapOf(TuplesKt.m57998to("action", str), TuplesKt.m57998to("status", z11 ? "success" : MonitorContants.IpcPhaseFail)))), 4, null);
        if (c3675aM15900e != null) {
            AbstractC22210a.m70841a(c3675aM15900e);
        }
    }

    /* renamed from: m */
    public final void m22020m(String str) {
        C3675a c3675aM15901a = C3675a.f12542e.m15901a("GeoMap", "shipping_address_popup", "close", MapsKt.mapOf(TuplesKt.m57998to("spmB", "shipping_address"), TuplesKt.m57998to("ae_page_type", "shipping_address"), TuplesKt.m57998to("ae_page_area", "shipping_address_popup"), TuplesKt.m57998to("ae_object_type", "button"), TuplesKt.m57998to("ae_button_type", "close"), TuplesKt.m57998to("ae_click_behavior", MapsKt.mapOf(TuplesKt.m57998to("input_address_step", str)))));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    /* renamed from: n */
    public final String m22021n(String str) {
        return StringsKt.replace$default(str, ' ', '_', false, 4, (Object) null);
    }

    /* renamed from: o */
    public final String m22022o(GeoAddress geoAddress) {
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{geoAddress.getStreet(), geoAddress.getHouse()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            String str = (String) obj;
            if (str != null && !StringsKt.isBlank(str)) {
                arrayList.add(obj);
            }
        }
        String strJoinToString$default = CollectionsKt.joinToString$default(arrayList, AVFSCacheConstants.COMMA_SEP, null, null, 0, null, null, 62, null);
        if (StringsKt.isBlank(strJoinToString$default)) {
            return null;
        }
        return strJoinToString$default;
    }
}
