package com.taobao.accs.net;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import anet.channel.C3010c;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.strategy.C3056l;
import anet.channel.strategy.ConnProtocol;
import com.p125uc.webview.export.cyclone.StatAction;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import com.taobao.accs.ErrorCode;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.client.ClientManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.MessageHandler;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.p119ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.p119ut.statistics.MonitorStatistic;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;

/* loaded from: classes.dex */
public abstract class BaseConnection {
    public static final int ACCS_RECEIVE_TIMEOUT = 40000;
    protected static final int CONNECTED = 1;
    protected static final int CONNECTING = 2;
    protected static final int DISCONNECTED = 3;
    protected static final int DISCONNECTING = 4;
    protected static final int FRAME_TYPE = 200;
    public static final int INAPP = 1;
    protected static final int MAX_DATA_SIZE = 16384;
    protected static final int MAX_QUEUE_SIZE = 1000;
    protected static final int RESEND_ACK_DELAY = 5000;
    protected static final int RESEND_DELAY = 2000;
    public static final int SERVICE = 0;
    public String mAppkey;
    public ClientManager mClientManager;
    public AccsClientConfig mConfig;
    public String mConfigTag;
    protected int mConnectionType;
    protected Context mContext;
    protected MessageHandler mMessageHandler;
    private ScheduledFuture<?> mPingTimeoutFuture;
    private Runnable mPingTimeoutRunnable;
    public String mTtid;
    protected String mUtdid;
    protected int mTimeoutMsgNum = 0;
    private long mExpectSendTime = 0;
    protected volatile boolean mAwcnInited = false;
    protected String mConnToken = null;
    protected LinkedHashMap<Integer, Message> mAckMessage = new LinkedHashMap<Integer, Message>() { // from class: com.taobao.accs.net.BaseConnection.1
        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<Integer, Message> entry) {
            return size() > 10;
        }
    };

    public BaseConnection(Context context, int i11, String str) {
        this.mAppkey = "";
        this.mConnectionType = i11;
        this.mContext = context.getApplicationContext();
        AccsClientConfig configByTag = AccsClientConfig.getConfigByTag(str);
        if (configByTag == null) {
            ALog.m46595e(getTag(), "BaseConnection config null!!", new Object[0]);
            try {
                configByTag = new AccsClientConfig.Builder().setAppKey(ACCSManager.getDefaultAppkey(context)).setTag(str).build();
            } catch (AccsException e11) {
                ALog.m46594e(getTag(), "BaseConnection build config", e11, new Object[0]);
            }
        }
        this.mConfigTag = configByTag.getTag();
        this.mAppkey = configByTag.getAppKey();
        this.mConfig = configByTag;
        MessageHandler messageHandler = new MessageHandler(context, this);
        this.mMessageHandler = messageHandler;
        messageHandler.mConnectType = this.mConnectionType;
        ALog.m46593d(getTag(), "new connection", new Object[0]);
    }

    public String buildAuthUrl(String str) {
        String deviceId = UtilityImpl.getDeviceId(this.mContext);
        try {
            deviceId = URLEncoder.encode(deviceId);
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "buildAuthUrl", th2, new Object[0]);
        }
        String appsign = UtilityImpl.getAppsign(this.mContext, getAppkey(), this.mConfig.getAppSecret(), UtilityImpl.getDeviceId(this.mContext), this.mConfigTag);
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(str);
        sb2.append("auth?1=");
        sb2.append(deviceId);
        sb2.append("&2=");
        sb2.append(appsign);
        sb2.append("&3=");
        sb2.append(getAppkey());
        if (this.mConnToken != null) {
            sb2.append("&4=");
            sb2.append(this.mConnToken);
        }
        sb2.append("&5=");
        sb2.append(this.mConnectionType);
        sb2.append("&6=");
        sb2.append(UtilityImpl.getNetworkType(this.mContext));
        sb2.append("&7=");
        sb2.append(UtilityImpl.getOperator(this.mContext));
        sb2.append("&8=");
        sb2.append(this.mConnectionType == 1 ? "1.1.2" : Integer.valueOf(Constants.SDK_VERSION_CODE));
        sb2.append("&9=");
        sb2.append(System.currentTimeMillis());
        sb2.append("&10=");
        sb2.append(1);
        sb2.append("&11=");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("&12=");
        sb2.append(this.mContext.getPackageName());
        sb2.append("&13=");
        sb2.append(UtilityImpl.getAppVersion(this.mContext));
        sb2.append("&14=");
        sb2.append(this.mTtid);
        sb2.append("&15=");
        sb2.append(Build.MODEL);
        sb2.append("&16=");
        sb2.append(Build.BRAND);
        sb2.append("&17=");
        sb2.append(Constants.SDK_VERSION_CODE);
        sb2.append("&19=");
        sb2.append(!isSecurityOff() ? 1 : 0);
        return sb2.toString();
    }

    public abstract boolean cancel(String str);

    public void cancelPingTimeOut() {
        ScheduledFuture<?> scheduledFuture = this.mPingTimeoutFuture;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
    }

    public abstract void close();

    public String getAppkey() {
        return this.mAppkey;
    }

    public abstract int getChannelState();

    public ClientManager getClientManager() {
        if (this.mClientManager == null) {
            ALog.m46593d(getTag(), "new ClientManager", Constants.KEY_CONFIG_TAG, this.mConfigTag);
            this.mClientManager = new ClientManager(this.mContext, this.mConfigTag);
        }
        return this.mClientManager;
    }

    public String getHost(Context context, String str) {
        String inappHost = this.mConfig.getInappHost();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("https://");
        sb2.append(TextUtils.isEmpty(str) ? "" : str);
        sb2.append(inappHost);
        String string = sb2.toString();
        try {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("https://");
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            sb3.append(str);
            sb3.append(inappHost);
            return sb3.toString();
        } catch (Throwable th2) {
            ALog.m46594e("InAppConnection", "getHost", th2, new Object[0]);
            return string;
        }
    }

    public int getMaxTimeOutData() {
        return 1;
    }

    public String getStatus(int i11) {
        return i11 != 1 ? i11 != 2 ? (i11 == 3 || i11 != 4) ? "DISCONNECTED" : "DISCONNECTING" : "CONNECTING" : "CONNECTED";
    }

    public abstract String getTag();

    public void initAwcn(Context context) {
        try {
            ENV env = ENV.ONLINE;
            int i11 = AccsClientConfig.mEnv;
            if (i11 == 2) {
                env = ENV.TEST;
                SessionCenter.switchEnvironment(env);
            } else if (i11 == 1) {
                env = ENV.PREPARE;
                SessionCenter.switchEnvironment(env);
            }
            SessionCenter.init(context, new C3010c.a().m14141c(this.mAppkey).m14140b(this.mConfig.getAppSecret()).m14142d(this.mConfig.getAuthCode()).m14143e(env).m14144f(this.mConfig.getAppKey()).m14139a());
            C3056l.m14352b().m14354c(this.mConfig.getInappHost(), ConnProtocol.valueOf("http2", "0rtt", (this.mConfig.getInappPubKey() == 10 || this.mConfig.getInappPubKey() == 11) ? "open" : "acs", false));
        } catch (Throwable th2) {
            ALog.m46594e(getTag(), "initAwcn", th2, new Object[0]);
        }
    }

    public abstract boolean isAlive();

    public boolean isKeepAlive() {
        return true;
    }

    public boolean isSecurityOff() {
        return 2 == this.mConfig.getSecurity();
    }

    public abstract void notifyNetWorkChange(String str);

    public void onResult(Message message, int i11) {
        this.mMessageHandler.onResult(message, i11);
    }

    public abstract void onTimeOut(String str, String str2);

    public abstract void ping(boolean z11, boolean z12);

    public boolean reSend(Message message, int i11) {
        boolean z11;
        try {
            int i12 = message.retryTimes;
            if (i12 > 3) {
                return false;
            }
            z11 = true;
            message.retryTimes = i12 + 1;
            message.delyTime = i11;
            ALog.m46595e(getTag(), "reSend dataid:" + message.dataId + " retryTimes:" + message.retryTimes, new Object[0]);
            send(message, true);
            try {
                if (message.getNetPermanceMonitor() != null) {
                    message.getNetPermanceMonitor().take_date = 0L;
                    message.getNetPermanceMonitor().to_tnet_date = 0L;
                    NetPerformanceMonitor netPermanceMonitor = message.getNetPermanceMonitor();
                    int i13 = message.retryTimes;
                    netPermanceMonitor.retry_times = i13;
                    if (i13 == 1) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, StatAction.KEY_TOTAL, 0.0d);
                        return true;
                    }
                }
                return true;
            } catch (Throwable th2) {
                th = th2;
                this.mMessageHandler.onResult(message, -8);
                ALog.m46594e(getTag(), "reSend error", th, new Object[0]);
                return z11;
            }
        } catch (Throwable th3) {
            th = th3;
            z11 = false;
        }
    }

    public void reSendAck(int i11) {
        if (i11 < 0) {
            ALog.m46595e(getTag(), "reSendAck", Constants.KEY_DATA_ID, Integer.valueOf(i11));
            Message message = this.mAckMessage.get(Integer.valueOf(i11));
            if (message != null) {
                reSend(message, RESEND_ACK_DELAY);
                AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, BaseMonitor.COUNT_ACK, 0.0d);
            }
        }
    }

    public void send(Message message, boolean z11) {
        char c11;
        char c12;
        if (!message.isAck && !UtilityImpl.isNetworkConnected(this.mContext)) {
            ALog.m46595e(getTag(), "sendMessage ready no network", Constants.KEY_DATA_ID, message.dataId);
            this.mMessageHandler.onResult(message, -13);
            return;
        }
        long flowCtrlDelay = message.getType() != 2 ? this.mMessageHandler.mFlowControl.getFlowCtrlDelay(message.serviceId, message.bizId) : 0L;
        if (flowCtrlDelay == -1) {
            ALog.m46595e(getTag(), "sendMessage ready server limit high", Constants.KEY_DATA_ID, message.dataId);
            this.mMessageHandler.onResult(message, ErrorCode.SERVIER_HIGH_LIMIT);
            return;
        }
        if (flowCtrlDelay == -1000) {
            ALog.m46595e(getTag(), "sendMessage ready server limit high for brush", Constants.KEY_DATA_ID, message.dataId);
            this.mMessageHandler.onResult(message, ErrorCode.SERVIER_HIGH_LIMIT_BRUSH);
            return;
        }
        if (flowCtrlDelay > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c11 = 1;
            c12 = 0;
            long j11 = this.mExpectSendTime;
            if (jCurrentTimeMillis > j11) {
                message.delyTime = flowCtrlDelay;
            } else {
                message.delyTime = (j11 + flowCtrlDelay) - System.currentTimeMillis();
            }
            this.mExpectSendTime = System.currentTimeMillis() + message.delyTime;
            ALog.m46595e(getTag(), "sendMessage ready", Constants.KEY_DATA_ID, message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
        } else {
            c11 = 1;
            c12 = 0;
            if ("accs".equals(message.serviceId)) {
                ALog.m46595e(getTag(), "sendMessage ready", Constants.KEY_DATA_ID, message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
            } else if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.m46593d(getTag(), "sendMessage ready", Constants.KEY_DATA_ID, message.dataId, "type", Message.MsgType.name(message.getType()), "delay", Long.valueOf(message.delyTime));
            }
        }
        try {
            if (TextUtils.isEmpty(this.mUtdid)) {
                this.mUtdid = UtilityImpl.getDeviceId(this.mContext);
            }
            if (message.isTimeOut()) {
                this.mMessageHandler.onResult(message, -9);
            } else {
                sendMessage(message, z11);
            }
        } catch (RejectedExecutionException unused) {
            this.mMessageHandler.onResult(message, ErrorCode.MESSAGE_QUEUE_FULL);
            String tag = getTag();
            Integer numValueOf = Integer.valueOf(ThreadPoolExecutorFactory.getSendScheduledExecutor().getQueue().size());
            Object[] objArr = new Object[2];
            objArr[c12] = "size";
            objArr[c11] = numValueOf;
            ALog.m46595e(tag, "sendMessage ready queue full", objArr);
        }
    }

    public abstract void sendMessage(Message message, boolean z11);

    public void setPingTimeOut() {
        if (this.mPingTimeoutRunnable == null) {
            this.mPingTimeoutRunnable = new Runnable() { // from class: com.taobao.accs.net.BaseConnection.3
                @Override // java.lang.Runnable
                public void run() {
                    if (BaseConnection.this.mMessageHandler.getUnrcvPing()) {
                        ALog.m46595e(BaseConnection.this.getTag(), "receive ping time out! ", new Object[0]);
                        HeartbeatManager.getInstance(BaseConnection.this.mContext).onNetworkTimeout();
                        BaseConnection.this.onTimeOut("", "receive ping timeout");
                        BaseConnection.this.mMessageHandler.onNetworkFail(-12);
                    }
                }
            };
        }
        cancelPingTimeOut();
        this.mPingTimeoutFuture = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(this.mPingTimeoutRunnable, 40000L, TimeUnit.MILLISECONDS);
    }

    public void setTimeOut(final String str, long j11) {
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.net.BaseConnection.2
            @Override // java.lang.Runnable
            public void run() {
                Message messageRemoveUnhandledMessage = BaseConnection.this.mMessageHandler.removeUnhandledMessage(str);
                if (messageRemoveUnhandledMessage != null) {
                    BaseConnection.this.mMessageHandler.onResult(messageRemoveUnhandledMessage, -9);
                    BaseConnection.this.onTimeOut(str, "receive data time out");
                    ALog.m46595e(BaseConnection.this.getTag(), "receive data time out!", new Object[0]);
                }
            }
        }, j11, TimeUnit.MILLISECONDS);
    }

    public void shutdown() {
    }

    public abstract void start();

    public void startChannelService(final Context context) {
        try {
            ThreadPoolExecutorFactory.schedule(new Runnable() { // from class: com.taobao.accs.net.BaseConnection.4
                @Override // java.lang.Runnable
                public void run() {
                    ALog.m46593d(BaseConnection.this.getTag(), "startChannelService", new Object[0]);
                    Intent intent = new Intent(Constants.ACTION_START_SERVICE);
                    intent.putExtra("appKey", BaseConnection.this.getAppkey());
                    intent.putExtra("ttid", BaseConnection.this.mTtid);
                    intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
                    intent.putExtra("app_sercet", BaseConnection.this.mConfig.getAppSecret());
                    intent.putExtra(Constants.KEY_MODE, AccsClientConfig.mEnv);
                    intent.putExtra(Config.PROPERTY_APP_KEY, Config.getAgooAppKey(context));
                    intent.putExtra(Constants.KEY_CONFIG_TAG, BaseConnection.this.mConfigTag);
                    intent.setClassName(context.getPackageName(), AdapterUtilityImpl.channelService);
                    IntentDispatch.dispatchIntent(context, intent, false);
                    Intent intent2 = new Intent();
                    intent2.setAction(AgooConstants.INTENT_FROM_AGOO_REPORT);
                    intent2.setPackage(context.getPackageName());
                    intent2.setClassName(context.getPackageName(), AdapterGlobalClientInfo.getAgooCustomServiceName(context.getPackageName()));
                    IntentDispatch.dispatchIntent(context, intent2, true);
                }
            }, 10000L, TimeUnit.MILLISECONDS);
        } catch (Throwable th2) {
            ALog.m46598w(getTag(), "startChannelService", th2, new Object[0]);
        }
    }

    public abstract MonitorStatistic updateMonitorInfo();
}
