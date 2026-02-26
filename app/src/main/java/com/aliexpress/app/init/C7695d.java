package com.aliexpress.app.init;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.app.init.d */
/* loaded from: classes.dex */
public final class C7695d implements Nav.InterfaceC8169f {

    /* renamed from: a */
    public static final C7695d f23741a = new C7695d();

    /* renamed from: b */
    public static boolean f23742b;

    static {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.app.init.c
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C7695d.m29150c(eventBean);
            }
        }, EventType.build("captcha_event", 50), EventType.build("captcha_event", 51));
    }

    /* renamed from: c */
    public static final void m29150c(EventBean eventBean) {
        f23742b = false;
    }

    /* renamed from: d */
    public static final boolean m29151d() {
        return f23742b;
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8169f
    /* renamed from: a */
    public boolean mo29152a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        boolean z11 = f23742b;
        boolean booleanExtra = intent.getBooleanExtra("anti_attack", z11);
        f23742b = booleanExtra;
        return (z11 && booleanExtra) ? false : true;
    }
}
