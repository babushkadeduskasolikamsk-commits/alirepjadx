package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.control.RequestListener;
import com.taobao.agoo.control.data.AliasDO;
import com.taobao.agoo.control.data.RegisterDO;
import com.taobao.agoo.control.data.SwitchDO;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.CallBack;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.control.AgooFactory;
import org.android.agoo.control.NotifManager;

/* loaded from: classes.dex */
public final class TaobaoRegister {
    private static final int EVENT_ID = 66001;
    static final String PREFERENCES = "Agoo_AppStore";
    static final String PROPERTY_APP_NOTIFICATION_CUSTOM_SOUND = "app_notification_custom_sound";
    static final String PROPERTY_APP_NOTIFICATION_ICON = "app_notification_icon";
    static final String PROPERTY_APP_NOTIFICATION_SOUND = "app_notification_sound";
    static final String PROPERTY_APP_NOTIFICATION_VIBRATE = "app_notification_vibrate";
    private static final String SERVICEID = "agooSend";
    protected static final String TAG = "TaobaoRegister";
    private static RequestListener mRequestListener;

    private TaobaoRegister() {
        throw new UnsupportedOperationException();
    }

    @Deprecated
    public static void bindAgoo(Context context, String str, String str2, CallBack callBack) {
        bindAgoo(context, null);
    }

