package anet.channel.session;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.AbstractC3021h;
import anet.channel.C3010c;
import anet.channel.C3024k;
import anet.channel.InterfaceC3011d;
import anet.channel.InterfaceC3019f;
import anet.channel.InterfaceC3020g;
import anet.channel.entity.ConnType;
import anet.channel.statist.ExceptionStatistic;
import anet.channel.statist.RequestStatistic;
import anet.channel.statist.SessionMonitor;
import anet.channel.statist.SessionStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.C3045a;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.BaseMonitor;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import kotlin.UByte;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.RequestPriority;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionInfo;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdyByteArray;
import org.android.spdy.SpdyDataProvider;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdyRequest;
import org.android.spdy.SpdySession;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import org.android.spdy.SuperviseConnectInfo;
import org.android.spdy.SuperviseData;
import org.json.JSONException;
import org.json.JSONObject;
import p009a5.AbstractC0115a;
import p033b5.C3288a;
import p033b5.C3289b;
import p178e5.C14151a;
import p178e5.C14152b;
import p258h5.AbstractC15046c;
import p258h5.InterfaceC15047d;
import p258h5.RunnableC15048e;
import p383l5.C18868c;
import p383l5.C18869d;
import p383l5.InterfaceC18866a;
import p409m5.InterfaceC19035a;
import p508q5.AbstractC20367b;
import p601s5.AbstractC21430c;
import p601s5.AbstractC21432e;
import p601s5.AbstractC21435h;
import p601s5.AbstractC21443p;

/* loaded from: classes.dex */
public class TnetSpdySession extends AbstractC3021h implements SessionCb {
    private static final String SSL_TIKET_KEY2 = "accs_ssl_key2_";
    private static final String TAG = "awcn.TnetSpdySession";
    protected InterfaceC3019f auth;
    protected InterfaceC3011d dataFrameCb;
    protected InterfaceC15047d heartbeat;
    protected InterfaceC19035a iSecurity;
    private boolean isAccs;
    protected SpdyAgent mAgent;
    protected String mAppkey;
    protected long mConnectedTime;
    protected volatile boolean mHasUnrevPing;
    protected long mLastPingTime;
    protected SpdySession mSession;
    private int requestTimeoutCount;
    protected int tnetPublicKey;

