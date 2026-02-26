package com.aliexpress.app.main;

import com.alibaba.aliexpresshd.home.manager.ProfileItemManager;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import gb.AbstractC14807a;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* renamed from: com.aliexpress.app.main.b */
/* loaded from: classes4.dex */
public final class C7781b implements InterfaceC8163a {

    /* renamed from: a */
    public final ProfileItemManager f23893a;

    public C7781b(ProfileItemManager profileItemManager) {
        Intrinsics.checkNotNullParameter(profileItemManager, "profileItemManager");
        this.f23893a = profileItemManager;
    }

    /* renamed from: a */
    public final void m29323a(EventBean eventBean) {
        Integer numValueOf = eventBean != null ? Integer.valueOf(eventBean.getEventId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 100) || (numValueOf != null && numValueOf.intValue() == 104)) {
            this.f23893a.m17581o(true);
        } else if (numValueOf != null && numValueOf.intValue() == 102) {
            this.f23893a.m17581o(false);
        }
    }

    /* renamed from: b */
    public final C7781b m29324b() {
        EventCenter.m30729a().m30736h(this, EventType.build("BOTTOM_NAVIGATION_PRE_INIT_EVENT", 0), EventType.build("BOTTOM_NAVIGATION_INIT_EVENT", 0), EventType.build(AbstractC14807a.f43793a, 100), EventType.build(AbstractC14807a.f43793a, 104), EventType.build(AbstractC14807a.f43793a, 102));
        return this;
    }

    /* renamed from: c */
    public final void m29325c() {
        EventCenter.m30729a().m30738j(this);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        String eventName = eventBean != null ? eventBean.getEventName() : null;
        if (Intrinsics.areEqual(eventName, "BOTTOM_NAVIGATION_PRE_INIT_EVENT")) {
            this.f23893a.m17581o(false);
        } else if (Intrinsics.areEqual(eventName, "BOTTOM_NAVIGATION_INIT_EVENT")) {
            this.f23893a.m17581o(true);
        } else if (Intrinsics.areEqual(eventName, AbstractC14807a.f43793a)) {
            m29323a(eventBean);
        }
    }
}
