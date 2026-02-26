package com.aliexpress.aer.core.mixer.experimental.view.functions;

import com.aliexpress.aer.core.mixer.experimental.view.modules.AbstractC5087c;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.fusion.functions.InterfaceC8684c;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.h */
/* loaded from: classes.dex */
public final class C5033h implements InterfaceC8684c {

    /* renamed from: a */
    public final EventCenter f17763a;

    /* renamed from: b */
    public final String f17764b;

    public C5033h(EventCenter eventCenter) {
        Intrinsics.checkNotNullParameter(eventCenter, "eventCenter");
        this.f17763a = eventCenter;
        this.f17764b = "broadcastSubscribe";
    }

    /* renamed from: d */
    public static final void m20864d(InterfaceC8684c.a aVar, InterfaceC8684c.b bVar, EventBean eventBean) {
        Object object = eventBean.getObject();
        Map map = object instanceof Map ? (Map) object : null;
        aVar.m32885d(1, map != null ? AbstractC18803m.m60500a(map) : null);
        bVar.m32888a();
    }

    /* renamed from: e */
    public static final Unit m20865e(C5033h c5033h, InterfaceC8163a interfaceC8163a) {
        c5033h.f17763a.m30737i(interfaceC8163a);
        return Unit.INSTANCE;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(final InterfaceC8684c.a args, final InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        if (c18800j == null) {
            return null;
        }
        EventType eventTypeM20915b = AbstractC5087c.m20915b(c18800j.m60492c());
        final InterfaceC8163a interfaceC8163a = new InterfaceC8163a() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.f
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C5033h.m20864d(args, uiController, eventBean);
            }
        };
        this.f17763a.m30735g(interfaceC8163a, eventTypeM20915b);
        args.m32887f(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C5033h.m20865e(this.f17761a, interfaceC8163a);
            }
        });
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f17764b;
    }

    public /* synthetic */ C5033h(EventCenter eventCenter, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? EventCenter.m30729a() : eventCenter);
    }
}
