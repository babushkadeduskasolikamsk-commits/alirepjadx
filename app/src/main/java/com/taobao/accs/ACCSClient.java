package com.taobao.accs;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.Utils;
import java.util.Iterator;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class ACCSClient {
    private static String TAG = "ACCSClient";
    public static Map<String, ACCSClient> mACCSClients = new ConcurrentHashMap(2);
    private static Context mContext;
    private String OTAG = TAG;
    protected IACCSManager mAccsManager;
    private AccsClientConfig mConfig;

    public ACCSClient(AccsClientConfig accsClientConfig) {
        this.mConfig = accsClientConfig;
        this.OTAG += accsClientConfig.getTag();
        this.mAccsManager = ACCSManager.getAccsInstance(mContext, accsClientConfig.getAppKey(), accsClientConfig.getTag());
    }

    public static ACCSClient getAccsClient() throws AccsException {
        return getAccsClient(null);
    }

    public static synchronized String init(Context context, String str) throws AccsException {
        AccsClientConfig configByTag;
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    configByTag = AccsClientConfig.getConfigByTag(str);
                    if (!AccsClientConfig.loadedStaticConfig) {
                        configByTag = new AccsClientConfig.Builder().setAppKey(str).build();
                        ALog.m46596i(TAG, UCCore.LEGACY_EVENT_INIT, "create config, appkey as tag");
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        throw new AccsException("params error");
        return init(context, configByTag);
    }

    public static synchronized void setEnvironment(Context context, @AccsClientConfig.ENV int i11) {
        if (context != null) {
            try {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    ALog.isUseTlog = false;
                    anet.channel.util.ALog.setUseTlog(false);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        if (i11 < 0 || i11 > 2) {
            ALog.m46595e(TAG, "env error", "env", Integer.valueOf(i11));
            i11 = 0;
        }
        int i12 = AccsClientConfig.mEnv;
        AccsClientConfig.mEnv = i11;
        if (i12 != i11 && Utils.isMainProcess(context)) {
            ALog.m46596i(TAG, "setEnvironment", "preEnv", Integer.valueOf(i12), "toEnv", Integer.valueOf(i11));
            Utils.clearAllSharePreferences(context);
            Utils.clearAgooBindCache(context);
            Utils.killService(context);
            if (i11 == 2) {
                SessionCenter.switchEnvironment(ENV.TEST);
            } else if (i11 == 1) {
                SessionCenter.switchEnvironment(ENV.PREPARE);
            }
            Iterator<Map.Entry<String, ACCSClient>> it = mACCSClients.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    getAccsClient(it.next().getKey());
                } catch (AccsException e11) {
                    ALog.m46594e(TAG, "setEnvironment update client", e11, new Object[0]);
                }
            }
        }
    }

    private void updateConfig(AccsClientConfig accsClientConfig) {
        this.mConfig = accsClientConfig;
        IACCSManager accsInstance = ACCSManager.getAccsInstance(mContext, accsClientConfig.getAppKey(), accsClientConfig.getTag());
        this.mAccsManager = accsInstance;
        if (accsInstance != null) {
            accsInstance.updateConfig(accsClientConfig);
        }
    }

    public void bindApp(String str, IAppReceiver iAppReceiver) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "bindApp mAccsManager null", new Object[0]);
        } else {
            iACCSManager.bindApp(mContext, this.mConfig.getAppKey(), this.mConfig.getAppSecret(), str, iAppReceiver);
        }
    }

    public void bindService(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "bindService mAccsManager null", new Object[0]);
        } else {
            iACCSManager.bindService(mContext, str);
        }
    }

    public void bindUser(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "bindUser mAccsManager null", new Object[0]);
        } else {
            iACCSManager.bindUser(mContext, str);
        }
    }

    public boolean cancel(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.cancel(mContext, str);
        }
        ALog.m46595e(this.OTAG, "cancel mAccsManager null", new Object[0]);
        return false;
    }

    public void clearLoginInfo() {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "clearLoginInfo mAccsManager null", new Object[0]);
        } else {
            iACCSManager.clearLoginInfo(mContext);
        }
    }

    public void forceDisableService() {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "forceDisableService mAccsManager null", new Object[0]);
        } else {
            iACCSManager.forceDisableService(mContext);
        }
    }

    public void forceEnableService() {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "forceEnableService mAccsManager null", new Object[0]);
        } else {
            iACCSManager.forceEnableService(mContext);
        }
    }

    public Map<String, Boolean> forceReConnectChannel() throws Exception {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.forceReConnectChannel();
        }
        ALog.m46595e(this.OTAG, "forceReConnectChannel mAccsManager null", new Object[0]);
        return null;
    }

    public Map<String, Boolean> getChannelState() throws Exception {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.getChannelState();
        }
        ALog.m46595e(this.OTAG, "getChannelState mAccsManager null", new Object[0]);
        return null;
    }

    @Deprecated
    public String getUserUnit() {
        return null;
    }

    public boolean isChannelError(int i11) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.isChannelError(i11);
        }
        ALog.m46595e(this.OTAG, "isChannelError mAccsManager null", new Object[0]);
        return true;
    }

    public boolean isNetworkReachable() {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.isNetworkReachable(mContext);
        }
        ALog.m46595e(this.OTAG, "isNetworkReachable mAccsManager null", new Object[0]);
        return false;
    }

    public void registerDataListener(String str, AccsAbstractDataListener accsAbstractDataListener) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "registerDataListener mAccsManager null", new Object[0]);
        } else {
            iACCSManager.registerDataListener(mContext, str, accsAbstractDataListener);
        }
    }

    public void registerSerivce(String str, String str2) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "registerSerivce mAccsManager null", new Object[0]);
        } else {
            iACCSManager.registerSerivce(mContext, str, str2);
        }
    }

    public void sendBusinessAck(String str, String str2, String str3, short s11, String str4, Map<Integer, String> map) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "sendBusinessAck mAccsManager null", new Object[0]);
        } else {
            iACCSManager.sendBusinessAck(str, str2, str3, s11, str4, map);
        }
    }

    public String sendData(ACCSManager.AccsRequest accsRequest) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.sendData(mContext, accsRequest);
        }
        ALog.m46595e(this.OTAG, "sendData mAccsManager null", new Object[0]);
        return null;
    }

    public String sendPushResponse(ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.sendPushResponse(mContext, accsRequest, extraInfo);
        }
        ALog.m46595e(this.OTAG, "sendPushResponse mAccsManager null", new Object[0]);
        return null;
    }

    public String sendRequest(ACCSManager.AccsRequest accsRequest) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager != null) {
            return iACCSManager.sendRequest(mContext, accsRequest);
        }
        ALog.m46595e(this.OTAG, "sendRequest mAccsManager null", new Object[0]);
        return null;
    }

    public void setLoginInfo(ILoginInfo iLoginInfo) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "setLoginInfo mAccsManager null", new Object[0]);
        } else {
            iACCSManager.setLoginInfo(mContext, iLoginInfo);
        }
    }

    public void startInAppConnection(String str, IAppReceiver iAppReceiver) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "startInAppConnection mAccsManager null", new Object[0]);
        } else {
            iACCSManager.startInAppConnection(mContext, this.mConfig.getAppKey(), this.mConfig.getAppSecret(), str, iAppReceiver);
        }
    }

    public void unRegisterDataListener(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "unRegisterDataListener mAccsManager null", new Object[0]);
        } else {
            iACCSManager.unRegisterDataListener(mContext, str);
        }
    }

    public void unRegisterSerivce(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "unRegisterSerivce mAccsManager null", new Object[0]);
        } else {
            iACCSManager.unRegisterSerivce(mContext, str);
        }
    }

    public void unbindService(String str) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "unbindService mAccsManager null", new Object[0]);
        } else {
            iACCSManager.unbindService(mContext, str);
        }
    }

    public void unbindUser() {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "unbindUser mAccsManager null", new Object[0]);
        } else {
            iACCSManager.unbindUser(mContext);
        }
    }

    public static synchronized ACCSClient getAccsClient(String str) throws AccsException {
        try {
            if (TextUtils.isEmpty(str)) {
                str = AccsClientConfig.DEFAULT_CONFIGTAG;
                ALog.m46599w(TAG, "getAccsClient", "configTag is null, use default!");
            }
            ALog.m46596i(TAG, "getAccsClient", Constants.KEY_CONFIG_TAG, str);
            AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
            if (configByTag == null) {
                ALog.m46595e(TAG, "getAccsClient", "configTag not exist, please init first!!");
                throw new AccsException("configTag not exist");
            }
            ACCSClient aCCSClient = mACCSClients.get(str);
            if (aCCSClient == null) {
                ALog.m46593d(TAG, "getAccsClient create client", new Object[0]);
                ACCSClient aCCSClient2 = new ACCSClient(configByTag);
                mACCSClients.put(str, aCCSClient2);
                aCCSClient2.updateConfig(configByTag);
                return aCCSClient2;
            }
            if (configByTag.equals(aCCSClient.mConfig)) {
                ALog.m46596i(TAG, "getAccsClient exists", new Object[0]);
            } else {
                ALog.m46596i(TAG, "getAccsClient update config", "old config", aCCSClient.mConfig.getTag(), "new config", configByTag.getTag());
                aCCSClient.updateConfig(configByTag);
            }
            return aCCSClient;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void bindUser(String str, boolean z11) {
        IACCSManager iACCSManager = this.mAccsManager;
        if (iACCSManager == null) {
            ALog.m46595e(this.OTAG, "bindUser mAccsManager null", new Object[0]);
        } else {
            iACCSManager.bindUser(mContext, str, z11);
        }
    }

    public static synchronized String init(Context context, AccsClientConfig accsClientConfig) throws AccsException {
        try {
            if (context != null && accsClientConfig != null) {
                if ((context.getApplicationInfo().flags & 2) != 0) {
                    ALog.isUseTlog = false;
                    anet.channel.util.ALog.setUseTlog(false);
                }
                mContext = context.getApplicationContext();
                ALog.m46593d(TAG, UCCore.LEGACY_EVENT_INIT, "config", accsClientConfig);
            } else {
                throw new AccsException("init AccsClient params error");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return accsClientConfig.getTag();
    }
}
