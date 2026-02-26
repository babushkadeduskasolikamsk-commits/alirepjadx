package com.aliexpress.app.init;

import android.content.Context;
import android.content.Intent;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.nav.Nav;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.app.init.p */
/* loaded from: classes.dex */
public final class C7726p implements Nav.InterfaceC8169f {

    /* renamed from: a */
    public static final C7726p f23802a = new C7726p();

    /* renamed from: b */
    public static boolean f23803b;

    static {
        EventCenter.m30729a().m30735g(new InterfaceC8163a() { // from class: com.aliexpress.app.init.o
            @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
            public final void onEventHandler(EventBean eventBean) {
                C7726p.m29187c(eventBean);
            }
        }, EventType.build("verify_event", 52), EventType.build("verify_event", 53));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m29187c(EventBean eventBean) {
        f23803b = false;
    }

    /* renamed from: d */
    public static final boolean m29188d() {
        return f23803b;
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8169f
    /* renamed from: a */
    public boolean mo29152a(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        boolean z11 = f23803b;
        boolean booleanExtra = intent.getBooleanExtra("session_verify", z11);
        f23803b = booleanExtra;
        return (z11 && booleanExtra) ? false : true;
    }
}
