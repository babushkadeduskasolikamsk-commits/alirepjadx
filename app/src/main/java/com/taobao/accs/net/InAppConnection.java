package com.taobao.accs.net;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3021h;
import anet.channel.C3024k;
import anet.channel.InterfaceC3011d;
import anet.channel.InterfaceC3019f;
import anet.channel.InterfaceC3020g;
import anet.channel.SessionCenter;
import anet.channel.session.TnetSpdySession;
import anet.channel.statist.RequestStatistic;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.p119ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p119ut.statistics.MonitorStatistic;
import com.taobao.accs.p119ut.statistics.ReceiveMsgStat;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.mtop.wvplugin.ANetBridge;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.spdy.SpdyErrorException;
import p033b5.C3288a;
import p383l5.C18868c;

/* loaded from: classes.dex */
public class InAppConnection extends BaseConnection implements InterfaceC3011d {
    private static final int CONN_TIMEOUT = 60000;
    private static final int RESEND_DELAY = 2000;
    private static final String TAG = "InAppConn_";
    private boolean mRunning;
    private Set<String> mSessionRegistered;
    private Runnable mTryStartServiceRunable;
    private ScheduledFuture<?> startServiceTaskFuture;

    public static class Auth implements InterfaceC3019f {
        private String TAG;
        private String authUrl;
        private BaseConnection connection;
        private int connectionType;

        public Auth(BaseConnection baseConnection, String str) {
            this.TAG = baseConnection.getTag();
            this.authUrl = baseConnection.buildAuthUrl("https://" + str + "/accs/");
            this.connectionType = baseConnection.mConnectionType;
            this.connection = baseConnection;
        }

        @Override // anet.channel.InterfaceC3019f
        public void auth(AbstractC3021h abstractC3021h, final InterfaceC3019f.a aVar) {
            ALog.m46595e(this.TAG, BaseMonitor.ALARM_POINT_AUTH, "URL", this.authUrl);
            abstractC3021h.request(new C18868c.b().m60673X(this.authUrl).m60658I(), new InterfaceC3020g() { // from class: com.taobao.accs.net.InAppConnection.Auth.1
                @Override // anet.channel.InterfaceC3020g
                public void onFinish(int i11, String str, RequestStatistic requestStatistic) {
                    if (i11 < 0) {
                        ALog.m46595e(Auth.this.TAG, "auth onFinish", "statusCode", Integer.valueOf(i11));
                        aVar.mo14208a(i11, "onFinish auth fail");
                    }
                }

                @Override // anet.channel.InterfaceC3020g
                public void onResponseCode(int i11, Map<String, List<String>> map) {
                    ALog.m46595e(Auth.this.TAG, BaseMonitor.ALARM_POINT_AUTH, "httpStatusCode", Integer.valueOf(i11));
                    if (i11 == 200) {
                        aVar.onAuthSuccess();
                    } else {
                        aVar.mo14208a(i11, "auth fail");
                    }
                    Map<String, String> header = UtilityImpl.getHeader(map);
                    ALog.m46593d(Auth.this.TAG, BaseMonitor.ALARM_POINT_AUTH, ANetBridge.KEY_HEADER, header);
                    String str = header.get("x-at");
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    Auth.this.connection.mConnToken = str;
                }

                @Override // anet.channel.InterfaceC3020g
                public void onDataReceive(C3288a c3288a, boolean z11) {
                }
            });
        }
    }

