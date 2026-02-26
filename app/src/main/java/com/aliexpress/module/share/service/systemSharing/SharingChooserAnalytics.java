package com.aliexpress.module.share.service.systemSharing;

import cf.C3675a;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.module.share.service.pojo.AerSystemSharingAnalyticsInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p645ue.AbstractC22210a;
import pe.C20168e;
import pe.C20171h;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/module/share/service/systemSharing/SharingChooserAnalytics;", "", "<init>", "()V", "Companion", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SharingChooserAnalytics {

    @NotNull
    private static final String AE_CLICK_BEHAVIOR_KEY = "ae_click_behavior";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String PARAMS_KEY = "params";

    @NotNull
    public static final String SHARE_VIA_COPY_LINK_WAY = "copy_link";

    @Metadata(m57990d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J \u0010\r\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0016\u0010\u000f\u001a\u00020\t2\u000e\u0010\u000e\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bJ&\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00112\u000e\u0010\u0012\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/module/share/service/systemSharing/SharingChooserAnalytics$Companion;", "", "<init>", "()V", "SHARE_VIA_COPY_LINK_WAY", "", "PARAMS_KEY", "AE_CLICK_BEHAVIOR_KEY", "trackUtClickEvent", "", "rawParams", "", "shareType", "trackLtClickEvent", SharingChooserAnalytics.PARAMS_KEY, "trackLtShareViaClipboardEvent", "obtainTypedMap", "", "map", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @SourceDebugExtension({"SMAP\nSharingChooserAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharingChooserAnalytics.kt\ncom/aliexpress/module/share/service/systemSharing/SharingChooserAnalytics$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,74:1\n1869#2,2:75\n*S KotlinDebug\n*F\n+ 1 SharingChooserAnalytics.kt\ncom/aliexpress/module/share/service/systemSharing/SharingChooserAnalytics$Companion\n*L\n65#1:75,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Map<String, Object> obtainTypedMap(Map<?, ?> map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (entry.getKey() instanceof String) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                    linkedHashMap.put((String) key, entry.getValue());
                }
            }
            return linkedHashMap;
        }

        public final void trackLtClickEvent(@NotNull Map<?, ?> params, @Nullable String shareType) {
            Intrinsics.checkNotNullParameter(params, "params");
            Map<String, Object> mapObtainTypedMap = obtainTypedMap(params);
            mapObtainTypedMap.put("kind", shareType);
            Unit unit = Unit.INSTANCE;
            AbstractC4737k.m19789b(new C20168e("click_app", (C20171h) null, (Map) null, mapObtainTypedMap, (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        }

        public final void trackLtShareViaClipboardEvent(@NotNull Map<?, ?> params) {
            Intrinsics.checkNotNullParameter(params, "params");
            AbstractC4737k.m19789b(new C20168e(SharingChooserAnalytics.SHARE_VIA_COPY_LINK_WAY, (C20171h) null, (Map) null, obtainTypedMap(params), (Map) null, (String) null, 54, (DefaultConstructorMarker) null));
        }

        public final void trackUtClickEvent(@NotNull Map<?, ?> rawParams, @Nullable String shareType) {
            Intrinsics.checkNotNullParameter(rawParams, "rawParams");
            Map<String, Object> mapObtainTypedMap = obtainTypedMap(rawParams);
            if (mapObtainTypedMap.isEmpty()) {
                return;
            }
            Object obj = mapObtainTypedMap.get(SharingChooserAnalytics.PARAMS_KEY);
            HashMap map = new HashMap();
            if (obj instanceof Map) {
                map.putAll(obtainTypedMap((Map) obj));
            }
            if (shareType != null && !StringsKt.isBlank(shareType) && !map.isEmpty()) {
                Object obj2 = map.get(SharingChooserAnalytics.AE_CLICK_BEHAVIOR_KEY);
                if (obj2 instanceof Map) {
                    Map<String, Object> mapObtainTypedMap2 = obtainTypedMap((Map) obj2);
                    mapObtainTypedMap2.put(AerSystemSharingAnalyticsInfo.SHARE_TYPE_PARAM_KEY, shareType);
                    map.put(SharingChooserAnalytics.AE_CLICK_BEHAVIOR_KEY, mapObtainTypedMap2);
                }
            }
            C3675a.a aVar = C3675a.f12542e;
            Object obj3 = mapObtainTypedMap.get("name");
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                str = "unknown";
            }
            Object obj4 = mapObtainTypedMap.get("spmC");
            String str2 = obj4 instanceof String ? (String) obj4 : null;
            if (str2 == null) {
                str2 = "0";
            }
            Object obj5 = mapObtainTypedMap.get("spmD");
            String str3 = obj5 instanceof String ? (String) obj5 : null;
            C3675a c3675aM15901a = aVar.m15901a(str, str2, str3 != null ? str3 : "0", map);
            if (c3675aM15901a != null) {
                AbstractC22210a.m70841a(c3675aM15901a);
            }
        }

        private Companion() {
        }
    }

    private SharingChooserAnalytics() {
    }
}
