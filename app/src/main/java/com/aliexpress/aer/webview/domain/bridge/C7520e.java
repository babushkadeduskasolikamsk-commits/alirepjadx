package com.aliexpress.aer.webview.domain.bridge;

import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.webview.data.pojo.Event;
import com.p125uc.webview.export.extension.UCCore;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import pe.C20167d;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.e */
/* loaded from: classes4.dex */
public final class C7520e implements InterfaceC7519d {

    /* renamed from: a */
    public final String f23337a = "LOCAL_ANALYTICS_WEB_PAGE_VIEW";

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Map mapEmptyMap;
        Object obj = event.getPayload().get("page");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map != null) {
            mapEmptyMap = new LinkedHashMap(MapsKt.mapCapacity(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                mapEmptyMap.put(String.valueOf(entry.getKey()), entry.getValue());
            }
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Object obj2 = map != null ? map.get("name") : null;
        AbstractC4750c.m19865a().m19829t(C20167d.m75809constructorimpl(obj2 instanceof String ? (String) obj2 : null, (2097150 & 2) != 0 ? null : null, (2097150 & 4) != 0 ? null : null, (2097150 & 8) != 0 ? null : null, (2097150 & 16) != 0 ? null : null, (2097150 & 32) != 0 ? null : null, (2097150 & 64) != 0 ? null : null, (2097150 & 128) != 0 ? null : null, (2097150 & 256) != 0 ? null : null, (2097150 & 512) != 0 ? null : null, (2097150 & 1024) != 0 ? null : null, (2097150 & 2048) != 0 ? null : null, (2097150 & 4096) != 0 ? null : null, (2097150 & 8192) != 0 ? null : null, (2097150 & 16384) != 0 ? null : null, (2097150 & 32768) != 0 ? null : null, (2097150 & 65536) != 0 ? null : null, (2097150 & 131072) != 0 ? null : null, (2097150 & 262144) != 0 ? null : null, (2097150 & 524288) == 0 ? null : null, (2097150 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : null), mapEmptyMap);
        return Event.makeSuccess$default(event, null, 1, null);
    }
}
