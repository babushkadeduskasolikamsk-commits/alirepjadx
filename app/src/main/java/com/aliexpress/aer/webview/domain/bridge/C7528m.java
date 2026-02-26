package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.core.analytics.UnifiedBusinessAnalytics;
import com.aliexpress.aer.webview.data.pojo.Event;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.m */
/* loaded from: classes4.dex */
public final class C7528m implements InterfaceC7519d {

    /* renamed from: c */
    public static final a f23355c = new a(null);

    /* renamed from: a */
    public final UnifiedBusinessAnalytics f23356a;

    /* renamed from: b */
    public final String f23357b;

    /* renamed from: com.aliexpress.aer.webview.domain.bridge.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7528m(UnifiedBusinessAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f23356a = analytics;
        this.f23357b = "UT_TRACK_EVENT";
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get("type");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            throw new IllegalArgumentException("type field is required");
        }
        if (!Intrinsics.areEqual(str, "click") && !Intrinsics.areEqual(str, "exposure") && !Intrinsics.areEqual(str, "custom")) {
            throw new IllegalArgumentException("type field should be 'click' or 'exposure' or 'custom'");
        }
        Object obj2 = event.getPayload().get("parameters");
        Map map = obj2 instanceof Map ? (Map) obj2 : null;
        if (map == null) {
            throw new IllegalArgumentException("parameters field is required");
        }
        if (map.get("name") == null) {
            throw new IllegalArgumentException("'parameters' field's 'name' field is required");
        }
        this.f23356a.mo19653a(MapsKt.plus(map, TuplesKt.m57998to("eventType", Intrinsics.areEqual(str, "click") ? "2101" : Intrinsics.areEqual(str, "exposure") ? "2201" : "19999")));
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
