package com.taobao.accs.client;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IProcessName;
import com.taobao.accs.utl.ALog;

@Deprecated
/* loaded from: classes5.dex */
public class AccsConfig {
    private static final String TAG = "AccsConfig";
    public static AccsClientConfig.Builder mBuilder = null;
    private static boolean mInitConfig = false;

    /* loaded from: classes.dex */
    public enum ACCS_GROUP {
        TAOBAO,
        ALIYUN,
        OPEN
    }

    public enum SECURITY_TYPE {
        SECURITY_TAOBAO,
        SECURITY_OPEN,
        SECURITY_OFF
    }

    public static void build() {
        try {
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(ACCSManager.getDefaultConfig(null));
            if (AccsClientConfig.loadedStaticConfig && configByTag != null) {
                ALog.m46599w(TAG, "default config already exists", new Object[0]);
                return;
            }
            getBuilder().build();
        } catch (AccsException e11) {
            ALog.m46594e(TAG, "build config error", e11, new Object[0]);
        }
    }

    public static void disableInappKeepAlive() {
        getBuilder().setKeepAlive(false);
    }

    private static AccsClientConfig.Builder getBuilder() {
        if (TextUtils.isEmpty(ACCSManager.mDefaultAppkey)) {
            throw new RuntimeException("old interface!!, please AccsManager.setAppkey() first!");
        }
        if (mBuilder == null) {
            mBuilder = new AccsClientConfig.Builder().setAppKey(ACCSManager.mDefaultAppkey).setTag(ACCSManager.getDefaultConfig(null)).setAutoUnit(true);
        }
        return mBuilder;
    }

    public static void setAccsCenterHosts(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ALog.m46595e(TAG, "setAccsCenterHost null", new Object[0]);
            return;
        }
        ALog.m46596i(TAG, "setAccsCenterHost", "env", Integer.valueOf(ACCSManager.mEnv), "releaseHost", str, "prepareHost", str2, "dailyHost", str3);
        int i11 = ACCSManager.mEnv;
        if (i11 == 1) {
            getBuilder().setInappHost(str2);
        } else if (i11 != 2) {
            getBuilder().setInappHost(str);
        } else {
            getBuilder().setInappHost(str3);
        }
    }

    public static void setAccsCenterIps(String[] strArr, String[] strArr2, String[] strArr3) {
    }

    public static void setAuthCode(String str) {
        getBuilder().setAutoCode(str);
        AdapterGlobalClientInfo.mAuthCode = str;
    }

    public static void setChannelHosts(String str, String str2, String str3) {
        ALog.m46596i(TAG, "env", Integer.valueOf(ACCSManager.mEnv), "setChannelHosts", "releaseHost", str, "prepareHost", str2, "dailyHost", str3);
        int i11 = ACCSManager.mEnv;
        if (i11 == 1) {
            getBuilder().setChannelHost(str2);
        } else if (i11 != 2) {
            getBuilder().setChannelHost(str);
        } else {
            getBuilder().setChannelHost(str3);
        }
    }

    public static void setChannelIps(String[] strArr, String[] strArr2, String[] strArr3) {
    }

    public static void setChannelProcessName(String str) {
        GlobalConfig.setChannelProcessName(str);
    }

    public static void setChannelReuse(boolean z11, ACCS_GROUP accs_group) {
        GlobalConfig.setChannelReuse(z11, accs_group);
    }

    public static void setControlFrameMaxRetry(int i11) {
        GlobalConfig.setControlFrameMaxRetry(i11);
    }

    public static void setCurrProcessNameImpl(IProcessName iProcessName) {
        GlobalConfig.setCurrProcessNameImpl(iProcessName);
    }

    public static void setEnableForground(Context context, boolean z11) {
        GlobalConfig.setEnableForground(context, z11);
    }

    public static void setMainProcessName(String str) {
        GlobalConfig.setMainProcessName(str);
    }

    public static void setSecurityGuardOff(SECURITY_TYPE security_type) {
        AdapterGlobalClientInfo.mSecurityType = security_type.ordinal();
    }

    public static void setTnetPubkey(int i11, int i12) {
        ALog.m46596i(TAG, "setTnetPubkey", "pubKey", Integer.valueOf(i11), "channelPubKey", Integer.valueOf(i12));
        getBuilder().setInappPubKey(i11).setChannelPubKey(i12);
    }
}
