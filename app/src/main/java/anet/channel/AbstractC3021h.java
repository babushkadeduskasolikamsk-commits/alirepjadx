package anet.channel;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.entity.ConnType;
import anet.channel.statist.SessionStatistic;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import p178e5.C14151a;
import p178e5.C14152b;
import p178e5.InterfaceC14153c;
import p383l5.C18868c;
import p383l5.InterfaceC18866a;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21432e;
import p601s5.AbstractC21441n;

/* renamed from: anet.channel.h */
/* loaded from: classes.dex */
public abstract class AbstractC3021h implements Comparable {
    private static final String TAG = "awcn.Session";
    static ExecutorService executorService = Executors.newSingleThreadExecutor();
    protected InterfaceC3046b mConnStrategy;
    protected int mConnTimeout;
    protected ConnType mConnType;
    protected String mConnectIp;
    protected Context mContext;
    protected String mHost;
    protected String mIp;
    protected boolean mIpToHost;
    protected int mPort;
    protected String mProxyIp;
    protected int mProxyPort;
    protected int mReadTimeout;
    protected String mRealHost;
    protected Runnable mRecvTimeOutRunnable;
    public final String mSeq;
    public final SessionStatistic mSessionStat;
    private Future<?> timeoutTaskFuture;
    Map<InterfaceC14153c, Integer> mEventCallBacks = new LinkedHashMap();
    private boolean mIsConnTimeOut = false;
    protected String unit = null;
    protected int mStatus = 6;
    protected boolean autoReCreate = false;
    protected boolean tryNextWhenFail = true;
    private List<Long> errorTimeList = null;
    private long lastAmdcRequestSend = 0;

    /* renamed from: anet.channel.h$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f10986a;

        /* renamed from: b */
        public final /* synthetic */ C14152b f10987b;

