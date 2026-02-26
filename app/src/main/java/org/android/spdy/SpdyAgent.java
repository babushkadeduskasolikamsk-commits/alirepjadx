package org.android.spdy;

import android.content.Context;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.UByte;
import kotlin.text.Typography;
import org.android.netutil.UtilTool;
import org.android.spdy.NetWorkStatusUtil;
import uc0.AbstractC22202a;
import uc0.AbstractC22203b;
import uc0.AbstractC22204c;
import uc0.AbstractC22205d;

/* loaded from: classes3.dex */
public final class SpdyAgent {

    @Deprecated
    public static final int ACCS_ONLINE_SERVER = 1;

    @Deprecated
    public static final int ACCS_TEST_SERVER = 0;
    private static final String CACHE_TIME_SPLIT = "@@@";
    private static final int JNI_ERR = -1;
    private static final int JNI_OK = 0;
    private static final int KB32 = 32768;
    private static final int KB8 = 8192;
    private static final int MAX_SPDY_SESSION_COUNT = 50;
    private static final int MB5 = 5242880;
    private static final String TAG = "tnetsdk.SpdyAgent";
    private static final Object domainHashLock;
    private static final HashMap<String, Integer> domainHashMap;
    public static volatile boolean enableDebug = false;
    public static volatile boolean enableTimeGaurd = false;
    private static volatile SpdyAgent gSingleInstance = null;
    public static volatile boolean loadQuicSucc = true;
    private static final Object loadSolock = new Object();
    private static volatile boolean loadSucc = false;

    /* renamed from: r */
    private static final Lock f58605r;
    private static final ReentrantReadWriteLock rwLock;
    private static int totalDomain;

    /* renamed from: w */
    private static final Lock f58606w;
    static volatile int wifiConsecutiveFailCount;
    private AccsSSLCallback accsSSLCallback;
    private long agentNativePtr;
    private Context context;
    private final AtomicBoolean isAgentClosed = new AtomicBoolean();
    private String proxyUsername = null;
    private String proxyPassword = null;
    private final HashMap<String, SpdySession> sessionMgr = new HashMap<>(5);
    private final LinkedList<SpdySession> sessionQueue = new LinkedList<>();
    private final QuicCacher xqcCache = new SecurityGuardCacherImp();
    private volatile boolean enable_header_cache = true;

    /* renamed from: org.android.spdy.SpdyAgent$a */
    /* loaded from: classes6.dex */
    public class RunnableC19863a implements Runnable {
        public RunnableC19863a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SpdyAgent.this.InitializeSecurityStuff();
            spduLog.Tloge(SpdyAgent.TAG, null, "quic async init cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        }
    }

    /* renamed from: org.android.spdy.SpdyAgent$b */
    /* loaded from: classes6.dex */
    public class RunnableC19864b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f58608a;

        /* renamed from: b */
        public final /* synthetic */ String f58609b;

        public RunnableC19864b(String str, String str2) {
            this.f58608a = str;
            this.f58609b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpdyAgent.this.xqcCache.store(this.f58608a, this.f58609b);
        }
    }

    /* renamed from: org.android.spdy.SpdyAgent$c */
    /* loaded from: classes6.dex */
    public class RunnableC19865c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f58611a;

