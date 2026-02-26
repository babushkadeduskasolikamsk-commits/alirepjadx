package com.taobao.accs.net;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.strategy.InterfaceC3046b;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MessageHandler;
import com.taobao.accs.p119ut.monitor.SessionMonitor;
import com.taobao.accs.p119ut.statistics.MonitorStatistic;
import com.taobao.accs.p119ut.statistics.ReceiveMsgStat;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.LoadSoFailUtil;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import com.taobao.mtop.wvplugin.ANetBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URL;
import java.net.URLEncoder;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.UByte;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.Spdycb;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import p009a5.AbstractC0115a;

/* loaded from: classes5.dex */
public class SpdyConnection extends BaseConnection implements Spdycb, SessionCb {
    private static final int ACCS_CONN_TIMEOUT = 120000;
    private static final int CONN_TIMEOUT = 40000;
    private static final int DEFAULT_RETRY_TIME = 5000;
    private static final String HTTP_STATUS = ":status";
    private static final int MAX_RETRY_TIMES = 4;
    protected static final int MAX_TIMEOUT_DATA = 3;
    private static final int REQ_TIMEOUT = 80000;
    private static final String TAG = "SilenceConn_";
    private static final long nanoToMs = 1000000;
    private long lastPingTime;
    private long lastPingTimeNano;
    private SpdyAgent mAgent;
    private boolean mCanUserProxy;
    private Object mConnLock;
    private long mConnStartTime;
    private long mConnStartTimeNano;
    protected ScheduledFuture<?> mConnTimoutFuture;
    private String mFinalUrl;
    private HttpDnsProvider mHttpDnsProvider;
    protected String mIp;
    private boolean mLastConnectFail;
    private LinkedList<Message> mMessageList;
    private MonitorStatistic mMonitorInfo;
    protected int mPort;
    private String mProxy;
    protected String mProxyIp;
    protected int mProxyPort;
    private boolean mRunning;
    private SpdySession mSession;
    private String mSessionId;
    private SessionMonitor mStatistic;
    private int mStatus;
    private NetworkThread mThread;
    private String mUrl;
    private int sessionConnectInterval;
    private String testUrl;

    public class NetworkThread extends Thread {
        private final String TAG;
        public int failTimes;
        long lastConnectTime;

        public NetworkThread(String str) {
            super(str);
            this.TAG = getName();
            this.failTimes = 0;
        }

