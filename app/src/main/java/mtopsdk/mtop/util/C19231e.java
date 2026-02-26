package mtopsdk.mtop.util;

import android.text.TextUtils;
import anetwork.channel.statist.StatisticData;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.p125uc.webview.export.extension.UCExtension;
import com.taobao.analysis.abtest.ABTestCenter;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.fulltrace.RequestInfo;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.C19214d;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.InterfaceC19219c;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.network.domain.NetworkStats;
import nb0.C19421d;
import vb0.InterfaceC22479b;
import ya0.AbstractC23171c;

/* renamed from: mtopsdk.mtop.util.e */
/* loaded from: classes3.dex */
public class C19231e implements Cloneable {

    /* renamed from: e1 */
    public static volatile AtomicBoolean f56174e1 = new AtomicBoolean(false);

    /* renamed from: f1 */
    public static volatile AtomicBoolean f56175f1 = new AtomicBoolean(false);

    /* renamed from: g1 */
    public static volatile AtomicBoolean f56176g1 = new AtomicBoolean(false);

    /* renamed from: A */
    public long f56177A;

    /* renamed from: A0 */
    public int f56178A0;

    /* renamed from: B */
    public long f56179B;

    /* renamed from: B0 */
    public String f56180B0;

    /* renamed from: C */
    public long f56181C;

    /* renamed from: C0 */
    public String f56182C0;

    /* renamed from: D */
    public long f56183D;

    /* renamed from: D0 */
    public boolean f56184D0;

    /* renamed from: E */
    public long f56185E;

    /* renamed from: E0 */
    public boolean f56186E0;

    /* renamed from: F */
    public long f56187F;

    /* renamed from: F0 */
    public String f56188F0;

    /* renamed from: G */
    public long f56189G;

    /* renamed from: G0 */
    public boolean f56190G0;

    /* renamed from: H */
    public long f56191H;

    /* renamed from: H0 */
    public int f56192H0;

    /* renamed from: I */
    public long f56193I;

    /* renamed from: I0 */
    public long f56194I0;

    /* renamed from: J */
    public long f56195J;

    /* renamed from: J0 */
    public int f56196J0;

    /* renamed from: K */
    public long f56197K;

    /* renamed from: K0 */
    public long f56198K0;

    /* renamed from: L */
    public long f56199L;

    /* renamed from: L0 */
    public long f56200L0;

    /* renamed from: M */
    public long f56201M;

    /* renamed from: M0 */
    public long f56202M0;

    /* renamed from: N */
    public long f56203N;

    /* renamed from: N0 */
    public long f56204N0;

    /* renamed from: O */
    public String f56205O;

    /* renamed from: O0 */
    public long f56206O0;

    /* renamed from: P */
    public NetworkStats f56207P;

    /* renamed from: P0 */
    public boolean f56208P0;

    /* renamed from: Q */
    public c f56209Q;

    /* renamed from: Q0 */
    public boolean f56210Q0;

    /* renamed from: R */
    public String f56211R;

    /* renamed from: R0 */
    public long f56212R0;

    /* renamed from: S */
    public String f56213S;

    /* renamed from: S0 */
    public long f56214S0;

    /* renamed from: T0 */
    public long f56215T0;

    /* renamed from: U0 */
    public boolean f56216U0;

    /* renamed from: V */
    public final String f56217V;

    /* renamed from: V0 */
    public String f56218V0;

    /* renamed from: W */
    public int f56219W;

    /* renamed from: W0 */
    public String f56220W0;

    /* renamed from: X */
    public int f56221X;

    /* renamed from: X0 */
    public int f56222X0;

    /* renamed from: Y */
    public String f56223Y;

    /* renamed from: Y0 */
    public int f56224Y0;

    /* renamed from: Z */
    public String f56225Z;

    /* renamed from: Z0 */
    public long f56226Z0;

    /* renamed from: a */
    public boolean f56227a;

    /* renamed from: a1 */
    public long f56228a1;

    /* renamed from: b */
    public boolean f56229b;

    /* renamed from: b1 */
    public boolean f56230b1;

    /* renamed from: c */
    public long f56231c;

    /* renamed from: c0 */
    public String f56232c0;

    /* renamed from: c1 */
    public boolean f56233c1;

    /* renamed from: d */
    public long f56234d;

    /* renamed from: d1 */
    public boolean f56235d1;

    /* renamed from: e */
    public long f56236e;

    /* renamed from: f */
    public long f56237f;

    /* renamed from: g */
    public long f56238g;

    /* renamed from: h */
    public long f56239h;

    /* renamed from: i */
    public long f56240i;

    /* renamed from: j */
    public long f56241j;

    /* renamed from: k */
    public long f56242k;

    /* renamed from: k0 */
    public String f56243k0;

    /* renamed from: l */
    public long f56244l;

    /* renamed from: m */
    public long f56245m;

    /* renamed from: n */
    public long f56246n;

    /* renamed from: o */
    public long f56247o;

    /* renamed from: p */
    public int f56248p;

    /* renamed from: p0 */
    public String f56249p0;

    /* renamed from: q */
    public long f56250q;

    /* renamed from: q0 */
    public boolean f56251q0;