    /* renamed from: anet.channel.session.TnetSpdySession$a */
    /* loaded from: classes3.dex */
    public class RunnableC3028a implements Runnable {
        public RunnableC3028a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TnetSpdySession.this.mHasUnrevPing) {
                TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                ALog.m14359e(TnetSpdySession.TAG, "send msg time out!", tnetSpdySession.mSeq, "pingUnRcv:", Boolean.valueOf(tnetSpdySession.mHasUnrevPing));
                try {
                    TnetSpdySession.this.handleCallbacks(2048, null);
                    SessionStatistic sessionStatistic = TnetSpdySession.this.mSessionStat;
                    if (sessionStatistic != null) {
                        sessionStatistic.closeReason = "ping time out";
                    }
                    C3045a c3045a = new C3045a();
                    c3045a.f11111a = false;
                    c3045a.f11113c = TnetSpdySession.this.isAccs;
                    AbstractC3052h.m14339a().mo14329j(((AbstractC3021h) TnetSpdySession.this).mRealHost, ((AbstractC3021h) TnetSpdySession.this).mConnStrategy, c3045a);
                    TnetSpdySession.this.close(true);
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: anet.channel.session.TnetSpdySession$b */
    /* loaded from: classes3.dex */
    public class C3029b implements InterfaceC3019f.a {
        public C3029b() {
        }

        @Override // anet.channel.InterfaceC3019f.a
        /* renamed from: a */
        public void mo14208a(int i11, String str) {
            TnetSpdySession.this.notifyStatus(5, null);
            SessionStatistic sessionStatistic = TnetSpdySession.this.mSessionStat;
            if (sessionStatistic != null) {
                sessionStatistic.closeReason = "Accs_Auth_Fail:" + i11;
                TnetSpdySession.this.mSessionStat.errorCode = (long) i11;
            }
            TnetSpdySession.this.close();
        }

        @Override // anet.channel.InterfaceC3019f.a
        public void onAuthSuccess() {
            TnetSpdySession.this.notifyStatus(4, null);
            TnetSpdySession.this.mLastPingTime = System.currentTimeMillis();
            TnetSpdySession tnetSpdySession = TnetSpdySession.this;
            InterfaceC15047d interfaceC15047d = tnetSpdySession.heartbeat;
            if (interfaceC15047d != null) {
                interfaceC15047d.mo52590a(tnetSpdySession);
            }
            TnetSpdySession tnetSpdySession2 = TnetSpdySession.this;
            SessionStatistic sessionStatistic = tnetSpdySession2.mSessionStat;
            sessionStatistic.ret = 1;
            ALog.m14357c(TnetSpdySession.TAG, "spdyOnStreamResponse", tnetSpdySession2.mSeq, "authTime", Long.valueOf(sessionStatistic.authTime));
            TnetSpdySession tnetSpdySession3 = TnetSpdySession.this;
            if (tnetSpdySession3.mConnectedTime > 0) {
                tnetSpdySession3.mSessionStat.authTime = System.currentTimeMillis() - TnetSpdySession.this.mConnectedTime;
            }
        }
    }

    /* renamed from: anet.channel.session.TnetSpdySession$c */
    public class C3030c implements AccsSSLCallback {
        public C3030c() {
        }

        @Override // org.android.spdy.AccsSSLCallback
        public byte[] getSSLPublicKey(int i11, byte[] bArr) {
            byte[] bArrMo61041e;
            try {
                TnetSpdySession tnetSpdySession = TnetSpdySession.this;
                bArrMo61041e = tnetSpdySession.iSecurity.mo61041e(((AbstractC3021h) tnetSpdySession).mContext, "ASE128", SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
                if (bArrMo61041e != null) {
                    try {
                        if (ALog.m14361g(2)) {
                            ALog.m14360f("getSSLPublicKey", null, "decrypt", new String(bArrMo61041e));
                            return bArrMo61041e;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ALog.m14358d(TnetSpdySession.TAG, "getSSLPublicKey", null, th, new Object[0]);
                        return bArrMo61041e;
                    }
                }
                return bArrMo61041e;
            } catch (Throwable th3) {
                th = th3;
                bArrMo61041e = null;
            }
        }
    }

    /* renamed from: anet.channel.session.TnetSpdySession$d */
    /* loaded from: classes3.dex */
    public class C3031d extends AbstractC3032a {

        /* renamed from: a */
        public C18868c f11041a;

        /* renamed from: b */
        public InterfaceC3020g f11042b;

        /* renamed from: c */
        public int f11043c = 0;

        /* renamed from: d */
        public long f11044d = 0;

        public C3031d(C18868c c18868c, InterfaceC3020g interfaceC3020g) {
            this.f11041a = c18868c;
            this.f11042b = interfaceC3020g;
        }

        /* renamed from: a */
        public final void m14262a(SuperviseData superviseData, int i11, String str) {
            try {
                this.f11041a.f55027r.rspEnd = System.currentTimeMillis();
                if (this.f11041a.f55027r.isDone.get()) {
                    return;
                }
                if (i11 > 0) {
                    this.f11041a.f55027r.ret = 1;
                }
                this.f11041a.f55027r.statusCode = i11;
                this.f11041a.f55027r.msg = str;
                if (superviseData != null) {
                    this.f11041a.f55027r.rspEnd = superviseData.responseEnd;
                    this.f11041a.f55027r.sendBeforeTime = superviseData.sendStart - superviseData.requestStart;
                    RequestStatistic requestStatistic = this.f11041a.f55027r;
                    requestStatistic.sendDataTime = superviseData.sendEnd - requestStatistic.sendStart;
                    this.f11041a.f55027r.firstDataTime = superviseData.responseStart - superviseData.sendEnd;
                    this.f11041a.f55027r.recDataTime = superviseData.responseEnd - superviseData.responseStart;
                    this.f11041a.f55027r.sendDataSize = superviseData.bodySize + superviseData.compressSize;
                    this.f11041a.f55027r.recDataSize = this.f11044d + superviseData.recvUncompressSize;
                    this.f11041a.f55027r.reqHeadInflateSize = superviseData.uncompressSize;
                    this.f11041a.f55027r.reqHeadDeflateSize = superviseData.compressSize;
                    this.f11041a.f55027r.reqBodyInflateSize = superviseData.bodySize;
                    this.f11041a.f55027r.reqBodyDeflateSize = superviseData.bodySize;
                    this.f11041a.f55027r.rspHeadDeflateSize = superviseData.recvCompressSize;
                    this.f11041a.f55027r.rspHeadInflateSize = superviseData.recvUncompressSize;
                    this.f11041a.f55027r.rspBodyDeflateSize = superviseData.recvBodySize;
                    this.f11041a.f55027r.rspBodyInflateSize = this.f11044d;
                    if (this.f11041a.f55027r.contentLength == 0) {
                        this.f11041a.f55027r.contentLength = superviseData.originContentLength;
                    }
                    SessionStatistic sessionStatistic = TnetSpdySession.this.mSessionStat;
                    sessionStatistic.recvSizeCount += superviseData.recvBodySize + superviseData.recvCompressSize;
                    sessionStatistic.sendSizeCount += superviseData.bodySize + superviseData.compressSize;
                }
            } catch (Exception unused) {
            }
        }

        @Override // org.android.spdy.Spdycb
        public void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, long j11, SpdyByteArray spdyByteArray, Object obj) {
            if (ALog.m14361g(1)) {
                ALog.m14357c(TnetSpdySession.TAG, "spdyDataChunkRecvCB", this.f11041a.m60615n(), "len", Integer.valueOf(spdyByteArray.getDataLength()), "fin", Boolean.valueOf(z11));
            }
            this.f11044d += spdyByteArray.getDataLength();
            this.f11041a.f55027r.recDataSize += spdyByteArray.getDataLength();
            InterfaceC15047d interfaceC15047d = TnetSpdySession.this.heartbeat;
            if (interfaceC15047d != null) {
                interfaceC15047d.mo52591b();
            }
            if (this.f11042b != null) {
                C3288a c3288aM14942d = C3289b.m14939a().m14942d(spdyByteArray.getByteArray(), spdyByteArray.getDataLength());
                spdyByteArray.recycle();
                this.f11042b.onDataReceive(c3288aM14942d, z11);
            }
            TnetSpdySession.this.handleCallbacks(32, null);
        }

        @Override // org.android.spdy.Spdycb
        public void spdyOnStreamResponse(SpdySession spdySession, long j11, Map map, Object obj) {
            this.f11041a.f55027r.firstDataTime = System.currentTimeMillis() - this.f11041a.f55027r.sendStart;
            this.f11043c = AbstractC21432e.m68809g(map);
            TnetSpdySession.this.requestTimeoutCount = 0;
            ALog.m14360f(TnetSpdySession.TAG, "", this.f11041a.m60615n(), "statusCode", Integer.valueOf(this.f11043c));
            ALog.m14360f(TnetSpdySession.TAG, "", this.f11041a.m60615n(), "response headers", map);
            InterfaceC3020g interfaceC3020g = this.f11042b;
            if (interfaceC3020g != null) {
                interfaceC3020g.onResponseCode(this.f11043c, AbstractC21432e.m68804b(map));
            }
            TnetSpdySession.this.handleCallbacks(16, null);
            this.f11041a.f55027r.contentEncoding = AbstractC21432e.m68806d(map, "Content-Encoding");
            this.f11041a.f55027r.contentType = AbstractC21432e.m68806d(map, "Content-Type");
            this.f11041a.f55027r.contentLength = AbstractC21432e.m68807e(map);
            this.f11041a.f55027r.serverRT = AbstractC21432e.m68808f(map);
            TnetSpdySession.this.handleResponseCode(this.f11041a, this.f11043c);
            TnetSpdySession.this.handleResponseHeaders(this.f11041a, map);
            InterfaceC15047d interfaceC15047d = TnetSpdySession.this.heartbeat;
            if (interfaceC15047d != null) {
                interfaceC15047d.mo52591b();
            }
        }

        @Override // org.android.spdy.Spdycb
        public void spdyStreamCloseCallback(SpdySession spdySession, long j11, int i11, Object obj, SuperviseData superviseData) {
            String strM68799a;
            if (ALog.m14361g(1)) {
                ALog.m14357c(TnetSpdySession.TAG, "spdyStreamCloseCallback", this.f11041a.m60615n(), "streamId", Long.valueOf(j11), "errorCode", Integer.valueOf(i11));
            }
            if (i11 != 0) {
                this.f11043c = -304;
                strM68799a = AbstractC21430c.m68799a(-304, String.valueOf(i11));
                if (i11 != -2005) {
                    AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-300, strM68799a, this.f11041a.f55027r, null));
                }
                ALog.m14359e(TnetSpdySession.TAG, "spdyStreamCloseCallback error", this.f11041a.m60615n(), "session", TnetSpdySession.this.mSeq, "status code", Integer.valueOf(i11), "URL", this.f11041a.m60611j().m68828l());
            } else {
                strM68799a = "SUCCESS";
            }
            this.f11041a.f55027r.tnetErrorCode = i11;
            m14262a(superviseData, this.f11043c, strM68799a);
            InterfaceC3020g interfaceC3020g = this.f11042b;
            if (interfaceC3020g != null) {
                interfaceC3020g.onFinish(this.f11043c, strM68799a, this.f11041a.f55027r);
            }
            if (i11 == -2004) {
                if (!TnetSpdySession.this.mHasUnrevPing) {
                    TnetSpdySession.this.ping(true);
                }
                if (TnetSpdySession.access$804(TnetSpdySession.this) >= 2) {
                    C3045a c3045a = new C3045a();
                    c3045a.f11111a = false;
                    c3045a.f11113c = TnetSpdySession.this.isAccs;
                    AbstractC3052h.m14339a().mo14329j(((AbstractC3021h) TnetSpdySession.this).mRealHost, ((AbstractC3021h) TnetSpdySession.this).mConnStrategy, c3045a);
                    TnetSpdySession.this.close(true);
                }
            }
        }
    }

    public TnetSpdySession(Context context, C14151a c14151a) {
        super(context, c14151a);
        this.mHasUnrevPing = false;
        this.mConnectedTime = 0L;
        this.requestTimeoutCount = 0;
        this.tnetPublicKey = -1;
        this.dataFrameCb = null;
        this.heartbeat = null;
        this.auth = null;
        this.mAppkey = null;
        this.iSecurity = null;
        this.isAccs = false;
    }

    public static /* synthetic */ int access$804(TnetSpdySession tnetSpdySession) {
        int i11 = tnetSpdySession.requestTimeoutCount + 1;
        tnetSpdySession.requestTimeoutCount = i11;
        return i11;
    }

    private void initSpdyAgent() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        SpdyAgent.enableDebug = false;
        this.mAgent = SpdyAgent.getInstance(this.mContext, SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION);
        InterfaceC19035a interfaceC19035a = this.iSecurity;
        if (interfaceC19035a != null && !interfaceC19035a.mo61037a()) {
            this.mAgent.setAccsSslCallback(new C3030c());
        }
        if (AbstractC3009b.m14114o()) {
            return;
        }
        try {
            this.mAgent.getClass().getDeclaredMethod("disableHeaderCache", null).invoke(this.mAgent, null);
            ALog.m14360f(TAG, "tnet disableHeaderCache", null, new Object[0]);
        } catch (Exception e11) {
            ALog.m14358d(TAG, "tnet disableHeaderCache", null, e11, new Object[0]);
        }
    }

