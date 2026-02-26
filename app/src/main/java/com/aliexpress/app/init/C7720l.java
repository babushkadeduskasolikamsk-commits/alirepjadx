package com.aliexpress.app.init;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.aliexpress.service.nav.C8174c;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;
import p317j0.InterfaceC17370c;
import p469oq.C19844b;
import s30.C21415i;

/* renamed from: com.aliexpress.app.init.l */
/* loaded from: classes.dex */
public class C7720l extends AbstractC7696e {

    /* renamed from: a */
    public OConfigListener f23795a = new a();

    /* renamed from: b */
    public boolean f23796b = m29173d();

    /* renamed from: c */
    public int f23797c = 0;

    /* renamed from: com.aliexpress.app.init.l$a */
    public class a implements OConfigListener {
        public a() {
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map map) {
            if ("pre_api".equals(str)) {
                C7720l.this.f23796b = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("pre_api", "disable_pre_api", "false"));
            }
        }
    }

    @Override // com.aliexpress.app.init.AbstractC7696e, com.aliexpress.service.nav.Nav.InterfaceC8168e
    /* renamed from: b */
    public String mo29154b(Context context, InterfaceC17370c interfaceC17370c, String str) {
        String strM64071c;
        try {
            Uri data = Intent.parseUri(str, 0).getData();
            if (data.getPath().contains("new_inapp_browser")) {
                return data.toString();
            }
        } catch (Throwable unused) {
            Exception exc = new Exception("Failed to get path from url = " + str + ". handleAction method");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Got exception when trying to get path from ");
            sb2.append(str);
            C8174c.m30787i(sb2.toString());
            C21415i.m68740b().m68743e(exc);
        }
        C8174c.m30793o(str, this);
        if (this.f23796b) {
            return super.mo29154b(context, interfaceC17370c, str);
        }
        int i11 = this.f23797c;
        this.f23797c = i11 + 1;
        if (i11 == 0 && (strM64071c = C19844b.m64071c(context, interfaceC17370c, str)) != null) {
            if (strM64071c.equals("")) {
                this.f23797c--;
                C8174c.m30789k(str, this, "PreProcessor handled it");
                return null;
            }
            str = strM64071c;
        }
        this.f23797c--;
        return super.mo29154b(context, interfaceC17370c, str);
    }

    /* renamed from: d */
    public final boolean m29173d() {
        OrangeConfig.getInstance().registerListener(new String[]{"pre_api"}, this.f23795a, false);
        return MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(OrangeConfig.getInstance().getConfig("pre_api", "disable_pre_api", "false"));
    }
}
