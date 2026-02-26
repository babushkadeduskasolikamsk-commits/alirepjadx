package org.android.agoo.control;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UTMini;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import javax.crypto.spec.SecretKeySpec;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.EncryptUtil;
import org.android.agoo.common.MsgDO;
import org.android.agoo.common.ThreadUtil;
import org.android.agoo.message.MessageService;
import org.android.agoo.service.SendMessage;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class AgooFactory {
    private static final String DEAL_MESSAGE = "accs.msgRecevie";
    private static final String TAG = "AgooFactory";
    private static Context mContext;
    private ScheduledThreadPoolExecutor mThreadPool;
    protected NotifManager notifyManager = null;
    private MessageService messageService = null;

    public class MessageConnection implements ServiceConnection {
        private Intent intent;
        private String messageId;

        /* renamed from: sc */
        private ServiceConnection f58598sc = this;
        private SendMessage sendMessage;

        public MessageConnection(String str, Intent intent) {
            this.messageId = str;
            this.intent = intent;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            ALog.m46593d(AgooFactory.TAG, "MessageConnection conneted:" + componentName, new Object[0]);
            this.sendMessage = SendMessage.Stub.asInterface(iBinder);
            ALog.m46593d(AgooFactory.TAG, "onConnected current tid:" + Thread.currentThread().getId(), new Object[0]);
            ALog.m46593d(AgooFactory.TAG, "MessageConnection sent:" + this.intent, new Object[0]);
            if (this.sendMessage != null) {
                AgooFactory.this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.MessageConnection.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            try {
                                ALog.m46593d(AgooFactory.TAG, "onConnected running tid:" + Thread.currentThread().getId(), new Object[0]);
                                MessageConnection.this.sendMessage.doSend(MessageConnection.this.intent);
                                ALog.m46593d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                            } catch (RemoteException e11) {
                                ALog.m46594e(AgooFactory.TAG, "send error", e11, new Object[0]);
                                ALog.m46593d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                            }
                            MessageConnection.this.sendMessage = null;
                            AgooFactory.mContext.unbindService(MessageConnection.this.f58598sc);
                        } catch (Throwable th2) {
                            ALog.m46593d(AgooFactory.TAG, "send finish. close this connection", new Object[0]);
                            MessageConnection.this.sendMessage = null;
                            AgooFactory.mContext.unbindService(MessageConnection.this.f58598sc);
                            throw th2;
                        }
                    }
                });
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ALog.m46593d(AgooFactory.TAG, "MessageConnection disConnected", new Object[0]);
        }
    }

    public class SendMessageRunnable implements Runnable {
        private Intent intent;
        private String pack;

        public SendMessageRunnable(String str, Intent intent) {
            this.pack = str;
            this.intent = intent;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ALog.m46593d(AgooFactory.TAG, "running tid:" + Thread.currentThread().getId() + ",pack=" + this.pack, new Object[0]);
                AgooFactory.mContext.sendBroadcast(this.intent);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("SendMessageRunnable for accs,pack=");
                sb2.append(this.pack);
                ALog.m46593d(AgooFactory.TAG, sb2.toString(), new Object[0]);
                try {
                    this.intent.setPackage(this.pack);
                    this.intent.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
                    IntentDispatch.dispatchIntent(AgooFactory.mContext, this.intent, true);
                } catch (Throwable unused) {
                }
                Intent intent = new Intent(AgooConstants.BINDER_MSGRECEIVER_ACTION);
                intent.setPackage(this.pack);
                ALog.m46593d(AgooFactory.TAG, "this message pack:" + this.pack, new Object[0]);
                ALog.m46593d(AgooFactory.TAG, "start to service...", new Object[0]);
                MessageConnection messageConnection = AgooFactory.this.new MessageConnection(this.intent.getStringExtra("id"), this.intent);
                Context context = AgooFactory.mContext;
                Context unused2 = AgooFactory.mContext;
                Context unused3 = AgooFactory.mContext;
                boolean zBindService = context.bindService(intent, messageConnection, 17);
                ALog.m46593d(AgooFactory.TAG, "start service ret:" + zBindService, new Object[0]);
                if (zBindService) {
                    return;
                }
                ALog.m46593d(AgooFactory.TAG, "SendMessageRunnable is error", new Object[0]);
            } catch (Throwable th2) {
                ALog.m46595e(AgooFactory.TAG, "SendMessageRunnable is error,e=" + th2.toString(), new Object[0]);
            }
        }
    }

    private static final boolean checkPackage(Context context, String str) {
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    private static Bundle getFlag(long j11, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j11).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("");
                    sb2.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb2.toString());
                    if (charArray[6] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_REPORT, "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_NOTIFICATION, "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt(AgooConstants.MESSAGE_POPUP, 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }

    public static String parseEncryptedMsg(String str) {
        byte[] bArrHexStringToByteArray;
        try {
            String agooAppKey = Config.getAgooAppKey(mContext);
            if (AdapterGlobalClientInfo.mSecurityType != 2) {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(mContext);
                if (securityGuardManager != null) {
                    ALog.m46593d(TAG, "SecurityGuardManager not null!", new Object[0]);
                    ISecureSignatureComponent secureSignatureComp = securityGuardManager.getSecureSignatureComp();
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.appKey = agooAppKey;
                    securityGuardParamContext.paramMap.put("INPUT", agooAppKey + AdapterUtilityImpl.getDeviceId(mContext));
                    securityGuardParamContext.requestType = 3;
                    bArrHexStringToByteArray = EncryptUtil.hexStringToByteArray(secureSignatureComp.signRequest(securityGuardParamContext, AdapterGlobalClientInfo.mAuthCode));
                } else {
                    ALog.m46595e(TAG, "SecurityGuardManager is null", new Object[0]);
                    bArrHexStringToByteArray = null;
                }
            } else if (TextUtils.isEmpty(AdapterUtilityImpl.mAgooAppSecret)) {
                ALog.m46595e(TAG, "getAppsign secret null", new Object[0]);
                bArrHexStringToByteArray = null;
            } else {
                bArrHexStringToByteArray = EncryptUtil.hmacSha1(AdapterUtilityImpl.mAgooAppSecret.getBytes(OConstant.UTF_8), (agooAppKey + AdapterUtilityImpl.getDeviceId(mContext)).getBytes(OConstant.UTF_8));
            }
            if (bArrHexStringToByteArray != null && bArrHexStringToByteArray.length > 0) {
                return new String(EncryptUtil.aesDecrypt(Base64.decode(str, 8), new SecretKeySpec(EncryptUtil.md5(bArrHexStringToByteArray), "AES"), EncryptUtil.md5(agooAppKey.getBytes(OConstant.UTF_8))), OConstant.UTF_8);
            }
            ALog.m46595e(TAG, "aesDecrypt key is null!", new Object[0]);
            return null;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "parseEncryptedMsg failure: ", th2, new Object[0]);
            return null;
        }
    }

    private void sendMsgByBindService(String str, Intent intent) {
        try {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(TAG, "onHandleMessage current tid:" + Thread.currentThread().getId(), new Object[0]);
            }
            this.mThreadPool.execute(new SendMessageRunnable(str, intent));
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "sendMsgByBindService error >>", th2, new Object[0]);
        }
    }

    private void sendMsgToBussiness(Context context, String str, Bundle bundle, boolean z11, String str2, TaoBaseService.ExtraInfo extraInfo) {
        Intent intent = new Intent();
        intent.setAction(AgooConstants.INTENT_FROM_AGOO_MESSAGE);
        intent.setPackage(str);
        intent.putExtras(bundle);
        intent.putExtra("type", "common-push");
        intent.putExtra(AgooConstants.MESSAGE_SOURCE, str2);
        intent.addFlags(32);
        try {
            Bundle bundle2 = new Bundle();
            bundle2.putSerializable(AgooConstants.MESSAGE_ACCS_EXTRA, extraInfo);
            intent.putExtra(AgooConstants.MESSAGE_AGOO_BUNDLE, bundle2);
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "sendMsgToBussiness", th2, new Object[0]);
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "sendMsgToBussiness intent:" + bundle.toString() + ",utdid=" + AdapterUtilityImpl.getDeviceId(context) + ",pack=" + str + ",agooFlag=" + z11, new Object[0]);
        }
        if (z11) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, DEAL_MESSAGE, AdapterUtilityImpl.getDeviceId(context), "agooMsg", "15");
            sendMsgByBindService(str, intent);
        } else {
            intent.setClassName(str, AdapterGlobalClientInfo.getAgooCustomServiceName(str));
            IntentDispatch.dispatchIntent(context, intent, true);
        }
    }

    public void init(Context context, NotifManager notifManager, MessageService messageService) {
        mContext = context.getApplicationContext();
        this.mThreadPool = ThreadUtil.getInstance();
        this.notifyManager = notifManager;
        if (notifManager == null) {
            this.notifyManager = new NotifManager();
        }
        this.notifyManager.init(mContext);
        this.messageService = messageService;
        if (messageService == null) {
            this.messageService = new MessageService();
        }
        this.messageService.init(mContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x02ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.os.Bundle msgReceiverPreHandler(byte[] r27, java.lang.String r28, com.taobao.accs.base.TaoBaseService.ExtraInfo r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.agoo.control.AgooFactory.msgReceiverPreHandler(byte[], java.lang.String, com.taobao.accs.base.TaoBaseService$ExtraInfo, boolean):android.os.Bundle");
    }

    public void msgRecevie(byte[] bArr, String str) {
        msgRecevie(bArr, str, null);
    }

    public void reportCacheMsg() {
        try {
            this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.3
                @Override // java.lang.Runnable
                public void run() {
                    ArrayList<MsgDO> unReportMsg = AgooFactory.this.messageService.getUnReportMsg();
                    if (unReportMsg == null || unReportMsg.size() <= 0) {
                        return;
                    }
                    ALog.m46595e(AgooFactory.TAG, "reportCacheMsg", "size", Integer.valueOf(unReportMsg.size()));
                    Iterator<MsgDO> it = unReportMsg.iterator();
                    while (it.hasNext()) {
                        MsgDO next = it.next();
                        if (next != null) {
                            next.isFromCache = true;
                            AgooFactory.this.notifyManager.report(next, null);
                        }
                    }
                }
            });
        } catch (Throwable th2) {
            ALog.m46595e(TAG, "reportCacheMsg fail:" + th2.toString(), new Object[0]);
        }
    }

    public void saveMsg(byte[] bArr) {
        saveMsg(bArr, null);
    }

    public void updateMsg(final byte[] bArr, final boolean z11) {
        this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str = new String(bArr, OConstant.UTF_8);
                    if (TextUtils.isEmpty(str)) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "msg==null", 0.0d);
                        return;
                    }
                    ALog.m46596i(AgooFactory.TAG, "message = " + str, new Object[0]);
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString(MtopJSBridge.MtopJSParam.API);
                    String string2 = jSONObject.getString("id");
                    String string3 = TextUtils.equals(string, "agooReport") ? jSONObject.getString("status") : null;
                    if (TextUtils.equals(string, AgooConstants.AGOO_SERVICE_AGOOACK)) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_SUCCESS_ACK, "handlerACKMessage", 0.0d);
                    }
                    if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m46596i(AgooFactory.TAG, "updateMsg data begin,api=" + string + ",id=" + string2 + ",status=" + string3 + ",reportTimes=" + Config.getReportCacheMsg(AgooFactory.mContext), new Object[0]);
                        }
                        if (TextUtils.equals(string, "agooReport")) {
                            if (TextUtils.equals(string3, MessageService.MSG_ACCS_READY_REPORT) && z11) {
                                AgooFactory.this.messageService.updateAccsMessage(string2, "1");
                            } else if ((TextUtils.equals(string3, "8") || TextUtils.equals(string3, "9")) && z11) {
                                AgooFactory.this.messageService.updateAccsMessage(string2, MessageService.MSG_DB_COMPLETE);
                            }
                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_SUCCESS_ACK, string3, 0.0d);
                            return;
                        }
                        return;
                    }
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "json key null", 0.0d);
                } catch (Throwable th2) {
                    ALog.m46595e(AgooFactory.TAG, "updateMsg get data error,e=" + th2, new Object[0]);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_AGOO_FAIL_ACK, "json exception", 0.0d);
                }
            }
        });
    }

    public void updateMsgStatus(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m46596i(TAG, "updateNotifyMsg begin,messageId=" + str + ",status=" + str2 + ",reportTimes=" + Config.getReportCacheMsg(mContext), new Object[0]);
                }
                if (TextUtils.equals(str2, "8")) {
                    this.messageService.updateAccsMessage(str, "2");
                } else if (TextUtils.equals(str2, "9")) {
                    this.messageService.updateAccsMessage(str, "3");
                }
            }
        } catch (Throwable th2) {
            ALog.m46595e(TAG, "updateNotifyMsg e=" + th2.toString(), new Object[0]);
        }
    }

    public void updateNotifyMsg(final String str, final String str2) {
        this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.5
            @Override // java.lang.Runnable
            public void run() {
                AgooFactory.this.updateMsgStatus(str, str2);
            }
        });
    }

    public void msgRecevie(final byte[] bArr, final String str, final TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (ALog.isPrintLog(ALog.Level.I)) {
                ALog.m46596i(TAG, "into--[AgooFactory,msgRecevie]:messageSource=" + str, new Object[0]);
            }
            this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.2
                @Override // java.lang.Runnable
                public void run() {
                    AgooFactory.this.msgReceiverPreHandler(bArr, str, extraInfo, true);
                }
            });
        } catch (Throwable th2) {
            ALog.m46595e(TAG, "serviceImpl init task fail:" + th2.toString(), new Object[0]);
        }
    }

    public void saveMsg(final byte[] bArr, final String str) {
        if (bArr == null || bArr.length <= 0) {
            return;
        }
        this.mThreadPool.execute(new Runnable() { // from class: org.android.agoo.control.AgooFactory.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    String str2 = new String(bArr, OConstant.UTF_8);
                    JSONArray jSONArray = new JSONArray(str2);
                    int length = jSONArray.length();
                    if (length == 1) {
                        String string = null;
                        String string2 = null;
                        for (int i11 = 0; i11 < length; i11++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i11);
                            if (jSONObject != null) {
                                string = jSONObject.getString("i");
                                string2 = jSONObject.getString("p");
                            }
                        }
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.m46596i(AgooFactory.TAG, "saveMsg msgId:" + string + ",message=" + str2 + ",currentPack=" + string2 + ",reportTimes=" + Config.getReportCacheMsg(AgooFactory.mContext), new Object[0]);
                        }
                        if (TextUtils.isEmpty(string2) || !TextUtils.equals(string2, AgooFactory.mContext.getPackageName())) {
                            return;
                        }
                        if (TextUtils.isEmpty(str)) {
                            AgooFactory.this.messageService.addAccsMessage(string, str2, "0");
                        } else {
                            AgooFactory.this.messageService.addAccsMessage(string, str2, str);
                        }
                    }
                } catch (Throwable th2) {
                    ALog.m46595e(AgooFactory.TAG, "saveMsg fail:" + th2.toString(), new Object[0]);
                }
            }
        });
    }
}