    private void onDataFrameException(int i11, int i12, boolean z11, String str) {
        InterfaceC3011d interfaceC3011d = this.dataFrameCb;
        if (interfaceC3011d != null) {
            interfaceC3011d.onException(i11, i12, z11, str);
        }
    }

    public void auth() {
        InterfaceC3019f interfaceC3019f = this.auth;
        if (interfaceC3019f != null) {
            interfaceC3019f.auth(this, new C3029b());
            return;
        }
        notifyStatus(4, null);
        this.mSessionStat.ret = 1;
        InterfaceC15047d interfaceC15047d = this.heartbeat;
        if (interfaceC15047d != null) {
            interfaceC15047d.mo52590a(this);
        }
    }

    @Override // org.android.spdy.SessionCb
    public void bioPingRecvCallback(SpdySession spdySession, int i11) {
    }

    @Override // anet.channel.AbstractC3021h
    public void close() {
        ALog.m14359e(TAG, "force close!", this.mSeq, "session", this);
        notifyStatus(7, null);
        try {
            InterfaceC15047d interfaceC15047d = this.heartbeat;
            if (interfaceC15047d != null) {
                interfaceC15047d.stop();
                this.heartbeat = null;
            }
            SpdySession spdySession = this.mSession;
            if (spdySession != null) {
                spdySession.closeSession();
            }
        } catch (Exception unused) {
        }
    }

