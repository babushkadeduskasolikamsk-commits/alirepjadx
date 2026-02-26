package org.android.agoo.control;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UTMini;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.common.MurmurHashUtil;
import org.android.agoo.common.ThreadUtil;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class NotifManager {
    private static final String ACK_MESSAGE = "accs.ackMessage";
    private static final int EVENT_ID = 66001;
    private static final String TAG = "NotifManager";
    private static Context mContext;
    private ScheduledThreadPoolExecutor mThreadPool;

    private byte[] convertMsgToBytes(MsgDO msgDO) throws UnsupportedEncodingException {
        HashMap map = new HashMap();
        map.put(MtopJSBridge.MtopJSParam.API, "agooReport");
        map.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
        map.put("ext", msgDO.extData);
        map.put("status", msgDO.msgStatus);
        if (!TextUtils.isEmpty(msgDO.errorCode)) {
            map.put("ec", msgDO.errorCode);
        }
        if (!TextUtils.isEmpty(msgDO.type)) {
            map.put("type", msgDO.type);
        }
        if (!TextUtils.isEmpty(msgDO.fromPkg)) {
            map.put("fromPkg", msgDO.fromPkg);
        }
        if (!TextUtils.isEmpty(msgDO.fromAppkey)) {
            map.put(AgooConstants.MESSAGE_FROM_APPKEY, msgDO.fromAppkey);
        }
        if (!TextUtils.isEmpty(msgDO.notifyEnable)) {
            map.put("notifyEnable", msgDO.notifyEnable);
        }
        if (!TextUtils.isEmpty(msgDO.extData)) {
            map.put("ext", msgDO.extData);
        }
        map.put("isStartProc", Boolean.toString(msgDO.isStartProc));
        map.put("appkey", Config.getAgooAppKey(mContext));
        map.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
        return new JSONObject(map).toString().getBytes(Constants.ENCODING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getVersion(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "null";
            }
            String str2 = mContext.getPackageManager().getPackageInfo(str, 0).versionName;
            ALog.m46593d(TAG, "getVersion###版本号为 : " + str2, new Object[0]);
            return str2;
        } catch (Throwable unused) {
            return "null";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isAppInstalled(String str) {
        PackageInfo packageInfo;
        try {
        } catch (Throwable unused) {
            packageInfo = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        packageInfo = mContext.getPackageManager().getPackageInfo(str, 0);
        if (packageInfo == null) {
            return false;
        }
        ALog.m46596i(TAG, "isAppInstalled true..", new Object[0]);
        return true;
    }

    private void reportMethod(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (msgDO == null) {
                ALog.m46595e(TAG, "reportMethod msg null", new Object[0]);
                return;
            }
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = mContext;
            String strSendPushResponse = ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, extraInfo);
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m46595e(TAG, AgooConstants.MESSAGE_REPORT, com.taobao.accs.common.Constants.KEY_DATA_ID, strSendPushResponse, "status", msgDO.msgStatus, "errorcode", msgDO.errorCode);
            }
        } catch (Throwable th2) {
            AppMonitorAdapter.commitCount("accs", "error", th2.toString(), 0.0d);
        }
    }

    public void doUninstall(String str, boolean z11) {
        try {
            HashMap map = new HashMap();
            map.put("pack", str);
            map.put("appkey", Config.getAgooAppKey(mContext));
            map.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, "agooKick", new JSONObject(map).toString().getBytes(Constants.ENCODING), null, null, null, null);
            Context context = mContext;
            ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, new TaoBaseService.ExtraInfo());
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "[doUninstall] is error", th2, new Object[0]);
        }
    }

    public void handlerACKMessage(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (msgDO == null) {
            return;
        }
        if (TextUtils.isEmpty(msgDO.msgIds) && TextUtils.isEmpty(msgDO.removePacks) && TextUtils.isEmpty(msgDO.errorCode)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageRetuen", "msgids=" + msgDO.msgIds + ",removePacks=" + msgDO.removePacks + ",errorCode=" + msgDO.errorCode);
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put(MtopJSBridge.MtopJSParam.API, AgooConstants.AGOO_SERVICE_AGOOACK);
            map.put("id", msgDO.msgIds + "@" + msgDO.messageSource);
            if (!TextUtils.isEmpty(msgDO.removePacks)) {
                map.put("del_pack", msgDO.removePacks);
            }
            if (!TextUtils.isEmpty(msgDO.errorCode)) {
                map.put("ec", msgDO.errorCode);
            }
            if (!TextUtils.isEmpty(msgDO.type)) {
                map.put("type", msgDO.type);
            }
            if (!TextUtils.isEmpty(msgDO.extData)) {
                map.put("ext", msgDO.extData);
            }
            map.put("appkey", Config.getAgooAppKey(mContext));
            map.put("utdid", AdapterUtilityImpl.getDeviceId(mContext));
            byte[] bytes = new JSONObject(map).toString().getBytes(Constants.ENCODING);
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageSendData", msgDO.msgIds);
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_ACK, "handlerACKMessage", 0.0d);
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, bytes, null, null, null, null);
            accsRequest.setTag(msgDO.msgIds);
            Context context = mContext;
            ALog.m46596i(TAG, "handlerACKMessage,endRequest,dataId=" + ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext)).sendPushResponse(mContext, accsRequest, extraInfo), new Object[0]);
        } catch (Throwable th2) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.m46595e(TAG, "handlerACKMessage Throwable,msgIds=" + msgDO.msgIds + ",type=" + msgDO.type + ",e=" + th2.toString(), new Object[0]);
            }
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, ACK_MESSAGE, AdapterUtilityImpl.getDeviceId(mContext), "handlerACKMessageExceptionFailed", th2.toString());
        }
    }

    public void init(Context context) {
        mContext = context;
        this.mThreadPool = ThreadUtil.getInstance();
    }

    public void pingApp(final String str, final String str2, final String str3, final int i11) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "pingApp [print param],percent=" + i11 + ",pack=" + str2 + ",service=" + str3 + ",action=" + str, new Object[0]);
        }
        this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.NotifManager.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if ((i11 == 100 || MurmurHashUtil.getRandom(100L, AdapterUtilityImpl.getDeviceId(NotifManager.mContext)) <= i11) && NotifManager.this.isAppInstalled(str2)) {
                        Intent intent = new Intent();
                        intent.setAction(str);
                        intent.setClassName(str2, str3);
                        intent.putExtra("source", NotifManager.mContext.getPackageName());
                        NotifManager.mContext.startService(intent);
                        String version = NotifManager.this.getVersion(str2);
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m46596i(NotifManager.TAG, "pingApp [begin],action=" + str + ",pack=" + str2 + ",service=" + str3 + ",appVersion=" + version, new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(66001, "pingApp", AdapterUtilityImpl.getDeviceId(NotifManager.mContext), str2, version);
                    }
                } catch (Throwable th2) {
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "pingApp", AdapterUtilityImpl.getDeviceId(NotifManager.mContext), th2.toString());
                    ALog.m46594e(NotifManager.TAG, "pingApp", th2, new Object[0]);
                }
            }
        });
    }

    public void report(MsgDO msgDO, TaoBaseService.ExtraInfo extraInfo) {
        if (TextUtils.isEmpty(msgDO.reportStr)) {
            return;
        }
        try {
            if (Integer.parseInt(msgDO.reportStr) >= -1) {
                reportMethod(msgDO, extraInfo);
                if (msgDO.isFromCache) {
                    return;
                }
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_ACK, msgDO.msgStatus, 0.0d);
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "[report] is error", th2, new Object[0]);
        }
    }

    public void reportNotifyMessage(MsgDO msgDO) {
        if (msgDO != null) {
            try {
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_REPORT_ID, msgDO.msgIds, 0.0d);
                ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, AgooConstants.AGOO_SERVICE_AGOOACK, convertMsgToBytes(msgDO), null, null, null, null);
                Context context = mContext;
                IACCSManager accsInstance = ACCSManager.getAccsInstance(context, Config.getAgooAppKey(context), Config.getAccsConfigTag(mContext));
                String strSendRequest = accsInstance.sendRequest(mContext, accsRequest);
                accsInstance.sendPushResponse(mContext, accsRequest, null);
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.m46595e(TAG, "reportNotifyMessage", com.taobao.accs.common.Constants.KEY_DATA_ID, strSendRequest, "status", msgDO.msgStatus);
                }
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_CLICK, msgDO.msgStatus, 0.0d);
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_ACK, msgDO.msgStatus, 0.0d);
            } catch (Throwable th2) {
                ALog.m46594e(TAG, "[reportNotifyMessage] is error", th2, new Object[0]);
                AppMonitorAdapter.commitCount("accs", "error", th2.toString(), 0.0d);
            }
        }
    }

    public void reportThirdPushToken(final String str, final String str2, final boolean z11) {
        ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: org.android.agoo.control.NotifManager.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    HashMap map = new HashMap();
                    map.put("thirdTokenType", str2);
                    map.put("token", str);
                    map.put("appkey", Config.getAgooAppKey(NotifManager.mContext));
                    map.put("utdid", AdapterUtilityImpl.getDeviceId(NotifManager.mContext));
                    ALog.m46593d(NotifManager.TAG, "report,utdid=" + AdapterUtilityImpl.getDeviceId(NotifManager.mContext) + ",regId=" + str + ",type=" + str2, new Object[0]);
                    ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, "agooTokenReport", new JSONObject(map).toString().getBytes(Constants.ENCODING), null, null, null, null);
                    IACCSManager accsInstance = ACCSManager.getAccsInstance(NotifManager.mContext, Config.getAgooAppKey(NotifManager.mContext), Config.getAccsConfigTag(NotifManager.mContext));
                    String strSendData = z11 ? accsInstance.sendData(NotifManager.mContext, accsRequest) : accsInstance.sendPushResponse(NotifManager.mContext, accsRequest, new TaoBaseService.ExtraInfo());
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        ALog.m46596i(NotifManager.TAG, "reportThirdPushToken,dataId=" + strSendData + ",regId=" + str + ",type=" + str2, new Object[0]);
                    }
                } catch (Throwable th2) {
                    UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "reportThirdPushToken", AdapterUtilityImpl.getDeviceId(NotifManager.mContext), th2.toString());
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.m46594e(NotifManager.TAG, "[report] is error", th2, new Object[0]);
                    }
                }
            }
        }, 10L, TimeUnit.SECONDS);
    }

    public void reportThirdPushToken(String str, String str2) {
        reportThirdPushToken(str, str2, true);
    }
}
