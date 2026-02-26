package com.taobao.accs.utl;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ChannelService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class OrangeAdapter {
    private static final String ACCS_ENABLE_KEY = "main_function_enable";
    private static final String HEARTBEAT_KEY = "heartbeat_smart_enable";
    public static final String NAMESPACE = "accs";
    private static final String PULLUP = "pullup";
    private static final String TAG = "OrangeAdapter";
    private static final String TNET_ELECTION_KEY = "election_enable";
    private static final String TNET_LOG_KEY = "tnet_log_off";
    public static boolean mOrangeValid = true;

    public static class OrangeListener implements OrangeConfigListenerV1 {
        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) {
            if (GlobalClientInfo.getContext() == null) {
                ALog.m46595e(OrangeAdapter.TAG, "onConfigUpdate context null", new Object[0]);
                return;
            }
            try {
                ALog.m46596i(OrangeAdapter.TAG, "onConfigUpdate", "namespace", str);
                if (str == null || !"accs".equals(str)) {
                    return;
                }
                OrangeAdapter.checkAccsEnabled();
                OrangeAdapter.getConfigForAccs();
            } catch (Throwable th2) {
                ALog.m46594e(OrangeAdapter.TAG, "onConfigUpdate", th2, new Object[0]);
            }
        }
    }

    public static void checkAccsEnabled() {
        if (!isAccsEnabled()) {
            ALog.m46595e(TAG, "force disable service", new Object[0]);
            ACCSManager.forceDisableService(GlobalClientInfo.getContext());
        } else if (UtilityImpl.getFocusDisableStatus(GlobalClientInfo.getContext())) {
            ALog.m46596i(TAG, "force enable service", new Object[0]);
            ACCSManager.forceEnableService(GlobalClientInfo.getContext());
        }
    }

    public static String getConfig(String str, String str2, String str3) {
        if (mOrangeValid) {
            return OrangeConfig.getInstance().getConfig(str, str2, str3);
        }
        ALog.m46599w(TAG, "no orange sdk", new Object[0]);
        return str3;
    }

    public static void getConfigForAccs() {
        HashMap map = new HashMap();
        map.put("tnet_log_off", Boolean.valueOf(getConfig("accs", "tnet_log_off", "false")));
        map.put("election_enable", Boolean.valueOf(getConfig("accs", "election_enable", String.valueOf(GlobalClientInfo.mSupprotElection))));
        map.put(Constants.SP_KEY_HB_SMART_ENABLE, Boolean.valueOf(getConfig("accs", HEARTBEAT_KEY, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)));
        saveConfigsToSP(GlobalClientInfo.getContext(), map);
        saveConfigToSP(GlobalClientInfo.getContext(), ChannelService.SUPPORT_FOREGROUND_VERSION_KEY, UtilityImpl.String2Int(getConfig("accs", ChannelService.SUPPORT_FOREGROUND_VERSION_KEY, String.valueOf(24))));
        savePullupInfo(getConfig("accs", PULLUP, null));
    }

    private static boolean getConfigFromSP(Context context, String str, boolean z11) {
        try {
            return context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getBoolean(str, z11);
        } catch (Exception e11) {
            ALog.m46594e(TAG, "getConfigFromSP fail:", e11, ExperimentGroupDO.COLUMN_KEY, str);
            return z11;
        }
    }

    public static String getPullupInfo() {
        try {
            return GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_FILE_NAME, 0).getString(PULLUP, null);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "getPullupInfo fail:", th2, new Object[0]);
            return null;
        }
    }

    public static boolean isAccsEnabled() {
        boolean zBooleanValue;
        try {
            zBooleanValue = Boolean.valueOf(getConfig("accs", ACCS_ENABLE_KEY, MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)).booleanValue();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "isAccsEnabled", th2, new Object[0]);
            zBooleanValue = true;
        }
        ALog.m46596i(TAG, "isAccsEnabled", "enable", Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public static boolean isSmartHb() {
        boolean configFromSP;
        try {
            configFromSP = getConfigFromSP(GlobalClientInfo.getContext(), Constants.SP_KEY_HB_SMART_ENABLE, true);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "isSmartHb", th2, new Object[0]);
            configFromSP = true;
        }
        ALog.m46593d(TAG, "isSmartHb", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(configFromSP));
        return configFromSP;
    }

    public static boolean isTnetLogOff(boolean z11) {
        boolean z12;
        String config;
        boolean zBooleanValue;
        if (z11) {
            try {
                config = getConfig("accs", "tnet_log_off", AccsClientConfig.DEFAULT_CONFIGTAG);
            } catch (Throwable th2) {
                th = th2;
                z12 = true;
                ALog.m46594e(TAG, "isTnetLogOff", th, new Object[0]);
                zBooleanValue = z12;
                ALog.m46596i(TAG, "isTnetLogOff", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zBooleanValue));
                return zBooleanValue;
            }
        } else {
            config = AccsClientConfig.DEFAULT_CONFIGTAG;
        }
        if (config.equals(AccsClientConfig.DEFAULT_CONFIGTAG)) {
            zBooleanValue = getConfigFromSP(GlobalClientInfo.getContext(), "tnet_log_off", true);
        } else {
            zBooleanValue = Boolean.valueOf(config).booleanValue();
            try {
                saveConfigToSP(GlobalClientInfo.getContext(), "tnet_log_off", zBooleanValue);
            } catch (Throwable th3) {
                z12 = zBooleanValue;
                th = th3;
                ALog.m46594e(TAG, "isTnetLogOff", th, new Object[0]);
                zBooleanValue = z12;
                ALog.m46596i(TAG, "isTnetLogOff", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zBooleanValue));
                return zBooleanValue;
            }
        }
        ALog.m46596i(TAG, "isTnetLogOff", IWaStat.KEY_VERIFY_RESULT, Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public static void registerListener(String[] strArr, OrangeConfigListenerV1 orangeConfigListenerV1) {
        if (mOrangeValid) {
            OrangeConfig.getInstance().registerListener(strArr, orangeConfigListenerV1);
        } else {
            ALog.m46599w(TAG, "no orange sdk", new Object[0]);
        }
    }

    private static void saveConfigToSP(Context context, String str, boolean z11) {
        try {
        } catch (Exception e11) {
            ALog.m46594e(TAG, "saveConfigToSP fail:", e11, ExperimentGroupDO.COLUMN_KEY, str, "value", Boolean.valueOf(z11));
        }
        if (context == null) {
            ALog.m46595e(TAG, "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        editorEdit.putBoolean(str, z11);
        editorEdit.apply();
        ALog.m46596i(TAG, "saveConfigToSP", ExperimentGroupDO.COLUMN_KEY, str, "value", Boolean.valueOf(z11));
    }

    private static void saveConfigsToSP(Context context, Map<String, Boolean> map) {
        if (map != null) {
            try {
            } catch (Exception e11) {
                ALog.m46594e(TAG, "saveConfigsToSP fail:", e11, "configs", map.toString());
            }
            if (map.size() == 0) {
                return;
            }
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                editorEdit.putBoolean(entry.getKey(), entry.getValue().booleanValue());
            }
            editorEdit.apply();
            ALog.m46596i(TAG, "saveConfigsToSP", "configs", map.toString());
        }
    }

    private static void savePullupInfo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            editorEdit.putString(PULLUP, str);
            editorEdit.apply();
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "savePullupInfo fail:", th2, PULLUP, str);
        }
        ALog.m46596i(TAG, "savePullupInfo", PULLUP, str);
    }

    public static void saveConfigToSP(Context context, String str, int i11) {
        try {
        } catch (Exception e11) {
            ALog.m46594e(TAG, "saveConfigToSP fail:", e11, ExperimentGroupDO.COLUMN_KEY, str, "value", Integer.valueOf(i11));
        }
        if (context == null) {
            ALog.m46595e(TAG, "saveTLogOffToSP context null", new Object[0]);
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        editorEdit.putInt(str, i11);
        editorEdit.apply();
        ALog.m46596i(TAG, "saveConfigToSP", ExperimentGroupDO.COLUMN_KEY, str, "value", Integer.valueOf(i11));
    }
}