    @Override // anet.channel.AbstractC3021h
    public void connect() {
        int i11 = this.mStatus;
        if (i11 == 1 || i11 == 0 || i11 == 4) {
            return;
        }
        try {
            if (this.mAgent == null) {
                initSpdyAgent();
            }
            if (AbstractC21435h.m68844n() && AbstractC20367b.m65195c(this.mIp)) {
                try {
                    this.mConnectIp = AbstractC21435h.m68835e(this.mIp);
                } catch (Exception unused) {
                }
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            ALog.m14359e(TAG, BaseMonitor.ALARM_POINT_CONNECT, this.mSeq, Constants.KEY_HOST, this.mHost, "ip", this.mConnectIp, "port", Integer.valueOf(this.mPort), "sessionId", strValueOf, "SpdyProtocol,", this.mConnType, "proxyIp,", this.mProxyIp, "proxyPort,", Integer.valueOf(this.mProxyPort));
            SessionInfo sessionInfo = new SessionInfo(this.mConnectIp, this.mPort, this.mHost + "_" + this.mAppkey, this.mProxyIp, this.mProxyPort, strValueOf, this, this.mConnType.m14199c());
            sessionInfo.setConnectionTimeoutMs((int) (((float) this.mConnTimeout) * AbstractC21443p.m68864d()));
            if (this.mConnType.m14205i() || this.mConnType.m14206j() || this.mConnType.m14203g()) {
                sessionInfo.setCertHost(this.mIpToHost ? this.mIp : this.mRealHost);
            } else {
                int i12 = this.tnetPublicKey;
                if (i12 >= 0) {
                    sessionInfo.setPubKeySeqNum(i12);
                } else {
                    ConnType connType = this.mConnType;
                    InterfaceC19035a interfaceC19035a = this.iSecurity;
                    int iM14200d = connType.m14200d(interfaceC19035a != null ? interfaceC19035a.mo61037a() : true);
                    this.tnetPublicKey = iM14200d;
                    sessionInfo.setPubKeySeqNum(iM14200d);
                }
            }
            SpdySession spdySessionCreateSession = this.mAgent.createSession(sessionInfo);
            this.mSession = spdySessionCreateSession;
            if (spdySessionCreateSession.getRefCount() > 1) {
                ALog.m14359e(TAG, "get session ref count > 1!!!", this.mSeq, new Object[0]);
                notifyStatus(0, new C14152b(1));
                auth();
                return;
            }
            notifyStatus(1, null);
            this.mLastPingTime = System.currentTimeMillis();
            this.mSessionStat.isProxy = !TextUtils.isEmpty(this.mProxyIp) ? 1 : 0;
            SessionStatistic sessionStatistic = this.mSessionStat;
            sessionStatistic.isTunnel = "false";
            sessionStatistic.isBackground = AbstractC3018e.m14185i();
            this.mConnectedTime = 0L;
        } catch (Throwable th2) {
            notifyStatus(2, null);
            ALog.m14358d(TAG, "connect exception ", this.mSeq, th2, new Object[0]);
        }
    }

    @Override // anet.channel.AbstractC3021h
    public Runnable getRecvTimeOutRunnable() {
        return new RunnableC3028a();
    }

    @Override // org.android.spdy.SessionCb
    public byte[] getSSLMeta(SpdySession spdySession) {
        String domain = spdySession.getDomain();
        if (TextUtils.isEmpty(domain)) {
            ALog.m14360f(TAG, "get sslticket host is null", null, new Object[0]);
            return null;
        }
        try {
            InterfaceC19035a interfaceC19035a = this.iSecurity;
            if (interfaceC19035a == null) {
                return null;
            }
            return interfaceC19035a.mo61039c(this.mContext, SSL_TIKET_KEY2 + domain);
        } catch (Throwable th2) {
            ALog.m14358d(TAG, "getSSLMeta", null, th2, new Object[0]);
            return null;
        }
    }

    public void initConfig(C3010c c3010c) {
        if (c3010c != null) {
            this.mAppkey = c3010c.m14136i();
            this.iSecurity = c3010c.m14138m();
        }
    }

    public void initSessionInfo(C3024k c3024k) {
        if (c3024k != null) {
            this.dataFrameCb = c3024k.f10997f;
            this.auth = c3024k.f10995d;
            if (c3024k.f10993b) {
                this.mSessionStat.isKL = 1L;
                this.autoReCreate = true;
                InterfaceC15047d interfaceC15047d = c3024k.f10996e;
                this.heartbeat = interfaceC15047d;
                boolean z11 = c3024k.f10994c;
                this.isAccs = z11;
                if (interfaceC15047d == null) {
                    if (!z11 || AbstractC3009b.m14102c()) {
                        this.heartbeat = AbstractC15046c.m52594b();
                    } else {
                        this.heartbeat = AbstractC15046c.m52593a();
                    }
                }
            }
        }
        if (AbstractC3009b.m14107h() && this.heartbeat == null) {
            this.heartbeat = new RunnableC15048e();
        }
    }

    @Override // anet.channel.AbstractC3021h
    public boolean isAvailable() {
        return this.mStatus == 4;
    }

    @Override // anet.channel.AbstractC3021h
    public void onDisconnect() {
        this.mHasUnrevPing = false;
    }

    @Override // anet.channel.AbstractC3021h
    public void ping(boolean z11) {
        ping(z11, this.mReadTimeout);
    }

    @Override // org.android.spdy.SessionCb
    public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        String domain = spdySession.getDomain();
        if (!TextUtils.isEmpty(domain)) {
            try {
                InterfaceC19035a interfaceC19035a = this.iSecurity;
                if (interfaceC19035a != null) {
                    Context context = this.mContext;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(SSL_TIKET_KEY2);
                    sb2.append(domain);
                    return interfaceC19035a.mo61038b(context, sb2.toString(), bArr) ? 0 : -1;
                }
            } catch (Throwable th2) {
                ALog.m14358d(TAG, "putSSLMeta", null, th2, new Object[0]);
                return -1;
            }
        }
        return -1;
    }

