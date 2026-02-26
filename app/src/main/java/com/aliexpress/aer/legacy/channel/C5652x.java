package com.aliexpress.aer.legacy.channel;

import java.util.HashMap;
import java.util.Map;
import p546r7.AbstractC20679a;

/* renamed from: com.aliexpress.aer.legacy.channel.x */
/* loaded from: classes.dex */
public class C5652x extends AbstractC5645q {
    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: b */
    public boolean mo22673b(String str) {
        boolean zBooleanValue;
        try {
            zBooleanValue = ((Boolean) Class.forName("miui.os.MiuiInit").getMethod("isPreinstalledPackage", String.class).invoke(null, str)).booleanValue();
        } catch (Throwable th2) {
            C5632d.m22644b("XiaoMiPreInstalledChannel", th2, new Object[0]);
            zBooleanValue = false;
        }
        C5632d.m22646e("XiaoMiPreInstalledChannel", String.format("app %s is preinstalled app %s", str, Boolean.valueOf(zBooleanValue)), new Object[0]);
        return zBooleanValue;
    }

    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: c */
    public String mo22674c() {
        return "play_out_pre_xiaomi";
    }

    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: d */
    public void mo22675d(boolean z11) {
        if (z11) {
            C5632d.m22646e("XiaoMiPreInstalledChannel", "this is preinstalled app", new Object[0]);
            C5637i.m22670c("PreInstalled_XiaoMi_PreInstalled", m22682f());
        } else {
            C5632d.m22646e("XiaoMiPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            C5637i.m22670c("PreInstalled_Not_XiaoMi_PreInstalled", m22682f());
        }
        String strM22666d = C5635g.m22663b().m22666d("csp_preinstalled_xiaomi_preinstalled", null);
        if (strM22666d == null) {
            C5632d.m22646e("XiaoMiPreInstalledChannel", "first read preinstalled flag isPreInstallApp: " + z11, new Object[0]);
            C5635g.m22663b().m22668f("csp_preinstalled_xiaomi_preinstalled", String.valueOf(z11));
            if (z11) {
                C5637i.m22670c("PreInstalled_First_Read_XiaoMi_PreInstalled", m22682f());
                return;
            } else {
                C5637i.m22670c("PreInstalled_First_Read_Not_XiaoMi_PreInstalled", m22682f());
                return;
            }
        }
        C5632d.m22646e("XiaoMiPreInstalledChannel", "non first read preinstalled flag isPreInstallApp: " + z11, new Object[0]);
        if (z11) {
            C5637i.m22670c("PreInstalled_Non_First_Read_XiaoMi_PreInstalled", m22682f());
        } else {
            C5637i.m22670c("PreInstalled_Non_First_Read_Not_XiaoMi_PreInstalled", m22682f());
        }
        C5632d.m22646e("XiaoMiPreInstalledChannel", "oldValue: " + strM22666d, new Object[0]);
        if (!strM22666d.equals(Boolean.TRUE.toString()) && !strM22666d.equals(Boolean.FALSE.toString())) {
            C5632d.m22647g("XiaoMiPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
            C5637i.m22670c("PreInstalled_XiaoMi_PreInstalled_Malicious_User_Tamper_Data", m22682f());
            return;
        }
        C5632d.m22646e("XiaoMiPreInstalledChannel", "valid old value", new Object[0]);
        if (strM22666d.equals(String.valueOf(z11))) {
            C5632d.m22646e("XiaoMiPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
            return;
        }
        C5632d.m22647g("XiaoMiPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
        if (strM22666d.equals(Boolean.FALSE.toString())) {
            C5632d.m22647g("XiaoMiPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
            C5637i.m22670c("PreInstalled_Non_XiaoMi_PreInstalled_To_XiaoMi_PreInstalled", m22682f());
        } else {
            C5632d.m22647g("XiaoMiPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
            C5637i.m22670c("PreInstalled_XiaoMi_PreInstalled_To_Non_XiaoMi_PreInstalled", m22682f());
        }
    }

    /* renamed from: f */
    public Map m22682f() {
        String strM66169c = AbstractC20679a.m66169c(C5631c.m22640b().m22642a());
        HashMap map = new HashMap();
        map.put("utDid", strM66169c);
        return map;
    }
}
