package com.aliexpress.aer.legacy.channel;

import java.util.HashMap;
import java.util.Map;
import p546r7.AbstractC20679a;

/* renamed from: com.aliexpress.aer.legacy.channel.m */
/* loaded from: classes.dex */
public class C5641m extends AbstractC5645q {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo22673b(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "HuaWeiPreInstalledChannel"
            r1 = 1
            r2 = 0
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r4 = "get"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch: java.lang.Throwable -> L2e
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r2] = r6     // Catch: java.lang.Throwable -> L2e
            java.lang.reflect.Method r4 = r3.getDeclaredMethod(r4, r5)     // Catch: java.lang.Throwable -> L2e
            java.lang.Object[] r5 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L2e
            java.lang.String r6 = "ro.huawei.ae.pre.channel"
            r5[r2] = r6     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r3 = r4.invoke(r3, r5)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L34
            java.lang.String r4 = "play_out_pre_huawei"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Throwable -> L2e
            if (r3 == 0) goto L34
            r3 = 1
            goto L35
        L2e:
            r3 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.aliexpress.aer.legacy.channel.C5632d.m22644b(r0, r3, r4)
        L34:
            r3 = 0
        L35:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]
            r5[r2] = r8
            r5[r1] = r4
            java.lang.String r8 = "app %s is preinstalled app %s"
            java.lang.String r8 = java.lang.String.format(r8, r5)
            java.lang.Object[] r1 = new java.lang.Object[r2]
            com.aliexpress.aer.legacy.channel.C5632d.m22646e(r0, r8, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.legacy.channel.C5641m.mo22673b(java.lang.String):boolean");
    }

    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: c */
    public String mo22674c() {
        return "play_out_pre_huawei";
    }

    @Override // com.aliexpress.aer.legacy.channel.AbstractC5645q
    /* renamed from: d */
    public void mo22675d(boolean z11) {
        if (z11) {
            C5632d.m22646e("HuaWeiPreInstalledChannel", "this is preinstalled app", new Object[0]);
            C5637i.m22670c("PreInstalled_HuaWei_PreInstalled", m22676f());
        } else {
            C5632d.m22646e("HuaWeiPreInstalledChannel", "this is not preinstalled app", new Object[0]);
            C5637i.m22670c("PreInstalled_Not_HuaWei_PreInstalled", m22676f());
        }
        String strM22666d = C5635g.m22663b().m22666d("csp_preinstalled_huawei_preinstalled", null);
        if (strM22666d == null) {
            C5632d.m22646e("HuaWeiPreInstalledChannel", "first read preinstalled flag isPreInstallApp: " + z11, new Object[0]);
            C5635g.m22663b().m22668f("csp_preinstalled_huawei_preinstalled", String.valueOf(z11));
            if (z11) {
                C5637i.m22670c("PreInstalled_First_Read_HuaWei_PreInstalled", m22676f());
                return;
            } else {
                C5637i.m22670c("PreInstalled_First_Read_Not_HuaWei_PreInstalled", m22676f());
                return;
            }
        }
        C5632d.m22646e("HuaWeiPreInstalledChannel", "non first read preinstalled flag isPreInstallApp: " + z11, new Object[0]);
        if (z11) {
            C5637i.m22670c("PreInstalled_Non_First_Read_HuaWei_PreInstalled", m22676f());
        } else {
            C5637i.m22670c("PreInstalled_Non_First_Read_Not_HuaWei_PreInstalled", m22676f());
        }
        C5632d.m22646e("HuaWeiPreInstalledChannel", "oldValue: " + strM22666d, new Object[0]);
        if (!strM22666d.equals(Boolean.TRUE.toString()) && !strM22666d.equals(Boolean.FALSE.toString())) {
            C5632d.m22647g("HuaWeiPreInstalledChannel", "may be malicious user illegally tamper data", new Object[0]);
            C5637i.m22670c("PreInstalled_HuaWei_PreInstalled_Malicious_User_Tamper_Data", m22676f());
            return;
        }
        C5632d.m22646e("HuaWeiPreInstalledChannel", "valid old value", new Object[0]);
        if (strM22666d.equals(String.valueOf(z11))) {
            C5632d.m22646e("HuaWeiPreInstalledChannel", "old value equals new value, do nothing", new Object[0]);
            return;
        }
        C5632d.m22647g("HuaWeiPreInstalledChannel", "old value not equals new value, may be fraud", new Object[0]);
        if (strM22666d.equals(Boolean.FALSE.toString())) {
            C5632d.m22647g("HuaWeiPreInstalledChannel", "old value not equals new value, non preinstalled to preinstalled", new Object[0]);
            C5637i.m22670c("PreInstalled_Non_HuaWei_PreInstalled_To_HuaWei_PreInstalled", m22676f());
        } else {
            C5632d.m22647g("HuaWeiPreInstalledChannel", "old value not equals new value, preinstalled to non preinstalled", new Object[0]);
            C5637i.m22670c("PreInstalled_HuaWei_PreInstalled_To_Non_HuaWei_PreInstalled", m22676f());
        }
    }

    /* renamed from: f */
    public Map m22676f() {
        String strM66169c = AbstractC20679a.m66169c(C5631c.m22640b().m22642a());
        HashMap map = new HashMap();
        map.put("utDid", strM66169c);
        return map;
    }
}