        public a(int i11, C14152b c14152b) {
            this.f10986a = i11;
            this.f10987b = c14152b;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Map<InterfaceC14153c, Integer> map = AbstractC3021h.this.mEventCallBacks;
                if (map != null) {
                    for (InterfaceC14153c interfaceC14153c : map.keySet()) {
                        if (interfaceC14153c != null) {
                            int iIntValue = AbstractC3021h.this.mEventCallBacks.get(interfaceC14153c).intValue();
                            int i11 = this.f10986a;
                            if ((iIntValue & i11) != 0) {
                                try {
                                    interfaceC14153c.mo14170a(AbstractC3021h.this, i11, this.f10987b);
                                } catch (Exception e11) {
                                    ALog.m14359e(AbstractC3021h.TAG, e11.toString(), AbstractC3021h.this.mSeq, new Object[0]);
                                }
                            }
                        }
                    }
                }
            } catch (Exception e12) {
                ALog.m14358d(AbstractC3021h.TAG, "handleCallbacks", AbstractC3021h.this.mSeq, e12, new Object[0]);
            }
        }
    }

    /* renamed from: anet.channel.h$b */
    public static class b {

        /* renamed from: a */
        public static final String[] f10989a = {"CONNECTED", "CONNECTING", "CONNETFAIL", "AUTHING", "AUTH_SUCC", "AUTH_FAIL", "DISCONNECTED", "DISCONNECTING"};

        /* renamed from: a */
        public static String m14209a(int i11) {
            return f10989a[i11];
        }
    }

    public AbstractC3021h(Context context, C14151a c14151a) {
        boolean z11 = false;
        this.mIpToHost = false;
        this.mContext = context;
        String strM50082e = c14151a.m50082e();
        this.mIp = strM50082e;
        this.mConnectIp = strM50082e;
        this.mPort = c14151a.m50083f();
        this.mConnType = c14151a.m50078a();
        String strM50081d = c14151a.m50081d();
        this.mHost = strM50081d;
        this.mRealHost = strM50081d.substring(strM50081d.indexOf("://") + 3);
        this.mReadTimeout = c14151a.m50084g();
        this.mConnTimeout = c14151a.m50079b();
        InterfaceC3046b interfaceC3046b = c14151a.f41835a;
        this.mConnStrategy = interfaceC3046b;
        if (interfaceC3046b != null && interfaceC3046b.getIpType() == -1) {
            z11 = true;
        }
        this.mIpToHost = z11;
        this.mSeq = c14151a.m50085h();
        SessionStatistic sessionStatistic = new SessionStatistic(c14151a);
        this.mSessionStat = sessionStatistic;
        sessionStatistic.host = this.mRealHost;
    }

    public static void configTnetALog(Context context, String str, int i11, int i12) throws SpdyErrorException, UnsatisfiedLinkError {
        SpdyAgent spdyAgent = SpdyAgent.getInstance(context, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        if (spdyAgent == null || !SpdyAgent.checkLoadSucc()) {
            ALog.m14359e("agent null or configTnetALog load so fail!!!", null, "loadso", Boolean.valueOf(SpdyAgent.checkLoadSucc()));
        } else {
            spdyAgent.configLogFile(str, i11, i12);
        }
    }

    public void cancelTimeout() {
        Future<?> future;
        if (this.mRecvTimeOutRunnable == null || (future = this.timeoutTaskFuture) == null) {
            return;
        }
        future.cancel(true);
    }

    public void checkAvailable() {
        ping(true);
    }

    public abstract void close();

    public void close(boolean z11) {
        this.autoReCreate = z11;
        close();
    }

    public abstract void connect();

    public InterfaceC3046b getConnStrategy() {
        return this.mConnStrategy;
    }

    public ConnType getConnType() {
        return this.mConnType;
    }

    public String getHost() {
        return this.mHost;
    }

    public String getIp() {
        return this.mIp;
    }

    public int getPort() {
        return this.mPort;
    }

    public String getRealHost() {
        return this.mRealHost;
    }

    public abstract Runnable getRecvTimeOutRunnable();

    public String getUnit() {
        return this.unit;
    }

    public void handleCallbacks(int i11, C14152b c14152b) {
        executorService.submit(new a(i11, c14152b));
    }

    public void handleResponseCode(C18868c c18868c, int i11) {
        if (c18868c.m60608g().containsKey("x-pv") && i11 >= 500 && i11 < 600) {
            synchronized (this) {
                try {
                    if (this.errorTimeList == null) {
                        this.errorTimeList = new LinkedList();
                    }
                    if (this.errorTimeList.size() < 5) {
                        this.errorTimeList.add(Long.valueOf(System.currentTimeMillis()));
                    } else {
                        long jLongValue = this.errorTimeList.remove(0).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue <= 60000) {
                            AbstractC3052h.m14339a().mo14324e(c18868c.m60609h());
                            this.errorTimeList.clear();
                        } else {
                            this.errorTimeList.add(Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void handleResponseHeaders(C18868c c18868c, Map<String, List<String>> map) {
        try {
            if (map.containsKey("x-switch-unit")) {
                String strM68806d = AbstractC21432e.m68806d(map, "x-switch-unit");
                if (TextUtils.isEmpty(strM68806d)) {
                    strM68806d = null;
                }
                if (AbstractC21441n.m68858g(this.unit, strM68806d)) {
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.lastAmdcRequestSend > 60000) {
                    AbstractC3052h.m14339a().mo14324e(c18868c.m60609h());
                    this.lastAmdcRequestSend = jCurrentTimeMillis;
                }
            }
        } catch (Exception unused) {
        }
    }

    public abstract boolean isAvailable();

    public synchronized void notifyStatus(int i11, C14152b c14152b) {
        ALog.m14359e(TAG, "notifyStatus", this.mSeq, "status", b.m14209a(i11));
        if (i11 == this.mStatus) {
            ALog.m14360f(TAG, "ignore notifyStatus", this.mSeq, new Object[0]);
            return;
        }
        this.mStatus = i11;
        if (i11 == 0) {
            handleCallbacks(1, c14152b);
        } else if (i11 == 2) {
            handleCallbacks(256, c14152b);
        } else if (i11 == 4) {
            this.unit = AbstractC3052h.m14339a().mo14320a(this.mRealHost);
            handleCallbacks(512, c14152b);
        } else if (i11 == 5) {
            handleCallbacks(1024, c14152b);
        } else if (i11 == 6) {
            onDisconnect();
            if (!this.mIsConnTimeOut) {
                handleCallbacks(2, c14152b);
            }
        }
    }

    public void onDisconnect() {
    }

    public void ping(boolean z11) {
    }

    public void registerEventcb(int i11, InterfaceC14153c interfaceC14153c) {
        Map<InterfaceC14153c, Integer> map = this.mEventCallBacks;
        if (map != null) {
            map.put(interfaceC14153c, Integer.valueOf(i11));
        }
    }

    public abstract InterfaceC18866a request(C18868c c18868c, InterfaceC3020g interfaceC3020g);

    public void sendCustomFrame(int i11, byte[] bArr, int i12) {
    }

    public void setPingTimeout(int i11) {
        if (this.mRecvTimeOutRunnable == null) {
            this.mRecvTimeOutRunnable = getRecvTimeOutRunnable();
        }
        cancelTimeout();
        Runnable runnable = this.mRecvTimeOutRunnable;
        if (runnable != null) {
            this.timeoutTaskFuture = AbstractC20664b.m66112h(runnable, i11, TimeUnit.MILLISECONDS);
        }
    }

    public String toString() {
        return "Session@[" + this.mSeq + '|' + this.mConnType + ']';
    }

    public void unReceiveEventCb(InterfaceC14153c interfaceC14153c) {
        Map<InterfaceC14153c, Integer> map = this.mEventCallBacks;
        if (map != null) {
            map.remove(interfaceC14153c);
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(AbstractC3021h abstractC3021h) {
        return ConnType.m14196a(this.mConnType, abstractC3021h.mConnType);
    }
}
