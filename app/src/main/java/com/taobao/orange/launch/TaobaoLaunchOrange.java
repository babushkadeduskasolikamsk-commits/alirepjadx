package com.taobao.orange.launch;

import android.app.Application;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.orange.OConfig;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes5.dex */
public class TaobaoLaunchOrange implements Serializable {
    private static final String TAG = "TbLaunchOrange";

    public void init(Application application, HashMap<String, Object> map) {
        String str;
        String str2;
        OLog.m46630d(TAG, "init start", new Object[0]);
        String str3 = "*";
        OConstant.ENV env = OConstant.ENV.ONLINE;
        int envMode = env.getEnvMode();
        try {
            str2 = (String) map.get("appVersion");
            try {
                envMode = ((Integer) map.get(OConstant.LAUNCH_ENVINDEX)).intValue();
                str = envMode == env.getEnvMode() ? (String) map.get(OConstant.LAUNCH_ONLINEAPPKEY) : envMode == OConstant.ENV.PREPARE.getEnvMode() ? (String) map.get(OConstant.LAUNCH_PREAPPKEY) : (String) map.get(OConstant.LAUNCH_TESTAPPKEY);
            } catch (Throwable th2) {
                th = th2;
                str3 = str2;
                OLog.m46631e(TAG, UCCore.LEGACY_EVENT_INIT, th, new Object[0]);
                str = "21646297";
                str2 = str3;
                OrangeConfig.getInstance().init(application, new OConfig.Builder().setAppKey(str).setAppVersion(str2).setEnv(envMode).setServerType(OConstant.SERVER.TAOBAO.ordinal()).setIndexUpdateMode(OConstant.UPDMODE.O_XMD.ordinal()).setReportAck(false).setStatUsedConfig(true).setTime(-1L).build());
            }
        } catch (Throwable th3) {
            th = th3;
        }
        OrangeConfig.getInstance().init(application, new OConfig.Builder().setAppKey(str).setAppVersion(str2).setEnv(envMode).setServerType(OConstant.SERVER.TAOBAO.ordinal()).setIndexUpdateMode(OConstant.UPDMODE.O_XMD.ordinal()).setReportAck(false).setStatUsedConfig(true).setTime(-1L).build());
    }
}
