package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MsgDistribute;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ACCSManagerImpl implements IACCSManager {
    private String mConfigTag;
    public BaseConnection mConnection;
    private int baseDataId = 0;
    private String TAG = "ACCSMgrImpl_";

    public ACCSManagerImpl(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        GlobalClientInfo.mContext = applicationContext;
        this.mConnection = new InAppConnection(applicationContext, 1, str);
        this.mConfigTag = str;
        this.TAG += this.mConnection.mConfigTag;
    }

    private Intent getIntent(Context context, int i11) {
        if (i11 == 1 || !UtilityImpl.getFocusDisableStatus(context)) {
            Intent intent = new Intent();
            intent.setAction(Constants.ACTION_COMMAND);
            intent.setClassName(context.getPackageName(), AdapterUtilityImpl.channelService);
            intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
            intent.putExtra("command", i11);
            intent.putExtra("appKey", this.mConnection.mAppkey);
            intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
            return intent;
        }
        ALog.m46595e(this.TAG, "getIntent null command:" + i11 + " accs enabled:" + UtilityImpl.getFocusDisableStatus(context), new Object[0]);
        return null;
    }

    private void sendAppNotBind(Context context, int i11, String str, String str2) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", i11);
        intent.putExtra("serviceId", str);
        intent.putExtra(Constants.KEY_DATA_ID, str2);
        intent.putExtra("appKey", this.mConnection.mAppkey);
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
        intent.putExtra("errorCode", i11 == 2 ? 200 : 300);
        MsgDistribute.distribMessage(context, intent);
    }

    private void sendControlMessage(Context context, Message message, int i11, boolean z11) {
        this.mConnection.start();
        if (message == null) {
            ALog.m46595e(this.TAG, "message is null", new Object[0]);
            this.mConnection.onResult(Message.buildParameterError(context.getPackageName(), i11), -2);
            return;
        }
        if (i11 == 1) {
            String packageName = message.getPackageName();
            if (this.mConnection.getClientManager().isAppBinded(packageName) && !z11) {
                ALog.m46596i(this.TAG, "isAppBinded", "package", packageName);
                this.mConnection.onResult(message, 200);
                return;
            }
        } else if (i11 != 2) {
            if (i11 == 3 && this.mConnection.getClientManager().isUserBinded(message.getPackageName(), message.userinfo) && !z11) {
                ALog.m46596i(this.TAG, message.getPackageName() + "/" + message.userinfo + " isUserBinded", "isForceBind", Boolean.valueOf(z11));
                this.mConnection.onResult(message, 200);
                return;
            }
        } else if (this.mConnection.getClientManager().isAppUnbinded(message.getPackageName())) {
            ALog.m46596i(this.TAG, message.getPackageName() + " isAppUnbinded", new Object[0]);
            this.mConnection.onResult(message, 200);
            return;
        }
        ALog.m46596i(this.TAG, "sendControlMessage", "command", Integer.valueOf(i11));
        this.mConnection.send(message, true);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        bindApp(context, str, "accs", str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindService(Context context, String str) {
        if (UtilityImpl.getFocusDisableStatus(context) || UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 5);
        if (intent == null) {
            sendAppNotBind(context, 5, str, null);
            return;
        }
        String appkey = this.mConnection.getAppkey();
        if (TextUtils.isEmpty(appkey)) {
            return;
        }
        intent.putExtra("appKey", appkey);
        intent.putExtra("serviceId", str);
        if (UtilityImpl.isMainProcess(context)) {
            sendControlMessage(context, Message.buildBindService(this.mConnection, context, intent), 5, false);
        }
        this.mConnection.startChannelService(context.getApplicationContext());
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str) {
        bindUser(context, str, false);
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean cancel(Context context, String str) {
        return this.mConnection.cancel(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void clearLoginInfo(Context context) {
        GlobalClientInfo.getInstance(context).clearLoginInfoImpl();
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceDisableService(Context context) {
        UtilityImpl.focusDisableService(context);
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceEnableService(Context context) {
        UtilityImpl.focusEnableService(context);
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> forceReConnectChannel() throws Exception {
        SessionCenter.getInstance(this.mConnection.mConfig.getAppKey()).forceRecreateAccsSession();
        return getChannelState();
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> getChannelState() throws Exception {
        String host = this.mConnection.getHost(GlobalClientInfo.getContext(), null);
        HashMap map = new HashMap();
        map.put(host, Boolean.FALSE);
        if (SessionCenter.getInstance(this.mConnection.mConfig.getAppKey()).getThrowsException(host, 60000L) != null) {
            map.put(host, Boolean.TRUE);
        }
        ALog.m46593d(this.TAG, "getChannelState " + map.toString(), new Object[0]);
        return map;
    }

    @Override // com.taobao.accs.IACCSManager
    public String getUserUnit() {
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isChannelError(int i11) {
        return ErrorCode.isChannelError(i11);
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isNetworkReachable(Context context) {
        return UtilityImpl.isNetworkConnected(context);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerDataListener(Context context, String str, AccsAbstractDataListener accsAbstractDataListener) {
        GlobalClientInfo.getInstance(context).registerListener(str, accsAbstractDataListener);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerSerivce(Context context, String str, String str2) {
        GlobalClientInfo.getInstance(context).registerService(str, str2);
    }

    @Override // com.taobao.accs.IACCSManager
    public void sendBusinessAck(String str, String str2, String str3, short s11, String str4, Map<Integer, String> map) {
        this.mConnection.send(Message.buildPushAck(this.mConnection, str, str2, str3, true, s11, str4, map), true);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3) {
        return sendData(context, str, str2, bArr, str3, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendPushResponse(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        String str;
        char c11;
        boolean z11;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        if (context == null || accsRequest == null) {
            ALog.m46595e(this.TAG, "sendPushResponse input null", "context", context, "response", accsRequest, "extraInfo", extraInfo);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "sendPushResponse null");
            return null;
        }
        try {
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "push response total");
        } catch (Throwable th3) {
            th = th3;
            str = null;
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response " + th.toString());
            ALog.m46594e(this.TAG, "sendPushResponse dataid:" + accsRequest.dataId, th, new Object[0]);
            return str;
        }
        if (UtilityImpl.getFocusDisableStatus(context)) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse accs disable");
            return null;
        }
        String appkey = this.mConnection.getAppkey();
        if (TextUtils.isEmpty(appkey)) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse appkey null");
            ALog.m46595e(this.TAG, "sendPushResponse appkey null dataid:" + accsRequest.dataId, new Object[0]);
            return null;
        }
        if (TextUtils.isEmpty(accsRequest.dataId)) {
            synchronized (ACCSManagerImpl.class) {
                this.baseDataId++;
                accsRequest.dataId = this.baseDataId + "";
            }
        }
        TaoBaseService.ExtraInfo extraInfo2 = extraInfo == null ? new TaoBaseService.ExtraInfo() : extraInfo;
        accsRequest.host = null;
        extraInfo2.fromPackage = context.getPackageName();
        if (extraInfo2.connType == 0 || extraInfo2.fromHost == null) {
            extraInfo2.connType = 0;
            c11 = 5;
            ALog.m46599w(this.TAG, "pushresponse use channel", Constants.KEY_HOST, extraInfo2.fromHost);
            z11 = false;
        } else {
            z11 = true;
            c11 = 5;
        }
        String str2 = this.TAG;
        Boolean boolValueOf = Boolean.valueOf(z11);
        String str3 = extraInfo2.fromHost;
        String str4 = extraInfo2.fromPackage;
        String str5 = accsRequest.dataId;
        str = null;
        Object[] objArr = new Object[8];
        objArr[0] = "sendbyInapp";
        objArr[1] = boolValueOf;
        objArr[2] = Constants.KEY_HOST;
        objArr[3] = str3;
        objArr[4] = "pkg";
        objArr[c11] = str4;
        objArr[6] = Constants.KEY_DATA_ID;
        objArr[7] = str5;
        ALog.m46596i(str2, "sendPushResponse", objArr);
        if (z11) {
            ALog.m46596i(this.TAG, "sendPushResponse inapp by", "app", extraInfo2.fromPackage);
            accsRequest.host = new URL(extraInfo2.fromHost);
            if (context.getPackageName().equals(extraInfo2.fromPackage) && UtilityImpl.isMainProcess(context)) {
                sendRequest(context, accsRequest, context.getPackageName(), false);
            } else {
                Intent intent = new Intent(Constants.ACTION_SEND);
                intent.setClassName(extraInfo2.fromPackage, AdapterUtilityImpl.msgService);
                intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
                intent.putExtra(Constants.KEY_SEND_REQDATA, accsRequest);
                intent.putExtra("appKey", appkey);
                intent.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
                IntentDispatch.dispatchIntent(context, intent, false);
            }
        } else {
            Intent intent2 = getIntent(context, 100);
            if (intent2 == null) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response intent null");
                sendAppNotBind(context, 100, accsRequest.serviceId, accsRequest.dataId);
                String str6 = this.TAG;
                Object[] objArr2 = new Object[6];
                objArr2[0] = "context";
                objArr2[1] = context;
                objArr2[2] = "response";
                objArr2[3] = accsRequest;
                objArr2[4] = "extraInfo";
                objArr2[c11] = extraInfo2;
                ALog.m46595e(str6, "sendPushResponse input null", objArr2);
                return null;
            }
            ALog.m46596i(this.TAG, "sendPushResponse channel by", "app", extraInfo2.fromPackage);
            intent2.setClassName(extraInfo2.fromPackage, AdapterUtilityImpl.channelService);
            intent2.putExtra(Constants.KEY_SEND_TYPE, Message.ReqType.REQ);
            intent2.putExtra("appKey", appkey);
            intent2.putExtra("userInfo", accsRequest.userId);
            intent2.putExtra("serviceId", accsRequest.serviceId);
            intent2.putExtra("data", accsRequest.data);
            intent2.putExtra(Constants.KEY_DATA_ID, accsRequest.dataId);
            intent2.putExtra(Constants.KEY_CONFIG_TAG, this.mConfigTag);
            if (!TextUtils.isEmpty(accsRequest.businessId)) {
                intent2.putExtra(Constants.KEY_BUSINESSID, accsRequest.businessId);
            }
            if (!TextUtils.isEmpty(accsRequest.tag)) {
                intent2.putExtra(Constants.KEY_EXT_TAG, accsRequest.tag);
            }
            String str7 = accsRequest.target;
            if (str7 != null) {
                intent2.putExtra("target", str7);
            }
            IntentDispatch.dispatchIntent(context, intent2, false);
        }
        return str;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendRequest(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public void setLoginInfo(Context context, ILoginInfo iLoginInfo) {
        GlobalClientInfo.getInstance(context).setLoginInfoImpl(this.mConnection.mConfigTag, iLoginInfo);
    }

    @Override // com.taobao.accs.IACCSManager
    @Deprecated
    public void setMode(Context context, int i11) {
        ACCSClient.setEnvironment(context, i11);
    }

    @Override // com.taobao.accs.IACCSManager
    public void setProxy(Context context, String str, int i11) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        if (!TextUtils.isEmpty(str)) {
            editorEdit.putString(Constants.KEY_PROXY_HOST, str);
        }
        editorEdit.putInt(Constants.KEY_PROXY_PORT, i11);
        editorEdit.apply();
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        startInAppConnection(context, str, null, str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterDataListener(Context context, String str) {
        GlobalClientInfo.getInstance(context).unregisterListener(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterSerivce(Context context, String str) {
        GlobalClientInfo.getInstance(context).unRegisterService(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindApp(Context context) {
        ALog.m46595e(this.TAG, "unbindApp" + UtilityImpl.getStackMsg(new Exception()), new Object[0]);
        if (UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 2);
        if (intent == null) {
            sendAppNotBind(context, 2, null, null);
        } else if (UtilityImpl.isMainProcess(context)) {
            sendControlMessage(context, Message.buildUnbindApp(this.mConnection, context, intent), 2, false);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindService(Context context, String str) {
        if (UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 6);
        if (intent == null) {
            sendAppNotBind(context, 6, str, null);
            return;
        }
        String appkey = this.mConnection.getAppkey();
        if (TextUtils.isEmpty(appkey)) {
            return;
        }
        intent.putExtra("appKey", appkey);
        intent.putExtra("serviceId", str);
        if (UtilityImpl.isMainProcess(context)) {
            sendControlMessage(context, Message.buildUnbindService(this.mConnection, context, intent), 6, false);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindUser(Context context) {
        if (UtilityImpl.getFocusDisableStatus(context) || UtilityImpl.getFocusDisableStatus(context)) {
            return;
        }
        Intent intent = getIntent(context, 4);
        if (intent == null) {
            sendAppNotBind(context, 4, null, null);
            return;
        }
        String appkey = this.mConnection.getAppkey();
        if (TextUtils.isEmpty(appkey)) {
            return;
        }
        intent.putExtra("appKey", appkey);
        if (UtilityImpl.isMainProcess(context)) {
            sendControlMessage(context, Message.buildUnbindUser(this.mConnection, context, intent), 4, false);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void updateConfig(AccsClientConfig accsClientConfig) {
        BaseConnection baseConnection = this.mConnection;
        if (baseConnection instanceof InAppConnection) {
            ((InAppConnection) baseConnection).updateConfig(accsClientConfig);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        if (context == null) {
            return;
        }
        ALog.m46596i(this.TAG, "bindApp", "appKey", str);
        Message messageBuildParameterError = Message.buildParameterError(context.getPackageName(), 1);
        if (UtilityImpl.getFocusDisableStatus(context)) {
            ALog.m46595e(this.TAG, "accs disabled, try enable", new Object[0]);
            UtilityImpl.focusEnableService(context);
        }
        if (this.mConnection.isSecurityOff() && TextUtils.isEmpty(this.mConnection.mConfig.getAppSecret())) {
            this.mConnection.onResult(messageBuildParameterError, -15);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.mConnection.onResult(messageBuildParameterError, -14);
            return;
        }
        BaseConnection baseConnection = this.mConnection;
        baseConnection.mTtid = str3;
        baseConnection.mAppkey = str;
        UtilityImpl.saveAppKey(context, str, baseConnection.mConfig.getAppSecret());
        if (iAppReceiver != null) {
            GlobalClientInfo.getInstance(context).setAppReceiver(this.mConfigTag, iAppReceiver);
        }
        UtilityImpl.enableService(context);
        Intent intent = getIntent(context, 1);
        if (intent == null) {
            return;
        }
        try {
            String str4 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            boolean z11 = UtilityImpl.appVersionChanged(context) || UtilityImpl.utdidChanged(Constants.SP_FILE_NAME, context);
            if (z11) {
                ALog.m46593d(this.TAG, "bindApp", "need force bind");
                intent.putExtra(Constants.KEY_FOUCE_BIND, true);
            }
            intent.putExtra("appKey", str);
            intent.putExtra("ttid", str3);
            intent.putExtra("appVersion", str4);
            intent.putExtra("app_sercet", this.mConnection.mConfig.getAppSecret());
            if (UtilityImpl.isMainProcess(context)) {
                sendControlMessage(context, Message.buildBindApp(this.mConnection, context, intent), 1, z11);
            } else {
                ALog.m46599w(this.TAG, "bindApp only allow in main process", new Object[0]);
            }
            this.mConnection.startChannelService(context.getApplicationContext());
            try {
                if (OrangeAdapter.mOrangeValid) {
                    OrangeAdapter.registerListener(new String[]{"accs"}, new OrangeAdapter.OrangeListener());
                    OrangeAdapter.checkAccsEnabled();
                    OrangeAdapter.getConfigForAccs();
                }
            } catch (Throwable unused) {
                ALog.m46599w(this.TAG, "no orange sdk", new Object[0]);
            }
        } catch (Throwable th2) {
            ALog.m46594e(this.TAG, "bindApp exception", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str, boolean z11) {
        try {
            ALog.m46596i(this.TAG, "bindUser", "userId", str);
            if (UtilityImpl.getFocusDisableStatus(context)) {
                ALog.m46595e(this.TAG, "accs disabled", new Object[0]);
                return;
            }
            Intent intent = getIntent(context, 3);
            if (intent == null) {
                ALog.m46595e(this.TAG, "intent null", new Object[0]);
                sendAppNotBind(context, 3, null, null);
                return;
            }
            String appkey = this.mConnection.getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                ALog.m46595e(this.TAG, "appKey null", new Object[0]);
                return;
            }
            if (UtilityImpl.appVersionChanged(context) || z11) {
                ALog.m46596i(this.TAG, "force bind User", new Object[0]);
                intent.putExtra(Constants.KEY_FOUCE_BIND, true);
                z11 = true;
            }
            intent.putExtra("appKey", appkey);
            intent.putExtra("userInfo", str);
            if (UtilityImpl.isMainProcess(context)) {
                sendControlMessage(context, Message.buildBindUser(this.mConnection, context, intent), 3, z11);
            }
            this.mConnection.startChannelService(context.getApplicationContext());
        } catch (Throwable th2) {
            ALog.m46594e(this.TAG, "bindUser", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendData(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendRequest(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        GlobalClientInfo.getInstance(context).setAppReceiver(this.mConfigTag, iAppReceiver);
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m46593d(this.TAG, "inapp only init in main process!", new Object[0]);
            return;
        }
        ALog.m46593d(this.TAG, "startInAppConnection APPKEY:" + str, new Object[0]);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.equals(this.mConnection.getAppkey(), str)) {
            BaseConnection baseConnection = this.mConnection;
            baseConnection.mTtid = str3;
            baseConnection.mAppkey = str;
            UtilityImpl.saveAppKey(context, str, baseConnection.mConfig.getAppSecret());
        }
        this.mConnection.start();
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendData(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d4  */
    @Override // com.taobao.accs.IACCSManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String sendRequest(android.content.Context r12, com.taobao.accs.ACCSManager.AccsRequest r13, java.lang.String r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.internal.ACCSManagerImpl.sendRequest(android.content.Context, com.taobao.accs.ACCSManager$AccsRequest, java.lang.String, boolean):java.lang.String");
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, ACCSManager.AccsRequest accsRequest) {
        boolean focusDisableStatus;
        try {
            focusDisableStatus = UtilityImpl.getFocusDisableStatus(context);
        } catch (Throwable th2) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data " + th2.toString());
            ALog.m46594e(this.TAG, "sendData", th2, "dataid", accsRequest.dataId);
        }
        if (!UtilityImpl.isMainProcess(context)) {
            ALog.m46595e(this.TAG, "sendData not in mainprocess", new Object[0]);
            return null;
        }
        if (!focusDisableStatus && accsRequest != null) {
            if (TextUtils.isEmpty(accsRequest.dataId)) {
                synchronized (ACCSManagerImpl.class) {
                    this.baseDataId++;
                    accsRequest.dataId = this.baseDataId + "";
                }
            }
            String appkey = this.mConnection.getAppkey();
            if (TextUtils.isEmpty(appkey)) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data appkey null");
                ALog.m46595e(this.TAG, "sendData appkey null", Constants.KEY_DATA_ID, accsRequest.dataId);
                return null;
            }
            this.mConnection.start();
            Message messageBuildSendData = Message.buildSendData(this.mConnection, context, context.getPackageName(), appkey, accsRequest);
            if (messageBuildSendData.getNetPermanceMonitor() != null) {
                messageBuildSendData.getNetPermanceMonitor().onSend();
            }
            this.mConnection.send(messageBuildSendData, true);
            return accsRequest.dataId;
        }
        if (focusDisableStatus) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "accs disable");
        } else {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "data null");
        }
        ALog.m46595e(this.TAG, "sendData dataInfo null or disable:" + focusDisableStatus, new Object[0]);
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest) {
        return sendRequest(context, accsRequest, null, true);
    }
}