    @Override // anet.channel.AbstractC3021h
    public InterfaceC18866a request(C18868c c18868c, InterfaceC3020g interfaceC3020g) throws JSONException {
        int i11;
        String str;
        SpdyRequest spdyRequest;
        C18869d c18869d = C18869d.f55044d;
        RequestStatistic requestStatistic = c18868c != null ? c18868c.f55027r : new RequestStatistic(this.mRealHost, null);
        requestStatistic.setConnType(this.mConnType);
        if (requestStatistic.start == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            requestStatistic.reqStart = jCurrentTimeMillis;
            requestStatistic.start = jCurrentTimeMillis;
        }
        requestStatistic.setIPAndPort(this.mConnectIp, this.mPort);
        requestStatistic.ipRefer = this.mConnStrategy.getIpSource();
        requestStatistic.ipType = this.mConnStrategy.getIpType();
        requestStatistic.unit = this.unit;
        if (c18868c == null || interfaceC3020g == null) {
            if (interfaceC3020g != null) {
                interfaceC3020g.onFinish(-102, AbstractC21430c.m68800b(-102), requestStatistic);
            }
            return c18869d;
        }
        try {
            if (this.mSession == null || !((i11 = this.mStatus) == 0 || i11 == 4)) {
                interfaceC3020g.onFinish(-301, AbstractC21430c.m68800b(-301), c18868c.f55027r);
                return c18869d;
            }
            if (this.mIpToHost) {
                c18868c.m60622u(this.mIp, this.mPort);
            }
            c18868c.m60623v(this.mConnType.m14207k());
            URL urlM60617p = c18868c.m60617p();
            if (ALog.m14361g(2)) {
                ALog.m14360f(TAG, "", c18868c.m60615n(), "request URL", urlM60617p.toString());
                ALog.m14360f(TAG, "", c18868c.m60615n(), "request Method", c18868c.m60612k());
                ALog.m14360f(TAG, "", c18868c.m60615n(), "request headers", c18868c.m60608g());
            }
            if (TextUtils.isEmpty(this.mProxyIp) || this.mProxyPort <= 0) {
                str = "";
                spdyRequest = new SpdyRequest(urlM60617p, c18868c.m60612k(), RequestPriority.DEFAULT_PRIORITY, -1, c18868c.m60606e());
            } else {
                str = "";
                spdyRequest = new SpdyRequest(urlM60617p, urlM60617p.getHost(), urlM60617p.getPort(), this.mProxyIp, this.mProxyPort, c18868c.m60612k(), RequestPriority.DEFAULT_PRIORITY, -1, c18868c.m60606e(), 0);
            }
            spdyRequest.setRequestRdTimeoutMs(c18868c.m60613l());
            Map<String, String> mapM60608g = c18868c.m60608g();
            if (mapM60608g.containsKey("Host")) {
                HashMap map = new HashMap(c18868c.m60608g());
                String strRemove = map.remove("Host");
                if (this.mIpToHost) {
                    strRemove = this.mIp;
                }
                map.put(":host", strRemove);
                spdyRequest.addHeaders(map);
            } else {
                spdyRequest.addHeaders(mapM60608g);
                spdyRequest.addHeader(":host", this.mIpToHost ? this.mIp : c18868c.m60609h());
            }
            SpdyDataProvider spdyDataProvider = new SpdyDataProvider(c18868c.m60605d());
            c18868c.f55027r.sendStart = System.currentTimeMillis();
            RequestStatistic requestStatistic2 = c18868c.f55027r;
            requestStatistic2.processTime = requestStatistic2.sendStart - c18868c.f55027r.start;
            int iSubmitRequest = this.mSession.submitRequest(spdyRequest, spdyDataProvider, this, new C3031d(c18868c, interfaceC3020g));
            if (ALog.m14361g(1)) {
                ALog.m14357c(TAG, str, c18868c.m60615n(), "streamId", Integer.valueOf(iSubmitRequest));
            }
            C18869d c18869d2 = new C18869d(this.mSession, iSubmitRequest, c18868c.m60615n());
            try {
                SessionStatistic sessionStatistic = this.mSessionStat;
                sessionStatistic.requestCount++;
                sessionStatistic.stdRCount++;
                this.mLastPingTime = System.currentTimeMillis();
                InterfaceC15047d interfaceC15047d = this.heartbeat;
                if (interfaceC15047d != null) {
                    interfaceC15047d.mo52591b();
                }
                if (this.mConnType.m14206j()) {
                    c18868c.f55027r.putExtra("QuicConnectionID", this.mSession.getQuicConnectionID());
                    c18868c.f55027r.quicConnectionID = this.mSession.getQuicConnectionID();
                }
                return c18869d2;
            } catch (SpdyErrorException e11) {
                e = e11;
                c18869d = c18869d2;
                if (e.SpdyErrorGetCode() == -1104 || e.SpdyErrorGetCode() == -1103) {
                    ALog.m14359e(TAG, "Send request on closed session!!!", this.mSeq, new Object[0]);
                    notifyStatus(6, new C14152b(2));
                }
                interfaceC3020g.onFinish(-300, AbstractC21430c.m68799a(-300, String.valueOf(e.SpdyErrorGetCode())), requestStatistic);
                return c18869d;
            } catch (Exception unused) {
                c18869d = c18869d2;
                interfaceC3020g.onFinish(-101, AbstractC21430c.m68800b(-101), requestStatistic);
                return c18869d;
            }
        } catch (SpdyErrorException e12) {
            e = e12;
        } catch (Exception unused2) {
        }
    }

