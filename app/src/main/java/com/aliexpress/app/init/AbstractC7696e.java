package com.aliexpress.app.init;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.module.navigation.AbstractC8031h;
import com.aliexpress.service.nav.C8174c;
import com.aliexpress.service.nav.Nav;
import p317j0.InterfaceC17370c;
import p374ku.C18780e;

/* renamed from: com.aliexpress.app.init.e */
/* loaded from: classes.dex */
public abstract class AbstractC7696e implements Nav.InterfaceC8168e {
    @Override // com.aliexpress.service.nav.Nav.InterfaceC8168e
    /* renamed from: a */
    public void mo29153a(Intent intent) {
        ComponentName component;
        if (intent == null || (component = intent.getComponent()) == null || !RealMainActivity.class.getName().equals(component.getClassName())) {
            return;
        }
        C8174c.m30779a("FLAG_ACTIVITY_CLEAR_TOP is enabled for this navigation transaction, because destination is also RealMainActivity");
        intent.addFlags(67108864);
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8168e
    /* renamed from: b */
    public String mo29154b(Context context, InterfaceC17370c interfaceC17370c, String str) {
        C8174c.m30793o(str, this);
        boolean zM30208g = false;
        if (!(context instanceof Activity)) {
            if (C18780e.m60429b().m60430a().mo30726d()) {
                Toast.makeText(context, "Nav.from()中参数不是Activity，aliexpress, aecmd, ugccmd协议将不可用噢！", 0).show();
            }
            C8174c.m30789k(str, this, "Context is not an Activity. Continue handling...");
            return str;
        }
        try {
            zM30208g = AbstractC8031h.m30208g((Activity) context, null, interfaceC17370c, str);
        } catch (Throwable unused) {
            C8174c.m30789k(str, this, "Dispatcher exception");
        }
        if (zM30208g) {
            C8174c.m30789k(str, this, "Found dispatcher");
            return null;
        }
        C8174c.m30789k(str, this, "Dispatcher isn't found");
        return str;
    }
}
