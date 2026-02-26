package com.aliexpress.app.main;

import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.aliexpress.app.main.j */
/* loaded from: classes4.dex */
public final class C7789j implements InterfaceC8163a {

    /* renamed from: a */
    public final ShopCartItemCountManager f23903a;

    public C7789j(ShopCartItemCountManager shopCartItemCountManager) {
        Intrinsics.checkNotNullParameter(shopCartItemCountManager, "shopCartItemCountManager");
        this.f23903a = shopCartItemCountManager;
    }

    /* renamed from: a */
    public final boolean m29330a(EventBean eventBean) {
        return Intrinsics.areEqual(eventBean.getEventName(), "ShopCartEvent") && eventBean.getEventId() == 200;
    }

    /* renamed from: b */
    public final C7789j m29331b() {
        EventCenter.m30729a().m30736h(this, EventType.build("BOTTOM_NAVIGATION_PRE_INIT_EVENT", 0), EventType.build("BOTTOM_NAVIGATION_INIT_EVENT", 0), EventType.build(AbstractC14807a.f43793a, 106), EventType.build(AbstractC14807a.f43793a, 102), EventType.build("ShopCartEvent", 200));
        return this;
    }

    /* renamed from: c */
    public final void m29332c() {
        EventCenter.m30729a().m30738j(this);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        if (eventBean == null || !m29330a(eventBean)) {
            if (Intrinsics.areEqual(eventBean != null ? eventBean.getEventName() : null, "BOTTOM_NAVIGATION_PRE_INIT_EVENT")) {
                this.f23903a.m29317h();
                return;
            }
            if (Intrinsics.areEqual(eventBean != null ? eventBean.getEventName() : null, "BOTTOM_NAVIGATION_INIT_EVENT")) {
                this.f23903a.m29320k();
                return;
            } else {
                this.f23903a.m29318i();
                return;
            }
        }
        Object object = eventBean.getObject();
        Map map = object instanceof Map ? (Map) object : null;
        if (map == null) {
            return;
        }
        Object obj = map.get("count");
        Long l11 = obj instanceof Long ? (Long) obj : null;
        if (l11 != null) {
            this.f23903a.m29319j((int) l11.longValue());
        }
    }
}
