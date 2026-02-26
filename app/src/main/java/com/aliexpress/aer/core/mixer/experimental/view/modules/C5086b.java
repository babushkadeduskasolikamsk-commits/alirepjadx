package com.aliexpress.aer.core.mixer.experimental.view.modules;

import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.modules.b */
/* loaded from: classes4.dex */
public final class C5086b {

    /* renamed from: a */
    public final EventCenter f17841a;

    /* renamed from: b */
    public final Map f17842b;

    /* renamed from: c */
    public final Map f17843c;

    public C5086b(EventCenter eventCenter) {
        Intrinsics.checkNotNullParameter(eventCenter, "eventCenter");
        this.f17841a = eventCenter;
        this.f17842b = new LinkedHashMap();
        this.f17843c = new LinkedHashMap();
    }

    /* renamed from: c */
    public static final void m20911c(C5086b c5086b, EventBean eventBean) {
        List list = (List) c5086b.f17843c.get(EventType.build(eventBean.getEventName(), eventBean.getEventId()).asKey());
        if (list == null) {
            return;
        }
        Object object = eventBean.getObject();
        Map map = object instanceof Map ? (Map) object : null;
        InterfaceC18801k interfaceC18801kM60500a = map != null ? AbstractC18803m.m60500a(map) : null;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(interfaceC18801kM60500a);
        }
    }

    /* renamed from: b */
    public final void m20912b(String name, Function1 onReceiveEvent) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(onReceiveEvent, "onReceiveEvent");
        EventType eventTypeM20915b = AbstractC5087c.m20915b(name);
        String strAsKey = eventTypeM20915b.asKey();
        Map map = this.f17843c;
        Object arrayList = map.get(strAsKey);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(strAsKey, arrayList);
        }
        List list = (List) arrayList;
        if (this.f17842b.get(strAsKey) != null) {
            list.add(onReceiveEvent);
            return;
        }
        InterfaceC8163a interfaceC8163a = new InterfaceC8163a() { // from class: com.aliexpress.aer.core.mixer.experimental.view.modules.a
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C5086b.m20911c(this.f17840a, eventBean);
            }
        };
        list.add(onReceiveEvent);
        this.f17842b.put(strAsKey, interfaceC8163a);
        this.f17841a.m30735g(interfaceC8163a, eventTypeM20915b);
    }

    /* renamed from: d */
    public final void m20913d() {
        Iterator it = MapsKt.toMap(this.f17842b).entrySet().iterator();
        while (it.hasNext()) {
            this.f17841a.m30737i((InterfaceC8163a) ((Map.Entry) it.next()).getValue());
        }
        this.f17842b.clear();
        this.f17843c.clear();
    }

    public /* synthetic */ C5086b(EventCenter eventCenter, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? EventCenter.m30729a() : eventCenter);
    }
}
