package com.taobao.tlog.adapter;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListener;
import com.taobao.tao.log.ITLogController;
import com.taobao.tao.log.TLogConstant;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.TaskManager;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.Map;

/* loaded from: classes5.dex */
public class TLogConfigSwitchReceiver {
    private static final String TAG = "TLogConfigSwitchReceiver";

    public static void init(final Context context) {
        OrangeConfig.getInstance().registerListener(new String[]{"remote_debuger_android"}, new OrangeConfigListener() { // from class: com.taobao.tlog.adapter.TLogConfigSwitchReceiver.1
            @Override // com.taobao.orange.OrangeConfigListener
            public void onConfigUpdate(String str) throws NumberFormatException {
                long jCurrentTimeMillis;
                Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
                if (configs != null) {
                    SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
                    String str2 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_DESTROY);
                    String str3 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_SWITCH);
                    String str4 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL);
                    String str5 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_MODULE);
                    String str6 = configs.get(TLogConstant.REMOTE_DEBUGER_LOG_ENDTIME);
                    String str7 = configs.get("tlog_pull");
                    ITLogController tLogControler = TLogInitializer.getTLogControler();
                    if (tLogControler == null || TextUtils.isEmpty(str2)) {
                        return;
                    }
                    if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str2)) {
                        TLogInitializer.delete();
                        tLogControler.openLog(false);
                        tLogControler.destroyLog(true);
                        editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_SWITCH, false);
                        return;
                    }
                    tLogControler.destroyLog(false);
                    if (TextUtils.isEmpty(str3)) {
                        return;
                    }
                    if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(str3)) {
                        tLogControler.openLog(true);
                        editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_SWITCH, true);
                    } else if ("false".equalsIgnoreCase(str3)) {
                        tLogControler.openLog(false);
                        editorEdit.putBoolean(TLogConstant.REMOTE_DEBUGER_LOG_SWITCH, false);
                    }
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    tLogControler.setLogLevel(str4);
                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_LEVEL, str4);
                    if (TextUtils.isEmpty(str5)) {
                        return;
                    }
                    tLogControler.setModuleFilter(TLogUtils.makeModule(str5));
                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_MODULE, str5);
                    if (TextUtils.isEmpty(str6)) {
                        tLogControler.setEndTime(System.currentTimeMillis());
                        editorEdit.putLong(TLogConstant.REMOTE_DEBUGER_LOG_ENDTIME, System.currentTimeMillis());
                    } else {
                        try {
                            jCurrentTimeMillis = System.currentTimeMillis() + (Integer.parseInt(str6) * 1000);
                        } catch (NumberFormatException unused) {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() + 86400000;
                        if (jCurrentTimeMillis > System.currentTimeMillis() && jCurrentTimeMillis < jCurrentTimeMillis2) {
                            tLogControler.setEndTime(jCurrentTimeMillis);
                            editorEdit.putLong(TLogConstant.REMOTE_DEBUGER_LOG_ENDTIME, jCurrentTimeMillis);
                        } else if (jCurrentTimeMillis >= jCurrentTimeMillis2) {
                            tLogControler.setEndTime(jCurrentTimeMillis2);
                            editorEdit.putLong(TLogConstant.REMOTE_DEBUGER_LOG_ENDTIME, jCurrentTimeMillis2);
                        } else {
                            tLogControler.setEndTime(System.currentTimeMillis());
                            editorEdit.putLong(TLogConstant.REMOTE_DEBUGER_LOG_ENDTIME, System.currentTimeMillis());
                        }
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        if (str7.equals(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                            TaskManager.getInstance().queryTraceStatus(context);
                        }
                        editorEdit.putString("tlog_pull", str7);
                    }
                    editorEdit.putString(TLogConstant.REMOTE_DEBUGER_LOG_VERSION, TLogUtils.getAppBuildVersion(context));
                    editorEdit.apply();
                }
            }
        });
    }
}