    @Override // anet.channel.AbstractC3021h
    public void sendCustomFrame(int i11, byte[] bArr, int i12) {
        SpdySession spdySession;
        try {
            if (this.dataFrameCb == null) {
                return;
            }
            ALog.m14359e(TAG, "sendCustomFrame", this.mSeq, Constants.KEY_DATA_ID, Integer.valueOf(i11), "type", Integer.valueOf(i12));
            if (this.mStatus != 4 || (spdySession = this.mSession) == null) {
                ALog.m14359e(TAG, "sendCustomFrame", this.mSeq, "sendCustomFrame con invalid mStatus:" + this.mStatus);
                onDataFrameException(i11, -301, true, "session invalid");
                return;
            }
            if (bArr != null && bArr.length > 16384) {
                onDataFrameException(i11, -303, false, null);
                return;
            }
            spdySession.sendCustomControlFrame(i11, i12, 0, bArr == null ? 0 : bArr.length, bArr);
            SessionStatistic sessionStatistic = this.mSessionStat;
            sessionStatistic.requestCount++;
            sessionStatistic.cfRCount++;
            this.mLastPingTime = System.currentTimeMillis();
            InterfaceC15047d interfaceC15047d = this.heartbeat;
            if (interfaceC15047d != null) {
                interfaceC15047d.mo52591b();
            }
        } catch (SpdyErrorException e11) {
            ALog.m14358d(TAG, "sendCustomFrame error", this.mSeq, e11, new Object[0]);
            onDataFrameException(i11, -300, true, "SpdyErrorException: " + e11.toString());
        } catch (Exception e12) {
            ALog.m14358d(TAG, "sendCustomFrame error", this.mSeq, e12, new Object[0]);
            onDataFrameException(i11, -101, true, e12.toString());
        }
    }