    public static void clickMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m46596i(TAG, "clickMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m46593d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "8";
                AgooFactory agooFactory = new AgooFactory();
                agooFactory.init(context, notifManager, null);
                agooFactory.updateMsgStatus(str, "8");
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th2) {
                th = th2;
                msgDO = msgDO2;
                try {
                    ALog.m46595e(TAG, "clickMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void dismissMessage(Context context, String str, String str2) {
        NotifManager notifManager = new NotifManager();
        MsgDO msgDO = null;
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m46596i(TAG, "dismissMessage", "msgid", str, AgooConstants.MESSAGE_EXT, str2);
            }
            if (TextUtils.isEmpty(str)) {
                ALog.m46593d(TAG, "messageId == null", new Object[0]);
                return;
            }
            notifManager.init(context);
            MsgDO msgDO2 = new MsgDO();
            try {
                msgDO2.msgIds = str;
                msgDO2.extData = str2;
                msgDO2.messageSource = "accs";
                msgDO2.msgStatus = "9";
                AgooFactory agooFactory = new AgooFactory();
                agooFactory.init(context, notifManager, null);
                agooFactory.updateMsgStatus(str, "9");
                notifManager.reportNotifyMessage(msgDO2);
            } catch (Throwable th2) {
                th = th2;
                msgDO = msgDO2;
                try {
                    ALog.m46595e(TAG, "clickMessage,error=" + th, new Object[0]);
                } finally {
                    if (msgDO != null) {
                        notifManager.reportNotifyMessage(msgDO);
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static void isEnableDaemonServer(Context context, boolean z11) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "isEnableDaemonServer begin,enable=" + z11, new Object[0]);
        }
        Config.setDaemonServerFlag(context, z11);
    }

    public static void pingApp(Context context, String str, String str2, String str3, int i11) {
        NotifManager notifManager = new NotifManager();
        notifManager.init(context);
        notifManager.pingApp(str, str2, str3, i11);
    }

    @Deprecated
    public static synchronized void register(Context context, String str, String str2, String str3, IRegister iRegister) throws AccsException {
        register(context, str, str, str2, str3, iRegister);
    }

    public static synchronized void removeAlias(Context context, ICallback iCallback) {
        String deviceToken;
        String pushAliasToken;
        String agooAppKey;
        ALog.m46596i(TAG, AliasDO.JSON_CMD_REMOVEALIAS, new Object[0]);
        try {
            deviceToken = Config.getDeviceToken(context);
            pushAliasToken = Config.getPushAliasToken(context);
            agooAppKey = Config.getAgooAppKey(context);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, AliasDO.JSON_CMD_REMOVEALIAS, th2, new Object[0]);
        }
        if (!TextUtils.isEmpty(agooAppKey) && !TextUtils.isEmpty(deviceToken) && context != null && !TextUtils.isEmpty(pushAliasToken)) {
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
            if (mRequestListener == null) {
                mRequestListener = new RequestListener(context.getApplicationContext());
            }
            accsInstance.registerDataListener(context, TaobaoConstants.SERVICE_ID_DEVICECMD, mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, TaobaoConstants.SERVICE_ID_DEVICECMD, AliasDO.buildremoveAlias(agooAppKey, deviceToken, pushAliasToken), null));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure(TaobaoConstants.ALIAS_ERROR, "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.mListeners.put(strSendRequest, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure(TaobaoConstants.ALIAS_ERROR, "input params null!!");
        }
        ALog.m46595e(TAG, "setAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, AliasDO.JSON_PUSH_USER_TOKEN, pushAliasToken, "context", context);
    }

    private static synchronized void sendSwitch(Context context, ICallback iCallback, boolean z11) {
        String deviceToken;
        String agooAppKey;
        String deviceId;
        try {
            deviceToken = Config.getDeviceToken(context);
            agooAppKey = Config.getAgooAppKey(context);
            deviceId = UtilityImpl.getDeviceId(context);
        } finally {
            return;
        }
        if (!TextUtils.isEmpty(agooAppKey) && context != null && (!TextUtils.isEmpty(deviceToken) || !TextUtils.isEmpty(deviceId))) {
            IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
            if (mRequestListener == null) {
                mRequestListener = new RequestListener(context.getApplicationContext());
            }
            accsInstance.registerDataListener(context, TaobaoConstants.SERVICE_ID_DEVICECMD, mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, TaobaoConstants.SERVICE_ID_DEVICECMD, SwitchDO.buildSwitchDO(agooAppKey, deviceToken, deviceId, z11), null));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure(TaobaoConstants.BINDAGOO_ERROR, "accs channel disabled!");
                }
            } else if (iCallback != null) {
                mRequestListener.mListeners.put(strSendRequest, iCallback);
            }
            return;
        }
        if (iCallback != null) {
            iCallback.onFailure(TaobaoConstants.UNBINDAGOO_ERROR, "input params null!!");
        }
        ALog.m46595e(TAG, "sendSwitch param null", "appkey", agooAppKey, "deviceId", deviceToken, "context", context, SwitchDO.JSON_CMD_ENABLEPUSH, Boolean.valueOf(z11));
    }

    public static synchronized void setAccsConfigTag(Context context, String str) {
        Config.mAccsConfigTag = str;
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        if (configByTag == null) {
            throw new RuntimeException("accs config not exist!! please set accs config first!!");
        }
        ALog.m46596i(TAG, "setAccsConfigTag", "config", configByTag.toString());
        AdapterGlobalClientInfo.mAuthCode = configByTag.getAuthCode();
        Config.setAgooAppKey(context, configByTag.getAppKey());
        String appSecret = configByTag.getAppSecret();
        AdapterUtilityImpl.mAgooAppSecret = appSecret;
        if (!TextUtils.isEmpty(appSecret)) {
            AdapterGlobalClientInfo.mSecurityType = 2;
        }
    }

    public static void setAgooMsgReceiveService(String str) {
        AdapterGlobalClientInfo.mAgooCustomServiceName = str;
    }

    public static synchronized void setAlias(Context context, String str, ICallback iCallback) {
        ALog.m46596i(TAG, AliasDO.JSON_CMD_SETALIAS, "alias", str);
        String deviceToken = Config.getDeviceToken(context);
        String agooAppKey = Config.getAgooAppKey(context);
        if (TextUtils.isEmpty(agooAppKey) || TextUtils.isEmpty(deviceToken) || context == null || TextUtils.isEmpty(str)) {
            if (iCallback != null) {
                iCallback.onFailure(TaobaoConstants.ALIAS_ERROR, "input params null!!");
            }
            ALog.m46595e(TAG, "setAlias param null", "appkey", agooAppKey, "deviceId", deviceToken, "alias", str, "context", context);
            return;
        }
        try {
            if (mRequestListener == null) {
                mRequestListener = new RequestListener(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, AliasDO.JSON_CMD_SETALIAS, th2, new Object[0]);
        }
        if (RequestListener.mAgooBindCache.isAgooAliasBinded(str)) {
            ALog.m46596i(TAG, "setAlias already set", "alias", str);
            if (iCallback != null) {
                iCallback.onSuccess();
            }
            return;
        }
        IACCSManager accsInstance = ACCSManager.getAccsInstance(context, agooAppKey, Config.getAccsConfigTag(context));
        if (RequestListener.mAgooBindCache.isAgooRegistered(context.getPackageName())) {
            accsInstance.registerDataListener(context, TaobaoConstants.SERVICE_ID_DEVICECMD, mRequestListener);
            String strSendRequest = accsInstance.sendRequest(context, new ACCSManager.AccsRequest(null, TaobaoConstants.SERVICE_ID_DEVICECMD, AliasDO.buildsetAlias(agooAppKey, deviceToken, str), null));
            if (TextUtils.isEmpty(strSendRequest)) {
                if (iCallback != null) {
                    iCallback.onFailure(TaobaoConstants.ALIAS_ERROR, "accs channel disabled!");
                }
            } else if (iCallback != null) {
                iCallback.extra = str;
                mRequestListener.mListeners.put(strSendRequest, iCallback);
            }
        } else if (iCallback != null) {
            iCallback.onFailure(TaobaoConstants.ALIAS_ERROR, "bindApp first!!");
        }
    }

    @Deprecated
    public static void setBuilderSound(Context context, String str) {
    }

    public static void setEnv(Context context, @AccsClientConfig.ENV int i11) {
        ACCSClient.setEnvironment(context, i11);
    }

    @Deprecated
    public static void setNotificationIcon(Context context, int i11) {
    }

    @Deprecated
    public static void setNotificationSound(Context context, boolean z11) {
    }

    @Deprecated
    public static void setNotificationVibrate(Context context, boolean z11) {
    }

    @Deprecated
    public static void unBindAgoo(Context context, String str, String str2, CallBack callBack) {
        unbindAgoo(context, null);
    }

    public static void unbindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, false);
        UTMini.getInstance().commitEvent(66001, "unregister", UtilityImpl.getDeviceId(context));
    }

    @Deprecated
    public static void unregister(Context context, CallBack callBack) {
        unbindAgoo(context, null);
    }

    public static void bindAgoo(Context context, ICallback iCallback) {
        sendSwitch(context, iCallback, true);
        UTMini.getInstance().commitEvent(66001, "bindAgoo", UtilityImpl.getDeviceId(context));
    }

    public static synchronized void register(Context context, String str, final String str2, String str3, final String str4, final IRegister iRegister) throws AccsException {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    if ((context.getApplicationInfo().flags & 2) != 0) {
                        ALog.isUseTlog = false;
                        anet.channel.util.ALog.setUseTlog(false);
                    }
                    ALog.m46596i(TAG, RegisterDO.JSON_CMD_REGISTER, "appKey", str2, Constants.KEY_CONFIG_TAG, str);
                    final Context applicationContext = context.getApplicationContext();
                    Config.mAccsConfigTag = str;
                    Config.setAgooAppKey(context, str2);
                    AdapterUtilityImpl.mAgooAppSecret = str3;
                    if (!TextUtils.isEmpty(str3)) {
                        AdapterGlobalClientInfo.mSecurityType = 2;
                    }
                    AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
                    if (configByTag == null) {
                        new AccsClientConfig.Builder().setAppKey(str2).setAppSecret(str3).setTag(str).build();
                    } else {
                        AdapterGlobalClientInfo.mAuthCode = configByTag.getAuthCode();
                    }
                    final IACCSManager accsInstance = ACCSManager.getAccsInstance(context, str2, str);
                    accsInstance.bindApp(applicationContext, str2, str3, str4, new IAgooAppReceiver() { // from class: com.taobao.agoo.TaobaoRegister.1
                        @Override // com.taobao.accs.IAgooAppReceiver
                        public String getAppkey() {
                            return str2;
                        }

                        @Override // com.taobao.accs.IAppReceiverV1
                        public void onBindApp(int i11, String str5) {
                            try {
                                ALog.m46596i(TaobaoRegister.TAG, "onBindApp", "errorCode", Integer.valueOf(i11));
                                if (i11 != 200) {
                                    IRegister iRegister2 = iRegister;
                                    if (iRegister2 != null) {
                                        iRegister2.onFailure(String.valueOf(i11), "accs bindapp error!");
                                        return;
                                    }
                                    return;
                                }
                                if (TaobaoRegister.mRequestListener == null) {
                                    RequestListener unused = TaobaoRegister.mRequestListener = new RequestListener(applicationContext);
                                }
                                accsInstance.registerDataListener(applicationContext, TaobaoConstants.SERVICE_ID_DEVICECMD, TaobaoRegister.mRequestListener);
                                RequestListener unused2 = TaobaoRegister.mRequestListener;
                                if (RequestListener.mAgooBindCache.isAgooRegistered(applicationContext.getPackageName())) {
                                    ALog.m46596i(TaobaoRegister.TAG, "agoo aready Registered return ", new Object[0]);
                                    IRegister iRegister3 = iRegister;
                                    if (iRegister3 != null) {
                                        iRegister3.onSuccess(Config.getDeviceToken(applicationContext));
                                        return;
                                    }
                                    return;
                                }
                                byte[] bArrBuildRegister = RegisterDO.buildRegister(applicationContext, str2, str4);
                                if (bArrBuildRegister == null) {
                                    IRegister iRegister4 = iRegister;
                                    if (iRegister4 != null) {
                                        iRegister4.onFailure(TaobaoConstants.REGISTER_ERROR, "req data null");
                                        return;
                                    }
                                    return;
                                }
                                String strSendRequest = accsInstance.sendRequest(applicationContext, new ACCSManager.AccsRequest(null, TaobaoConstants.SERVICE_ID_DEVICECMD, bArrBuildRegister, null));
                                if (!TextUtils.isEmpty(strSendRequest)) {
                                    if (iRegister != null) {
                                        TaobaoRegister.mRequestListener.mListeners.put(strSendRequest, iRegister);
                                    }
                                } else {
                                    IRegister iRegister5 = iRegister;
                                    if (iRegister5 != null) {
                                        iRegister5.onFailure(TaobaoConstants.REGISTER_ERROR, "accs channel disabled!");
                                    }
                                }
                            } catch (Throwable th2) {
                                ALog.m46594e(TaobaoRegister.TAG, "register onBindApp", th2, new Object[0]);
                            }
                        }
                    });
                    return;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ALog.m46595e(TAG, "register params null", "appkey", str2, Constants.KEY_CONFIG_TAG, str);
    }
}
