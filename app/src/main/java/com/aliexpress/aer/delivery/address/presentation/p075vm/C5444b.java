package com.aliexpress.aer.delivery.address.presentation.p075vm;

import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.delivery.address.presentation.p075vm.MapDeliveryAddressAnalytics;
import com.aliexpress.module.share.service.ShareConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.text.StringsKt;
import org.android.agoo.common.AgooConstants;
import pe.C20168e;
import pe.C20171h;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.b */
/* loaded from: classes4.dex */
public final class C5444b {

    /* renamed from: a */
    public final String f18702a;

    /* renamed from: b */
    public final String f18703b;

    public C5444b(boolean z11, String str) {
        this.f18702a = str;
        this.f18703b = z11 ? "edit" : "new";
    }

    /* renamed from: f */
    public static /* synthetic */ void m22023f(C5444b c5444b, boolean z11, Map map, Boolean bool, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            bool = null;
        }
        c5444b.m22028e(z11, map, bool);
    }

    /* renamed from: a */
    public final void m22024a(MapDeliveryAddressAnalytics.AddressField field, boolean z11) {
        Intrinsics.checkNotNullParameter(field, "field");
        AbstractC4737k.m19789b(new C20168e("click_input", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", "address"), TuplesKt.m57998to("spm", "shipping_address_popup.address"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, field.getLocalName()), TuplesKt.m57998to("status", m22032j(z11))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: b */
    public final void m22025b(Map fieldsChangeInfo, Map errors) {
        Intrinsics.checkNotNullParameter(fieldsChangeInfo, "fieldsChangeInfo");
        Intrinsics.checkNotNullParameter(errors, "errors");
        String strM22032j = m22032j(!errors.isEmpty());
        ArrayList arrayList = new ArrayList(errors.size());
        for (Map.Entry entry : errors.entrySet()) {
            arrayList.add(MapsKt.mapOf(TuplesKt.m57998to("type", (String) entry.getKey()), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, (String) entry.getValue())));
        }
        ArrayList arrayList2 = new ArrayList(fieldsChangeInfo.size());
        for (Map.Entry entry2 : fieldsChangeInfo.entrySet()) {
            arrayList2.add(MapsKt.mapOf(TuplesKt.m57998to("type", "change"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, ((MapDeliveryAddressAnalytics.AddressField) entry2.getKey()).getLocalName()), TuplesKt.m57998to("value", entry2.getValue())));
        }
        AbstractC4737k.m19789b(new C20168e("click_close_map", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", "address"), TuplesKt.m57998to("spm", "shipping_address_popup.close"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to("scenario", this.f18703b), TuplesKt.m57998to("status", strM22032j), TuplesKt.m57998to("arrayObjects", MapsKt.mapOf(TuplesKt.m57998to("values", CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2))))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: c */
    public final void m22026c(String str, Map fieldsFillInfo) {
        Intrinsics.checkNotNullParameter(fieldsFillInfo, "fieldsFillInfo");
        String str2 = this.f18702a;
        if (str2 == null || StringsKt.isBlank(str2)) {
            str2 = null;
        }
        if (str2 == null) {
            str2 = "Unknown";
        }
        Pair pairM57998to = TuplesKt.m57998to("type", "address");
        Pair pairM57998to2 = TuplesKt.m57998to("spm", "shipping_address_popup.0");
        Pair pairM57998to3 = TuplesKt.m57998to("pageArea", "shipping_address_popup");
        Pair pairM57998to4 = TuplesKt.m57998to("country", str);
        Pair pairM57998to5 = TuplesKt.m57998to("scenario", this.f18703b);
        ArrayList arrayList = new ArrayList(fieldsFillInfo.size());
        for (Map.Entry entry : fieldsFillInfo.entrySet()) {
            arrayList.add(MapsKt.mapOf(TuplesKt.m57998to("type", "input"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, ((MapDeliveryAddressAnalytics.AddressField) entry.getKey()).getLocalName()), TuplesKt.m57998to("value", entry.getValue())));
        }
        AbstractC4737k.m19789b(new C20168e("view_map", (C20171h) null, (Map) null, MapsKt.mapOf(pairM57998to, pairM57998to2, pairM57998to3, pairM57998to4, pairM57998to5, TuplesKt.m57998to("arrayObjects", MapsKt.mapOf(TuplesKt.m57998to("values", arrayList))), TuplesKt.m57998to("value", str2)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: d */
    public final void m22027d(String str, Map fieldsChangeInfo, Map errors) {
        Intrinsics.checkNotNullParameter(fieldsChangeInfo, "fieldsChangeInfo");
        Intrinsics.checkNotNullParameter(errors, "errors");
        String strM22032j = m22032j(!errors.isEmpty());
        ArrayList arrayList = new ArrayList(errors.size());
        for (Map.Entry entry : errors.entrySet()) {
            arrayList.add(MapsKt.mapOf(TuplesKt.m57998to("type", (String) entry.getKey()), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, (String) entry.getValue())));
        }
        ArrayList arrayList2 = new ArrayList(fieldsChangeInfo.size());
        for (Map.Entry entry2 : fieldsChangeInfo.entrySet()) {
            arrayList2.add(MapsKt.mapOf(TuplesKt.m57998to("type", "change"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, ((MapDeliveryAddressAnalytics.AddressField) entry2.getKey()).getLocalName()), TuplesKt.m57998to("value", entry2.getValue())));
        }
        AbstractC4737k.m19789b(new C20168e("click_manual_address_form", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", "address"), TuplesKt.m57998to("spm", "shipping_address_popup.manual_address"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to("country", str), TuplesKt.m57998to("status", strM22032j), TuplesKt.m57998to("arrayObjects", MapsKt.mapOf(TuplesKt.m57998to("values", CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList2))))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: e */
    public final void m22028e(boolean z11, Map fieldsChangeInfo, Boolean bool) {
        Intrinsics.checkNotNullParameter(fieldsChangeInfo, "fieldsChangeInfo");
        String str = z11 ? "continue" : "save";
        Pair[] pairArr = bool != null ? new Pair[]{TuplesKt.m57998to("status", bool.toString())} : new Pair[0];
        SpreadBuilder spreadBuilder = new SpreadBuilder(7);
        spreadBuilder.add(TuplesKt.m57998to("type", "address"));
        spreadBuilder.add(TuplesKt.m57998to("spm", "shipping_address_popup.save_changes"));
        spreadBuilder.add(TuplesKt.m57998to("pageArea", "shipping_address_popup"));
        spreadBuilder.add(TuplesKt.m57998to(ShareConstants.SHARE_TITLE, str));
        spreadBuilder.add(TuplesKt.m57998to("scenario", this.f18703b));
        spreadBuilder.addSpread(pairArr);
        ArrayList arrayList = new ArrayList(fieldsChangeInfo.size());
        for (Map.Entry entry : fieldsChangeInfo.entrySet()) {
            arrayList.add(MapsKt.mapOf(TuplesKt.m57998to("type", "input"), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, ((MapDeliveryAddressAnalytics.AddressField) entry.getKey()).getLocalName()), TuplesKt.m57998to("value", entry.getValue())));
        }
        spreadBuilder.add(TuplesKt.m57998to("arrayObjects", MapsKt.mapOf(TuplesKt.m57998to("values", arrayList))));
        AbstractC4737k.m19789b(new C20168e("save_changes", (C20171h) null, (Map) null, MapsKt.mapOf((Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()])), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: g */
    public final void m22029g(String str, String dialogType) {
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        AbstractC4737k.m19789b(new C20168e("view_address_error_popup", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", AgooConstants.MESSAGE_POPUP), TuplesKt.m57998to("spm", "shipping_address_popup.error"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to("country", str), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, dialogType), TuplesKt.m57998to("scenario", this.f18703b)), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: h */
    public final void m22030h(String str, MapDeliveryAddressAnalytics.AddressField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        AbstractC4737k.m19789b(new C20168e("view_address_error", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", "error"), TuplesKt.m57998to("spm", "shipping_address_popup.error"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to("scenario", this.f18703b), TuplesKt.m57998to("country", str), TuplesKt.m57998to(ShareConstants.SHARE_TITLE, field.getLocalName())), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: i */
    public final void m22031i(boolean z11) {
        AbstractC4737k.m19789b(new C20168e("get_auto_location", (C20171h) null, (Map) null, MapsKt.mapOf(TuplesKt.m57998to("type", "address"), TuplesKt.m57998to("spm", "shipping_address_popup.auto_location"), TuplesKt.m57998to("pageArea", "shipping_address_popup"), TuplesKt.m57998to("status", Boolean.valueOf(z11))), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
    }

    /* renamed from: j */
    public final String m22032j(boolean z11) {
        return z11 ? "with_error" : "without_error";
    }
}