    public void setTnetPublicKey(int i11) {
        this.tnetPublicKey = i11;
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        ALog.m14359e(TAG, "spdyCustomControlFrameFailCallback", this.mSeq, Constants.KEY_DATA_ID, Integer.valueOf(i11));
        onDataFrameException(i11, i12, true, "tnet error");
    }

    @Override // org.android.spdy.SessionCb
    public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) {
        ALog.m14359e(TAG, "[spdyCustomControlFrameRecvCallback]", this.mSeq, "len", Integer.valueOf(i14), "frameCb", this.dataFrameCb);
        if (ALog.m14361g(1) && i14 < 512) {
            String str = "";
            for (byte b11 : bArr) {
                str = str + Integer.toHexString(b11 & UByte.MAX_VALUE) + " ";
            }
            ALog.m14359e(TAG, null, this.mSeq, "str", str);
        }
        InterfaceC3011d interfaceC3011d = this.dataFrameCb;
        if (interfaceC3011d != null) {
            interfaceC3011d.onDataReceive(this, bArr, i11, i12);
        } else {
            ALog.m14359e(TAG, "AccsFrameCb is null", this.mSeq, new Object[0]);
            AbstractC0115a.m388b().mo392c(new ExceptionStatistic(-105, null, "rt"));
        }
        this.mSessionStat.inceptCount++;
        InterfaceC15047d interfaceC15047d = this.heartbeat;
        if (interfaceC15047d != null) {
            interfaceC15047d.mo52591b();
        }
    }

    @Override // org.android.spdy.SessionCb
    public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        if (ALog.m14361g(2)) {
            ALog.m14360f(TAG, "ping receive", this.mSeq, "Host", this.mHost, "id", Long.valueOf(j11));
        }
        if (j11 < 0) {
            return;
        }
        this.mHasUnrevPing = false;
        this.requestTimeoutCount = 0;
        InterfaceC15047d interfaceC15047d = this.heartbeat;
        if (interfaceC15047d != null) {
            interfaceC15047d.mo52591b();
        }
        handleCallbacks(128, null);
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) throws JSONException {
        ALog.m14359e(TAG, "spdySessionCloseCallback", this.mSeq, " errorCode:", Integer.valueOf(i11));
        InterfaceC15047d interfaceC15047d = this.heartbeat;
        if (interfaceC15047d != null) {
            interfaceC15047d.stop();
            this.heartbeat = null;
        }
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m14358d(TAG, "session clean up failed!", null, e11, new Object[0]);
            }
        }
        if (i11 == -3516) {
            C3045a c3045a = new C3045a();
            c3045a.f11111a = false;
            AbstractC3052h.m14339a().mo14329j(this.mRealHost, this.mConnStrategy, c3045a);
        }
        notifyStatus(6, new C14152b(2));
        if (superviseConnectInfo != null) {
            SessionStatistic sessionStatistic = this.mSessionStat;
            sessionStatistic.requestCount = superviseConnectInfo.reused_counter;
            sessionStatistic.liveTime = superviseConnectInfo.keepalive_period_second;
            try {
                if (this.mConnType.m14206j()) {
                    this.mSessionStat.extra = new JSONObject();
                    this.mSessionStat.extra.put("QuicConnectionID", this.mSession.getQuicConnectionID());
                    this.mSessionStat.extra.put("retransmissionRate", superviseConnectInfo.retransmissionRate);
                    this.mSessionStat.extra.put("lossRate", superviseConnectInfo.lossRate);
                    this.mSessionStat.extra.put("tlpCount", superviseConnectInfo.tlpCount);
                    this.mSessionStat.extra.put("rtoCount", superviseConnectInfo.rtoCount);
                }
            } catch (JSONException unused) {
            }
        }
        SessionStatistic sessionStatistic2 = this.mSessionStat;
        if (sessionStatistic2.errorCode == 0) {
            sessionStatistic2.errorCode = i11;
        }
        sessionStatistic2.lastPingInterval = (int) (System.currentTimeMillis() - this.mLastPingTime);
        AbstractC0115a.m388b().mo392c(this.mSessionStat);
        if (AbstractC20367b.m65196d(this.mSessionStat.f11065ip)) {
            AbstractC0115a.m388b().mo392c(new SessionMonitor(this.mSessionStat));
        }
        AbstractC0115a.m388b().mo390a(this.mSessionStat.getAlarmObject());
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.connectionTime = superviseConnectInfo.connectTime;
        sessionStatistic.sslTime = superviseConnectInfo.handshakeTime;
        sessionStatistic.sslCalTime = superviseConnectInfo.doHandshakeTime;
        sessionStatistic.netType = NetworkStatusHelper.m14279d();
        this.mConnectedTime = System.currentTimeMillis();
        notifyStatus(0, new C14152b(1));
        auth();
        ALog.m14359e(TAG, "spdySessionConnectCB connect", this.mSeq, "connectTime", Integer.valueOf(superviseConnectInfo.connectTime), "sslTime", Integer.valueOf(superviseConnectInfo.handshakeTime));
    }

    @Override // org.android.spdy.SessionCb
    public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
        if (spdySession != null) {
            try {
                spdySession.cleanUp();
            } catch (Exception e11) {
                ALog.m14358d(TAG, "[spdySessionFailedError]session clean up failed!", null, e11, new Object[0]);
            }
        }
        notifyStatus(2, new C14152b(256, i11, "tnet connect fail"));
        ALog.m14359e(TAG, null, this.mSeq, " errorId:", Integer.valueOf(i11));
        SessionStatistic sessionStatistic = this.mSessionStat;
        sessionStatistic.errorCode = i11;
        sessionStatistic.ret = 0;
        sessionStatistic.netType = NetworkStatusHelper.m14279d();
        AbstractC0115a.m388b().mo392c(this.mSessionStat);
        if (AbstractC20367b.m65196d(this.mSessionStat.f11065ip)) {
            AbstractC0115a.m388b().mo392c(new SessionMonitor(this.mSessionStat));
        }
        AbstractC0115a.m388b().mo390a(this.mSessionStat.getAlarmObject());
    }

    public void ping(boolean z11, int i11) {
        if (ALog.m14361g(1)) {
            ALog.m14357c(TAG, "ping", this.mSeq, Constants.KEY_HOST, this.mHost, "thread", Thread.currentThread().getName());
        }
        if (z11) {
            try {
                if (this.mSession == null) {
                    SessionStatistic sessionStatistic = this.mSessionStat;
                    if (sessionStatistic != null) {
                        sessionStatistic.closeReason = "session null";
                    }
                    ALog.m14359e(TAG, this.mHost + " session null", this.mSeq, new Object[0]);
                    close();
                    return;
                }
                int i12 = this.mStatus;
                if (i12 == 0 || i12 == 4) {
                    handleCallbacks(64, null);
                    if (this.mHasUnrevPing) {
                        return;
                    }
                    this.mHasUnrevPing = true;
                    this.mSessionStat.ppkgCount++;
                    this.mSession.submitPing();
                    if (ALog.m14361g(1)) {
                        ALog.m14357c(TAG, this.mHost + " submit ping ms:" + (System.currentTimeMillis() - this.mLastPingTime) + " force:" + z11, this.mSeq, new Object[0]);
                    }
                    setPingTimeout(i11);
                    this.mLastPingTime = System.currentTimeMillis();
                    InterfaceC15047d interfaceC15047d = this.heartbeat;
                    if (interfaceC15047d != null) {
                        interfaceC15047d.mo52591b();
                    }
                }
            } catch (SpdyErrorException e11) {
                if (e11.SpdyErrorGetCode() == -1104 || e11.SpdyErrorGetCode() == -1103) {
                    ALog.m14359e(TAG, "Send request on closed session!!!", this.mSeq, new Object[0]);
                    notifyStatus(6, new C14152b(2));
                }
                ALog.m14358d(TAG, "ping", this.mSeq, e11, new Object[0]);
            } catch (Exception e12) {
                ALog.m14358d(TAG, "ping", this.mSeq, e12, new Object[0]);
            }
        }
    }
}
