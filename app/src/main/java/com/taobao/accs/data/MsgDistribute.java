package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.IAppReceiverV1;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class MsgDistribute {
    private static final String KEY_ROUTING_ACK = "routingAck";
    private static final String KEY_ROUTING_MSG = "routingMsg";
    private static final long MIN_SPACE = 5242880;
    private static final String TAG = "MsgDistribute";
    private static volatile MsgDistribute instance;
    private static Set<String> mRoutingDataIds;

    public static void distribMessage(final Context context, final Intent intent) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.1
                @Override // java.lang.Runnable
                public void run() {
                    MsgDistribute.getInstance().distribute(context, intent);
                }
            });
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "distribMessage", th2, new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss8", "distribMessage" + th2.toString(), Integer.valueOf(Constants.SDK_VERSION_CODE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void distribute(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        char c11;
        char c12;
        int i11;
        int i12;
        String str4;
        int intExtra;
        String str5;
        String stringExtra;
        int intExtra2;
        String stringExtra2;
        String stringExtra3;
        char c13;
        Integer numValueOf = Integer.valueOf(Constants.SDK_VERSION_CODE);
        String stringExtra4 = intent.getStringExtra(Constants.KEY_DATA_ID);
        String stringExtra5 = intent.getStringExtra("serviceId");
        String action = intent.getAction();
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "distribute ready", "action", action, Constants.KEY_DATA_ID, stringExtra4, "serviceId", stringExtra5);
        }
        if (TextUtils.isEmpty(action)) {
            ALog.m46595e(TAG, "action null", new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss9", "action null", numValueOf);
            return;
        }
        try {
        } catch (Throwable th2) {
            th = th2;
            str = stringExtra5;
            str2 = stringExtra4;
            str3 = TAG;
            c11 = 0;
            c12 = 2;
        }
        if (TextUtils.equals(action, Constants.ACTION_RECEIVE)) {
            try {
                intExtra = intent.getIntExtra("command", -1);
                try {
                    stringExtra = intent.getStringExtra("userInfo");
                    intExtra2 = intent.getIntExtra("errorCode", 0);
                    stringExtra2 = intent.getStringExtra("appKey");
                    stringExtra3 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                    if (intent.getPackage() == null) {
                        c13 = 0;
                        try {
                            intent.setPackage(context.getPackageName());
                        } catch (Throwable th3) {
                            th = th3;
                            str = stringExtra5;
                            str2 = stringExtra4;
                            i11 = intExtra;
                            str3 = TAG;
                            i12 = 4;
                            c11 = 0;
                            c12 = 2;
                            Object[] objArr = new Object[i12];
                            objArr[c11] = Constants.KEY_DATA_ID;
                            objArr[1] = str2;
                            objArr[c12] = "serviceId";
                            objArr[3] = str;
                            ALog.m46594e(str3, "distribMessage", th, objArr);
                            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i11 + UtilityImpl.getStackMsg(th));
                        }
                    } else {
                        c13 = 0;
                    }
                    c12 = 2;
                    if ("accs".equals(stringExtra5)) {
                        try {
                            Object[] objArr2 = new Object[4];
                            objArr2[c13] = "appkey";
                            objArr2[1] = stringExtra2;
                            objArr2[2] = "config";
                            objArr2[3] = stringExtra3;
                            ALog.m46595e(TAG, "distribute start", objArr2);
                        } catch (Throwable th4) {
                            th = th4;
                            str = stringExtra5;
                            str2 = stringExtra4;
                            i11 = intExtra;
                            str3 = TAG;
                            i12 = 4;
                            c11 = 0;
                        }
                    } else {
                        try {
                            Object[] objArr3 = new Object[4];
                            objArr3[c13] = "appkey";
                            objArr3[1] = stringExtra2;
                            objArr3[2] = "config";
                            objArr3[3] = stringExtra3;
                            ALog.m46593d(TAG, "distribute start", objArr3);
                        } catch (Throwable th5) {
                            th = th5;
                            str = stringExtra5;
                            str2 = stringExtra4;
                            i11 = intExtra;
                            str5 = TAG;
                            c11 = 0;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    str = stringExtra5;
                    str2 = stringExtra4;
                }
            } catch (Throwable th7) {
                th = th7;
                str = stringExtra5;
                str2 = stringExtra4;
                str4 = TAG;
                c11 = 0;
                c12 = 2;
            }
            if (handleRoutingMsgAck(context, intent, stringExtra4, stringExtra5)) {
                return;
            }
            if (intExtra < 0) {
                try {
                    String str6 = "command error:" + intExtra;
                    Object[] objArr4 = new Object[2];
                    objArr4[c13] = "serviceId";
                    objArr4[1] = stringExtra5;
                    ALog.m46595e(TAG, str6, objArr4);
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    str = stringExtra5;
                    str2 = stringExtra4;
                    i11 = intExtra;
                    str3 = TAG;
                    i12 = 4;
                    c11 = 0;
                    c12 = 2;
                    Object[] objArr5 = new Object[i12];
                    objArr5[c11] = Constants.KEY_DATA_ID;
                    objArr5[1] = str2;
                    objArr5[c12] = "serviceId";
                    objArr5[3] = str;
                    ALog.m46594e(str3, "distribMessage", th, objArr5);
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i11 + UtilityImpl.getStackMsg(th));
                }
            }
            if (!checkSpace(intExtra, stringExtra5, stringExtra4) && !handleRoutingMsg(context, intent, stringExtra4, stringExtra5)) {
                Map<String, IAppReceiver> appReceiver = GlobalClientInfo.getInstance(context).getAppReceiver();
                IAppReceiver iAppReceiver = null;
                if (!TextUtils.isEmpty(stringExtra3) && appReceiver != null) {
                    iAppReceiver = appReceiver.get(stringExtra3);
                }
                IAppReceiver iAppReceiver2 = iAppReceiver;
                try {
                } catch (Throwable th9) {
                    th = th9;
                    str = stringExtra5;
                    str2 = stringExtra4;
                    i11 = intExtra;
                    str5 = TAG;
                    c11 = 0;
                    c12 = 2;
                    str3 = str5;
                    i12 = 4;
                    Object[] objArr52 = new Object[i12];
                    objArr52[c11] = Constants.KEY_DATA_ID;
                    objArr52[1] = str2;
                    objArr52[c12] = "serviceId";
                    objArr52[3] = str;
                    ALog.m46594e(str3, "distribMessage", th, objArr52);
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i11 + UtilityImpl.getStackMsg(th));
                }
                if (handleMsgInChannelProcess(context, stringExtra5, stringExtra4, intent, iAppReceiver2)) {
                    return;
                }
                str5 = TAG;
                str = stringExtra5;
                c11 = 0;
                c12 = 2;
                str2 = stringExtra4;
                try {
                    handleControlMsg(context, intent, stringExtra3, stringExtra2, intExtra, stringExtra, str, str2, iAppReceiver2, intExtra2);
                    i11 = intExtra;
                    try {
                        if (TextUtils.isEmpty(str)) {
                            str = str;
                            str2 = str2;
                            try {
                                handBroadCastMsg(context, appReceiver, intent, i11, intExtra2);
                                return;
                            } catch (Throwable th10) {
                                th = th10;
                            }
                        } else {
                            try {
                                handleBusinessMsg(context, iAppReceiver2, intent, str, str2, i11, intExtra2);
                                return;
                            } catch (Throwable th11) {
                                th = th11;
                                str = str;
                                str2 = str2;
                                i11 = i11;
                            }
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        str = str;
                        str2 = str2;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    i11 = intExtra;
                }
                str3 = str5;
                i12 = 4;
                Object[] objArr522 = new Object[i12];
                objArr522[c11] = Constants.KEY_DATA_ID;
                objArr522[1] = str2;
                objArr522[c12] = "serviceId";
                objArr522[3] = str;
                ALog.m46594e(str3, "distribMessage", th, objArr522);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i11 + UtilityImpl.getStackMsg(th));
            }
            return;
        }
        str = stringExtra5;
        str2 = stringExtra4;
        str4 = TAG;
        c11 = 0;
        c12 = 2;
        try {
            str3 = str4;
            try {
                ALog.m46595e(str3, "distribMessage action error", new Object[0]);
                UTMini.getInstance().commitEvent(66001, "MsgToBuss10", action, numValueOf);
                return;
            } catch (Throwable th14) {
                th = th14;
            }
        } catch (Throwable th15) {
            th = th15;
        }
        str3 = str4;
        i12 = 4;
        i11 = 0;
        Object[] objArr5222 = new Object[i12];
        objArr5222[c11] = Constants.KEY_DATA_ID;
        objArr5222[1] = str2;
        objArr5222[c12] = "serviceId";
        objArr5222[3] = str;
        ALog.m46594e(str3, "distribMessage", th, objArr5222);
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i11 + UtilityImpl.getStackMsg(th));
    }

    public static MsgDistribute getInstance() {
        if (instance == null) {
            synchronized (MsgDistribute.class) {
                try {
                    if (instance == null) {
                        instance = new MsgDistribute();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    private void handleControlMsg(Context context, Intent intent, String str, String str2, int i11, String str3, String str4, String str5, IAppReceiver iAppReceiver, int i12) {
        IAgooAppReceiver iAgooAppReceiver;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m46593d(TAG, "handleControlMsg", Constants.KEY_CONFIG_TAG, str, Constants.KEY_DATA_ID, str5, "serviceId", str4, "command", Integer.valueOf(i11), "errorCode", Integer.valueOf(i12), "appReceiver", iAppReceiver == null ? null : iAppReceiver.getClass().getName());
        }
        if (iAppReceiver != null) {
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i12 == 200) {
                        UtilityImpl.disableService(context);
                    }
                    iAppReceiver.onUnbindApp(i12);
                } else if (i11 == 3) {
                    iAppReceiver.onBindUser(str3, i12);
                } else if (i11 == 4) {
                    iAppReceiver.onUnbindUser(i12);
                } else if (i11 != 100) {
                    if (i11 == 101 && TextUtils.isEmpty(str4)) {
                        ALog.m46593d(TAG, "handleControlMsg serviceId isEmpty", new Object[0]);
                        byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                        if (byteArrayExtra != null) {
                            iAppReceiver.onData(str3, str5, byteArrayExtra);
                        }
                    }
                } else if (TextUtils.isEmpty(str4)) {
                    iAppReceiver.onSendData(str5, i12);
                }
            } else if (iAppReceiver instanceof IAppReceiverV1) {
                ((IAppReceiverV1) iAppReceiver).onBindApp(i12, null);
            } else {
                iAppReceiver.onBindApp(i12);
            }
        }
        if (i11 == 1 && (iAgooAppReceiver = GlobalClientInfo.mAgooAppReceiver) != null && str2 != null && str2.equals(iAgooAppReceiver.getAppkey())) {
            ALog.m46593d(TAG, "handleControlMsg agoo receiver onBindApp", new Object[0]);
            GlobalClientInfo.mAgooAppReceiver.onBindApp(i12, null);
            return;
        }
        if (iAppReceiver != null || i11 == 104 || i11 == 103) {
            return;
        }
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str4, "1", "appReceiver null return");
        UTMini.getInstance().commitEvent(66001, "MsgToBuss7", "commandId=" + i11, "serviceId=" + str4 + " errorCode=" + i12 + " dataId=" + str5, Integer.valueOf(Constants.SDK_VERSION_CODE));
    }

    private boolean handleRoutingMsg(Context context, final Intent intent, final String str, final String str2) {
        if (context.getPackageName().equals(intent.getPackage())) {
            return false;
        }
        try {
            ALog.m46595e(TAG, "start MsgDistributeService", "receive pkg", context.getPackageName(), "target pkg", intent.getPackage(), "serviceId", str2);
            intent.setClassName(intent.getPackage(), AdapterUtilityImpl.msgService);
            intent.putExtra(KEY_ROUTING_MSG, true);
            intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
            context.startService(intent);
            if (mRoutingDataIds == null) {
                mRoutingDataIds = new HashSet();
            }
            mRoutingDataIds.add(str);
            try {
                ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.data.MsgDistribute.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MsgDistribute.mRoutingDataIds == null || !MsgDistribute.mRoutingDataIds.contains(str)) {
                            return;
                        }
                        ALog.m46595e(MsgDistribute.TAG, "routing msg time out, try election", Constants.KEY_DATA_ID, str, "serviceId", str2);
                        MsgDistribute.mRoutingDataIds.remove(str);
                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", MtopJSBridge.MtopJSParam.TIMEOUT, "pkg:" + intent.getPackage());
                    }
                }, 10L, TimeUnit.SECONDS);
            } catch (Throwable th2) {
                th = th2;
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "", UCCore.EVENT_EXCEPTION, th.toString());
                ALog.m46594e(TAG, "routing msg error, try election", th, "serviceId", str2, Constants.KEY_DATA_ID, str);
                return true;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return true;
    }

    private boolean handleRoutingMsgAck(Context context, Intent intent, String str, String str2) {
        boolean z11;
        boolean booleanExtra = intent.getBooleanExtra(KEY_ROUTING_ACK, false);
        boolean booleanExtra2 = intent.getBooleanExtra(KEY_ROUTING_MSG, false);
        if (booleanExtra) {
            ALog.m46595e(TAG, "recieve routiong ack", Constants.KEY_DATA_ID, str, "serviceId", str2);
            Set<String> set = mRoutingDataIds;
            if (set != null) {
                set.remove(str);
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_MSG_ROUTING_RATE, "");
            z11 = true;
        } else {
            z11 = false;
        }
        if (booleanExtra2) {
            try {
                String stringExtra = intent.getStringExtra(Constants.KEY_PACKAGE_NAME);
                ALog.m46595e(TAG, "send routiong ack", Constants.KEY_DATA_ID, str, "to pkg", stringExtra, "serviceId", str2);
                Intent intent2 = new Intent(Constants.ACTION_COMMAND);
                intent2.putExtra("command", 106);
                intent2.setClassName(stringExtra, AdapterUtilityImpl.channelService);
                intent2.putExtra(KEY_ROUTING_ACK, true);
                intent2.putExtra(Constants.KEY_PACKAGE_NAME, stringExtra);
                intent2.putExtra(Constants.KEY_DATA_ID, str);
                IntentDispatch.dispatchIntent(context, intent, false);
                return z11;
            } catch (Throwable th2) {
                ALog.m46594e(TAG, "send routing ack", th2, "serviceId", str2);
            }
        }
        return z11;
    }

    public boolean checkSpace(int i11, String str, String str2) {
        if (i11 == 100 || GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            return false;
        }
        long usableSpace = UtilityImpl.getUsableSpace();
        if (usableSpace == -1 || usableSpace > 5242880) {
            return false;
        }
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "space low " + usableSpace);
        ALog.m46595e(TAG, "user space low, don't distribute", "size", Long.valueOf(usableSpace), "serviceId", str);
        return true;
    }

    public String getChannelService(Context context) {
        return AdapterUtilityImpl.channelService;
    }

    public String getMsgDistributeService(Context context) {
        return AdapterUtilityImpl.msgService;
    }

    public void handBroadCastMsg(Context context, Map<String, IAppReceiver> map, Intent intent, int i11, int i12) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.m46596i(TAG, "handBroadCastMsg", "command", Integer.valueOf(i11));
        HashMap map2 = new HashMap();
        if (map != null) {
            Iterator<Map.Entry<String, IAppReceiver>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map<String, String> allServices = it.next().getValue().getAllServices();
                if (allServices != null) {
                    map2.putAll(allServices);
                }
            }
        }
        if (i11 != 103) {
            if (i11 != 104) {
                ALog.m46599w(TAG, "handBroadCastMsg not handled command", new Object[0]);
                return;
            }
            for (String str : map2.keySet()) {
                String service = (String) map2.get(str);
                if (TextUtils.isEmpty(service)) {
                    service = GlobalClientInfo.getInstance(context).getService(str);
                }
                if (!TextUtils.isEmpty(service)) {
                    intent.setClassName(context, service);
                    IntentDispatch.dispatchIntent(context, intent, true);
                }
            }
            return;
        }
        for (String str2 : map2.keySet()) {
            if ("accs".equals(str2) || "windvane".equals(str2) || "motu-remote".equals(str2)) {
                String service2 = (String) map2.get(str2);
                if (TextUtils.isEmpty(service2)) {
                    service2 = GlobalClientInfo.getInstance(context).getService(str2);
                }
                if (!TextUtils.isEmpty(service2)) {
                    intent.setClassName(context, service2);
                    IntentDispatch.dispatchIntent(context, intent, true);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
        String stringExtra = intent.getStringExtra(Constants.KEY_HOST);
        String stringExtra2 = intent.getStringExtra(Constants.KEY_ERROR_DETAIL);
        boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
        boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
        if (TextUtils.isEmpty(stringExtra)) {
            connectInfo = null;
        } else {
            connectInfo = booleanExtra ? new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3) : new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, i12, stringExtra2);
            connectInfo.connected = booleanExtra;
        }
        if (connectInfo == null) {
            ALog.m46595e(TAG, "handBroadCastMsg connect info null, host empty", new Object[0]);
            return;
        }
        ALog.m46593d(TAG, "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
        Intent intent2 = new Intent(Constants.ACTION_CONNECT_INFO);
        intent2.setPackage(context.getPackageName());
        intent2.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
        context.sendBroadcast(intent2);
    }

    public void handleBusinessMsg(Context context, IAppReceiver iAppReceiver, Intent intent, String str, String str2, int i11, int i12) {
        ALog.m46596i(TAG, "handleBusinessMsg start", Constants.KEY_DATA_ID, str2, "serviceId", str, "command", Integer.valueOf(i11));
        String service = iAppReceiver != null ? iAppReceiver.getService(str) : null;
        if (TextUtils.isEmpty(service)) {
            service = GlobalClientInfo.getInstance(context).getService(str);
        }
        if (TextUtils.isEmpty(service)) {
            AccsAbstractDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
            if (listener != null) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.m46593d(TAG, "handleBusinessMsg getListener not null", new Object[0]);
                }
                AccsAbstractDataListener.onReceiveData(context, intent, listener);
            } else {
                ALog.m46595e(TAG, "handleBusinessMsg getListener also null", new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "service is null");
            }
        } else {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(TAG, "handleBusinessMsg to start service", "className", service);
            }
            intent.setClassName(context, service);
            IntentDispatch.dispatchIntent(context, intent, true);
        }
        UTMini.getInstance().commitEvent(66001, "MsgToBuss", "commandId=" + i11, "serviceId=" + str + " errorCode=" + i12 + " dataId=" + str2, Integer.valueOf(Constants.SDK_VERSION_CODE));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("2commandId=");
        sb2.append(i11);
        sb2.append("serviceId=");
        sb2.append(str);
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
    }

    public boolean handleMsgInChannelProcess(Context context, String str, String str2, Intent intent, IAppReceiver iAppReceiver) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String service = iAppReceiver != null ? iAppReceiver.getService(str) : null;
                if (TextUtils.isEmpty(service)) {
                    service = GlobalClientInfo.getInstance(context).getService(str);
                }
                if (TextUtils.isEmpty(service) && !UtilityImpl.isMainProcess(context)) {
                    if ("accs".equals(str)) {
                        ALog.m46595e(TAG, "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
                    } else {
                        ALog.m46596i(TAG, "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
                    }
                    intent.setClassName(intent.getPackage(), getMsgDistributeService(context));
                    IntentDispatch.dispatchIntent(context, intent, false);
                    return true;
                }
            }
            return false;
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "handleMsgInChannelProcess", th2, new Object[0]);
            return false;
        }
    }
}
