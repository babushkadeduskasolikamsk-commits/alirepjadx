package com.aliexpress.aer.webview.domain.bridge;

import co.InterfaceC3726a;
import com.aliexpress.aer.webview.data.pojo.Event;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.aer.performance.webview.PerformanceAnalyticsWebPage;

/* renamed from: com.aliexpress.aer.webview.domain.bridge.h */
/* loaded from: classes4.dex */
public final class C7523h implements InterfaceC7519d {

    /* renamed from: a */
    public final String f23344a;

    /* renamed from: b */
    public final List f23345b;

    public C7523h(boolean z11, PerformanceAnalyticsWebPage performanceAnalyticsWebPage) {
        Intrinsics.checkNotNullParameter(performanceAnalyticsWebPage, "performanceAnalyticsWebPage");
        this.f23344a = "PERFORMANCE_EVENT";
        this.f23345b = CollectionsKt.listOf((Object[]) new InterfaceC3726a[]{new InterfaceC3726a.b(z11, performanceAnalyticsWebPage), new InterfaceC3726a.c(z11, performanceAnalyticsWebPage), new InterfaceC3726a.a(performanceAnalyticsWebPage)});
    }

    @Override // com.aliexpress.aer.webview.domain.bridge.InterfaceC7519d
    /* renamed from: a */
    public Object mo28497a(Event event, Continuation continuation) {
        Object obj = event.getPayload().get("data");
        Map map = obj instanceof Map ? (Map) obj : null;
        if (map == null) {
            return event.makeError("field 'data' not found");
        }
        Object obj2 = map.get("event_type");
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            return event.makeError("field 'event_type' not found");
        }
        InterfaceC3726a interfaceC3726aM28502b = m28502b(this.f23345b, str);
        if (interfaceC3726aM28502b != null) {
            return interfaceC3726aM28502b.mo16059a(event, map);
        }
        return event.makeError("'" + str + "' is not registered handler");
    }

    /* renamed from: b */
    public final InterfaceC3726a m28502b(List list, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = this.f23345b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((InterfaceC3726a) next).getType(), str)) {
                break;
            }
        }
        return (InterfaceC3726a) next;
    }
}