        public RunnableC19865c(String str) {
            this.f58611a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpdyAgent.this.xqcCache.remove(this.f58611a);
        }
    }

    /* renamed from: org.android.spdy.SpdyAgent$d */
    /* loaded from: classes6.dex */
    public class RunnableC19866d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f58613a;

        public RunnableC19866d(String str) {
            this.f58613a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            SpdyAgent.this.xqcCache.remove(this.f58613a);
        }
    }

    /* renamed from: org.android.spdy.SpdyAgent$e */
    /* loaded from: classes6.dex */
    public class RunnableC19867e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f58615a;

        /* renamed from: b */
        public final /* synthetic */ String f58616b;

        /* renamed from: c */
        public final /* synthetic */ String f58617c;

        /* renamed from: d */
        public final /* synthetic */ String f58618d;

        public RunnableC19867e(int i11, String str, String str2, String str3) {
            this.f58615a = i11;
            this.f58616b = str;
            this.f58617c = str2;
            this.f58618d = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            spduLog.logAdapter(this.f58615a, this.f58616b, this.f58617c, this.f58618d, new Object[0]);
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        rwLock = reentrantReadWriteLock;
        f58605r = reentrantReadWriteLock.readLock();
        f58606w = reentrantReadWriteLock.writeLock();
        domainHashLock = new Object();
        domainHashMap = new HashMap<>();
        totalDomain = 0;
        enableDebug = false;
        enableTimeGaurd = false;
    }

    private SpdyAgent(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws UnsatisfiedLinkError {
        this.context = null;
        try {
            this.context = context;
            AbstractC22203b.m70746g(context);
            loadSucc = SoInstallMgrSdk.loadTnetSo();
            if (AbstractC22204c.m70763G() && AbstractC22204c.m70762F()) {
                loadQuicSucc = SoInstallMgrSdk.pluginLoadQuicSo(context);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            this.agentNativePtr = initAgent(0, 0, AbstractC22204c.m70809n() ? 1 : 0);
            this.accsSSLCallback = accsSSLCallback;
            if (AbstractC22204c.m70760E()) {
                AbstractC22205d.m70836b(new RunnableC19863a());
            }
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
        }
        NetWorkStatusUtil.m64097j(this.context);
        AbstractC22202a.m70732b(this.context);
        this.isAgentClosed.set(false);
    }

    private int AndroidVerifyProof(String[] strArr) {
        return QuicProofVerifier.VerifyProof(null, strArr);
    }

    public static void InvlidCharJudge(byte[] bArr, byte[] bArr2) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            if ((b11 & UByte.MAX_VALUE) < 32 || (b11 & UByte.MAX_VALUE) > 126) {
                bArr[i11] = 63;
            }
        }
        for (int i12 = 0; i12 < bArr2.length; i12++) {
            byte b12 = bArr2[i12];
            if ((b12 & UByte.MAX_VALUE) < 32 || (b12 & UByte.MAX_VALUE) > 126) {
                bArr2[i12] = 63;
            }
        }
    }

    private void agentIsOpen() throws SpdyErrorException {
        if (this.isAgentClosed.get()) {
            throw new SpdyErrorException("SPDY_JNI_ERR_ASYNC_CLOSE", TnetStatusCode.TNET_JNI_ERR_ASYNC_CLOSE);
        }
        checkLoadSo();
    }

    private int bindSocketFd2NetworkInterfaceN(int i11, int i12) {
        if (i12 == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_WIFI.getInterfaceStatus()) {
            return NetWorkStatusUtil.m64090c(i11);
        }
        if (i12 == NetWorkStatusUtil.InterfaceStatus.ACTIVE_INTERFACE_CELLULAR.getInterfaceStatus()) {
            return NetWorkStatusUtil.m64089b(i11);
        }
        return -1;
    }

    private void bioPingRecvCallback(SpdySession spdySession, int i11) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[bioPingRecvCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[bioPingRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.bioPingRecvCallback(spdySession, i11);
        }
    }

    private void checkLoadSo() throws SpdyErrorException {
        if (loadSucc) {
            return;
        }
        try {
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        synchronized (loadSolock) {
            try {
                if (loadSucc) {
                    return;
                }
                loadSucc = SoInstallMgrSdk.loadTnetSo();
                this.agentNativePtr = initAgent(0, 0, AbstractC22204c.m70809n() ? 1 : 0);
                if (!loadSucc) {
                    throw new SpdyErrorException("So load fail", TnetStatusCode.TNET_JNI_ERR_LOAD_SO_FAIL);
                }
            } finally {
            }
        }
    }

    public static boolean checkLoadSucc() {
        return loadSucc;
    }

    public static boolean checkQuicLoadSucc() {
        return loadQuicSucc;
    }

    private native int closeSessionN(long j11);

    private byte[] commonCacheLoad(String str, int i11) {
        try {
            byte[] bArrLoad = this.xqcCache.load(str);
            if (bArrLoad == null) {
                return null;
            }
            if (i11 == 1) {
                return bArrLoad;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str2 = new String(bArrLoad, 0, bArrLoad.length);
            int iIndexOf = str2.indexOf(CACHE_TIME_SPLIT);
            if (-1 == iIndexOf) {
                return null;
            }
            if (AbstractC22204c.m70787c() + Long.parseLong(str2.substring(0, iIndexOf)) < jCurrentTimeMillis) {
                spduLog.Logd("tnet-jni", "xquic cache is expired");
                AbstractC22205d.m70836b(new RunnableC19865c(str));
            }
            return str2.substring(iIndexOf + 3).getBytes();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    private void commonCacheRemove(String str, int i11) {
        try {
            AbstractC22205d.m70836b(new RunnableC19866d(str));
        } catch (Throwable unused) {
        }
    }

    private boolean commonCacheStore(String str, String str2, int i11) {
        if (str != null && str2 != null) {
            try {
                String strValueOf = String.valueOf(System.currentTimeMillis());
                if (1 != i11) {
                    str2 = strValueOf + CACHE_TIME_SPLIT + str2;
                }
                AbstractC22205d.m70836b(new RunnableC19864b(str, str2));
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int configIpStackMode(int i11) {
        if (loadSucc) {
            return configIpStackModeN(i11);
        }
        return -1;
    }

    private static native int configIpStackModeN(int i11);

    private native int configLogFileN(String str, int i11, int i12);

    private native int configLogFileN(String str, int i11, int i12, int i13);

    public static void configSwitchValueByKey(long j11, int i11, double d11, String str) {
        if (loadSucc) {
            configSwitchValueByKeyN(j11, i11, d11, str);
        }
    }

    private static native int configSwitchValueByKeyN(long j11, int i11, double d11, String str);

    private native long createSessionN(long j11, SpdySession spdySession, int i11, byte[] bArr, char c11, byte[] bArr2, char c12, byte[] bArr3, byte[] bArr4, Object obj, int i12, int i13, int i14, byte[] bArr5, int i15, int i16, int i17, int i18, int i19, byte[] bArr6, byte[] bArr7);

    public static byte[] dataproviderToByteArray(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider) {
        headJudge(spdyRequest.getHeaders());
        if (spdyDataProvider == null) {
            return null;
        }
        String strMapBodyToString = mapBodyToString(spdyDataProvider.postBody);
        byte[] bytes = strMapBodyToString != null ? strMapBodyToString.getBytes() : spdyDataProvider.data;
        if (bytes == null || bytes.length < 5242880) {
            return bytes;
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + bytes.length, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    private native int freeAgent(long j11);

    private int getActiveInterfaceType() {
        return NetWorkStatusUtil.f58603d.getInterfaceStatus();
    }

    private int getDomainHashIndex(String str) {
        Integer numValueOf;
        synchronized (domainHashLock) {
            try {
                HashMap<String, Integer> map = domainHashMap;
                numValueOf = map.get(str);
                if (numValueOf == null) {
                    int i11 = totalDomain + 1;
                    totalDomain = i11;
                    map.put(str, Integer.valueOf(i11));
                    numValueOf = Integer.valueOf(totalDomain);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return numValueOf.intValue();
    }

    public static SpdyAgent getInstance(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind) throws SpdyErrorException, UnsatisfiedLinkError {
        return getInstance(context, spdyVersion, spdySessionKind, null);
    }

    private int getNetWorkStatus() {
        boolean zM64095h = NetWorkStatusUtil.m64095h();
        return NetWorkStatusUtil.m64092e() ? (zM64095h ? 1 : 0) | 2 : zM64095h ? 1 : 0;
    }

    private byte[] getSSLMeta(SpdySession spdySession) {
        Intenalcb intenalcb;
        if (spdySession != null && (intenalcb = spdySession.intenalcb) != null) {
            return intenalcb.getSSLMeta(spdySession);
        }
        spduLog.Logi(TAG, "[getSSLMeta] - session|session.intenalcb is null");
        return null;
    }

    private byte[] getSSLPublicKey(int i11, byte[] bArr) {
        AccsSSLCallback accsSSLCallback = this.accsSSLCallback;
        if (accsSSLCallback != null) {
            return accsSSLCallback.getSSLPublicKey(i11, bArr);
        }
        spduLog.Logd(TAG, "[getSSLPublicKey] - accsSSLCallback is null.");
        return null;
    }

    private SpdySession getSpdySession(String str, String str2, int i11, int i12) throws SpdyErrorException {
        SpdySession spdySession;
        agentIsOpen();
        String str3 = str + str2 + i11 + i12;
        Lock lock = f58605r;
        lock.lock();
        try {
            SpdySession spdySession2 = this.sessionMgr.get(str3);
            boolean z11 = this.sessionMgr.size() >= 50;
            lock.unlock();
            if (z11) {
                throw new SpdyErrorException("SPDY_SESSION_EXCEED_MAXED: session count exceed max", TnetStatusCode.TNET_SESSION_EXCEED_MAXED);
            }
            if (spdySession2 != null) {
                spdySession2.increRefCount();
                return spdySession2;
            }
            Lock lock2 = f58606w;
            lock2.lock();
            try {
                spdySession = this.sessionMgr.get(str3);
                lock2.unlock();
            } catch (Throwable unused) {
                f58606w.unlock();
                spdySession = null;
            }
            if (spdySession == null) {
                return null;
            }
            spdySession.increRefCount();
            return spdySession;
        } catch (Throwable th2) {
            f58605r.unlock();
            throw th2;
        }
    }

    public static void headJudge(Map<String, String> map) {
        if (map != null) {
            int length = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                InvlidCharJudge(key.getBytes(), value.getBytes());
                length += key.length() + 1 + value.length();
                securityCheck(length, value.length());
            }
        }
    }

    private native long initAgent(int i11, int i12, int i13);

    private native void logFileCloseN();

    private native void logFileFlushN();

    private int logOutput(int i11, String str, String str2, String str3) {
        if (!AbstractC22204c.m70766J()) {
            return -1;
        }
        try {
            AbstractC22205d.m70838d(new RunnableC19867e(i11, str, str2, str3));
            return 0;
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static String mapBodyToString(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder();
        if (map == null) {
            return null;
        }
        int length = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            sb2.append(key);
            sb2.append('=');
            sb2.append(value);
            sb2.append(Typography.amp);
            length += key.length() + 1 + value.length();
            tableListJudge(length);
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static String[] mapToByteArray(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        String[] strArr = new String[map.size() * 2];
        int i11 = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            strArr[i11] = entry.getKey();
            strArr[i11 + 1] = entry.getValue();
            i11 += 2;
        }
        return strArr;
    }

    public static boolean pluginLoadQuicSo(String str) {
        return loadSucc && pluginLoadQuicSoN(str) == 0;
    }

    private static native int pluginLoadQuicSoN(String str);

    private int putSSLMeta(SpdySession spdySession, byte[] bArr) {
        Intenalcb intenalcb;
        if (spdySession != null && (intenalcb = spdySession.intenalcb) != null) {
            return intenalcb.putSSLMeta(spdySession, bArr);
        }
        spduLog.Logi(TAG, "[putSSLMeta] - session|session.intenalcb is null");
        return -1;
    }

    public static void securityCheck(int i11, int i12) {
        if (i11 >= 32768) {
            throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + i11, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
        }
        if (i12 < 8192) {
            return;
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:value=" + i12, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    private void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyCustomControlFrameFailCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyCustomControlFrameFailCallback(spdySession, obj, i11, i12);
        }
    }

    private void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr, SuperviseData superviseData) {
        SuperviseData superviseData2;
        spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - ");
        if (spdySession == null || (spdySession.intenalcb == null && spdySession.customExtraCb == null)) {
            spduLog.Logi("tnet-jni", "[spdyCustomControlFrameRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular()) {
            wifiConsecutiveFailCount = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SessionCustomExtraCb sessionCustomExtraCb = spdySession.customExtraCb;
        if (sessionCustomExtraCb != null) {
            sessionCustomExtraCb.onCustomFrameRecvCallback(spdySession, obj, i11, i12, i13, i14, bArr, superviseData, null);
            superviseData2 = superviseData;
        } else {
            superviseData2 = superviseData;
            spdySession.intenalcb.spdyCustomControlFrameRecvCallback(spdySession, obj, i11, i12, i13, i14, bArr);
        }
        if ((spdySession.getMode() & 256) == 0 || (spdySession.getMode() & 16) == 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if (superviseData2 != null) {
            sb2.append("quicTime=");
            sb2.append(superviseData2.responseBodyStart - superviseData2.responseStart);
            sb2.append(",processTime=");
            sb2.append(superviseData2.responseEnd - superviseData2.responseBodyStart);
            sb2.append(",netDownTime=");
            sb2.append(superviseData2.streamFinRecvTime);
            sb2.append(",peerSendTime=");
            sb2.append(superviseData2.sendStart);
            sb2.append(",cbTime=");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            int i15 = superviseData2.unreliableChannelMss;
            if (i15 > spdySession.unreliableChannelMss) {
                spdySession.unreliableChannelMss = i15;
                sb2.append(",mss=");
                sb2.append(spdySession.unreliableChannelMss);
            }
            sb2.append(",connInfo=");
            sb2.append(superviseData2.getConnInfo());
        }
        spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[accs2][frameRecv]", "type", Integer.valueOf(i12), "len", Integer.valueOf(i14), UCCore.EVENT_STAT, sb2.toString());
    }

    private void spdyDataChunkRecvCB(SpdySession spdySession, boolean z11, int i11, SpdyByteArray spdyByteArray, int i12) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataChunkRecvCB] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataChunkRecvCB(spdySession, z11, j11, spdyByteArray, i12);
        }
    }

    private void spdyDataRecvCallback(SpdySession spdySession, boolean z11, int i11, int i12, int i13) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdyDataRecvCallback] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataRecvCallback(spdySession, z11, j11, i12, i13);
        }
    }

    private void spdyDataSendCallback(SpdySession spdySession, boolean z11, int i11, int i12, int i13) {
        Intenalcb intenalcb;
        long j11 = i11 & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyDataSendCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyDataSendCallback(spdySession, z11, j11, i12, i13);
        }
    }

    private void spdyPingRecvCallback(SpdySession spdySession, int i11, Object obj) {
        spduLog.Logi(TAG, "[spdyPingRecvCallback] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyPingRecvCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i11 > 0) {
            wifiConsecutiveFailCount = 0;
        }
        spdySession.intenalcb.spdyPingRecvCallback(spdySession, i11, obj);
    }

    private void spdyRequestRecvCallback(SpdySession spdySession, int i11, int i12) {
        Intenalcb intenalcb;
        long j11 = i11 & 4294967295L;
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdyRequestRecvCallback] - session|session.intenalcb is null");
        } else {
            intenalcb.spdyRequestRecvCallback(spdySession, j11, i12);
        }
    }

    private void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
        spduLog.Logi(TAG, "[spdySessionCloseCallback] - errorCode = ", i11);
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionCloseCallback] - session|session.intenalcb is null");
            return;
        }
        try {
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spdySession.checkWifiConsecutiveFailStatus(i11);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionCloseCallback]", "errcode", Integer.valueOf(i11));
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionCloseCallback(spdySession, obj, superviseConnectInfo, i11);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th2) {
            spdySession.cleanUp();
            throw th2;
        }
    }

    private void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionConnectCB] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdySessionConnectCB] - session|session.intenalcb is null");
            return;
        }
        spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
        spduLog.Tloge(TAG, spdySession.getSessionSeq(), "[SessionConnectCB]", Constants.KEY_HOST, spdySession.getDomain(), UCCore.EVENT_STAT, spdySession.getConnectInfoOnConnected());
        spdySession.intenalcb.spdySessionConnectCB(spdySession, superviseConnectInfo);
    }

    private void spdySessionFailedError(SpdySession spdySession, int i11, Object obj, SuperviseConnectInfo superviseConnectInfo) {
        spduLog.Logi(TAG, "[spdySessionFailedError] - ");
        if (spdySession == null) {
            spduLog.Logi(TAG, "[spdySessionFailedError] - session|session.intenalcb is null");
            return;
        }
        try {
            spdySession.setSuperviseConnectInfoOnConnectedCB(superviseConnectInfo);
            spdySession.setSuperviseConnectInfoOnDisconnectedCB(superviseConnectInfo);
            spduLog.Tloge(TAG, spdySession.getSessionSeq(), "spdySessionFailedError", "errcode", Integer.valueOf(i11), UCCore.EVENT_STAT, spdySession.getConnectInfoOnDisConnected());
            spdySession.checkWifiConsecutiveFailStatus(i11);
            Intenalcb intenalcb = spdySession.intenalcb;
            if (intenalcb != null) {
                intenalcb.spdySessionFailedError(spdySession, i11, obj);
            }
            spdySession.cleanUp();
            spdySession.releasePptr();
        } catch (Throwable th2) {
            spdySession.cleanUp();
            throw th2;
        }
    }

    private void spdySessionOnWritable(SpdySession spdySession, Object obj, int i11) {
        Intenalcb intenalcb;
        spduLog.Logi(TAG, "[spdySessionOnWritable] - ");
        if (spdySession == null || (intenalcb = spdySession.intenalcb) == null) {
            spduLog.Logi(TAG, "[spdySessionOnWritable] - session|session.intenalcb is null");
            return;
        }
        try {
            intenalcb.spdySessionOnWritable(spdySession, obj, i11);
        } catch (Throwable th2) {
            spduLog.Loge(TAG, "[spdySessionOnWritable] - exception:", th2);
        }
    }

    private void spdyStreamCloseCallback(SpdySession spdySession, int i11, int i12, int i13, SuperviseData superviseData) {
        int i14;
        spduLog.Logi(TAG, "[spdyStreamCloseCallback] - ");
        long j11 = i11 & 4294967295L;
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamCloseCallback] - session|session.intenalcb is null");
            return;
        }
        if (!spdySession.isForceUseCellular() && i12 == 0) {
            wifiConsecutiveFailCount = 0;
        }
        if (superviseData != null) {
            try {
                superviseData.spdySession = spdySession;
                if (spdySession.isQUIC() && (i14 = superviseData.unreliableChannelMss) != spdySession.unreliableChannelMss) {
                    spdySession.unreliableChannelMss = i14;
                }
                if (spdySession.isTunnel()) {
                    superviseData.tunnelType = spdySession.mSuperviseConnectInfo.tunnelType;
                    if (spdySession.isTunnelProxyClose()) {
                        superviseData.tunnelDegraded = 1;
                        superviseData.tunnelErrorCode = spdySession.mSuperviseConnectInfo.tunnelErrorCode;
                    }
                }
            } catch (Exception unused) {
            }
        }
        spdySession.intenalcb.spdyStreamCloseCallback(spdySession, j11, i12, i13, superviseData);
    }

    private void spdyStreamResponseRecv(SpdySession spdySession, int i11, byte[] bArr, int[] iArr, int i12) {
        spduLog.Logi(TAG, "[spdyStreamResponseRecv] - ");
        if (spdySession == null || spdySession.intenalcb == null) {
            spduLog.Logi(TAG, "[spdyStreamResponseRecv] - session|session.intenalcb is null");
            return;
        }
        String[] strArr = new String[iArr.length];
        int i13 = 0;
        if (this.enable_header_cache) {
            C19872b c19872bM64111b = C19872b.m64111b();
            int i14 = 0;
            while (i13 < iArr.length) {
                strArr[i13] = c19872bM64111b.m64112a(ByteBuffer.wrap(bArr, i14, iArr[i13]));
                int i15 = i14 + iArr[i13];
                int i16 = i13 + 1;
                int i17 = iArr[i16];
                if (i17 > 32) {
                    strArr[i16] = new String(bArr, i15, i17);
                } else {
                    strArr[i16] = c19872bM64111b.m64112a(ByteBuffer.wrap(bArr, i15, i17));
                }
                i14 = i15 + iArr[i16];
                i13 += 2;
            }
        } else {
            int i18 = 0;
            while (i13 < iArr.length) {
                try {
                    strArr[i13] = new String(bArr, i18, iArr[i13], OConstant.UTF_8);
                    i18 += iArr[i13];
                    int i19 = i13 + 1;
                    strArr[i19] = new String(bArr, i18, iArr[i19], OConstant.UTF_8);
                    i18 += iArr[i19];
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                }
                i13 += 2;
            }
        }
        spdySession.intenalcb.spdyOnStreamResponse(spdySession, i11 & 4294967295L, stringArrayToMap(strArr), i12);
    }

    public static Map<String, List<String>> stringArrayToMap(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        HashMap map = new HashMap(5);
        int i11 = 0;
        while (true) {
            int i12 = i11 + 2;
            if (i12 > strArr.length) {
                return map;
            }
            String str = strArr[i11];
            if (str == null) {
                break;
            }
            int i13 = i11 + 1;
            if (strArr[i13] == null) {
                break;
            }
            List arrayList = (List) map.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList(1);
                map.put(strArr[i11], arrayList);
            }
            arrayList.add(strArr[i13]);
            i11 = i12;
        }
        return null;
    }

    public static void tableListJudge(int i11) {
        if (i11 < 5242880) {
            return;
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM:total=" + i11, TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }

    public void InitializeSecurityStuff() {
        this.xqcCache.init(this.context);
        C19871a.m64104d().m64105a();
    }

    @Deprecated
    public native String ResolveHost(String str, String str2, int i11);

    public void clearSpdySession(String str, String str2, int i11, int i12) {
        if (str == null) {
            return;
        }
        Lock lock = f58606w;
        lock.lock();
        try {
            this.sessionMgr.remove(str + str2 + i11 + i12);
            lock.unlock();
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
            } finally {
                f58606w.unlock();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0039 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void close() {
        /*
            r5 = this;
            boolean r0 = uc0.AbstractC22204c.m70797h()
            if (r0 != 0) goto L7
            goto L66
        L7:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.isAgentClosed
            r1 = 1
            boolean r0 = r0.getAndSet(r1)
            if (r0 != 0) goto L66
            java.util.concurrent.locks.Lock r0 = org.android.spdy.SpdyAgent.f58606w
            r0.lock()
            java.util.LinkedList<org.android.spdy.SpdySession> r0 = r5.sessionQueue     // Catch: java.lang.Throwable -> L25
        L17:
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L25
            org.android.spdy.SpdySession r0 = (org.android.spdy.SpdySession) r0     // Catch: java.lang.Throwable -> L25
            if (r0 == 0) goto L27
            r0.closeInternal()     // Catch: java.lang.Throwable -> L25
            java.util.LinkedList<org.android.spdy.SpdySession> r0 = r5.sessionQueue     // Catch: java.lang.Throwable -> L25
            goto L17
        L25:
            r0 = move-exception
            goto L2d
        L27:
            java.util.concurrent.locks.Lock r0 = org.android.spdy.SpdyAgent.f58606w
            r0.unlock()
            goto L31
        L2d:
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L5f
            goto L27
        L31:
            long r0 = r5.agentNativePtr
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L43
            r5.freeAgent(r0)     // Catch: java.lang.UnsatisfiedLinkError -> L3d
            goto L41
        L3d:
            r0 = move-exception
            r0.printStackTrace()
        L41:
            r5.agentNativePtr = r2
        L43:
            java.util.concurrent.locks.Lock r0 = org.android.spdy.SpdyAgent.f58606w
            r0.lock()
            java.util.HashMap<java.lang.String, org.android.spdy.SpdySession> r1 = r5.sessionMgr     // Catch: java.lang.Throwable -> L51
            r1.clear()     // Catch: java.lang.Throwable -> L51
        L4d:
            r0.unlock()
            goto L66
        L51:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L58
            java.util.concurrent.locks.Lock r0 = org.android.spdy.SpdyAgent.f58606w
            goto L4d
        L58:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = org.android.spdy.SpdyAgent.f58606w
            r1.unlock()
            throw r0
        L5f:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = org.android.spdy.SpdyAgent.f58606w
            r1.unlock()
            throw r0
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.android.spdy.SpdyAgent.close():void");
    }

    public int closeSession(long j11) {
        return closeSessionN(j11);
    }

    public int configLogFile(String str, int i11, int i12) {
        if (loadSucc) {
            return configLogFileN(str, i11, i12);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, Object obj, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return createSession(str, "", obj, sessionCb, null, i11, 0);
    }

    public void disableHeaderCache() {
        this.enable_header_cache = false;
    }

    public HashMap<String, SpdySession> getAllSession() {
        return this.sessionMgr;
    }

    public void logFileClose() {
        if (loadSucc) {
            logFileFlushN();
            logFileCloseN();
        }
    }

    public void logFileFlush() {
        if (loadSucc) {
            logFileFlushN();
        }
    }

    public void removeSession(SpdySession spdySession) {
        Lock lock = f58606w;
        lock.lock();
        try {
            this.sessionQueue.remove(spdySession);
            lock.unlock();
        } catch (Throwable th2) {
            f58606w.unlock();
            throw th2;
        }
    }

    public void setAccsSslCallback(AccsSSLCallback accsSSLCallback) {
        spduLog.Logi(TAG, "[setAccsSslCallback] - ", accsSSLCallback.getClass());
        this.accsSSLCallback = accsSSLCallback;
    }

    public void setProxyUsernamePassword(String str, String str2) {
        this.proxyUsername = str;
        this.proxyPassword = str2;
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i11) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i11, 0, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    @Deprecated
    public void switchAccsServer(int i11) {
    }

    @Deprecated
    public static SpdyAgent getInstance(Context context, SpdyVersion spdyVersion, SpdySessionKind spdySessionKind, AccsSSLCallback accsSSLCallback) throws SpdyErrorException, UnsatisfiedLinkError {
        if (gSingleInstance == null) {
            synchronized (loadSolock) {
                try {
                    if (gSingleInstance == null) {
                        if (context == null) {
                            context = UtilTool.getDefaultAppContext();
                        }
                        gSingleInstance = new SpdyAgent(context, spdyVersion, spdySessionKind, accsSSLCallback);
                    }
                } finally {
                }
            }
        }
        return gSingleInstance;
    }

    public int configLogFile(String str, int i11, int i12, int i13) {
        if (loadSucc) {
            return configLogFileN(str, i11, i12, i13);
        }
        return -1;
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i11, 0);
    }

    @Deprecated
    public SpdySession createSession(String str, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11) throws SpdyErrorException {
        return createSession(str, "", obj, sessionCb, null, i11, 0);
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i11, i12, -1);
    }

    @Deprecated
    public SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12, int i13) throws SpdyErrorException {
        return createSession(str, str2, obj, sessionCb, null, i11, i12, i13, null, 0, 0, 0, -1, null, null, false, false, false);
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, SslCertcb sslCertcb, int i11, int i12) throws SpdyErrorException {
        SpdySession spdySessionCreateSession = createSession(spdyRequest.getAuthority(), spdyRequest.getDomain(), obj, sessionCb, sslCertcb, i11, i12, spdyRequest.getConnectionTimeoutMs());
        spdySessionCreateSession.submitRequest(spdyRequest, spdyDataProvider, obj2, spdycb);
        return spdySessionCreateSession;
    }

    public SpdySession createSession(SessionInfo sessionInfo) throws SpdyErrorException {
        return createSession(sessionInfo.getAuthority(), sessionInfo.getDomain(), sessionInfo.getSessonUserData(), sessionInfo.getSessionCb(), sessionInfo.getSessionCustomExtraCb(), sessionInfo.getMode(), sessionInfo.getPubKeySeqNum(), sessionInfo.getConnectionTimeoutMs(), sessionInfo.getCertHost(), sessionInfo.getXquicCongControl(), sessionInfo.getXquicPacing(), sessionInfo.getRecvRateBps(), sessionInfo.getMss(), sessionInfo.getTunnelDomain(), sessionInfo.getTunnelStrategyList(), sessionInfo.getMultiPathCompensateEnable(), sessionInfo.getMultiPathParallelAddSpeedEnable(), sessionInfo.isTryForceCellular());
    }

    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i11, int i12) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, null, i11, i12);
    }

    @Deprecated
    public SpdySession submitRequest(SpdyRequest spdyRequest, SpdyDataProvider spdyDataProvider, Object obj, Object obj2, Spdycb spdycb, SessionCb sessionCb, int i11) throws SpdyErrorException {
        return submitRequest(spdyRequest, spdyDataProvider, obj, obj2, spdycb, sessionCb, (SslCertcb) null, i11);
    }

    private SpdySession createSession(String str, String str2, Object obj, SessionCb sessionCb, SessionCustomExtraCb sessionCustomExtraCb, int i11, int i12, int i13, String str3, int i14, int i15, int i16, int i17, String str4, ArrayList<StrategyInfo> arrayList, boolean z11, boolean z12, boolean z13) throws SpdyErrorException {
        char c11;
        byte[] bytes;
        byte[] bytes2;
        int i18;
        SpdySession spdySession;
        String str5 = str;
        if (str5 != null) {
            int i19 = (AbstractC22204c.m70758D() && z13) ? 1 : 0;
            String[] strArrSplit = str5.split("/");
            int iLastIndexOf = strArrSplit[0].lastIndexOf(58);
            String strSubstring = strArrSplit[0].substring(0, iLastIndexOf);
            String strSubstring2 = strArrSplit[0].substring(iLastIndexOf + 1);
            byte[] bytes3 = "0.0.0.0".getBytes();
            if (strArrSplit.length != 1 && (i11 & 260) == 0) {
                String[] strArrSplit2 = strArrSplit[1].split(StringUtils.PROCESS_POSTFIX_DELIMITER);
                bytes3 = strArrSplit2[0].getBytes();
                c11 = (char) Integer.parseInt(strArrSplit2[1]);
            } else {
                str5 = str5 + "/0.0.0.0:0";
                c11 = 0;
            }
            byte[] bArr = bytes3;
            String str6 = str5 + str2 + i11 + i19;
            SpdySession spdySession2 = getSpdySession(str5, str2, i11, i19);
            if (spdySession2 != null) {
                return spdySession2;
            }
            Lock lock = f58606w;
            lock.lock();
            String str7 = str5;
            try {
                SpdySession spdySession3 = new SpdySession(0L, this, str7, str2, str3, sessionCb, sessionCustomExtraCb, i11, i12, obj, str4, arrayList, z11, z12, i19);
                int connectFastTimeout = spdySession3.getConnectFastTimeout(i13);
                byte[] tunnelInfoBytes = spdySession3.getTunnelInfoBytes();
                spdySession3.preProcessProtocol(tunnelInfoBytes, strSubstring);
                byte[] bArr2 = (spdySession3.getUsedProtocolMode() & 512) == 0 ? null : tunnelInfoBytes;
                boolean zIsConnectTryForceCellular = spdySession3.isConnectTryForceCellular(z13);
                byte[] bytes4 = str3 == null ? null : str3.getBytes();
                byte[] bytes5 = str4 == null ? null : str4.getBytes();
                int domainHashIndex = getDomainHashIndex(str2 + i11);
                String str8 = this.proxyUsername;
                if (str8 == null || this.proxyPassword == null) {
                    bytes = null;
                    bytes2 = null;
                } else {
                    bytes = str8.getBytes();
                    bytes2 = this.proxyPassword.getBytes();
                }
                long jCreateSessionN = createSessionN(this.agentNativePtr, spdySession3, domainHashIndex, strSubstring.getBytes(), (char) Integer.parseInt(strSubstring2), bArr, c11, bytes, bytes2, obj, spdySession3.getUsedProtocolMode(), i12, connectFastTimeout, bytes4, i14, i15, i16, i17, zIsConnectTryForceCellular ? 1 : 0, bytes5, bArr2);
                byte[] bArr3 = bArr2;
                spduLog.Tloge(TAG, spdySession3.getSessionSeq(), "create new session", "authority", str7, ExperimentCognationPO.TYPE_DOMAIN, str2, "certHost", str3, "protocol", Integer.valueOf(i11), "connectTimeOut", Integer.valueOf(connectFastTimeout), "tunnelInfo", bArr3 == null ? null : new String(bArr3), "forceCellular", Boolean.valueOf(zIsConnectTryForceCellular), "path", Boolean.valueOf((spdySession3.getUsedProtocolMode() & 2048) != 0), "isTimeoutChange", Boolean.valueOf(i13 != connectFastTimeout), "wifiFailCount", Integer.valueOf(wifiConsecutiveFailCount));
                if ((jCreateSessionN & 1) == 1) {
                    i18 = (int) (jCreateSessionN >> 1);
                    jCreateSessionN = 0;
                } else {
                    i18 = 0;
                }
                if (jCreateSessionN != 0) {
                    spdySession3.setSessionNativePtr(jCreateSessionN);
                    this.sessionMgr.put(str6, spdySession3);
                    this.sessionQueue.add(spdySession3);
                    spdySession = spdySession3;
                } else {
                    if (i18 != 0) {
                        throw new SpdyErrorException("create session error: " + i18, i18);
                    }
                    spdySession = null;
                }
                lock.unlock();
                return spdySession;
            } catch (Throwable th2) {
                f58606w.unlock();
                throw th2;
            }
        }
        throw new SpdyErrorException("SPDY_JNI_ERR_INVALID_PARAM", TnetStatusCode.TNET_JNI_ERR_INVLID_PARAM);
    }
}
