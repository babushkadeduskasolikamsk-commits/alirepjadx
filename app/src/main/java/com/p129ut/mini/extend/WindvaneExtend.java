package com.p129ut.mini.extend;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.p129ut.mini.core.WVUserTrack;
import com.p129ut.mini.module.process.AbsMultiProcessAdapter;
import com.p129ut.mini.module.process.MultiProcessManager;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
public class WindvaneExtend {
    public static void registerWindvane(boolean z11) {
        if (!UTExtendSwitch.bWindvaneExtend) {
            AbstractC17461k.m57063t("UTAnalytics", "user disable WVTBUserTrack ");
            return;
        }
        if (z11) {
            AbstractC17461k.m57063t("UTAnalytics", "Has registered WVTBUserTrack plugin,not need to register again! ");
            return;
        }
        try {
            AbsMultiProcessAdapter multiProcessAdapter = MultiProcessManager.getMultiProcessAdapter();
            Class<? extends WVApiPlugin> cls = WVUserTrack.class;
            Class<? extends WVApiPlugin> subProcessWVApiPluginClass = multiProcessAdapter != null ? multiProcessAdapter.isUiSubProcess() ? multiProcessAdapter.getSubProcessWVApiPluginClass() : cls : null;
            if (subProcessWVApiPluginClass != null) {
                cls = subProcessWVApiPluginClass;
            }
            WVPluginManager.registerPlugin(com.aliexpress.module.windvane.plugin.WVUserTrack.PLUGINNAME, cls, true);
            AbstractC17461k.m57049f("UTAnalytics", "register WVTBUserTrack Success");
        } catch (Throwable th2) {
            AbstractC17461k.m57052i("UTAnalytics", "Exception", th2.toString());
        }
    }
}