    public InAppConnection(Context context, int i11, String str) throws SpdyErrorException, UnsatisfiedLinkError {
        super(context, i11, str);
        this.mRunning = true;
        this.startServiceTaskFuture = null;
        this.mTryStartServiceRunable = new Runnable() { // from class: com.taobao.accs.net.InAppConnection.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    InAppConnection inAppConnection = InAppConnection.this;
                    if (inAppConnection.mContext == null || TextUtils.isEmpty(inAppConnection.getAppkey())) {
                        return;
                    }
                    ALog.m46596i(InAppConnection.this.getTag(), "mTryStartServiceRunable bindapp", new Object[0]);
                    InAppConnection inAppConnection2 = InAppConnection.this;
                    inAppConnection2.startChannelService(inAppConnection2.mContext);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        };
        this.mSessionRegistered = Collections.synchronizedSet(new HashSet());
        if (!OrangeAdapter.isTnetLogOff(true)) {
            String tnetLogFilePath = UtilityImpl.getTnetLogFilePath(this.mContext, "inapp");
            ALog.m46593d(getTag(), "config tnet log path:" + tnetLogFilePath, new Object[0]);
            if (!TextUtils.isEmpty(tnetLogFilePath)) {
                AbstractC3021h.configTnetALog(context, tnetLogFilePath, UtilityImpl.TNET_FILE_SIZE, 5);
            }
        }
        this.startServiceTaskFuture = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mTryStartServiceRunable, 120000L, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean cancel(String str) {
        if (str == null) {
            return false;
        }
        ScheduledFuture<?> scheduledFuture = this.mMessageHandler.reqTasks.get(str);
        boolean zCancel = scheduledFuture != null ? scheduledFuture.cancel(false) : false;
        if (zCancel) {
            ALog.m46595e(getTag(), "cancel", "customDataId", str);
        }
        return zCancel;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void close() {
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getChannelState() {
        return 1;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getTag() {
        return TAG + this.mConfigTag;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void initAwcn(Context context) {
        boolean z11;
        try {
            if (this.mAwcnInited) {
                return;
            }
            super.initAwcn(context);
            String inappHost = this.mConfig.getInappHost();
            if (isKeepAlive() && this.mConfig.isKeepalive()) {
                z11 = true;
            } else {
                ALog.m46593d(getTag(), "initAwcn close keepalive", new Object[0]);
                z11 = false;
            }
            registerSessionInfo(SessionCenter.getInstance(this.mConfig.getAppKey()), inappHost, z11);
            this.mAwcnInited = true;
            ALog.m46596i(getTag(), "initAwcn success!", new Object[0]);
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "initAwcn", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isAlive() {
        return this.mRunning;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void notifyNetWorkChange(String str) {
        this.mTimeoutMsgNum = 0;
    }

    @Override // anet.channel.InterfaceC3011d
    public void onDataReceive(final TnetSpdySession tnetSpdySession, final byte[] bArr, int i11, final int i12) {
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.2
            @Override // java.lang.Runnable
            public void run() {
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.m46596i(InAppConnection.this.getTag(), "onDataReceive", "type", Integer.valueOf(i12));
                }
                if (i12 != 200) {
                    ALog.m46595e(InAppConnection.this.getTag(), "drop frame len:" + bArr.length + " frameType" + i12, new Object[0]);
                    return;
                }
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    InAppConnection.this.mMessageHandler.onMessage(bArr, tnetSpdySession.getHost());
                    ReceiveMsgStat receiveMsgStat = InAppConnection.this.mMessageHandler.getReceiveMsgStat();
                    if (receiveMsgStat != null) {
                        receiveMsgStat.receiveDate = String.valueOf(jCurrentTimeMillis);
                        receiveMsgStat.messageType = InAppConnection.this.mConnectionType == 0 ? "service" : "inapp";
                        receiveMsgStat.commitUT();
                    }
                } catch (Throwable th2) {
                    ALog.m46594e(InAppConnection.this.getTag(), "onDataReceive ", th2, new Object[0]);
                    UTMini.getInstance().commitEvent(66001, "DATA_RECEIVE", UtilityImpl.getStackMsg(th2));
                }
            }
        });
    }

    @Override // anet.channel.InterfaceC3011d
    public void onException(final int i11, final int i12, final boolean z11, String str) {
        ALog.m46595e(getTag(), "errorId:" + i12 + "detail:" + str + " dataId:" + i11 + " needRetry:" + z11, new Object[0]);
        ThreadPoolExecutorFactory.getScheduledExecutor().execute(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.3
            @Override // java.lang.Runnable
            public void run() {
                Message messageRemoveUnhandledMessage;
                int i13 = i11;
                if (i13 > 0 && (messageRemoveUnhandledMessage = InAppConnection.this.mMessageHandler.removeUnhandledMessage(UtilityImpl.int2String(i13))) != null) {
                    if (z11) {
                        if (!InAppConnection.this.reSend(messageRemoveUnhandledMessage, 2000)) {
                            InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i12);
                        }
                        if (messageRemoveUnhandledMessage.getNetPermanceMonitor() != null) {
                            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_tnet", 0.0d);
                        }
                    } else {
                        InAppConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, i12);
                    }
                }
                int i14 = i11;
                if (i14 >= 0 || !z11) {
                    return;
                }
                InAppConnection.this.reSendAck(i14);
            }
        });
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void onTimeOut(String str, String str2) {
        AbstractC3021h abstractC3021h;
        try {
            Message unhandledMessage = this.mMessageHandler.getUnhandledMessage(str);
            if (unhandledMessage == null || unhandledMessage.host == null || (abstractC3021h = SessionCenter.getInstance(this.mConfig.getAppKey()).get(unhandledMessage.host.toString(), 0L)) == null) {
                return;
            }
            abstractC3021h.checkAvailable();
        } catch (Exception e11) {
            ALog.m46594e(getTag(), "onTimeOut", e11, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void ping(boolean z11, boolean z12) {
    }

    public void registerSessionInfo(SessionCenter sessionCenter, String str, boolean z11) {
        if (this.mSessionRegistered.contains(str)) {
            return;
        }
        sessionCenter.registerSessionInfo(C3024k.m14218a(str, z11, true, new Auth(this, str), null, this));
        sessionCenter.registerPublicKey(str, this.mConfig.getInappPubKey());
        this.mSessionRegistered.add(str);
        ALog.m46596i(getTag(), "registerSessionInfo", Constants.KEY_HOST, str);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void sendMessage(final Message message, boolean z11) {
        if (!this.mRunning || message == null) {
            ALog.m46595e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
            return;
        }
        try {
            if (ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size() > 1000) {
                throw new RejectedExecutionException("accs");
            }
            ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getSendScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.InAppConnection.1
                /* JADX WARN: Removed duplicated region for block: B:105:0x031a  */
                /* JADX WARN: Removed duplicated region for block: B:106:0x033c  */
                /* JADX WARN: Removed duplicated region for block: B:79:0x0241  */
                /* JADX WARN: Removed duplicated region for block: B:94:0x028d  */
                /* JADX WARN: Removed duplicated region for block: B:96:0x02b2  */
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        Method dump skipped, instructions count: 955
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.net.InAppConnection.RunnableC128031.run():void");
                }
            }, message.delyTime, TimeUnit.MILLISECONDS);
            if (message.getType() == 1 && message.cunstomDataId != null) {
                if (message.isControlFrame() && cancel(message.cunstomDataId)) {
                    this.mMessageHandler.cancelControlMessage(message);
                }
                this.mMessageHandler.reqTasks.put(message.cunstomDataId, scheduledFutureSchedule);
            }
            NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
            if (netPermanceMonitor != null) {
                netPermanceMonitor.setDeviceId(UtilityImpl.getDeviceId(this.mContext));
                netPermanceMonitor.setConnType(this.mConnectionType);
                netPermanceMonitor.onEnterQueueData();
            }
        } catch (RejectedExecutionException unused) {
            this.mMessageHandler.onResult(message, ErrorCode.MESSAGE_QUEUE_FULL);
            ALog.m46595e(getTag(), "send queue full count:" + ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size(), new Object[0]);
        } catch (Throwable th2) {
            this.mMessageHandler.onResult(message, -8);
            ALog.m46594e(getTag(), "send error", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void shutdown() {
        ALog.m46595e(getTag(), "shut down", new Object[0]);
        this.mRunning = false;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public synchronized void start() {
        ALog.m46593d(getTag(), "start", new Object[0]);
        this.mRunning = true;
        initAwcn(this.mContext);
    }

    public void updateConfig(AccsClientConfig accsClientConfig) {
        if (accsClientConfig == null) {
            ALog.m46596i(getTag(), "updateConfig null", new Object[0]);
            return;
        }
        AccsClientConfig accsClientConfig2 = this.mConfig;
        if (accsClientConfig2 != null && accsClientConfig.equals(accsClientConfig2)) {
            ALog.m46599w(getTag(), "updateConfig not any changed", new Object[0]);
            return;
        }
        try {
            boolean z11 = true;
            ALog.m46599w(getTag(), "updateConfig", "old", this.mConfig, "new", accsClientConfig);
            String inappHost = this.mConfig.getInappHost();
            String inappHost2 = accsClientConfig.getInappHost();
            SessionCenter sessionCenter = SessionCenter.getInstance(this.mConfig.getAppKey());
            if (sessionCenter != null) {
                sessionCenter.unregisterSessionInfo(inappHost);
                ALog.m46599w(getTag(), "updateConfig unregisterSessionInfo", Constants.KEY_HOST, inappHost);
            }
            if (this.mSessionRegistered.contains(inappHost)) {
                this.mSessionRegistered.remove(inappHost);
                ALog.m46599w(getTag(), "updateConfig removeSessionRegistered", "oldHost", inappHost);
            }
            this.mConfig = accsClientConfig;
            this.mAppkey = accsClientConfig.getAppKey();
            this.mConfigTag = this.mConfig.getTag();
            if (!isKeepAlive() || !this.mConfig.isKeepalive()) {
                ALog.m46596i(getTag(), "updateConfig close keepalive", new Object[0]);
                z11 = false;
            }
            registerSessionInfo(sessionCenter, inappHost2, z11);
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "updateConfig", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public MonitorStatistic updateMonitorInfo() {
        return null;
    }
}
