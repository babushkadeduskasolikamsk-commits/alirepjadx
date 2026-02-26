package com.taobao.accs.internal;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.eudemon.EudemonManager;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.p119ut.statistics.MonitorStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.LoadSoFailUtil;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.util.Iterator;
import java.util.Map;
import org.android.agoo.common.Config;
import org.android.agoo.service.IMessageService;
import org.json.JSONArray;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes5.dex */
public class ServiceImpl extends ElectionServiceImpl {
    private static final String TAG = "ServiceImpl";

    /* renamed from: a */
    public static final /* synthetic */ int f38530a = 0;
    private static EudemonManager eudemonManager;
    private Service mBaseService;
    private Context mContext;
    private String mLastNetWorkType;
    private final IMessageService.Stub messageServiceBinder;
    private Messenger messenger;
    private long startTime;

    public ServiceImpl(Service service) {
        super(service);
        this.mBaseService = null;
        this.mLastNetWorkType = "unknown";
        this.messenger = new Messenger(new Handler() { // from class: com.taobao.accs.internal.ServiceImpl.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message != null) {
                    ALog.m46596i(ServiceImpl.TAG, "handleMessage on receive msg", "msg", message.toString());
                    Intent intent = (Intent) message.getData().getParcelable("intent");
                    if (intent != null) {
                        ALog.m46596i(ServiceImpl.TAG, "handleMessage get intent success", "intent", intent.toString());
                        if (ServiceImpl.this.mBaseService != null) {
                            ServiceImpl.this.mBaseService.onStartCommand(intent, 0, 0);
                        } else {
                            ALog.m46595e(ServiceImpl.TAG, "handleMessage mBaseService null", new Object[0]);
                        }
                    }
                }
            }
        });
        this.messageServiceBinder = new IMessageService.Stub() { // from class: com.taobao.accs.internal.ServiceImpl.4
            @Override // org.android.agoo.service.IMessageService
            public boolean ping() throws RemoteException {
                return true;
            }

            @Override // org.android.agoo.service.IMessageService
            public void probe() throws RemoteException {
                ALog.m46593d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao begin......messageServiceBinder [probe]", new Object[0]);
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.ServiceImpl.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (ServiceImpl.this.mContext == null || !UtilityImpl.getServiceEnabled(ServiceImpl.this.mContext)) {
                                Process.killProcess(Process.myPid());
                            } else {
                                Intent intent = new Intent();
                                intent.setAction("org.agoo.android.intent.action.PING_V4");
                                intent.setClassName(ServiceImpl.this.mContext.getPackageName(), AdapterUtilityImpl.channelService);
                                ServiceImpl.this.mContext.startService(intent);
                                UTMini.getInstance().commitEvent(66001, "probeServiceEnabled", UtilityImpl.getDeviceId(ServiceImpl.this.mContext));
                                ALog.m46593d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao........mContext.startService(intent) [probe][successfully]", new Object[0]);
                            }
                            ALog.m46593d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao........messageServiceBinder [probe][end]", new Object[0]);
                        } catch (Throwable th2) {
                            ALog.m46593d(ServiceImpl.TAG, "ReceiverImpl probeTaoBao error........e=" + th2, new Object[0]);
                        }
                    }
                });
            }
        };
        this.mBaseService = service;
        this.mContext = service.getApplicationContext();
    }

    private String getVersion(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "null";
            }
            String str2 = this.mContext.getPackageManager().getPackageInfo(str, 0).versionName;
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(TAG, "getVersion###版本号为 : " + str2, new Object[0]);
            }
            return str2;
        } catch (Throwable unused) {
            return "null";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAction(Intent intent, String str) {
        ALog.m46593d(TAG, "handleAction", "action", str);
        try {
            if (!TextUtils.isEmpty(str) && "org.agoo.android.intent.action.PING_V4".equals(str)) {
                String stringExtra = intent.getStringExtra("source");
                ALog.m46596i(TAG, "org.agoo.android.intent.action.PING_V4,start channel by brothers", "serviceStart", Integer.valueOf(AdapterGlobalClientInfo.mStartServiceTimes.intValue()), "source" + stringExtra);
                AppMonitorAdapter.commitCount("accs", "startChannel", stringExtra, 0.0d);
                if (AdapterGlobalClientInfo.isFirstStartProc()) {
                    AppMonitorAdapter.commitCount("accs", "createChannel", stringExtra, 0.0d);
                }
            }
            tryConnect();
            if (TextUtils.equals(str, "android.intent.action.PACKAGE_REMOVED")) {
                return;
            }
            if (!TextUtils.equals(str, "android.net.conn.CONNECTIVITY_CHANGE")) {
                if (TextUtils.equals(str, "android.intent.action.BOOT_COMPLETED")) {
                    pingOnAllConns(true, false);
                    return;
                }
                if (TextUtils.equals(str, "android.intent.action.USER_PRESENT")) {
                    ALog.m46593d(TAG, "action android.intent.action.USER_PRESENT", new Object[0]);
                    pingOnAllConns(true, false);
                    return;
                } else if (str.equals(Constants.ACTION_COMMAND)) {
                    handleCommand(intent);
                    return;
                } else {
                    if (str.equals(Constants.ACTION_START_FROM_AGOO)) {
                        ALog.m46596i(TAG, "ACTION_START_FROM_AGOO", new Object[0]);
                        return;
                    }
                    return;
                }
            }
            String networkTypeExt = UtilityImpl.getNetworkTypeExt(this.mContext);
            boolean zIsNetworkConnected = UtilityImpl.isNetworkConnected(this.mContext);
            String str2 = "network change:" + this.mLastNetWorkType + " to " + networkTypeExt;
            ALog.m46596i(TAG, str2, new Object[0]);
            if (zIsNetworkConnected) {
                this.mLastNetWorkType = networkTypeExt;
                notifyNetChangeOnAllConns(str2);
                pingOnAllConns(true, false);
                UTMini.getInstance().commitEvent(66001, "CONNECTIVITY_CHANGE", networkTypeExt, UtilityImpl.getProxy(), "0");
            }
            if (networkTypeExt.equals("unknown")) {
                notifyNetChangeOnAllConns(str2);
                this.mLastNetWorkType = networkTypeExt;
            }
        } catch (Throwable th2) {
            ALog.m46594e(TAG, "handleAction", th2, new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handleCommand(android.content.Intent r23) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.internal.ServiceImpl.handleCommand(android.content.Intent):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        ALog.m46593d(TAG, "init start", new Object[0]);
        GlobalClientInfo.getInstance(this.mContext);
        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
        this.startTime = System.currentTimeMillis();
        this.mLastNetWorkType = UtilityImpl.getNetworkTypeExt(this.mContext);
        if (Config.isEnableDaemonServer(this.mContext)) {
            EudemonManager.checkAndRenewPidFile(this.mContext);
            EudemonManager eudemonManager2 = EudemonManager.getInstance(this.mContext, 600, false);
            eudemonManager = eudemonManager2;
            if (eudemonManager2 != null) {
                eudemonManager2.start();
            }
        }
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, UCCore.LEGACY_EVENT_INIT, Constants.KEY_SDK_VERSION, Integer.valueOf(Constants.SDK_VERSION_CODE), "procStart", Integer.valueOf(AdapterGlobalClientInfo.mStartServiceTimes.intValue()));
        }
        initUt();
        onPingIpp(this.mContext);
        UTMini.getInstance().commitEvent(66001, "START", UtilityImpl.getProxy(), "PROXY");
        long serviceAliveTime = UtilityImpl.getServiceAliveTime(this.mContext);
        ALog.m46593d(TAG, "getServiceAliveTime", "aliveTime", Long.valueOf(serviceAliveTime));
        if (serviceAliveTime > 20000) {
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_SERVICE_ALIVE, "", serviceAliveTime / 1000);
        }
        UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_START, System.currentTimeMillis());
        UTMini.getInstance().commitEvent(66001, "NOTIFY", UtilityImpl.isNotificationEnabled(this.mContext));
    }

    private void initUt() {
    }

    private void notifyNetChangeOnAllConns(String str) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().notifyNetWorkChange(str);
        }
    }

    private final void onPingIpp(Context context) {
        try {
            String pullupInfo = OrangeAdapter.getPullupInfo();
            if (!TextUtils.isEmpty(pullupInfo)) {
                ALog.m46596i(TAG, "start pull up", new Object[0]);
                JSONArray jSONArray = new JSONArray(pullupInfo);
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i11).getJSONObject("app" + i11);
                        String string = jSONObject.getString("action");
                        String string2 = jSONObject.getString("pack");
                        String string3 = jSONObject.getString("service");
                        boolean z11 = jSONObject.getBoolean("enabled") && ((double) jSONObject.getInt("probability")) >= Math.random() * 100.0d;
                        ALog.m46596i(TAG, "pull up", "action", string, "pack", string2, "service", string3, "need pull", Boolean.valueOf(z11));
                        if (z11 && UtilityImpl.packageExist(context, string2)) {
                            Intent intent = new Intent();
                            intent.setAction(string);
                            intent.setClassName(string2, string3);
                            intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
                            intent.setPackage(string2);
                            context.startService(intent);
                            try {
                                UTMini.getInstance().commitEvent(66001, "pingApp", AdapterUtilityImpl.getDeviceId(this.mContext), string2);
                            } catch (Throwable th2) {
                                th = th2;
                                try {
                                    ALog.m46594e(TAG, "onPingIpp parse", th, new Object[0]);
                                } catch (Throwable th3) {
                                    th = th3;
                                    ALog.m46594e(TAG, "onPingIpp", th, new Object[0]);
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    private void pingOnAllConns(boolean z11, boolean z12) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            BaseConnection value = it.next().getValue();
            value.ping(z11, z12);
            ALog.m46596i(TAG, "ping connection", "appkey", value.getAppkey());
        }
    }

    private void sendOnAllConnections(com.taobao.accs.data.Message message, boolean z11) {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().send(message, z11);
        }
    }

    private void shouldStopSelf(boolean z11) {
        ALog.m46595e(TAG, "shouldStopSelf, kill:" + z11, new Object[0]);
        Service service = this.mBaseService;
        if (service != null) {
            service.stopSelf();
        }
        if (z11) {
            Process.killProcess(Process.myPid());
        }
    }

    private void shutdownAllConns() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().shutdown();
        }
    }

    private synchronized void tryConnect() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap != null && concurrentHashMap.size() != 0) {
            for (Map.Entry<String, BaseConnection> entry : ElectionServiceImpl.mConnections.entrySet()) {
                BaseConnection value = entry.getValue();
                if (value == null) {
                    ALog.m46595e(TAG, "tryConnect connection null", "appkey", value.getAppkey());
                    return;
                }
                ALog.m46596i(TAG, "tryConnect", "appkey", value.getAppkey(), Constants.KEY_CONFIG_TAG, entry.getKey());
                if (value.isSecurityOff() && TextUtils.isEmpty(value.mConfig.getAppSecret())) {
                    ALog.m46595e(TAG, "tryConnect secret is null", new Object[0]);
                } else {
                    value.start();
                }
            }
            return;
        }
        ALog.m46599w(TAG, "tryConnect no connections", new Object[0]);
    }

    private void updateMonitorInfoOnAllConns() {
        ConcurrentHashMap<String, BaseConnection> concurrentHashMap = ElectionServiceImpl.mConnections;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return;
        }
        Iterator<Map.Entry<String, BaseConnection>> it = ElectionServiceImpl.mConnections.entrySet().iterator();
        while (it.hasNext()) {
            MonitorStatistic monitorStatisticUpdateMonitorInfo = it.next().getValue().updateMonitorInfo();
            if (monitorStatisticUpdateMonitorInfo != null) {
                monitorStatisticUpdateMonitorInfo.startServiceTime = this.startTime;
                monitorStatisticUpdateMonitorInfo.commitUT();
            }
        }
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return this.messenger.getBinder();
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.ServiceImpl.2
            @Override // java.lang.Runnable
            public void run() {
                ServiceImpl.this.init();
            }
        });
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public void onDestroy() {
        super.onDestroy();
        ALog.m46595e(TAG, "Service onDestroy", new Object[0]);
        UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
        this.mBaseService = null;
        this.mContext = null;
        shutdownAllConns();
        Process.killProcess(Process.myPid());
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl
    public int onHostStartCommand(final Intent intent, int i11, int i12) {
        Bundle extras;
        int i13 = 1;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.m46596i(TAG, "onHostStartCommand", "intent", intent);
        }
        try {
            if (ALog.isPrintLog(ALog.Level.D) && intent != null && (extras = intent.getExtras()) != null) {
                for (String str : extras.keySet()) {
                    ALog.m46593d(TAG, "onHostStartCommand", ExperimentGroupDO.COLUMN_KEY, str, " value", extras.get(str));
                }
            }
            int soFailTimes = LoadSoFailUtil.getSoFailTimes();
            if (soFailTimes > 3) {
                try {
                    ALog.m46595e(TAG, "onHostStartCommand load SO fail 4 times, don't auto restart", new Object[0]);
                    AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_SOFAIL, UtilityImpl.int2String(soFailTimes), 0.0d);
                    i13 = 2;
                } catch (Throwable th2) {
                    th = th2;
                    i13 = 2;
                    try {
                        ALog.m46594e(TAG, "onHostStartCommand", th, new Object[0]);
                        return i13;
                    } finally {
                        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
                    }
                }
            }
            final String action = intent == null ? null : intent.getAction();
            if (TextUtils.isEmpty(action)) {
                tryConnect();
                pingOnAllConns(false, false);
            } else {
                ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.internal.ServiceImpl.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ServiceImpl.this.handleAction(intent, action);
                    }
                });
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return i13;
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl, com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    @Override // com.taobao.accs.internal.ElectionServiceImpl
    public void onVotedHost() {
        startConnect();
    }

    public void startConnect() {
        ALog.m46596i(TAG, "startConnect", new Object[0]);
        try {
            tryConnect();
            pingOnAllConns(false, false);
        } catch (Throwable th2) {
            ALog.m46595e(TAG, "tryConnect is error,e=" + th2, new Object[0]);
        }
    }
}
