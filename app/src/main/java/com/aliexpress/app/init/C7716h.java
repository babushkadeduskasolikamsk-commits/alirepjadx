package com.aliexpress.app.init;

import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.core.localization.tools.InterfaceC4887b;
import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.common.util.AbstractC7866h;
import com.aliexpress.module.extra.service.IExtraService;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import kotlin.jvm.internal.Intrinsics;
import p219fg.C14483b;
import p548r9.AbstractC20694c;

/* renamed from: com.aliexpress.app.init.h */
/* loaded from: classes.dex */
public final class C7716h implements InterfaceC4887b {
    @Override // com.aliexpress.aer.core.localization.tools.InterfaceC4887b
    /* renamed from: a */
    public void mo20343a(String local) {
        Intrinsics.checkNotNullParameter(local, "local");
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("APP_SETTING_CHANGE", 400)));
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("SettingsEvent", 1000)));
        AerCookieManager.m20223l(C4855e.f17346a.m20250g(), null, 1, null);
        AbstractC7866h.m29452b(AbstractC8160a.m30717b());
        AbstractC7866h.m29451a(AbstractC8160a.m30717b());
        IExtraService iExtraService = (IExtraService) AbstractC20694c.getServiceInstance(IExtraService.class);
        if (iExtraService != null) {
            iExtraService.doOpCmd("sb");
        }
        TranslationProvider.f19863d.m23382c();
        C14483b.f42840a.m50983c();
    }
}