        private void tryConnect(boolean z11) throws InterruptedException {
            if (SpdyConnection.this.mStatus == 1) {
                if (SpdyConnection.this.mStatus != 1 || System.currentTimeMillis() - this.lastConnectTime <= 5000) {
                    return;
                }
                this.failTimes = 0;
                return;
            }
            ALog.m46593d(SpdyConnection.this.getTag(), "tryConnect", "force", Boolean.valueOf(z11));
            if (!UtilityImpl.isNetworkConnected(SpdyConnection.this.mContext)) {
                ALog.m46595e(this.TAG, "Network not available", new Object[0]);
                return;
            }
            if (z11) {
                this.failTimes = 0;
            }
            ALog.m46596i(this.TAG, "tryConnect", "force", Boolean.valueOf(z11), "failTimes", Integer.valueOf(this.failTimes));
            if (SpdyConnection.this.mStatus != 1 && this.failTimes >= 4) {
                SpdyConnection.this.mCanUserProxy = true;
                ALog.m46595e(this.TAG, "tryConnect fail", "maxTimes", 4);
                return;
            }
            if (SpdyConnection.this.mStatus != 1) {
                if (SpdyConnection.this.mConnectionType == 1 && this.failTimes == 0) {
                    ALog.m46596i(this.TAG, "tryConnect in app, no sleep", new Object[0]);
                } else {
                    ALog.m46596i(this.TAG, "tryConnect, need sleep", new Object[0]);
                    try {
                        Thread.sleep(5000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                SpdyConnection.this.mProxy = "";
                if (this.failTimes == 3) {
                    SpdyConnection.this.mHttpDnsProvider.forceUpdateStrategy(SpdyConnection.this.getChannelHost());
                }
                SpdyConnection.this.connect(null);
                SpdyConnection.this.mStatistic.setRetryTimes(this.failTimes);
                if (SpdyConnection.this.mStatus == 1) {
                    this.lastConnectTime = System.currentTimeMillis();
                    return;
                }
                this.failTimes++;
                ALog.m46595e(this.TAG, "try connect fail, ready for reconnect", new Object[0]);
                tryConnect(false);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0065 A[Catch: all -> 0x0046, TryCatch #5 {, blocks: (B:7:0x0027, B:9:0x0033, B:17:0x0050, B:19:0x0065, B:21:0x0077, B:23:0x007f, B:14:0x004a, B:15:0x004d), top: B:212:0x0027, inners: #10 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1281
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.taobao.accs.net.SpdyConnection.NetworkThread.run():void");
        }
    }

    public SpdyConnection(Context context, int i11, String str) {
        super(context, i11, str);
        this.mStatus = 3;
        this.mMessageList = new LinkedList<>();
        this.mRunning = true;
        this.mAgent = null;
        this.mSession = null;
        this.mConnLock = new Object();
        this.sessionConnectInterval = -1;
        this.testUrl = null;
        this.mCanUserProxy = false;
        this.mProxy = "";
        this.mLastConnectFail = false;
        this.mHttpDnsProvider = new HttpDnsProvider(getChannelHost());
        initClient();
    }

    private void auth() {
        if (this.mSession == null) {
            notifyStatus(3);
            return;
        }
        try {
            String strEncode = URLEncoder.encode(UtilityImpl.getDeviceId(this.mContext));
            String appsign = UtilityImpl.getAppsign(this.mContext, getAppkey(), this.mConfig.getAppSecret(), UtilityImpl.getDeviceId(this.mContext), this.mConfigTag);
            String strBuildAuthUrl = buildAuthUrl(this.mUrl);
            ALog.m46595e(getTag(), BaseMonitor.ALARM_POINT_AUTH, "url", strBuildAuthUrl);
            this.mFinalUrl = strBuildAuthUrl;
            if (!checkParam(strEncode, getAppkey(), appsign)) {
                ALog.m46595e(getTag(), "auth param error!", new Object[0]);
                onAuthFail(-6);
            } else {
                new URL(strBuildAuthUrl);
                SpdyRequest spdyRequest = new SpdyRequest(new URL(strBuildAuthUrl), "GET", RequestPriority.DEFAULT_PRIORITY, 80000, 40000);
                spdyRequest.setDomain(getChannelHost());
                this.mSession.submitRequest(spdyRequest, new SpdyDataProvider((byte[]) null), getChannelHost(), this);
            }
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "auth exception ", th2, new Object[0]);
            onAuthFail(-7);
        }
    }

    private boolean checkParam(String str, String str2, String str3) {
        int i11 = 1;
        if (Utils.getMode(this.mContext) == 2 || (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3))) {
            return true;
        }
        notifyStatus(3);
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                i11 = 2;
            } else if (TextUtils.isEmpty(str3)) {
                i11 = 3;
            }
        }
        this.mStatistic.setFailReason(i11);
        this.mStatistic.onConnectStop();
        String str4 = this.mConnectionType == 0 ? "service" : "inapp";
        NetworkThread networkThread = this.mThread;
        int i12 = networkThread != null ? networkThread.failTimes : 0;
        UTMini.getInstance().commitEvent(66001, "DISCONNECT " + str4, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_CONNECT, "retrytimes:" + i12, i11 + "", "");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRepeatControlCommand(Message message) {
        if (message.command == null || this.mMessageList.size() == 0) {
            return;
        }
        for (int size = this.mMessageList.size() - 1; size >= 0; size--) {
            Message message2 = this.mMessageList.get(size);
            if (message2 != null && message2.command != null && message2.getPackageName().equals(message.getPackageName())) {
                switch (message.command.intValue()) {
                    case 1:
                    case 2:
                        if (message2.command.intValue() == 1 || message2.command.intValue() == 2) {
                            this.mMessageList.remove(size);
                            break;
                        }
                        break;
                    case 3:
                    case 4:
                        if (message2.command.intValue() == 3 || message2.command.intValue() == 4) {
                            this.mMessageList.remove(size);
                            break;
                        }
                        break;
                    case 5:
                    case 6:
                        if (message2.command.intValue() == 5 || message2.command.intValue() == 6) {
                            this.mMessageList.remove(size);
                            break;
                        }
                        break;
                }
                ALog.m46593d(getTag(), "clearRepeatControlCommand message:" + message2.command + "/" + message2.getPackageName(), new Object[0]);
            }
        }
        MessageHandler messageHandler = this.mMessageHandler;
        if (messageHandler != null) {
            messageHandler.cancelControlMessage(message);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void connect(String str) {
        char c11;
        SessionInfo sessionInfo;
        int i11 = this.mStatus;
        if (i11 == 2 || i11 == 1) {
            return;
        }
        if (this.mHttpDnsProvider == null) {
            this.mHttpDnsProvider = new HttpDnsProvider(getChannelHost());
        }
        List<InterfaceC3046b> availableStrategy = this.mHttpDnsProvider.getAvailableStrategy(getChannelHost());
        int port = Constants.PORT;
        if (availableStrategy == null || availableStrategy.size() <= 0) {
            c11 = 1;
            if (str != null) {
                this.mIp = str;
            } else {
                this.mIp = getChannelHost();
            }
            if (System.currentTimeMillis() % 2 == 0) {
                port = 80;
            }
            this.mPort = port;
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_DNS, "localdns", 0.0d);
            ALog.m46596i(getTag(), "connect get ip from amdc fail!!", new Object[0]);
        } else {
            for (InterfaceC3046b interfaceC3046b : availableStrategy) {
                if (interfaceC3046b != null) {
                    ALog.m46595e(getTag(), BaseMonitor.ALARM_POINT_CONNECT, "ip", interfaceC3046b.getIp(), "port", Integer.valueOf(interfaceC3046b.getPort()));
                }
            }
            c11 = 1;
            if (this.mLastConnectFail) {
                this.mHttpDnsProvider.updateStrategyPos();
                this.mLastConnectFail = false;
            }
            InterfaceC3046b strategy = this.mHttpDnsProvider.getStrategy();
            this.mIp = strategy == null ? getChannelHost() : strategy.getIp();
            if (strategy != null) {
                port = strategy.getPort();
            }
            this.mPort = port;
            AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_DNS, "httpdns", 0.0d);
            ALog.m46595e(getTag(), "connect from amdc succ", "ip", this.mIp, "port", Integer.valueOf(this.mPort), "originPos", Integer.valueOf(this.mHttpDnsProvider.getStrategyPos()));
        }
        this.mUrl = "https://" + this.mIp + StringUtils.PROCESS_POSTFIX_DELIMITER + this.mPort + "/accs/";
        String tag = getTag();
        String str2 = this.mUrl;
        Object[] objArr = new Object[2];
        objArr[0] = "URL";
        objArr[c11] = str2;
        ALog.m46595e(tag, BaseMonitor.ALARM_POINT_CONNECT, objArr);
        this.mSessionId = String.valueOf(System.currentTimeMillis());
        if (this.mStatistic != null) {
            AbstractC0115a.m388b().mo392c(this.mStatistic);
        }
        SessionMonitor sessionMonitor = new SessionMonitor();
        this.mStatistic = sessionMonitor;
        sessionMonitor.setConnectType(this.mConnectionType == 0 ? "service" : "inapp");
        if (this.mAgent != null) {
            try {
                this.mConnStartTime = System.currentTimeMillis();
                this.mConnStartTimeNano = System.nanoTime();
                this.mProxyIp = UtilityImpl.getProxyHost(this.mContext);
                this.mProxyPort = UtilityImpl.getProxyPort(this.mContext);
                this.lastPingTime = System.currentTimeMillis();
                this.mStatistic.onStartConnect();
                notifyStatus(2);
                synchronized (this.mConnLock) {
                    try {
                        if (TextUtils.isEmpty(this.mProxyIp) || this.mProxyPort < 0 || !this.mCanUserProxy) {
                            ALog.m46595e(getTag(), "connect normal", new Object[0]);
                            sessionInfo = new SessionInfo(this.mIp, this.mPort, getChannelHost() + "_" + this.mAppkey, null, 0, this.mSessionId, this, 4226);
                            this.mProxy = "";
                        } else {
                            String tag2 = getTag();
                            String str3 = this.mProxyIp;
                            Integer numValueOf = Integer.valueOf(this.mProxyPort);
                            Object[] objArr2 = new Object[4];
                            objArr2[0] = "proxy";
                            objArr2[c11] = str3;
                            objArr2[2] = "port";
                            objArr2[3] = numValueOf;
                            ALog.m46595e(tag2, BaseMonitor.ALARM_POINT_CONNECT, objArr2);
                            sessionInfo = new SessionInfo(this.mIp, this.mPort, getChannelHost() + "_" + this.mAppkey, this.mProxyIp, this.mProxyPort, this.mSessionId, this, 4226);
                            this.mProxy = this.mProxyIp + StringUtils.PROCESS_POSTFIX_DELIMITER + this.mProxyPort;
                        }
                        sessionInfo.setPubKeySeqNum(getPublicKeyType());
                        sessionInfo.setConnectionTimeoutMs(40000);
                        this.mSession = this.mAgent.createSession(sessionInfo);
                        this.mStatistic.connection_stop_date = 0L;
                        this.mConnLock.wait();
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    } catch (Exception e12) {
                        e12.printStackTrace();
                        this.mCanUserProxy = false;
                    } finally {
                    }
                }
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
    }

    private int getPublicKeyType() {
        boolean zIsSecurityOff = isSecurityOff();
        if (AccsClientConfig.mEnv == 2) {
            return 0;
        }
        int channelPubKey = this.mConfig.getChannelPubKey();
        if (channelPubKey <= 0) {
            return zIsSecurityOff ? 4 : 3;
        }
        ALog.m46596i(getTag(), "getPublicKeyType use custom pub key", "pubKey", Integer.valueOf(channelPubKey));
        return channelPubKey;
    }

    private void initClient() {
        try {
            SpdyAgent.enableDebug = true;
            this.mAgent = SpdyAgent.getInstance(this.mContext, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
            if (!SpdyAgent.checkLoadSucc()) {
                ALog.m46595e(getTag(), "initClient", new Object[0]);
                LoadSoFailUtil.loadSoFail();
                return;
            }
            LoadSoFailUtil.loadSoSuccess();
            if (!isSecurityOff()) {
                this.mAgent.setAccsSslCallback(new AccsSSLCallback() { // from class: com.taobao.accs.net.SpdyConnection.3
                    @Override // org.android.spdy.AccsSSLCallback
                    public byte[] getSSLPublicKey(int i11, byte[] bArr) {
                        SpdyConnection spdyConnection = SpdyConnection.this;
                        return UtilityImpl.staticBinarySafeDecryptNoB64(spdyConnection.mContext, spdyConnection.mConfigTag, spdyConnection.mAppkey, bArr);
                    }
                });
            }
            if (OrangeAdapter.isTnetLogOff(false)) {
                return;
            }
            String str = this.mConnectionType == 0 ? "service" : "inapp";
            ALog.m46593d(getTag(), "into--[setTnetLogPath]", new Object[0]);
            String tnetLogFilePath = UtilityImpl.getTnetLogFilePath(this.mContext, str);
            ALog.m46593d(getTag(), "config tnet log path:" + tnetLogFilePath, new Object[0]);
            if (TextUtils.isEmpty(tnetLogFilePath)) {
                return;
            }
            this.mAgent.configLogFile(tnetLogFilePath, UtilityImpl.TNET_FILE_SIZE, 5);
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "initClient", th2, new Object[0]);
        }
    }

    private synchronized void notifyStatus(int i11) {
        ALog.m46595e(getTag(), "notifyStatus start", "status", getStatus(i11));
        if (i11 == this.mStatus) {
            ALog.m46596i(getTag(), "ignore notifyStatus", new Object[0]);
            return;
        }
        this.mStatus = i11;
        if (i11 == 1) {
            HeartbeatManager.getInstance(this.mContext).resetLevel();
            setHeartbeat(true);
            ScheduledFuture<?> scheduledFuture = this.mConnTimoutFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            synchronized (this.mConnLock) {
                try {
                    this.mConnLock.notifyAll();
                } catch (Exception unused) {
                }
            }
            synchronized (this.mMessageList) {
                try {
                    this.mMessageList.notifyAll();
                } catch (Exception unused2) {
                }
            }
            ALog.m46596i(getTag(), "notifyStatus end", "status", getStatus(i11));
        }
        if (i11 == 2) {
            ScheduledFuture<?> scheduledFuture2 = this.mConnTimoutFuture;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            final String str = this.mSessionId;
            ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.SpdyConnection.2
                @Override // java.lang.Runnable
                public void run() {
                    String str2 = str;
                    if (str2 != null && str2.equals(SpdyConnection.this.mSessionId) && SpdyConnection.this.mStatus == 2) {
                        SpdyConnection.this.mCanUserProxy = false;
                        SpdyConnection.this.mLastConnectFail = true;
                        SpdyConnection.this.close();
                        SpdyConnection.this.mStatistic.setCloseReason("conn timeout");
                    }
                }
            }, 120000L, TimeUnit.MILLISECONDS);
        } else if (i11 == 3) {
            setHeartbeat(true);
            HeartbeatManager.getInstance(this.mContext).onNetworkFail();
            synchronized (this.mConnLock) {
                try {
                    this.mConnLock.notifyAll();
                } catch (Exception unused3) {
                }
            }
            this.mMessageHandler.onNetworkFail(-10);
            ping(false, true);
        }
        ALog.m46596i(getTag(), "notifyStatus end", "status", getStatus(i11));
    }

    private void onAuthFail(int i11) {
        this.mConnToken = null;
        close();
        NetworkThread networkThread = this.mThread;
        int i12 = networkThread != null ? networkThread.failTimes : 0;
        this.mStatistic.setCloseReason("code not 200 is" + i11);
        this.mLastConnectFail = true;
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "CONNECTED NO 200 " + str, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_AUTH, "", i11 + "", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void setHeartbeat(boolean z11) {
        if (this.mConnectionType == 1) {
            return;
        }
        this.lastPingTime = System.currentTimeMillis();
        this.lastPingTimeNano = System.nanoTime();
        HeartbeatManager.getInstance(this.mContext).set();
    }

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i11) {
        ALog.m46599w(getTag(), "bioPingRecvCallback uniId:" + i11, new Object[0]);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean cancel(String str) {
        boolean z11;
        String str2;
        synchronized (this.mMessageList) {
            try {
                z11 = true;
                int size = this.mMessageList.size() - 1;
                while (true) {
                    if (size >= 0) {
                        Message message = this.mMessageList.get(size);
                        if (message != null && message.getType() == 1 && (str2 = message.cunstomDataId) != null && str2.equals(str)) {
                            this.mMessageList.remove(size);
                            break;
                        }
                        size--;
                    } else {
                        z11 = false;
                        break;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void close() {
        ALog.m46595e(getTag(), " force close!", new Object[0]);
        try {
            this.mSession.closeSession();
            this.mStatistic.setCloseType(1);
        } catch (Exception unused) {
        }
        notifyStatus(3);
    }

    public String getChannelHost() {
        String channelHost = this.mConfig.getChannelHost();
        ALog.m46596i(getTag(), "getChannelHost", Constants.KEY_HOST, channelHost);
        return channelHost == null ? "" : channelHost;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getChannelState() {
        return this.mStatus;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public int getMaxTimeOutData() {
        return 3;
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        return UtilityImpl.SecurityGuardGetSslTicket2(this.mContext, this.mConfigTag, this.mAppkey, spdySession.getDomain());
    }

    @Override // com.taobao.accs.net.BaseConnection
    public String getTag() {
        return TAG + this.mConfigTag;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void initAwcn(Context context) {
        if (this.mAwcnInited) {
            return;
        }
        super.initAwcn(context);
        AbstractC3018e.m14187k(false);
        this.mAwcnInited = true;
        ALog.m46596i(getTag(), "init awcn success!", new Object[0]);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isAlive() {
        return this.mRunning;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public boolean isKeepAlive() {
        return false;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void notifyNetWorkChange(String str) {
        this.mCanUserProxy = false;
        this.mTimeoutMsgNum = 0;
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void onTimeOut(String str, String str2) {
        try {
            notifyStatus(4);
            close();
            this.mStatistic.setCloseReason(str2);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void ping(boolean z11, boolean z12) {
        ALog.m46593d(getTag(), "try ping, force:" + z11, new Object[0]);
        if (this.mConnectionType == 1) {
            ALog.m46593d(getTag(), "INAPP, skip", new Object[0]);
        } else {
            send(Message.BuildPing(z11, (int) (z12 ? Math.random() * 10.0d * 1000.0d : 0.0d)), z11);
        }
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        return UtilityImpl.SecurityGuardPutSslTicket2(this.mContext, this.mConfigTag, this.mAppkey, spdySession.getDomain(), bArr);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void sendMessage(final Message message, final boolean z11) {
        if (!this.mRunning || message == null) {
            ALog.m46595e(getTag(), "not running or msg null! " + this.mRunning, new Object[0]);
            return;
        }
        try {
            if (ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size() > 1000) {
                throw new RejectedExecutionException("accs");
            }
            ScheduledFuture<?> scheduledFutureSchedule = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.SpdyConnection.1
                @Override // java.lang.Runnable
                public void run() {
                    synchronized (SpdyConnection.this.mMessageList) {
                        try {
                            SpdyConnection.this.clearRepeatControlCommand(message);
                            if (SpdyConnection.this.mMessageList.size() == 0) {
                                SpdyConnection.this.mMessageList.add(message);
                            } else {
                                Message message2 = (Message) SpdyConnection.this.mMessageList.getFirst();
                                if (message.getType() == 1 || message.getType() == 0) {
                                    SpdyConnection.this.mMessageList.addLast(message);
                                    if (message2.getType() == 2) {
                                        SpdyConnection.this.mMessageList.removeFirst();
                                    }
                                } else if (message.getType() != 2 || message2.getType() != 2) {
                                    SpdyConnection.this.mMessageList.addLast(message);
                                } else if (!message2.force && message.force) {
                                    SpdyConnection.this.mMessageList.removeFirst();
                                    SpdyConnection.this.mMessageList.addFirst(message);
                                }
                            }
                            if (z11 || SpdyConnection.this.mStatus == 3) {
                                try {
                                    SpdyConnection.this.mMessageList.notifyAll();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }, message.delyTime, TimeUnit.MILLISECONDS);
            if (message.getType() == 1 && message.cunstomDataId != null) {
                if (message.isControlFrame()) {
                    cancel(message.cunstomDataId);
                }
                this.mMessageHandler.reqTasks.put(message.cunstomDataId, scheduledFutureSchedule);
            }
            if (message.getNetPermanceMonitor() != null) {
                message.getNetPermanceMonitor().setDeviceId(UtilityImpl.getDeviceId(this.mContext));
                message.getNetPermanceMonitor().setConnType(this.mConnectionType);
                message.getNetPermanceMonitor().onEnterQueueData();
            }
        } catch (RejectedExecutionException unused) {
            this.mMessageHandler.onResult(message, ErrorCode.MESSAGE_QUEUE_FULL);
            ALog.m46595e(getTag(), "send queue full count:" + ThreadPoolExecutorFactory.getScheduledExecutor().getQueue().size(), new Object[0]);
        } catch (Throwable th2) {
            this.mMessageHandler.onResult(message, -8);
            ALog.m46594e(getTag(), "send error", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void shutdown() {
        super.shutdown();
        this.mRunning = false;
        close();
        SessionMonitor sessionMonitor = this.mStatistic;
        if (sessionMonitor != null) {
            sessionMonitor.setCloseReason("shut down");
        }
        synchronized (this.mMessageList) {
            try {
                this.mMessageList.notifyAll();
            } catch (Exception unused) {
            }
        }
        ALog.m46595e(getTag(), "shut down", new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        reSendAck(i11);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        setHeartbeat(true);
        ALog.m46595e(getTag(), "onFrame", "type", Integer.valueOf(i12), "len", Integer.valueOf(bArr.length));
        if (ALog.isPrintLog(ALog.Level.D) && bArr.length < 512) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str = "";
            for (byte b11 : bArr) {
                str = str + Integer.toHexString(b11 & UByte.MAX_VALUE) + " ";
            }
            ALog.m46593d(getTag(), str + " log time:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
        if (i12 == 200) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.mMessageHandler.onMessage(bArr);
                ReceiveMsgStat receiveMsgStat = this.mMessageHandler.getReceiveMsgStat();
                if (receiveMsgStat != null) {
                    receiveMsgStat.receiveDate = String.valueOf(jCurrentTimeMillis2);
                    receiveMsgStat.messageType = this.mConnectionType == 0 ? "service" : "inapp";
                    receiveMsgStat.commitUT();
                }
            } catch (Throwable th2) {
                ALog.m46594e(getTag(), "onDataReceive ", th2, new Object[0]);
                UTMini.getInstance().commitEvent(66001, "SERVICE_DATA_RECEIVE", UtilityImpl.getStackMsg(th2));
            }
            ALog.m46593d(getTag(), "try handle msg", new Object[0]);
            cancelPingTimeOut();
        } else {
            ALog.m46595e(getTag(), "drop frame", "len", Integer.valueOf(bArr.length));
        }
        ALog.m46593d(getTag(), "spdyCustomControlFrameRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, Object obj) {
        ALog.m46593d(getTag(), "spdyDataChunkRecvCB", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataRecvCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
        ALog.m46593d(getTag(), "spdyDataRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyDataSendCallback(SpdySession spdySession, boolean z11, long j11, int i11, Object obj) {
        ALog.m46593d(getTag(), "spdyDataSendCallback", new Object[0]);
    }

    @Override // org.android.spdy.Spdycb
    public void spdyOnStreamResponse(SpdySession spdySession, long j11, Map<String, List<String>> map, Object obj) throws NumberFormatException {
        this.lastPingTime = System.currentTimeMillis();
        this.lastPingTimeNano = System.nanoTime();
        try {
            Map<String, String> header = UtilityImpl.getHeader(map);
            ALog.m46593d(TAG, "spdyOnStreamResponse", ANetBridge.KEY_HEADER, map);
            int i11 = Integer.parseInt(header.get(HTTP_STATUS));
            ALog.m46595e(getTag(), "spdyOnStreamResponse", "httpStatusCode", Integer.valueOf(i11));
            if (i11 == 200) {
                notifyStatus(1);
                String str = header.get("x-at");
                if (!TextUtils.isEmpty(str)) {
                    this.mConnToken = str;
                }
                SessionMonitor sessionMonitor = this.mStatistic;
                sessionMonitor.auth_time = sessionMonitor.connection_stop_date > 0 ? System.currentTimeMillis() - this.mStatistic.connection_stop_date : 0L;
                String str2 = this.mConnectionType == 0 ? "service" : "inapp";
                UTMini.getInstance().commitEvent(66001, "CONNECTED 200 " + str2, this.mFinalUrl, this.mProxy, Integer.valueOf(Constants.SDK_VERSION_CODE), "0");
                AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_AUTH, "");
            } else {
                onAuthFail(i11);
            }
        } catch (Exception e11) {
            ALog.m46595e(getTag(), e11.toString(), new Object[0]);
            close();
            this.mStatistic.setCloseReason(UCCore.EVENT_EXCEPTION);
        }
        ALog.m46593d(getTag(), "spdyOnStreamResponse", new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        ALog.m46593d(getTag(), "spdyPingRecvCallback uniId:" + j11, new Object[0]);
        if (j11 < 0) {
            return;
        }
        this.mMessageHandler.onRcvPing();
        HeartbeatManager.getInstance(this.mContext).onHeartbeatSucc();
        HeartbeatManager.getInstance(this.mContext).set();
        this.mStatistic.onPingCBReceive();
        if (this.mStatistic.ping_rec_times % 2 == 0) {
            UtilityImpl.setServiceTime(this.mContext, Constants.SP_KEY_SERVICE_END, System.currentTimeMillis());
        }
    }

    @Override // org.android.spdy.Spdycb
    public void spdyRequestRecvCallback(SpdySession spdySession, long j11, Object obj) {
        ALog.m46593d(getTag(), "spdyRequestRecvCallback", new Object[0]);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        ALog.m46595e(getTag(), "spdySessionCloseCallback", "errorCode", Integer.valueOf(i11));
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m46595e(getTag(), "session cleanUp has exception: " + e11, new Object[0]);
            }
        }
        notifyStatus(3);
        this.mStatistic.onCloseConnect();
        if (this.mStatistic.getConCloseDate() > 0 && this.mStatistic.getConStopDate() > 0) {
            this.mStatistic.getConCloseDate();
            this.mStatistic.getConStopDate();
        }
        this.mStatistic.setCloseReason(this.mStatistic.getCloseReason() + "tnet error:" + i11);
        if (superviseConnectInfo != null) {
            this.mStatistic.live_time = superviseConnectInfo.keepalive_period_second;
        }
        AbstractC0115a.m388b().mo392c(this.mStatistic);
        for (Message message : this.mMessageHandler.getUnhandledMessages()) {
            if (message.getNetPermanceMonitor() != null) {
                message.getNetPermanceMonitor().setFailReason("session close");
                AbstractC0115a.m388b().mo392c(message.getNetPermanceMonitor());
            }
        }
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        ALog.m46593d(getTag(), "spdySessionCloseCallback, conKeepTime:" + this.mStatistic.live_time + " connectType:" + str, new Object[0]);
        UTMini uTMini = UTMini.getInstance();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DISCONNECT CLOSE ");
        sb2.append(str);
        uTMini.commitEvent(66001, sb2.toString(), Integer.valueOf(i11), Long.valueOf(this.mStatistic.live_time), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        this.sessionConnectInterval = superviseConnectInfo.connectTime;
        int i11 = superviseConnectInfo.handshakeTime;
        ALog.m46595e(getTag(), "spdySessionConnectCB", "sessionConnectInterval", Integer.valueOf(this.sessionConnectInterval), "sslTime", Integer.valueOf(i11), "reuse", Integer.valueOf(superviseConnectInfo.sessionTicketReused));
        auth();
        this.mStatistic.setRet(true);
        this.mStatistic.onConnectStop();
        SessionMonitor sessionMonitor = this.mStatistic;
        sessionMonitor.tcp_time = this.sessionConnectInterval;
        sessionMonitor.ssl_time = i11;
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "CONNECTED " + str + " " + superviseConnectInfo.sessionTicketReused, String.valueOf(this.sessionConnectInterval), String.valueOf(i11), Integer.valueOf(Constants.SDK_VERSION_CODE), String.valueOf(superviseConnectInfo.sessionTicketReused), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_CONNECT, "");
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m46595e(getTag(), "session cleanUp has exception: " + e11, new Object[0]);
            }
        }
        NetworkThread networkThread = this.mThread;
        int i12 = networkThread != null ? networkThread.failTimes : 0;
        ALog.m46595e(getTag(), "spdySessionFailedError", "retryTimes", Integer.valueOf(i12), "errorId", Integer.valueOf(i11));
        this.mCanUserProxy = false;
        this.mLastConnectFail = true;
        notifyStatus(3);
        this.mStatistic.setFailReason(i11);
        this.mStatistic.onConnectStop();
        String str = this.mConnectionType == 0 ? "service" : "inapp";
        UTMini.getInstance().commitEvent(66001, "DISCONNECT " + str, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(Constants.SDK_VERSION_CODE), this.mFinalUrl, this.mProxy);
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_CONNECT, "retrytimes:" + i12, i11 + "", "");
    }

    @Override // org.android.spdy.Spdycb
    public void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, Object obj, SuperviseData superviseData) {
        ALog.m46593d(getTag(), "spdyStreamCloseCallback", new Object[0]);
        if (i11 != 0) {
            ALog.m46595e(getTag(), "spdyStreamCloseCallback", "statusCode", Integer.valueOf(i11));
            onAuthFail(i11);
        }
    }

    @Override // com.taobao.accs.net.BaseConnection
    public void start() {
        this.mRunning = true;
        ALog.m46593d(getTag(), "start", new Object[0]);
        initAwcn(this.mContext);
        if (this.mThread == null) {
            ALog.m46596i(getTag(), "start thread", new Object[0]);
            NetworkThread networkThread = new NetworkThread("NetworkThread_" + this.mConfigTag);
            this.mThread = networkThread;
            networkThread.setPriority(2);
            this.mThread.start();
        }
        ping(false, false);
    }

    @Override // com.taobao.accs.net.BaseConnection
    public MonitorStatistic updateMonitorInfo() {
        if (this.mMonitorInfo == null) {
            this.mMonitorInfo = new MonitorStatistic();
        }
        MonitorStatistic monitorStatistic = this.mMonitorInfo;
        monitorStatistic.connType = this.mConnectionType;
        monitorStatistic.messageNum = this.mMessageList.size();
        this.mMonitorInfo.networkAvailable = UtilityImpl.isNetworkConnected(this.mContext);
        MonitorStatistic monitorStatistic2 = this.mMonitorInfo;
        monitorStatistic2.proxy = this.mProxy;
        monitorStatistic2.status = this.mStatus;
        SessionMonitor sessionMonitor = this.mStatistic;
        monitorStatistic2.tcpConnected = sessionMonitor == null ? false : sessionMonitor.getRet();
        this.mMonitorInfo.threadIsalive = isAlive();
        MonitorStatistic monitorStatistic3 = this.mMonitorInfo;
        MessageHandler messageHandler = this.mMessageHandler;
        monitorStatistic3.unHandleMessageNum = messageHandler != null ? messageHandler.getUnhandledCount() : 0;
        MonitorStatistic monitorStatistic4 = this.mMonitorInfo;
        monitorStatistic4.url = this.mFinalUrl;
        return monitorStatistic4;
    }
}