    /* renamed from: r */
    public int f56252r;

    /* renamed from: r0 */
    public boolean f56253r0;

    /* renamed from: s */
    public long f56254s;

    /* renamed from: s0 */
    public InterfaceC22479b f56255s0;

    /* renamed from: t */
    public int f56256t;

    /* renamed from: t0 */
    public String f56257t0;

    /* renamed from: u */
    public String f56258u;

    /* renamed from: u0 */
    public Object f56259u0;

    /* renamed from: v */
    public boolean f56260v;

    /* renamed from: v0 */
    public String f56261v0;

    /* renamed from: w */
    public int f56262w;

    /* renamed from: w0 */
    public Map f56263w0;

    /* renamed from: x */
    public String f56264x;

    /* renamed from: x0 */
    public String f56265x0;

    /* renamed from: y */
    public String f56266y;

    /* renamed from: y0 */
    public int f56267y0;

    /* renamed from: z */
    public long f56268z;

    /* renamed from: z0 */
    public String f56269z0;

    /* renamed from: mtopsdk.mtop.util.e$a */
    /* loaded from: classes6.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19231e.this.m61696l();
        }
    }

    /* renamed from: mtopsdk.mtop.util.e$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C19231e.this.m61696l();
        }
    }

    /* renamed from: mtopsdk.mtop.util.e$c */
    public class c implements Cloneable {

        /* renamed from: a */
        public long f56272a;

        /* renamed from: b */
        public long f56273b;

        /* renamed from: c */
        public long f56274c;

        /* renamed from: d */
        public long f56275d;

        /* renamed from: e */
        public long f56276e;

        /* renamed from: f */
        public long f56277f;

        /* renamed from: g */
        public long f56278g;

        /* renamed from: h */
        public long f56279h;

        /* renamed from: i */
        public long f56280i;

        /* renamed from: j */
        public long f56281j;

        /* renamed from: k */
        public long f56282k;

        /* renamed from: l */
        public int f56283l;

        public /* synthetic */ c(C19231e c19231e, a aVar) {
            this();
        }

        public Object clone() {
            return super.clone();
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("rbReqTime=");
            sb2.append(this.f56275d);
            sb2.append(",mtopReqTime=");
            sb2.append(this.f56272a);
            sb2.append(",mtopJsonParseTime=");
            sb2.append(this.f56277f);
            sb2.append(",toMainThTime=");
            sb2.append(this.f56280i);
            sb2.append(",mtopDispatchTime=");
            sb2.append(this.f56281j);
            sb2.append(",bizCallbackTime=");
            sb2.append(this.f56282k);
            sb2.append(",isCache=");
            sb2.append(this.f56283l);
            sb2.append(",beforeReqTime=");
            sb2.append(this.f56273b);
            sb2.append(",afterReqTime=");
            sb2.append(this.f56274c);
            sb2.append(",parseTime=");
            sb2.append(this.f56279h);
            return sb2.toString();
        }

        public c() {
            this.f56283l = 0;
        }
    }

    public C19231e(InterfaceC22479b interfaceC22479b, InterfaceC19219c interfaceC19219c) {
        this.f56227a = true;
        this.f56248p = 0;
        this.f56262w = 0;
        this.f56205O = "";
        this.f56211R = "";
        this.f56213S = "";
        this.f56253r0 = true;
        this.f56180B0 = "";
        this.f56182C0 = "";
        this.f56188F0 = "";
        this.f56190G0 = false;
        this.f56196J0 = 0;
        this.f56198K0 = -1L;
        this.f56208P0 = false;
        this.f56216U0 = false;
        this.f56230b1 = false;
        this.f56233c1 = false;
        this.f56235d1 = false;
        this.f56255s0 = interfaceC22479b;
        this.f56219W = AbstractC19213c.m61571d();
        this.f56217V = "MTOP" + this.f56219W;
    }

    /* renamed from: c */
    public void m61690c(int i11, C19231e c19231e) {
        if (i11 == 0) {
            if (f56175f1.compareAndSet(false, true)) {
                m61704u();
            }
            m61692e(c19231e);
        }
    }

    public Object clone() {
        return super.clone();
    }

