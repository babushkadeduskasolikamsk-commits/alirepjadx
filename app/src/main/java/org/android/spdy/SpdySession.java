package org.android.spdy;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;
import org.android.spdy.C19873c;
import org.android.spdy.NetWorkStatusUtil;
import org.android.spdy.SpdyProtocol;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import org.json.JSONException;
import org.json.JSONObject;
import uc0.AbstractC22202a;
import uc0.AbstractC22204c;

/* loaded from: classes6.dex */
public final class SpdySession {
    private static final String APPKEY_SPLIT = "_";
    public static final int CUSTOM_FRAME_QUIC_DGRAM_UNRELIABLE_CHANNEL_TYPE = 202;
    public static final int CUSTOM_FRAME_QUIC_RELIABLE_CHANNEL_TYPE = 201;
    private static final int DEFAULE_UNRELIABLECHANNEL_MSS = -1;
    static final int LIFECYCLE_CHANGED = 5;
    static final int NETWORK_CHANGED = 4;
    private static final String SCHEME_SPLIT = "://";
    private static final String TAG = "tnetsdk.SpdySession";
    private final SpdyAgent agent;
    private final String authority;
    private final String certHost;
    long connectTaskStartTime;
    SessionCustomExtraCb customExtraCb;
    private final String domain;
    Intenalcb intenalcb;
    private boolean isMultiPathCompensateEnable;
    private boolean isMultiPathParallelAddSpeedEnable;
    String mHost;
    private int mUsedProtocolMode;
    private int mode;
    int options;
    private final C19873c pptr4sessionNativePtr;
    private int pubkey_seqnum;
    private String seq;
    SessionCb sessionCallBack;
    private volatile long sessionNativePtr;
    private NetSparseArray<SpdyStreamContext> spdyStream;
    private String tunnelHost;
    private ArrayList<StrategyInfo> tunnelInfoArrayList;
    private Object userData;
    private final AtomicBoolean closed = new AtomicBoolean();
    private final AtomicBoolean sessionClearedFromSessionMgr = new AtomicBoolean(false);
    private boolean isInConnFastTimeoutWhiteList = false;
    private boolean isTunnelProxyClose = false;
    AtomicBoolean isAddInterfaceListen = new AtomicBoolean(false);
    AtomicBoolean isAddAppLifecycleListen = new AtomicBoolean(false);
    int unreliableChannelMss = -1;
    private JSONObject extra = null;
    private Object lock = new Object();
    private int streamcount = 1;
    volatile int refcount = 1;
    SuperviseConnectInfo mSuperviseConnectInfo = new SuperviseConnectInfo();
    private NetWorkStatusUtil.InterfaceC19861c NetworkStatusChangeListener = new C19869b();
    private AbstractC22202a.c LifecycleListener = new C19870c();

    public enum QosLevel {
        HIGHEST(1),
        HIGH(2),
        MEDIUM(3),
        NORMAL(4),
        LOW(5),
        LOWEST(6),
        DEFAULT_LEVEL(4);

        private int qosLevel;

        QosLevel(int i11) {
            this.qosLevel = i11;
        }

        public int getQosLevel() {
            return this.qosLevel;
        }
    }

    /* renamed from: org.android.spdy.SpdySession$a */
    public class C19868a implements C19873c.a {
        public C19868a() {
        }

        @Override // org.android.spdy.C19873c.a
        public void close(Object obj) {
            SpdySession spdySession = (SpdySession) obj;
            spdySession.NotifyNotInvokeAnyMoreN(spdySession.sessionNativePtr);
            spdySession.setSessionNativePtr(0L);
        }
    }

    /* renamed from: org.android.spdy.SpdySession$b */
    public class C19869b implements NetWorkStatusUtil.InterfaceC19861c {
        public C19869b() {
        }

        @Override // org.android.spdy.NetWorkStatusUtil.InterfaceC19861c
        /* renamed from: a */
        public void mo64101a(NetWorkStatusUtil.InterfaceStatus interfaceStatus, boolean z11) {
            int iSpdyErrorGetCode;
            if (AbstractC22202a.m70734d() && AbstractC22204c.m70817r() && interfaceStatus == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR && z11) {
                return;
            }
            int interfaceStatus2 = interfaceStatus.getInterfaceStatus() << 16;
            if (z11) {
                interfaceStatus2 |= 1;
            }
            try {
                iSpdyErrorGetCode = SpdySession.this.setOption(4, interfaceStatus2);
            } catch (SpdyErrorException e11) {
                iSpdyErrorGetCode = e11.SpdyErrorGetCode();
            } catch (Exception unused) {
                iSpdyErrorGetCode = 0;
            }
            spduLog.Tloge(SpdySession.TAG, SpdySession.this.getSessionSeq(), "[onNetworkStatusChanged]", "interface", Integer.valueOf(interfaceStatus.getInterfaceStatus()), "isAvaiable", Boolean.valueOf(z11), "changeValue", "0x" + Integer.toHexString(interfaceStatus2), "errcode", Integer.valueOf(iSpdyErrorGetCode));
        }
    }

