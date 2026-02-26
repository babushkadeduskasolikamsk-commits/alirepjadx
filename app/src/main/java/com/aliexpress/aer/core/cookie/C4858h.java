package com.aliexpress.aer.core.cookie;

import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;

/* renamed from: com.aliexpress.aer.core.cookie.h */
/* loaded from: classes.dex */
public final class C4858h {

    /* renamed from: a */
    public static final C4858h f17350a = new C4858h();

    /* renamed from: c */
    public static final void m20254c(EventBean eventBean) {
        C4855e.f17346a.m20250g().m20225f();
    }

    /* renamed from: b */
    public final void m20255b() {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.aer.core.cookie.g
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C4858h.m20254c(eventBean);
            }
        }, EventType.build(AbstractC14807a.f43793a, 103));
    }
}