    /* renamed from: d */
    public void m61691d() {
        if (Mtop.f56126j) {
            m61697m();
            try {
                RequestInfo requestInfo = new RequestInfo();
                requestInfo.url = this.f56265x0;
                if (this.f56256t == -8 || this.f56260v) {
                    requestInfo.ret = 2;
                } else {
                    requestInfo.ret = this.f56262w == 0 ? 1 : 0;
                }
                requestInfo.bizId = !TextUtils.isEmpty(this.f56269z0) ? this.f56269z0 : String.valueOf(this.f56267y0);
                requestInfo.pageIndex = this.f56178A0;
                requestInfo.topic = this.f56180B0;
                requestInfo.pTraceId = this.f56182C0;
                requestInfo.bizReqStart = this.f56193I;
                requestInfo.bizReqProcessStart = this.f56195J;
                requestInfo.bizRspProcessStart = this.f56197K;
                requestInfo.bizRspCbDispatch = this.f56199L;
                requestInfo.bizRspCbStart = this.f56201M;
                requestInfo.bizRspCbEnd = this.f56203N;
                requestInfo.serverTraceId = this.f56232c0;
                requestInfo.isCbMain = this.f56253r0;
                requestInfo.isReqMain = this.f56186E0;
                requestInfo.isReqSync = this.f56184D0;
                requestInfo.bizErrorCode = this.f56258u;
                if (this.f56248p == 1) {
                    requestInfo.protocolType = "cache";
                }
                if (m61701q() != null) {
                    requestInfo.deserializeTime = m61701q().f56277f;
                }
                FullTraceAnalysis.getInstance().commitRequest(this.f56261v0, "mtop", requestInfo);
                Object obj = this.f56259u0;
                if (obj == null || !(obj instanceof FalcoNetworkAbilitySpan)) {
                    return;
                }
                FalcoNetworkAbilitySpan falcoNetworkAbilitySpan = (FalcoNetworkAbilitySpan) obj;
                falcoNetworkAbilitySpan.requestStart(Long.valueOf(this.f56193I));
                falcoNetworkAbilitySpan.requestProcessStart(Long.valueOf(this.f56195J));
                NetworkStats networkStats = this.f56207P;
                if (networkStats != null) {
                    falcoNetworkAbilitySpan.serverRT(networkStats.serverRT);
                }
                falcoNetworkAbilitySpan.responseProcessStart(Long.valueOf(this.f56197K));
                falcoNetworkAbilitySpan.callbackDispatch(Long.valueOf(this.f56199L));
                falcoNetworkAbilitySpan.callbackStart(Long.valueOf(this.f56201M));
                falcoNetworkAbilitySpan.callbackEnd(Long.valueOf(this.f56203N));
                falcoNetworkAbilitySpan.setTag("falcoId", this.f56261v0);
                if (this.f56207P != null) {
                    FalcoNetworkAbilitySpan.HOST.set(falcoNetworkAbilitySpan, this.f56207P.host);
                    FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, this.f56207P.connectionType);
                    FalcoNetworkAbilitySpan.RETRY_TIMES.set(falcoNetworkAbilitySpan, Integer.valueOf(this.f56207P.retryTimes));
                }
                FalcoNetworkAbilitySpan.API_NAME.set(falcoNetworkAbilitySpan, this.f56211R);
                FalcoNetworkAbilitySpan.RET.set(falcoNetworkAbilitySpan, Integer.valueOf(requestInfo.ret));
                FalcoNetworkAbilitySpan.BIZ_ID.set(falcoNetworkAbilitySpan, requestInfo.bizId);
                FalcoNetworkAbilitySpan.SERVER_TRACE_ID.set(falcoNetworkAbilitySpan, this.f56232c0);
                FalcoNetworkAbilitySpan.IS_CB_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(this.f56253r0 ? 1 : 0));
                FalcoNetworkAbilitySpan.IS_REQ_MAIN.set(falcoNetworkAbilitySpan, Integer.valueOf(this.f56186E0 ? 1 : 0));
                FalcoNetworkAbilitySpan.IS_REQ_SYNC.set(falcoNetworkAbilitySpan, Integer.valueOf(this.f56184D0 ? 1 : 0));
                FalcoNetworkAbilitySpan.ERROR_CODE.set(falcoNetworkAbilitySpan, this.f56258u);
                FalcoNetworkAbilitySpan.MTOP_SIGN_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(this.f56245m + this.f56247o));
                FalcoNetworkAbilitySpan.PAGE_INDEX.set(falcoNetworkAbilitySpan, Integer.valueOf(this.f56178A0));
                FalcoNetworkAbilitySpan.TOPIC.set(falcoNetworkAbilitySpan, this.f56180B0);
                if (this.f56248p == 1) {
                    FalcoNetworkAbilitySpan.PROTOCOL_TYPE.set(falcoNetworkAbilitySpan, "cache");
                }
                if (m61701q() != null) {
                    FalcoNetworkAbilitySpan.DESERIALIZE_TIME.set(falcoNetworkAbilitySpan, Long.valueOf(m61701q().f56277f));
                }
                falcoNetworkAbilitySpan.finish((this.f56256t == -8 || this.f56260v) ? "cancel" : this.f56262w == 0 ? UCExtension.MOVE_CURSOR_KEY_SUCCEED : "failed");
            } catch (Throwable unused) {
                TBSdkLog.m61547e("mtopsdk", this.f56217V, "FullTrack sdk version not compatible");
            }
        }
    }

    /* renamed from: e */
    public final void m61692e(C19231e c19231e) {
        HashMap map = new HashMap();
        map.put("instanceId", c19231e.f56213S);
        map.put("accountSite", c19231e.f56218V0);
        map.put("requestDomain", c19231e.f56220W0);
        map.put("requestType", String.valueOf(c19231e.f56222X0));
        map.put("returnType", String.valueOf(c19231e.f56224Y0));
        map.put("allTime", String.valueOf(c19231e.f56228a1 - c19231e.f56226Z0));
        InterfaceC22479b interfaceC22479b = this.f56255s0;
        if (interfaceC22479b != null) {
            interfaceC22479b.mo71756a("mtopsdk", "mtopH5Site", map, null);
        }
    }

    /* renamed from: f */
    public void m61693f(Map map, Set set) {
        if (f56176g1.compareAndSet(false, true)) {
            m61705v(set);
        }
        InterfaceC22479b interfaceC22479b = this.f56255s0;
        if (interfaceC22479b != null) {
            interfaceC22479b.mo71756a("mtopsdk", "mtopSiteType", map, null);
        }
    }

    /* renamed from: h */
    public void m61694h(boolean z11) {
        this.f56227a = z11;
        if (!z11 || this.f56229b) {
            return;
        }
        if (AbstractC19213c.m61578k()) {
            AbstractC19230d.m61686e(new b());
        } else {
            m61696l();
        }
    }

    /* renamed from: j */
    public long m61695j() {
        return System.nanoTime() / 1000000;
    }

    /* renamed from: l */
    public final void m61696l() {
        String str;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        if (this.f56255s0 == null) {
            return;
        }
        if (f56174e1.compareAndSet(false, true)) {
            m61706w();
        }
        try {
            HashMap map = new HashMap();
            map.put(MtopJSBridge.MtopJSParam.API, this.f56211R);
            map.put(ANetBridge.RESULT_KEY, this.f56258u);
            map.put("retType", String.valueOf(this.f56262w));
            map.put("httpResponseStatus", String.valueOf(this.f56256t));
            map.put(ExperimentCognationPO.TYPE_DOMAIN, this.f56266y);
            map.put("reqSource", String.valueOf(this.f56221X));
            map.put("cacheSwitch", String.valueOf(this.f56252r));
            map.put("cacheHitType", String.valueOf(this.f56248p));
            map.put("clientTraceId", this.f56223Y);
            map.put("serverTraceId", this.f56225Z);
            map.put(DictionaryKeys.V2_PAGENAME, this.f56249p0);
            map.put(MtopJSBridge.MtopJSParam.PAGE_URL, this.f56243k0);
            map.put("backGround", String.valueOf(this.f56251q0 ? 1 : 0));
            map.put("isMain", String.valueOf(this.f56253r0 ? 1 : 0));
            map.put("securityFeature", String.valueOf(C19214d.m61582a().f56106z));
            map.put("isPrefetch", String.valueOf(this.f56208P0 ? 1 : 0));
            map.put("handler", String.valueOf(this.f56210Q0 ? 1 : 0));
            map.put("instanceId", this.f56213S);
            map.put("switchToPost", String.valueOf(this.f56216U0 ? 1 : 0));
            map.put("isSignDegraded", String.valueOf(this.f56230b1 ? 1 : 0));
            map.put("bizTopic", this.f56180B0);
            map.put("pageIndex", String.valueOf(this.f56178A0));
            map.put("isJsTimeoutEnable", String.valueOf(this.f56235d1 ? 1 : 0));
            map.put("bizId", !TextUtils.isEmpty(this.f56269z0) ? this.f56269z0 : String.valueOf(this.f56267y0));
            NetworkStats networkStatsM61700p = m61700p();
            if (networkStatsM61700p != null) {
                str = "0";
                obj = "isMain";
                map.put("connType", networkStatsM61700p.connectionType);
                map.put("isSSL", networkStatsM61700p.isSSL ? "1" : str);
                map.put("retryTimes", String.valueOf(networkStatsM61700p.retryTimes));
                map.put("ip_port", networkStatsM61700p.ip_port);
            } else {
                str = "0";
                obj = "isMain";
            }
            if (Mtop.f56126j) {
                obj2 = "backGround";
                map.put("launchType", String.valueOf(SceneIdentifier.getStartType()));
                map.put("appLaunchExternal", SceneIdentifier.isUrlLaunch() ? "1" : str);
                obj3 = MtopJSBridge.MtopJSParam.PAGE_URL;
                map.put("sinceAppLaunchInterval", String.valueOf(this.f56193I - SceneIdentifier.getAppLaunchTime()));
                map.put("deviceLevel", String.valueOf(SceneIdentifier.getDeviceLevel()));
                if (SceneIdentifier.getStartType() != 1) {
                    map.put("sinceLastLaunchInternal", String.valueOf((int) (SceneIdentifier.getAppLaunchTime() - SceneIdentifier.getLastLaunchTime())));
                }
                String tBSpeedBucket = ABTestCenter.getTBSpeedBucket();
                if (TextUtils.isEmpty(tBSpeedBucket)) {
                    tBSpeedBucket = str;
                }
                map.put("speedBucket", tBSpeedBucket);
                String uTABTestBucketId = ABTestCenter.getUTABTestBucketId("mtopsdk");
                if (TextUtils.isEmpty(uTABTestBucketId)) {
                    uTABTestBucketId = str;
                }
                map.put("speedBucketId", uTABTestBucketId);
            } else {
                obj2 = "backGround";
                obj3 = MtopJSBridge.MtopJSParam.PAGE_URL;
            }
            HashMap map2 = new HashMap();
            map2.put("totalTime", Double.valueOf(this.f56231c));
            map2.put("networkExeTime", Double.valueOf(this.f56234d));
            map2.put("cacheCostTime", Double.valueOf(this.f56250q));
            map2.put("cacheResponseParseTime", Double.valueOf(this.f56254s));
            map2.put("waitExecuteTime", Double.valueOf(this.f56236e));
            map2.put("waitCallbackTime", Double.valueOf(this.f56240i));
            map2.put("waitExecute2BuildParamTime", Double.valueOf(this.f56237f));
            map2.put("buildParamsTime", Double.valueOf(this.f56241j));
            map2.put("buildParams2NetworkTime", Double.valueOf(this.f56238g));
            map2.put("startCallBack2EndTime", Double.valueOf(this.f56239h));
            map2.put("signTime", Double.valueOf(this.f56245m));
            map2.put("wuaTime", Double.valueOf(this.f56246n));
            map2.put("miniWuaTime", Double.valueOf(this.f56247o));
            map2.put("callbackPocTime", Double.valueOf(this.f56214S0));
            map2.put("allTime", Double.valueOf(this.f56215T0));
            map2.put("requestPocTime", Double.valueOf(this.f56212R0));
            if (networkStatsM61700p != null) {
                map2.put("processTime", Double.valueOf(networkStatsM61700p.processTime));
                map2.put("firstDataTime", Double.valueOf(networkStatsM61700p.firstDataTime));
                map2.put("recDataTime", Double.valueOf(networkStatsM61700p.recDataTime));
                map2.put("oneWayTime_ANet", Double.valueOf(networkStatsM61700p.oneWayTime_ANet));
                map2.put("serverRT", Double.valueOf(networkStatsM61700p.serverRT));
                map2.put("revSize", Double.valueOf(networkStatsM61700p.recvSize));
                map2.put("dataSpeed", Double.valueOf(networkStatsM61700p.dataSpeed));
            }
            if (this.f56209Q != null) {
                map2.put("rbReqTime", Double.valueOf(r4.f56275d));
                map2.put("toMainThTime", Double.valueOf(this.f56209Q.f56280i));
                map2.put("mtopDispatchTime", Double.valueOf(this.f56209Q.f56281j));
                map2.put("bizCallbackTime", Double.valueOf(this.f56209Q.f56282k));
                map2.put("mtopJsonParseTime", Double.valueOf(this.f56209Q.f56277f));
                map2.put("mtopReqTime", Double.valueOf(this.f56209Q.f56272a));
            }
            InterfaceC22479b interfaceC22479b = this.f56255s0;
            if (interfaceC22479b != null) {
                interfaceC22479b.mo71756a("mtopsdk", "mtopStats", map, map2);
            }
            if (AbstractC19227a.m61664l(this.f56258u)) {
                obj4 = "instanceId";
            } else {
                HashMap map3 = new HashMap();
                map3.put(MtopJSBridge.MtopJSParam.API, this.f56211R);
                map3.put(ANetBridge.RESULT_KEY, this.f56258u);
                map3.put("retType", String.valueOf(this.f56262w));
                map3.put("reqSource", String.valueOf(this.f56221X));
                map3.put("mappingCode", this.f56264x);
                map3.put("httpResponseStatus", String.valueOf(this.f56256t));
                map3.put(ExperimentCognationPO.TYPE_DOMAIN, this.f56266y);
                map3.put("refer", this.f56243k0);
                map3.put("clientTraceId", this.f56223Y);
                map3.put("serverTraceId", this.f56225Z);
                map3.put(DictionaryKeys.V2_PAGENAME, this.f56249p0);
                map3.put(obj3, this.f56243k0);
                map3.put(obj2, String.valueOf(this.f56251q0 ? 1 : 0));
                map3.put(obj, String.valueOf(this.f56253r0 ? 1 : 0));
                map3.put("securityFeature", String.valueOf(C19214d.m61582a().f56106z));
                map3.put("isPrefetch", String.valueOf(this.f56208P0 ? 1 : 0));
                Object obj5 = "instanceId";
                map3.put(obj5, this.f56213S);
                map3.put("switchToPost", String.valueOf(this.f56216U0 ? 1 : 0));
                map3.put("isSignDegraded", String.valueOf(this.f56230b1 ? 1 : 0));
                map3.put("isJsTimeoutEnable", String.valueOf(this.f56235d1 ? 1 : 0));
                InterfaceC22479b interfaceC22479b2 = this.f56255s0;
                obj4 = obj5;
                if (interfaceC22479b2 != null) {
                    interfaceC22479b2.mo71756a("mtopsdk", "mtopExceptions", map3, null);
                    obj4 = obj5;
                }
            }
            HashMap map4 = new HashMap();
            map4.put("bizId", !TextUtils.isEmpty(this.f56269z0) ? this.f56269z0 : String.valueOf(this.f56267y0));
            map4.put("pTraceId", this.f56182C0);
            map4.put(MtopJSBridge.MtopJSParam.API, this.f56211R);
            map4.put("version", this.f56211R);
            map4.put(ExperimentCognationPO.TYPE_DOMAIN, this.f56266y);
            map4.put("httpResponseStatus", String.valueOf(this.f56256t));
            map4.put(ANetBridge.RESULT_KEY, this.f56258u);
            map4.put("bxSessionId", this.f56188F0);
            map4.put("bxUI", String.valueOf(this.f56190G0));
            map4.put("bxMainAction", String.valueOf(this.f56192H0));
            map4.put("bxSubAction", String.valueOf(this.f56194I0));
            map4.put("bxRetry", String.valueOf(this.f56196J0));
            map4.put(obj4, this.f56213S);
            HashMap map5 = new HashMap();
            map5.put("bxSleep", Double.valueOf(this.f56198K0));
            map5.put("checkTime", Double.valueOf(this.f56202M0 - this.f56200L0));
            map5.put("processTime", Double.valueOf(this.f56206O0 - this.f56204N0));
            InterfaceC22479b interfaceC22479b3 = this.f56255s0;
            if (interfaceC22479b3 != null) {
                interfaceC22479b3.mo71756a("mtopsdk", "baxiaAction", map4, map5);
            }
        } catch (Throwable th2) {
            try {
                TBSdkLog.m61547e("mtopsdk.MtopStatistics", this.f56217V, "[commitStatData] commit mtopStats error ---" + th2.toString());
            } finally {
                this.f56227a = false;
            }
        }
    }

    /* renamed from: m */
    public void m61697m() {
        if (this.f56217V == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[falcoId:");
        sb2.append(this.f56261v0);
        sb2.append("] ");
        sb2.append("|");
        sb2.append("MtopStatistics,");
        sb2.append(this.f56205O);
        TBSdkLog.m61547e("mtopsdk", this.f56217V, sb2.toString());
        AbstractC19228b.m61668c(this.f56259u0, sb2.toString());
    }

    /* renamed from: n */
    public void m61698n() {
        if (this.f56217V == null) {
            return;
        }
        TBSdkLog.m61547e("mtopsdk", this.f56217V, "[falcoId:" + this.f56261v0 + "] |start");
    }

    /* renamed from: o */
    public StatisticData m61699o() {
        if (this.f56207P == null) {
            return null;
        }
        StatisticData statisticData = new StatisticData();
        NetworkStats networkStats = this.f56207P;
        statisticData.isRequestSuccess = networkStats.isRequestSuccess;
        statisticData.connectionType = networkStats.connectionType;
        statisticData.oneWayTime_ANet = networkStats.oneWayTime_ANet;
        statisticData.serverRT = networkStats.serverRT;
        statisticData.totalSize = networkStats.recvSize;
        return statisticData;
    }

    /* renamed from: p */
    public NetworkStats m61700p() {
        return this.f56207P;
    }

    /* renamed from: q */
    public synchronized c m61701q() {
        try {
            if (this.f56209Q == null) {
                this.f56209Q = new c(this, null);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f56209Q;
    }

    /* renamed from: r */
    public String m61702r() {
        if (!Mtop.f56126j) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(SceneIdentifier.getStartType());
        sb2.append(",");
        sb2.append(SceneIdentifier.isUrlLaunch() ? "1" : "0");
        sb2.append(",");
        sb2.append(this.f56193I);
        sb2.append(",");
        sb2.append(SceneIdentifier.getAppLaunchTime());
        sb2.append(",");
        sb2.append(SceneIdentifier.getDeviceLevel());
        return sb2.toString();
    }

    /* renamed from: s */
    public void m61703s() {
        long jM61695j = m61695j();
        this.f56179B = jM61695j;
        long j11 = this.f56268z;
        this.f56231c = jM61695j - j11;
        long j12 = this.f56177A;
        this.f56236e = j12 > j11 ? j12 - j11 : 0L;
        long j13 = this.f56181C;
        this.f56250q = j13 > 0 ? j13 - j11 : 0L;
        this.f56254s = this.f56185E - this.f56183D;
        if (this.f56189G == 0) {
            this.f56189G = m61695j();
        }
        long j14 = this.f56189G;
        long j15 = this.f56187F;
        this.f56234d = j14 - j15;
        long j16 = this.f56191H;
        this.f56240i = j16 > j14 ? j16 - j14 : 0L;
        this.f56237f = this.f56242k - this.f56177A;
        this.f56238g = j15 - this.f56244l;
        this.f56239h = this.f56179B - j16;
        this.f56212R0 = j15 - this.f56268z;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("apiKey=");
        sb2.append(this.f56211R);
        sb2.append(",httpResponseStatus=");
        sb2.append(this.f56256t);
        sb2.append(",retCode=");
        sb2.append(this.f56258u);
        sb2.append(",retType=");
        sb2.append(this.f56262w);
        sb2.append(",reqSource=");
        sb2.append(this.f56221X);
        sb2.append(",mappingCode=");
        sb2.append(this.f56264x);
        sb2.append(",eagleEyeTraceId=");
        sb2.append(this.f56232c0);
        sb2.append(",isCbMain=");
        sb2.append(this.f56253r0);
        sb2.append(",isReqMain=");
        sb2.append(this.f56186E0);
        sb2.append(",isReqSync=");
        sb2.append(this.f56184D0);
        sb2.append(",mtopTotalTime=");
        sb2.append(this.f56231c);
        sb2.append(",waitExecuteTime=");
        sb2.append(this.f56236e);
        sb2.append(",waitExecute2BuildParamTime=");
        sb2.append(this.f56237f);
        sb2.append(",buildParamsTime=");
        sb2.append(this.f56241j);
        sb2.append(",buildParams2NetworkTime=");
        sb2.append(this.f56238g);
        sb2.append(",networkTotalTime=");
        sb2.append(this.f56234d);
        sb2.append(",waitCallbackTime=");
        sb2.append(this.f56240i);
        sb2.append(",startCallBack2EndTime=");
        sb2.append(this.f56239h);
        sb2.append(",computeSignTime=");
        sb2.append(this.f56245m);
        sb2.append(",computeMiniWuaTime=");
        sb2.append(this.f56247o);
        sb2.append(",computeWuaTime=");
        sb2.append(this.f56246n);
        sb2.append(",cacheSwitch=");
        sb2.append(this.f56252r);
        sb2.append(",cacheHitType=");
        sb2.append(this.f56248p);
        sb2.append(",cacheCostTime=");
        sb2.append(this.f56250q);
        sb2.append(",cacheResponseParseTime=");
        sb2.append(this.f56254s);
        sb2.append(",useSecurityAdapter=");
        sb2.append(C19421d.m62241o().m62266r());
        sb2.append(",isPrefetch=");
        sb2.append(this.f56208P0);
        sb2.append(",pTraceId=");
        sb2.append(this.f56182C0);
        sb2.append(",isSignDegraded=");
        sb2.append(this.f56230b1);
        sb2.append(",isJsTimeoutEnable=");
        sb2.append(this.f56235d1);
        if (this.f56207P != null) {
            sb2.append(",");
            if (AbstractC23171c.m73456c(this.f56207P.netStatSum)) {
                sb2.append(this.f56207P.sumNetStat());
            } else {
                sb2.append(this.f56207P.netStatSum);
            }
        }
        this.f56205O = sb2.toString();
        if (this.f56227a && !this.f56229b) {
            if (AbstractC19213c.m61578k()) {
                AbstractC19230d.m61686e(new a());
            } else {
                m61696l();
            }
        }
        TBSdkLog.m61554l(this.f56223Y, this.f56225Z);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i("mtopsdk.MtopStatistics", this.f56217V, toString());
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("MtopStatistics ");
        sb2.append(hashCode());
        sb2.append("[SumStat(ms)]:");
        sb2.append(this.f56205O);
        if (this.f56209Q != null) {
            sb2.append(" [rbStatData]:");
            sb2.append(this.f56209Q);
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public final void m61704u() {
        HashSet hashSet = new HashSet();
        hashSet.add("instanceId");
        hashSet.add("accountSite");
        hashSet.add("requestDomain");
        hashSet.add("requestType");
        hashSet.add("returnType");
        hashSet.add("allTime");
        InterfaceC22479b interfaceC22479b = this.f56255s0;
        if (interfaceC22479b != null) {
            interfaceC22479b.mo71757b("mtopsdk", "mtopH5Site", hashSet, null, false);
        }
    }

    /* renamed from: v */
    public final void m61705v(Set set) {
        try {
            InterfaceC22479b interfaceC22479b = this.f56255s0;
            if (interfaceC22479b == null) {
                TBSdkLog.m61547e("mtopsdk.MtopStatistics", this.f56217V, "[registerMtopSite]register MtopSite error, uploadStats=null");
            } else if (interfaceC22479b != null) {
                interfaceC22479b.mo71757b("mtopsdk", "mtopSiteType", set, null, false);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61547e("mtopsdk.MtopStatistics", this.f56217V, "[registerMtopSite] register MtopSite error ---" + th2.toString());
        }
    }

    /* renamed from: w */
    public final void m61706w() {
        String str;
        try {
            if (this.f56255s0 == null) {
                TBSdkLog.m61547e("mtopsdk.MtopStatistics", this.f56217V, "[registerMtopStats]register MtopStats error, uploadStats=null");
                return;
            }
            HashSet hashSet = new HashSet();
            hashSet.add(MtopJSBridge.MtopJSParam.API);
            hashSet.add(ExperimentCognationPO.TYPE_DOMAIN);
            hashSet.add("httpResponseStatus");
            hashSet.add(ANetBridge.RESULT_KEY);
            hashSet.add("retType");
            hashSet.add("reqSource");
            try {
                hashSet.add("cacheSwitch");
                hashSet.add("cacheHitType");
                hashSet.add("clientTraceId");
                hashSet.add("serverTraceId");
                hashSet.add("connType");
                hashSet.add("isSSL");
                hashSet.add("retryTimes");
                hashSet.add("ip_port");
                hashSet.add(DictionaryKeys.V2_PAGENAME);
                hashSet.add(MtopJSBridge.MtopJSParam.PAGE_URL);
                hashSet.add("backGround");
                hashSet.add("isMain");
                hashSet.add("isPrefetch");
                hashSet.add("handler");
                hashSet.add("instanceId");
                hashSet.add("switchToPost");
                hashSet.add("isSignDegraded");
                hashSet.add("bizTopic");
                hashSet.add("pageIndex");
                hashSet.add("isJsTimeoutEnable");
                hashSet.add("bizId");
                hashSet.add("launchType");
                hashSet.add("appLaunchExternal");
                hashSet.add("sinceAppLaunchInterval");
                hashSet.add("deviceLevel");
                hashSet.add("sinceLastLaunchInternal");
                hashSet.add("securityFeature");
                hashSet.add("speedBucket");
                hashSet.add("speedBucketId");
                HashSet hashSet2 = new HashSet();
                hashSet2.add("totalTime");
                hashSet2.add("waitExecuteTime");
                hashSet2.add("waitExecute2BuildParamTime");
                hashSet2.add("buildParamsTime");
                hashSet2.add("buildParams2NetworkTime");
                hashSet2.add("networkExeTime");
                hashSet2.add("waitCallbackTime");
                hashSet2.add("startCallBack2EndTime");
                hashSet2.add("cacheCostTime");
                hashSet2.add("cacheResponseParseTime");
                hashSet2.add("signTime");
                hashSet2.add("wuaTime");
                hashSet2.add("miniWuaTime");
                hashSet2.add("requestPocTime");
                hashSet2.add("callbackPocTime");
                hashSet2.add("allTime");
                hashSet2.add("rbReqTime");
                hashSet2.add("toMainThTime");
                hashSet2.add("mtopDispatchTime");
                hashSet2.add("bizCallbackTime");
                hashSet2.add("mtopJsonParseTime");
                hashSet2.add("mtopReqTime");
                hashSet2.add("processTime");
                hashSet2.add("firstDataTime");
                hashSet2.add("recDataTime");
                hashSet2.add("revSize");
                hashSet2.add("dataSpeed");
                hashSet2.add("oneWayTime_ANet");
                hashSet2.add("serverRT");
                InterfaceC22479b interfaceC22479b = this.f56255s0;
                if (interfaceC22479b != null) {
                    interfaceC22479b.mo71757b("mtopsdk", "mtopStats", hashSet, hashSet2, false);
                }
                HashSet hashSet3 = new HashSet();
                hashSet3.add(MtopJSBridge.MtopJSParam.API);
                hashSet3.add(ExperimentCognationPO.TYPE_DOMAIN);
                hashSet3.add(ANetBridge.RESULT_KEY);
                hashSet3.add("retType");
                hashSet3.add("reqSource");
                hashSet3.add("mappingCode");
                hashSet3.add("httpResponseStatus");
                hashSet3.add("refer");
                hashSet3.add("clientTraceId");
                hashSet3.add("serverTraceId");
                hashSet3.add(DictionaryKeys.V2_PAGENAME);
                hashSet3.add(MtopJSBridge.MtopJSParam.PAGE_URL);
                hashSet3.add("backGround");
                hashSet3.add("securityFeature");
                hashSet3.add("instanceId");
                hashSet3.add("switchToPost");
                InterfaceC22479b interfaceC22479b2 = this.f56255s0;
                if (interfaceC22479b2 != null) {
                    interfaceC22479b2.mo71757b("mtopsdk", "mtopExceptions", hashSet3, null, false);
                }
                HashSet hashSet4 = new HashSet();
                hashSet4.add("bizId");
                hashSet4.add("pTraceId");
                hashSet4.add(MtopJSBridge.MtopJSParam.API);
                hashSet4.add("version");
                hashSet4.add(ExperimentCognationPO.TYPE_DOMAIN);
                hashSet4.add("httpResponseStatus");
                hashSet4.add(ANetBridge.RESULT_KEY);
                hashSet4.add("bxSessionId");
                hashSet4.add("bxUI");
                hashSet4.add("bxMainAction");
                hashSet4.add("bxSubAction");
                hashSet4.add("bxRetry");
                hashSet4.add("instanceId");
                HashSet hashSet5 = new HashSet();
                hashSet5.add("bxSleep");
                hashSet5.add("checkTime");
                hashSet5.add("processTime");
                InterfaceC22479b interfaceC22479b3 = this.f56255s0;
                if (interfaceC22479b3 != null) {
                    interfaceC22479b3.mo71757b("mtopsdk", "baxiaAction", hashSet4, hashSet5, false);
                }
                str = "mtopsdk.MtopStatistics";
                try {
                    TBSdkLog.m61551i(str, this.f56217V, "[registerMtopStats]register MtopStats executed.uploadStats=" + this.f56255s0);
                } catch (Throwable th2) {
                    th = th2;
                    TBSdkLog.m61547e(str, this.f56217V, "[registerMtopStats] register MtopStats error ---" + th.toString());
                }
            } catch (Throwable th3) {
                th = th3;
                str = "mtopsdk.MtopStatistics";
            }
        } catch (Throwable th4) {
            th = th4;
            str = "mtopsdk.MtopStatistics";
        }
    }

    public C19231e(InterfaceC22479b interfaceC22479b, InterfaceC19219c interfaceC19219c, MtopNetworkProp mtopNetworkProp) {
        this(interfaceC22479b, interfaceC19219c);
        if (mtopNetworkProp != null) {
            this.f56249p0 = mtopNetworkProp.pageName;
            this.f56243k0 = AbstractC19213c.m61570c(mtopNetworkProp.pageUrl);
            this.f56251q0 = mtopNetworkProp.backGround;
        }
    }
}