    /* renamed from: org.android.spdy.SpdySession$c */
    public class C19870c implements AbstractC22202a.c {
        public C19870c() {
        }

        @Override // uc0.AbstractC22202a.c
        /* renamed from: a */
        public void mo64102a() {
            SpdySession.this.notifyLifecycleEvent(false);
        }

        @Override // uc0.AbstractC22202a.c
        /* renamed from: b */
        public void mo64103b() {
            SpdySession.this.notifyLifecycleEvent(true);
        }
    }

    public SpdySession(long j11, SpdyAgent spdyAgent, String str, String str2, String str3, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i11, int i12, Object obj, String str4, ArrayList<StrategyInfo> arrayList, boolean z11, boolean z12, int i13) {
        this.mHost = null;
        this.isMultiPathCompensateEnable = false;
        this.isMultiPathParallelAddSpeedEnable = false;
        this.connectTaskStartTime = 0L;
        this.options = 0;
        this.customExtraCb = null;
        this.sessionCallBack = null;
        this.pubkey_seqnum = 0;
        this.userData = null;
        this.mode = 0;
        this.tunnelInfoArrayList = null;
        this.spdyStream = null;
        this.sessionNativePtr = j11;
        C19873c c19873c = new C19873c(this);
        this.pptr4sessionNativePtr = c19873c;
        c19873c.m64116d(new C19868a());
        this.spdyStream = new NetSparseArray<>(5);
        this.intenalcb = new C19874d();
        this.agent = spdyAgent;
        this.authority = str;
        this.domain = str2;
        this.certHost = str3;
        this.sessionCallBack = sessionCb;
        this.customExtraCb = sessionCustomExtraCb;
        this.mode = i11;
        this.mUsedProtocolMode = i11;
        this.pubkey_seqnum = i12;
        this.userData = obj;
        this.tunnelHost = str4;
        this.tunnelInfoArrayList = arrayList;
        this.mHost = str2;
        try {
            int iIndexOf = str2.indexOf(APPKEY_SPLIT);
            if (iIndexOf > 0) {
                this.mHost = str2.substring(str2.indexOf(SCHEME_SPLIT) + 3, iIndexOf);
            }
        } catch (Throwable unused) {
        }
        this.isMultiPathParallelAddSpeedEnable = z12;
        this.isMultiPathCompensateEnable = z11;
        this.options = i13;
        this.connectTaskStartTime = System.currentTimeMillis();
        this.closed.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public native int NotifyNotInvokeAnyMoreN(long j11);

    private int closeprivate() {
        synchronized (this.lock) {
            try {
                if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                    this.agent.clearSpdySession(this.authority, this.domain, this.mode, this.options);
                }
                unRegisterNetworkStatusChangeListener();
                unRegisterAppLifecycleListener();
                SpdyStreamContext[] allStreamCb = getAllStreamCb();
                if (allStreamCb != null) {
                    for (SpdyStreamContext spdyStreamContext : allStreamCb) {
                        spduLog.Logi(TAG, "[spdyStreamCloseCallback] unfinished stm=", spdyStreamContext.streamId);
                        spdyStreamContext.callBack.spdyStreamCloseCallback(this, spdyStreamContext.streamId, TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS, spdyStreamContext.streamContext, null);
                    }
                }
                this.spdyStream.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return 0;
    }

    private String getAuthority() {
        return this.authority;
    }

    private StrategyInfo getStrategyInfoBySeq(int i11) {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList != null && arrayList != Collections.EMPTY_LIST) {
            for (int i12 = 0; i12 < this.tunnelInfoArrayList.size(); i12++) {
                StrategyInfo strategyInfo = this.tunnelInfoArrayList.get(i12);
                if (strategyInfo.getTunnelStrategySeq() == i11) {
                    return strategyInfo;
                }
            }
        }
        return null;
    }

    private void putExtra(String str, Object obj) throws JSONException {
        try {
            if (this.extra == null) {
                this.extra = new JSONObject();
            }
            this.extra.put(str, obj);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private native int sendCustomControlFrameN(long j11, int i11, int i12, int i13, int i14, int i15, int i16, byte[] bArr);

    private native int sendHeadersN(long j11, int i11, String[] strArr, boolean z11);

    private void sessionIsOpen() {
        if (this.closed.get()) {
            throw new SpdyErrorException("session is already closed: -1104", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
    }

    private native int setOptionN(long j11, int i11, int i12);

    private native int streamCloseN(long j11, int i11, int i12);

    private native int streamSendDataN(long j11, int i11, byte[] bArr, int i12, int i13, boolean z11);

    private native int submitBioPingN(long j11);

    private native int submitPingN(long j11);

    private native int submitRequestN(long j11, String str, byte b11, String[] strArr, byte[] bArr, boolean z11, int i11, int i12, int i13, int i14);

    public void checkWifiConsecutiveFailStatus(int i11) {
        if (NetWorkStatusUtil.m64095h()) {
            if (i11 == -2003 || i11 == -5004 || ((isTunnel() && i11 == -4993) || (i11 == -2002 && this.mSuperviseConnectInfo.connRecvSize == 0 && this.connectTaskStartTime > 0 && System.currentTimeMillis() - this.connectTaskStartTime > DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS))) {
                SpdyAgent.wifiConsecutiveFailCount++;
            }
        }
    }

    public int cleanUp() {
        spduLog.Logd(TAG, "[SpdySession.cleanUp] - ");
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        this.agent.removeSession(this);
        return closeprivate();
    }

    public void clearAllStreamCb() {
        spduLog.Logd(TAG, "[SpdySession.clearAllStreamCb] - ");
        synchronized (this.lock) {
            this.spdyStream.clear();
        }
    }

    public int closeInternal() {
        if (this.closed.getAndSet(true)) {
            return 0;
        }
        return closeprivate();
    }

    public int closeSession() {
        int iCloseSession;
        spduLog.Logd(TAG, "[SpdySession.closeSession] - ");
        unRegisterNetworkStatusChangeListener();
        unRegisterAppLifecycleListener();
        synchronized (this.lock) {
            iCloseSession = 0;
            if (!this.sessionClearedFromSessionMgr.getAndSet(true)) {
                spduLog.Logd(TAG, "[SpdySession.closeSession] - ", this.authority);
                this.agent.clearSpdySession(this.authority, this.domain, this.mode, this.options);
                if (this.pptr4sessionNativePtr.m64113a()) {
                    try {
                        try {
                            iCloseSession = this.agent.closeSession(this.sessionNativePtr);
                        } catch (UnsatisfiedLinkError e11) {
                            e11.printStackTrace();
                        }
                    } finally {
                        this.pptr4sessionNativePtr.m64114b();
                    }
                } else {
                    iCloseSession = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
                }
            }
        }
        return iCloseSession;
    }

    public SpdyStreamContext[] getAllStreamCb() {
        SpdyStreamContext[] spdyStreamContextArr;
        synchronized (this.lock) {
            try {
                int size = this.spdyStream.size();
                if (size > 0) {
                    spdyStreamContextArr = new SpdyStreamContext[size];
                    this.spdyStream.toArray(spdyStreamContextArr);
                } else {
                    spdyStreamContextArr = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return spdyStreamContextArr;
    }

    public int getConnectFastTimeout(int i11) {
        long jM70795g;
        int i12;
        boolean z11 = AbstractC22204c.m70819s(this.mHost) || AbstractC22204c.m70819s(this.certHost);
        setConnFastTimeoutWhiteListStats(z11);
        if (!AbstractC22204c.m70813p() || !AbstractC22204c.m70811o() || !z11) {
            return i11;
        }
        if (isQUIC()) {
            if (i11 <= 0 || AbstractC22204c.m70789d() < i11) {
                jM70795g = AbstractC22204c.m70789d();
                i12 = (int) jM70795g;
            }
            i12 = i11;
        } else {
            if (i11 <= 0 || AbstractC22204c.m70795g() < i11) {
                jM70795g = AbstractC22204c.m70795g();
                i12 = (int) jM70795g;
            }
            i12 = i11;
        }
        spduLog.Tloge(TAG, "", "In connect fast timeout white list", "demain", this.domain, "certHost", this.certHost, "protocol", Integer.valueOf(this.mode), "connTimeoutMs", Integer.valueOf(i11), "changeTimeout", Integer.valueOf(i12));
        return i12;
    }

    public String getConnectInfoOnConnected() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append("mode=");
        sb2.append(this.mode);
        sb2.append(",connectTime=");
        sb2.append(this.mSuperviseConnectInfo.connectTime);
        sb2.append(",handshakeTime=");
        sb2.append(this.mSuperviseConnectInfo.handshakeTime);
        sb2.append(",doHandshakeTime=");
        sb2.append(this.mSuperviseConnectInfo.doHandshakeTime);
        sb2.append(",isForceCellular=");
        sb2.append(this.mSuperviseConnectInfo.isForceCellular);
        if (isQUIC()) {
            sb2.append(",scid=");
            sb2.append(this.mSuperviseConnectInfo.scid);
            sb2.append(",dcid=");
            sb2.append(this.mSuperviseConnectInfo.dcid);
            sb2.append(",ccType=");
            sb2.append(this.mSuperviseConnectInfo.congControlKind);
            sb2.append(",try0RTT=");
            sb2.append(this.mSuperviseConnectInfo.isQuicTry0RTT);
            if (isTunnel()) {
                sb2.append(",isTlClose=");
                sb2.append(this.isTunnelProxyClose);
                sb2.append(",tlType=");
                sb2.append(this.mSuperviseConnectInfo.tunnelType);
                sb2.append(",tlScid=");
                sb2.append(this.mSuperviseConnectInfo.tunnelScid);
                sb2.append(",tlDcid=");
                sb2.append(this.mSuperviseConnectInfo.tunnelDcid);
                sb2.append(",tlConnectTime=");
                sb2.append(this.mSuperviseConnectInfo.tunnelConnectTime);
                if (this.mSuperviseConnectInfo.tunnelInfo != null) {
                    sb2.append(",tlIp=");
                    sb2.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyHost());
                    sb2.append(",tlPort=");
                    sb2.append(this.mSuperviseConnectInfo.tunnelInfo.getTunnelStrategyPort());
                    sb2.append(",tlStrategyStatus=");
                    sb2.append(this.mSuperviseConnectInfo.currStrategyStatus);
                }
            }
        }
        return sb2.toString();
    }

    public String getConnectInfoOnDisConnected() {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(getConnectInfoOnConnected());
        sb2.append(",reusedCnt=");
        sb2.append(this.mSuperviseConnectInfo.reused_counter);
        sb2.append(",keepAlive=");
        sb2.append(this.mSuperviseConnectInfo.keepalive_period_second);
        sb2.append(",srtt=");
        sb2.append(this.mSuperviseConnectInfo.srtt);
        sb2.append(",sendSz=");
        sb2.append(this.mSuperviseConnectInfo.connSendSize);
        sb2.append(",recvSz=");
        sb2.append(this.mSuperviseConnectInfo.connRecvSize);
        sb2.append(",recvMax=");
        sb2.append(this.mSuperviseConnectInfo.recvPacketMax);
        sb2.append(",sendPktCnt=");
        sb2.append(this.mSuperviseConnectInfo.sendPacketCount);
        sb2.append(",recvPktCnt=");
        sb2.append(this.mSuperviseConnectInfo.recvPacketCount);
        sb2.append(",connRdIdleTime=");
        sb2.append(this.mSuperviseConnectInfo.connLastRdEventIdleTime);
        sb2.append(",datagramMss=");
        sb2.append(this.unreliableChannelMss);
        if (isQUIC()) {
            sb2.append(",retransRate=");
            sb2.append(this.mSuperviseConnectInfo.retransmissionRate);
            sb2.append(",tlpCnt=");
            sb2.append(this.mSuperviseConnectInfo.tlpCount);
            sb2.append(",rtoCnt=");
            sb2.append(this.mSuperviseConnectInfo.rtoCount);
            sb2.append(",sendCnt=");
            sb2.append(this.mSuperviseConnectInfo.sendCount);
            sb2.append(",recvCnt=");
            sb2.append(this.mSuperviseConnectInfo.recvCount);
            sb2.append(",lossRate=");
            sb2.append(this.mSuperviseConnectInfo.lossRate);
            sb2.append(",0RttStatus=");
            sb2.append(this.mSuperviseConnectInfo.xqc0RttStatus);
            sb2.append(",multiNet=");
            sb2.append(this.mSuperviseConnectInfo.multiNetStatus);
            sb2.append(",mpStatus=");
            sb2.append(this.mSuperviseConnectInfo.mpquicStatus);
            sb2.append(",sendWeight=");
            sb2.append(this.mSuperviseConnectInfo.defaultPathSendWeight);
            sb2.append(",recvWeight=");
            sb2.append(this.mSuperviseConnectInfo.defaultPathRecvWeight);
            sb2.append(",mpPathInfo=");
            sb2.append(this.mSuperviseConnectInfo.mpquicPathInfo);
            if (isTunnel()) {
                sb2.append(",tl0RTTStatus=");
                sb2.append(this.mSuperviseConnectInfo.tunnel0RTTStatus);
                sb2.append(",tlRetryTimes=");
                sb2.append(this.mSuperviseConnectInfo.tunnelRetryTimes);
                sb2.append(",tlDegraded=");
                sb2.append(this.mSuperviseConnectInfo.tunnelDegraded);
                sb2.append(",tlErrorCode=");
                sb2.append(this.mSuperviseConnectInfo.tunnelErrorCode);
            }
        }
        sb2.append(",");
        sb2.append(getExternStat());
        return sb2.toString();
    }

    public String getDomain() {
        return this.domain;
    }

    public String getExternStat() throws JSONException {
        putExtra("quicLoadAB", Boolean.valueOf(AbstractC22204c.m70762F()));
        putExtra("quicLoad", Boolean.valueOf(SpdyAgent.checkQuicLoadSucc()));
        JSONObject jSONObject = this.extra;
        return jSONObject != null ? jSONObject.toString() : "null";
    }

    public int getMode() {
        return this.mode;
    }

    public int getRefCount() {
        return this.refcount;
    }

    public String getSessionSeq() {
        if (TextUtils.isEmpty(this.seq)) {
            this.seq = Integer.toHexString(hashCode());
        }
        return this.seq;
    }

    public SpdyStreamContext getSpdyStream(int i11) {
        SpdyStreamContext spdyStreamContext;
        if (i11 <= 0) {
            return null;
        }
        synchronized (this.lock) {
            spdyStreamContext = this.spdyStream.get(i11);
        }
        return spdyStreamContext;
    }

    public byte[] getTunnelInfoBytes() {
        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
        if (arrayList == null || arrayList == Collections.EMPTY_LIST || arrayList.size() == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.tunnelInfoArrayList.size(); i11++) {
            sb2.append(this.tunnelInfoArrayList.get(i11).infoToString());
            sb2.append("/");
        }
        return sb2.toString().getBytes();
    }

    public int getUsedProtocolMode() {
        return this.mUsedProtocolMode;
    }

    public Object getUserData() {
        return this.userData;
    }

    public void increRefCount() {
        this.refcount++;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isConnectTryForceCellular(boolean r5) {
        /*
            r4 = this;
            r0 = 0
            boolean r1 = uc0.AbstractC22204c.m70756C()     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L41
            boolean r1 = r4.isMultiPathCompensateEnable     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L41
            java.lang.String r1 = r4.mHost     // Catch: java.lang.Exception -> L41
            boolean r1 = uc0.AbstractC22204c.m70831y(r1)     // Catch: java.lang.Exception -> L41
            if (r1 != 0) goto L14
            goto L41
        L14:
            boolean r1 = org.android.spdy.NetWorkStatusUtil.m64095h()     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L41
            android.net.Network r1 = org.android.spdy.NetWorkStatusUtil.f58600a     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L41
            boolean r1 = uc0.AbstractC22202a.m70734d()     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L2b
            boolean r1 = uc0.AbstractC22204c.m70817r()     // Catch: java.lang.Exception -> L41
            if (r1 == 0) goto L2b
            goto L41
        L2b:
            boolean r1 = uc0.AbstractC22204c.m70815q()     // Catch: java.lang.Exception -> L41
            r2 = 1
            if (r1 == 0) goto L39
            int r1 = org.android.spdy.SpdyAgent.wifiConsecutiveFailCount     // Catch: java.lang.Exception -> L41
            r3 = 2
            if (r1 < r3) goto L39
            r1 = 1
            goto L3a
        L39:
            r1 = 0
        L3a:
            if (r5 != 0) goto L40
            if (r1 == 0) goto L3f
            goto L40
        L3f:
            return r0
        L40:
            return r2
        L41:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.spdy.SpdySession.isConnectTryForceCellular(boolean):boolean");
    }

    public boolean isForceUseCellular() {
        return this.mSuperviseConnectInfo.isForceCellular == 1;
    }

    public boolean isHTTP3() {
        return (this.mode & 256) != 0;
    }

    public boolean isMultiPathMode() {
        return ((this.mode & 2048) == 0 && (this.mUsedProtocolMode & 2048) == 0) ? false : true;
    }

    public boolean isQUIC() {
        return isHTTP3() || (this.mode & 4) != 0;
    }

    public boolean isQuicTry0RTT() {
        return this.mSuperviseConnectInfo.isQuicTry0RTT == 1;
    }

    public boolean isTunnel() {
        return (this.mode & 512) != 0;
    }

    public boolean isTunnelProxyClose() {
        return this.isTunnelProxyClose;
    }

    public void notifyLifecycleEvent(boolean z11) {
        try {
            if (AbstractC22204c.m70817r() && isQUIC() && isMultiPathMode() && NetWorkStatusUtil.m64093f()) {
                setOption(5, z11 ? 1 : 0);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x01a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void preProcessProtocol(byte[] r17, java.lang.String r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.spdy.SpdySession.preProcessProtocol(byte[], java.lang.String):void");
    }

    public int putSpdyStreamCtx(SpdyStreamContext spdyStreamContext) {
        int i11;
        synchronized (this.lock) {
            i11 = this.streamcount;
            this.streamcount = i11 + 1;
            this.spdyStream.put(i11, spdyStreamContext);
        }
        return i11;
    }

    public void registerAppLifecycleListenerListener() {
        if (this.isAddAppLifecycleListen.getAndSet(true)) {
            return;
        }
        AbstractC22202a.m70738h(this.LifecycleListener);
    }

    public void registerNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(true)) {
            return;
        }
        NetWorkStatusUtil.m64088a(this.NetworkStatusChangeListener);
    }

    public void releasePptr() {
        this.pptr4sessionNativePtr.m64115c();
    }

    public void removeSpdyStream(int i11) {
        if (i11 > 0) {
            synchronized (this.lock) {
                this.spdyStream.remove(i11);
            }
        }
    }

    public int sendCustomControlFrame(int i11, int i12, int i13, int i14, byte[] bArr) throws SpdyErrorException {
        return sendCustomControlFrame(SpdyProtocol.DataChannel.ReliableChannel, QosLevel.DEFAULT_LEVEL, i11, i12, i13, i14, bArr);
    }

    public void setConnFastTimeoutWhiteListStats(boolean z11) {
        this.isInConnFastTimeoutWhiteList = z11;
    }

    public void setMode(int i11) {
        this.mode = i11;
    }

    public int setOption(int i11, int i12) throws SpdyErrorException {
        int optionN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.m64113a()) {
            optionN = setOptionN(this.sessionNativePtr, i11, i12);
            this.pptr4sessionNativePtr.m64114b();
        } else {
            optionN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (optionN == 0) {
            return optionN;
        }
        throw new SpdyErrorException("setOption error: " + optionN, optionN);
    }

    public void setSessionNativePtr(long j11) {
        this.sessionNativePtr = j11;
    }

    public void setSuperviseConnectInfoOnConnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        StrategyInfo strategyInfoBySeq;
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo2.connectTime = superviseConnectInfo.connectTime;
        superviseConnectInfo2.retryTimes = superviseConnectInfo.retryTimes;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        superviseConnectInfo2.isForceCellular = superviseConnectInfo.isForceCellular;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.scid = superviseConnectInfo.scid;
            superviseConnectInfo3.dcid = superviseConnectInfo.dcid;
            superviseConnectInfo3.congControlKind = superviseConnectInfo.congControlKind;
            superviseConnectInfo3.isQuicTry0RTT = superviseConnectInfo.isQuicTry0RTT;
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.currStrategySeq = superviseConnectInfo.currStrategySeq;
                superviseConnectInfo4.currStrategyStatus = superviseConnectInfo.currStrategyStatus;
                superviseConnectInfo4.tunnelScid = superviseConnectInfo.tunnelScid;
                superviseConnectInfo4.tunnelDcid = superviseConnectInfo.tunnelDcid;
                superviseConnectInfo4.tunnelConnectTime = superviseConnectInfo.tunnelConnectTime;
                superviseConnectInfo4.tunnelType = superviseConnectInfo.tunnelType;
                try {
                    if (this.isTunnelProxyClose) {
                        ArrayList<StrategyInfo> arrayList = this.tunnelInfoArrayList;
                        strategyInfoBySeq = (arrayList == null || arrayList == Collections.EMPTY_LIST) ? null : arrayList.get(0);
                    } else {
                        strategyInfoBySeq = getStrategyInfoBySeq(superviseConnectInfo.currStrategySeq);
                        if (strategyInfoBySeq != null) {
                            strategyInfoBySeq.setStrategyStatus(superviseConnectInfo.currStrategyStatus);
                        }
                    }
                    SuperviseConnectInfo superviseConnectInfo5 = this.mSuperviseConnectInfo;
                    superviseConnectInfo.tunnelInfo = strategyInfoBySeq;
                    superviseConnectInfo5.tunnelInfo = strategyInfoBySeq;
                } catch (Exception unused) {
                }
            }
        }
    }

    public void setSuperviseConnectInfoOnDisconnectedCB(SuperviseConnectInfo superviseConnectInfo) {
        if (superviseConnectInfo == null) {
            return;
        }
        SuperviseConnectInfo superviseConnectInfo2 = this.mSuperviseConnectInfo;
        superviseConnectInfo2.reused_counter = superviseConnectInfo.reused_counter;
        superviseConnectInfo2.keepalive_period_second = superviseConnectInfo.keepalive_period_second;
        superviseConnectInfo2.timeout = superviseConnectInfo.timeout;
        superviseConnectInfo2.handshakeTime = superviseConnectInfo.handshakeTime;
        superviseConnectInfo2.doHandshakeTime = superviseConnectInfo.doHandshakeTime;
        superviseConnectInfo2.sessionTicketReused = superviseConnectInfo.sessionTicketReused;
        superviseConnectInfo2.srtt = superviseConnectInfo.srtt;
        superviseConnectInfo2.connRecvSize = superviseConnectInfo.connRecvSize;
        superviseConnectInfo2.connSendSize = superviseConnectInfo.connSendSize;
        superviseConnectInfo2.recvPacketCount = superviseConnectInfo.recvPacketCount;
        superviseConnectInfo2.sendPacketCount = superviseConnectInfo.sendPacketCount;
        superviseConnectInfo2.recvPacketMax = superviseConnectInfo.recvPacketMax;
        superviseConnectInfo2.connLastRdEventIdleTime = superviseConnectInfo.connLastRdEventIdleTime;
        if (isQUIC()) {
            SuperviseConnectInfo superviseConnectInfo3 = this.mSuperviseConnectInfo;
            superviseConnectInfo3.retransmissionRate = superviseConnectInfo.retransmissionRate;
            superviseConnectInfo3.lossRate = superviseConnectInfo.lossRate;
            superviseConnectInfo3.tlpCount = superviseConnectInfo.tlpCount;
            superviseConnectInfo3.rtoCount = superviseConnectInfo.rtoCount;
            superviseConnectInfo3.sendCount = superviseConnectInfo.sendCount;
            superviseConnectInfo3.recvCount = superviseConnectInfo.recvCount;
            superviseConnectInfo3.xqc0RttStatus = superviseConnectInfo.xqc0RttStatus;
            superviseConnectInfo3.multiNetStatus = superviseConnectInfo.multiNetStatus;
            superviseConnectInfo3.mpquicStatus = superviseConnectInfo.mpquicStatus;
            superviseConnectInfo3.defaultPathRecvWeight = superviseConnectInfo.defaultPathRecvWeight;
            superviseConnectInfo3.defaultPathSendWeight = superviseConnectInfo.defaultPathSendWeight;
            superviseConnectInfo3.mpquicPathInfo = superviseConnectInfo.mpquicPathInfo;
            if (isTunnel()) {
                SuperviseConnectInfo superviseConnectInfo4 = this.mSuperviseConnectInfo;
                superviseConnectInfo4.tunnel0RTTStatus = superviseConnectInfo.tunnel0RTTStatus;
                if (superviseConnectInfo4.tunnelErrorCode == -1) {
                    superviseConnectInfo4.tunnelErrorCode = superviseConnectInfo.tunnelErrorCode;
                }
                if (superviseConnectInfo4.tunnelDegraded == -1) {
                    superviseConnectInfo4.tunnelDegraded = superviseConnectInfo.tunnelDegraded;
                }
                superviseConnectInfo4.tunnelRetryTimes = superviseConnectInfo.tunnelRetryTimes;
            }
        }
    }

    public void setTunnelProxyClose(boolean z11) {
        this.isTunnelProxyClose = z11;
    }

    public int streamReset(long j11, int i11) throws SpdyErrorException {
        int iStreamCloseN;
        sessionIsOpen();
        spduLog.Logd(TAG, "[SpdySession.streamReset] - ");
        if (this.pptr4sessionNativePtr.m64113a()) {
            iStreamCloseN = streamCloseN(this.sessionNativePtr, (int) j11, i11);
            this.pptr4sessionNativePtr.m64114b();
        } else {
            iStreamCloseN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iStreamCloseN == 0) {
            return iStreamCloseN;
        }
        throw new SpdyErrorException("streamReset error: " + iStreamCloseN, iStreamCloseN);
    }

    @Deprecated
    public int submitBioPing() throws SpdyErrorException {
        int iSubmitBioPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.m64113a()) {
            iSubmitBioPingN = submitBioPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.m64114b();
        } else {
            iSubmitBioPingN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitBioPingN == 0) {
            return iSubmitBioPingN;
        }
        throw new SpdyErrorException("submitBioPing error: " + iSubmitBioPingN, iSubmitBioPingN);
    }

    public int submitPing() throws SpdyErrorException {
        int iSubmitPingN;
        sessionIsOpen();
        if (this.pptr4sessionNativePtr.m64113a()) {
            iSubmitPingN = submitPingN(this.sessionNativePtr);
            this.pptr4sessionNativePtr.m64114b();
        } else {
            iSubmitPingN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitPingN == 0) {
            return iSubmitPingN;
        }
        throw new SpdyErrorException("submitPing error: " + iSubmitPingN, iSubmitPingN);
    }

    public int submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Spdycb spdycb) throws SpdyErrorException {
        int iSubmitRequestN;
        if (spdyRequest == null || obj == null || spdyRequest.getUrl() == null) {
            throw new SpdyErrorException("submitRequest error: -1102", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        sessionIsOpen();
        if (AbstractC22204c.m70754B() && AbstractC22204c.m70833z() && this.isMultiPathParallelAddSpeedEnable && isMultiPathMode() && AbstractC22204c.m70825v(spdyRequest.getUrl())) {
            spdyRequest.setRequestPriority(RequestPriority.HIGHEST);
            spduLog.Tloge(TAG, getSessionSeq(), "In mpquic request add speed url white list", "url", spdyRequest.getUrlPath(), Log.FIELD_NAME_PRIORITY, Integer.valueOf(spdyRequest.getPriority()));
        }
        byte[] bArrDataproviderToByteArray = SpdyAgent.dataproviderToByteArray(spdyRequest, spdyDataProvider);
        if (bArrDataproviderToByteArray != null && bArrDataproviderToByteArray.length <= 0) {
            bArrDataproviderToByteArray = null;
        }
        byte[] bArr = bArrDataproviderToByteArray;
        boolean z11 = spdyDataProvider != null ? spdyDataProvider.finished : true;
        SpdyStreamContext spdyStreamContext = new SpdyStreamContext(obj, spdycb);
        int iPutSpdyStreamCtx = putSpdyStreamCtx(spdyStreamContext);
        String[] strArrMapToByteArray = SpdyAgent.mapToByteArray(spdyRequest.getHeaders());
        spdyRequest.doRequestTimeoutCheckAndOptimize();
        if (this.pptr4sessionNativePtr.m64113a()) {
            iSubmitRequestN = submitRequestN(this.sessionNativePtr, spdyRequest.getUrlPath(), (byte) spdyRequest.getPriority(), strArrMapToByteArray, bArr, z11, iPutSpdyStreamCtx, spdyRequest.getRequestTimeoutMs(), spdyRequest.getRequestRdTimeoutMs(), spdyRequest.getBodyRdTimeoutMs());
            this.pptr4sessionNativePtr.m64114b();
        } else {
            iSubmitRequestN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSubmitRequestN >= 0) {
            spdyStreamContext.streamId = iSubmitRequestN;
            return iSubmitRequestN;
        }
        removeSpdyStream(iPutSpdyStreamCtx);
        throw new SpdyErrorException("submitRequest error: " + iSubmitRequestN, iSubmitRequestN);
    }

    public void unRegisterAppLifecycleListener() {
        if (this.isAddAppLifecycleListen.getAndSet(false)) {
            AbstractC22202a.m70739i(this.LifecycleListener);
        }
    }

    public void unRegisterNetworkStatusChangeListener() {
        if (this.isAddInterfaceListen.getAndSet(false)) {
            NetWorkStatusUtil.m64099l(this.NetworkStatusChangeListener);
        }
    }

    public int sendCustomControlFrame(SpdyProtocol.DataChannel dataChannel, QosLevel qosLevel, int i11, int i12, int i13, int i14, byte[] bArr) throws SpdyErrorException {
        SpdyProtocol.DataChannel dataChannel2;
        int iSendCustomControlFrameN;
        int i15;
        byte[] bArr2 = bArr;
        sessionIsOpen();
        if (bArr2 != null && bArr2.length <= 0) {
            bArr2 = null;
        }
        byte[] bArr3 = bArr2;
        int i16 = this.mode;
        if ((i16 & 256) == 0 || (i16 & 16) == 0) {
            dataChannel2 = dataChannel;
        } else {
            dataChannel2 = dataChannel;
            boolean z11 = dataChannel2 == SpdyProtocol.DataChannel.UnreliableChannel && i14 > (i15 = this.unreliableChannelMss) && i15 != -1;
            spduLog.Tloge(TAG, getSessionSeq(), "[accs2][sendCustomFrame]", Constants.KEY_DATA_ID, Integer.valueOf(i11), "channel", Integer.valueOf(dataChannel2.getDataChannelInt()), "qos", Integer.valueOf(qosLevel.getQosLevel()), "len", Integer.valueOf(i14), "mss", Integer.valueOf(this.unreliableChannelMss), "type", Integer.valueOf(i12), "drop", Boolean.valueOf(z11));
            if (z11) {
                throw new SpdyErrorException("length " + i14 + " exceeds Mss:" + this.unreliableChannelMss, TnetStatusCode.EASY_SPDY_FRAME_TOO_LARGE);
            }
        }
        spduLog.Logi("tnet-jni", "[sendCustomControlFrame] - type: ", i12);
        if (this.pptr4sessionNativePtr.m64113a()) {
            iSendCustomControlFrameN = sendCustomControlFrameN(this.sessionNativePtr, dataChannel2.getDataChannelInt(), qosLevel.getQosLevel(), i11, i12, i13, i14, bArr3);
            this.pptr4sessionNativePtr.m64114b();
        } else {
            iSendCustomControlFrameN = TnetStatusCode.EASY_REASON_CONN_NOT_EXISTS;
        }
        if (iSendCustomControlFrameN == 0) {
            return iSendCustomControlFrameN;
        }
        throw new SpdyErrorException("sendCustomControlFrame error: " + iSendCustomControlFrameN, iSendCustomControlFrameN);
    }
}
