package mtopsdk.mtop.intf;

import ab0.C0172a;
import android.os.Handler;
import android.text.TextUtils;
import com.taobao.analysis.fulltrace.FullTraceAnalysis;
import com.taobao.analysis.v3.FalcoGlobalTracer;
import com.taobao.analysis.v3.FalcoNetworkAbilitySpan;
import com.taobao.analysis.v3.FalcoTracer;
import com.taobao.opentracing.api.SpanContext;
import dc0.AbstractC14009a;
import fb0.InterfaceC14463a;
import hb0.AbstractC15092a;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.DefaultMtopCallback;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopCallback$MtopCacheListener;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.common.listener.MtopBaseListenerProxy;
import mtopsdk.mtop.common.listener.MtopCacheListenerProxy;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.intf.C19225b;
import mtopsdk.mtop.util.AbstractC19227a;
import mtopsdk.mtop.util.AbstractC19228b;
import mtopsdk.mtop.util.AbstractC19229c;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.mtop.util.AbstractC19232f;
import mtopsdk.mtop.util.C19231e;
import vb0.C22481d;
import vb0.InterfaceC22479b;
import ya0.AbstractC23171c;

/* loaded from: classes3.dex */
public class MtopBuilder {
    private static final String TAG = "mtopsdk.MtopBuilder";
    public InterfaceC19218b listener;
    protected C0172a mtopContext;
    protected Mtop mtopInstance;
    protected C19225b mtopPrefetch;
    public final MtopNetworkProp mtopProp;
    public MtopRequest request;

    @Deprecated
    public Object requestContext;
    public String requestId;
    protected C19231e stat;

    /* renamed from: mtopsdk.mtop.intf.MtopBuilder$a */
    public class RunnableC19223a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C0172a f56142a;

        public RunnableC19223a(C0172a c0172a) {
            this.f56142a = c0172a;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC19228b.m61669d(this.f56142a.f435g);
            this.f56142a.f435g.f56177A = MtopBuilder.this.stat.m61695j();
            MtopBuilder.this.mtopInstance.m61604d();
            InterfaceC14463a interfaceC14463a = MtopBuilder.this.mtopInstance.m61607h().f56974K;
            if (interfaceC14463a != null) {
                interfaceC14463a.mo50923a(null, this.f56142a);
            }
            AbstractC15092a.m52686a(interfaceC14463a, this.f56142a);
        }
    }

    public MtopBuilder(Mtop mtop, InterfaceC19086a interfaceC19086a, String str) {
        this(mtop, AbstractC19229c.m61679c(interfaceC19086a), str);
    }

    /* renamed from: a */
    public final ApiID m61625a(InterfaceC19218b interfaceC19218b) {
        SpanContext spanContextExtractMapToContext;
        C19231e c19231e = this.stat;
        c19231e.f56268z = c19231e.m61695j();
        C0172a c0172aCreateMtopContext = createMtopContext(interfaceC19218b);
        c0172aCreateMtopContext.f435g.f56213S = c0172aCreateMtopContext.f429a.m61606g();
        c0172aCreateMtopContext.f435g.f56235d1 = this.mtopProp.isTimeoutEnable;
        this.mtopContext = c0172aCreateMtopContext;
        c0172aCreateMtopContext.f434f = new ApiID(null, c0172aCreateMtopContext);
        try {
            if (Mtop.f56126j) {
                String strCreateRequest = !TextUtils.isEmpty(this.mtopProp.fullTraceId) ? this.mtopProp.fullTraceId : FullTraceAnalysis.getInstance().createRequest("mtop");
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    FalcoTracer.FalcoSpanBuilder falcoSpanBuilderBuildSpan = falcoTracer.buildSpan("mtop", "MTOP_UnknownScene");
                    Map<String, String> map = this.mtopProp.openTraceContext;
                    if (map != null && !map.isEmpty() && (spanContextExtractMapToContext = falcoTracer.extractMapToContext(this.mtopProp.openTraceContext)) != null) {
                        falcoSpanBuilderBuildSpan.asChildOf(spanContextExtractMapToContext);
                    }
                    FalcoNetworkAbilitySpan falcoNetworkAbilitySpanStartNetworkAbilitySpan = falcoSpanBuilderBuildSpan.startNetworkAbilitySpan();
                    C19231e c19231e2 = c0172aCreateMtopContext.f435g;
                    c19231e2.f56259u0 = falcoNetworkAbilitySpanStartNetworkAbilitySpan;
                    c19231e2.f56263w0 = falcoTracer.injectContextToMap(falcoNetworkAbilitySpanStartNetworkAbilitySpan.context());
                }
                if (!TextUtils.isEmpty(strCreateRequest)) {
                    C19231e c19231e3 = c0172aCreateMtopContext.f435g;
                    c19231e3.f56261v0 = strCreateRequest;
                    c19231e3.f56257t0 = strCreateRequest;
                    if (TextUtils.isEmpty(this.mtopProp.bizIdStr)) {
                        c0172aCreateMtopContext.f435g.f56267y0 = this.mtopProp.bizId;
                    } else {
                        c0172aCreateMtopContext.f435g.f56269z0 = this.mtopProp.bizIdStr;
                    }
                    C19231e c19231e4 = c0172aCreateMtopContext.f435g;
                    MtopNetworkProp mtopNetworkProp = this.mtopProp;
                    c19231e4.f56178A0 = mtopNetworkProp.pageIndex;
                    c19231e4.f56180B0 = mtopNetworkProp.bizTopic;
                    c19231e4.f56182C0 = mtopNetworkProp.pTraceId;
                    c19231e4.f56186E0 = AbstractC19213c.m61578k();
                    c0172aCreateMtopContext.f435g.m61698n();
                    AbstractC19228b.m61672g(c0172aCreateMtopContext.f435g, c0172aCreateMtopContext.f430b.getKey());
                }
            }
            c0172aCreateMtopContext.f429a.f56131d.getClass();
            if (AbstractC19213c.m61578k() || !this.mtopInstance.m61616r()) {
                AbstractC19230d.m61685d().submit(new RunnableC19223a(c0172aCreateMtopContext));
            } else {
                c0172aCreateMtopContext.f435g.f56177A = this.stat.m61695j();
                AbstractC19228b.m61669d(c0172aCreateMtopContext.f435g);
                InterfaceC14463a interfaceC14463a = this.mtopInstance.m61607h().f56974K;
                if (interfaceC14463a != null) {
                    interfaceC14463a.mo50923a(null, c0172aCreateMtopContext);
                }
                AbstractC15092a.m52686a(interfaceC14463a, c0172aCreateMtopContext);
            }
            return c0172aCreateMtopContext.f434f;
        } catch (Throwable unused) {
            return c0172aCreateMtopContext.f434f;
        }
    }

    public MtopBuilder addCacheKeyParamBlackList(List list) {
        if (list != null) {
            this.mtopProp.cacheKeyBlackList = list;
        }
        return this;
    }

    public MtopBuilder addHttpQueryParameter(String str, String str2) {
        if (!AbstractC23171c.m73456c(str) && !AbstractC23171c.m73456c(str2)) {
            MtopNetworkProp mtopNetworkProp = this.mtopProp;
            if (mtopNetworkProp.queryParameterMap == null) {
                mtopNetworkProp.queryParameterMap = new HashMap();
            }
            this.mtopProp.queryParameterMap.put(str, str2);
            return this;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b(TAG, "[addHttpQueryParameter]add HttpQueryParameter error,key=" + str + ",value=" + str2);
        }
        return this;
    }

    public MtopBuilder addListener(InterfaceC19218b interfaceC19218b) {
        this.listener = interfaceC19218b;
        return this;
    }

    public MtopBuilder addMteeUa(String str) {
        addHttpQueryParameter("ua", str);
        return this;
    }

    public MtopBuilder addOpenApiParams(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.openAppKey = str;
        mtopNetworkProp.accessToken = str2;
        return this;
    }

    public MtopBuilder allowSwitchToPOST(boolean z11) {
        this.mtopProp.allowSwitchToPOST = z11;
        return this;
    }

    public ApiID asyncRequest() {
        this.stat.f56184D0 = false;
        return m61625a(this.listener);
    }

    /* renamed from: b */
    public final MtopBaseListenerProxy m61626b(InterfaceC19218b interfaceC19218b) {
        return interfaceC19218b == null ? new MtopBaseListenerProxy(new DefaultMtopCallback()) : interfaceC19218b instanceof MtopCallback$MtopCacheListener ? new MtopCacheListenerProxy(interfaceC19218b) : new MtopBaseListenerProxy(interfaceC19218b);
    }

    public C0172a createMtopContext(InterfaceC19218b interfaceC19218b) {
        C0172a c0172a = new C0172a();
        c0172a.f429a = this.mtopInstance;
        C19231e c19231e = this.stat;
        c0172a.f435g = c19231e;
        c0172a.f436h = c19231e.f56217V;
        MtopRequest mtopRequest = this.request;
        c0172a.f430b = mtopRequest;
        c0172a.f432d = this.mtopProp;
        c0172a.f433e = interfaceC19218b;
        c0172a.f443o = this;
        if (mtopRequest != null) {
            c19231e.f56211R = mtopRequest.getKey();
            this.stat.f56221X = this.mtopProp.reqSource;
        }
        if (AbstractC23171c.m73456c(c0172a.f432d.ttid)) {
            c0172a.f432d.ttid = this.mtopInstance.m61612n();
        }
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        return c0172a;
    }

    public MtopBuilder enableProgressListener() {
        this.mtopProp.enableProgressListener = true;
        return this;
    }

    public MtopBuilder forceRefreshCache() {
        this.mtopProp.forceRefreshCache = true;
        return this;
    }

    public C0172a getMtopContext() {
        return this.mtopContext;
    }

    public Mtop getMtopInstance() {
        return this.mtopInstance;
    }

    public C19225b getMtopPrefetch() {
        return this.mtopPrefetch;
    }

    public Object getReqContext() {
        return this.mtopProp.reqContext;
    }

    public MtopResponse handleAsyncTimeoutException() {
        MtopResponse mtopResponse = new MtopResponse(this.request.getApiName(), this.request.getVersion(), "ANDROID_SYS_MTOP_APICALL_ASYNC_TIMEOUT", "服务竟然出错了");
        mtopResponse.mappingCodeSuffix = AbstractC19227a.m61654b(mtopResponse.getRetCode());
        mtopResponse.mappingCode = AbstractC19227a.m61653a(mtopResponse.getResponseCode(), mtopResponse.mappingCodeSuffix);
        this.stat.f56258u = mtopResponse.getRetCode();
        this.stat.f56264x = mtopResponse.getMappingCode();
        C19231e c19231e = this.stat;
        c19231e.f56262w = 2;
        mtopResponse.setMtopStat(c19231e);
        this.stat.m61703s();
        this.stat.m61691d();
        return mtopResponse;
    }

    public MtopBuilder handler(Handler handler) {
        this.mtopProp.handler = handler;
        return this;
    }

    public MtopBuilder headers(Map map) {
        if (map != null && !map.isEmpty()) {
            MtopNetworkProp mtopNetworkProp = this.mtopProp;
            Map<String, String> map2 = mtopNetworkProp.requestHeaders;
            if (map2 != null) {
                map2.putAll(map);
                return this;
            }
            mtopNetworkProp.requestHeaders = map;
        }
        return this;
    }

    public void mtopCommitStatData(boolean z11) {
        this.stat.f56227a = z11;
    }

    public MtopBuilder prefetch(long j11, List list, C19225b.d dVar) {
        prefetch(j11, dVar);
        C19225b c19225b = this.mtopPrefetch;
        if (c19225b != null) {
            c19225b.f56152h = list;
        }
        return this;
    }

    public MtopBuilder prefetchComparator(C19225b.e eVar) {
        if (this.mtopPrefetch == null) {
            this.mtopPrefetch = new C19225b(new C22481d(this.mtopInstance.m61607h().f56998w));
        }
        this.mtopPrefetch.m61636h(eVar);
        return this;
    }

    public MtopBuilder protocol(ProtocolEnum protocolEnum) {
        if (protocolEnum != null) {
            this.mtopProp.protocol = protocolEnum;
        }
        return this;
    }

    public MtopBuilder reqContext(Object obj) {
        this.mtopProp.reqContext = obj;
        return this;
    }

    public MtopBuilder reqMethod(MethodEnum methodEnum) {
        if (methodEnum != null) {
            this.mtopProp.method = methodEnum;
        }
        return this;
    }

    public MtopBuilder retryTime(int i11) {
        this.mtopProp.retryTimes = i11;
        return this;
    }

    public MtopBuilder securitySignDegraded(boolean z11) {
        return this;
    }

    public MtopBuilder setBizId(int i11) {
        this.mtopProp.bizId = i11;
        return this;
    }

    public MtopBuilder setBizTopic(String str) {
        this.mtopProp.bizTopic = str;
        return this;
    }

    public MtopBuilder setCacheControlNoCache() {
        Map<String, String> map = this.mtopProp.requestHeaders;
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("cache-control", "no-cache");
        this.mtopProp.requestHeaders = map;
        return this;
    }

    public MtopBuilder setConnectionTimeoutMilliSecond(int i11) {
        if (i11 > 0) {
            this.mtopProp.connTimeout = i11;
        }
        return this;
    }

    public MtopBuilder setCustomDomain(String str) {
        if (str != null) {
            this.mtopProp.customDomain = str;
        }
        return this;
    }

    public MtopBuilder setJsonType(JsonTypeEnum jsonTypeEnum) {
        if (jsonTypeEnum != null) {
            addHttpQueryParameter("type", jsonTypeEnum.getJsonType());
        }
        return this;
    }

    public MtopBuilder setMiniAppKey(String str) {
        if (str != null) {
            this.mtopProp.miniAppKey = str;
        }
        return this;
    }

    public MtopBuilder setNetInfo(int i11) {
        this.mtopProp.netParam = i11;
        return this;
    }

    public MtopBuilder setOpenBiz(String str) {
        if (str != null) {
            this.mtopProp.openBiz = str;
        }
        return this;
    }

    public MtopBuilder setOpenBizData(String str) {
        if (str != null) {
            this.mtopProp.openBizData = str;
        }
        return this;
    }

    public MtopBuilder setOpenTracingContext(Map map) {
        this.mtopProp.openTraceContext = map;
        return this;
    }

    public MtopBuilder setPTraceId(String str) {
        this.mtopProp.pTraceId = str;
        return this;
    }

    public MtopBuilder setPageIndex(int i11) {
        this.mtopProp.pageIndex = i11;
        return this;
    }

    public MtopBuilder setPageName(String str) {
        if (str != null) {
            this.mtopProp.pageName = str;
            this.stat.f56249p0 = str;
        }
        return this;
    }

    public MtopBuilder setPageUrl(String str) {
        if (str != null) {
            this.mtopProp.pageUrl = str;
            this.stat.f56243k0 = str;
        }
        return this;
    }

    public MtopBuilder setPlaceId(String str) {
        this.mtopProp.placeId = str;
        return this;
    }

    public MtopBuilder setReqAppKey(String str, String str2) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.reqAppKey = str;
        mtopNetworkProp.authCode = str2;
        return this;
    }

    public MtopBuilder setReqBizExt(String str) {
        this.mtopProp.reqBizExt = str;
        return this;
    }

    public MtopBuilder setReqSource(int i11) {
        this.mtopProp.reqSource = i11;
        return this;
    }

    public MtopBuilder setReqUserId(String str) {
        this.mtopProp.reqUserId = str;
        return this;
    }

    public MtopBuilder setRequestSourceAppKey(String str) {
        if (str != null) {
            this.mtopProp.requestSourceAppKey = str;
        }
        return this;
    }

    public MtopBuilder setRouterId(String str) {
        this.mtopProp.routerId = str;
        return this;
    }

    public MtopBuilder setSocketTimeoutMilliSecond(int i11) {
        if (i11 > 0) {
            this.mtopProp.socketTimeout = i11;
        }
        return this;
    }

    public MtopBuilder setTraceId(String str) {
        this.mtopProp.fullTraceId = str;
        return this;
    }

    public MtopBuilder setUnitStrategy(String str) {
        if (str != null) {
            str.getClass();
            if (str.equals("UNIT_GUIDE")) {
                setCustomDomain("guide-acs.m.taobao.com", "guide-acs.wapa.taobao.com", "guide-acs.waptest.taobao.com");
            } else if (str.equals("UNIT_TRADE")) {
                setCustomDomain("trade-acs.m.taobao.com", "trade-acs.wapa.taobao.com", "trade-acs.waptest.taobao.com");
                return this;
            }
        }
        return this;
    }

    public MtopBuilder setUserInfo(String str) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        if (AbstractC23171c.m73456c(str)) {
            str = "DEFAULT";
        }
        mtopNetworkProp.userInfo = str;
        return this;
    }

    public MtopResponse syncRequest() {
        this.stat.f56184D0 = true;
        MtopBaseListenerProxy mtopBaseListenerProxyM61626b = m61626b(this.listener);
        m61625a(mtopBaseListenerProxyM61626b);
        synchronized (mtopBaseListenerProxyM61626b) {
            try {
            } catch (Exception e11) {
                TBSdkLog.m61549g(TAG, "[syncRequest] callback wait error", e11);
            }
            if (mtopBaseListenerProxyM61626b.response == null) {
                mtopBaseListenerProxyM61626b.wait(60000L);
            }
        }
        MtopResponse mtopResponse = mtopBaseListenerProxyM61626b.response;
        Object obj = mtopBaseListenerProxyM61626b.reqContext;
        if (obj != null) {
            this.mtopProp.reqContext = obj;
        }
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    public MtopBuilder ttid(String str) {
        this.mtopProp.ttid = str;
        return this;
    }

    public MtopBuilder useCache() {
        this.mtopProp.useCache = true;
        return this;
    }

    public MtopBuilder useWua() {
        return useWua(4);
    }

    public MtopBuilder(Mtop mtop, MtopRequest mtopRequest, String str) {
        MtopNetworkProp mtopNetworkProp = new MtopNetworkProp();
        this.mtopProp = mtopNetworkProp;
        this.listener = null;
        this.requestContext = null;
        this.stat = null;
        this.mtopInstance = mtop;
        this.request = mtopRequest;
        mtopNetworkProp.ttid = str;
        this.requestId = AbstractC19232f.m61707a();
        mtopNetworkProp.pageName = AbstractC14009a.m49577c("PageName");
        mtopNetworkProp.pageUrl = AbstractC14009a.m49577c("PageUrl");
        mtopNetworkProp.backGround = AbstractC14009a.m49581g();
        InterfaceC22479b interfaceC22479b = mtop.m61607h().f56998w;
        mtop.m61607h().getClass();
        this.stat = new C19231e(interfaceC22479b, null, mtopNetworkProp);
    }

    public MtopBuilder setBizId(String str) {
        this.mtopProp.bizIdStr = str;
        return this;
    }

    public MtopBuilder setCustomDomain(String str, String str2, String str3) {
        if (AbstractC23171c.m73458e(str)) {
            this.mtopProp.customOnlineDomain = str;
        }
        if (AbstractC23171c.m73458e(str2)) {
            this.mtopProp.customPreDomain = str2;
        }
        if (AbstractC23171c.m73458e(str3)) {
            this.mtopProp.customDailyDomain = str3;
        }
        return this;
    }

    public MtopBuilder useWua(int i11) {
        this.mtopProp.wuaFlag = i11;
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public mtopsdk.mtop.intf.MtopBuilder prefetch(long r5, mtopsdk.mtop.intf.C19225b.d r7) {
        /*
            r4 = this;
            mtopsdk.mtop.intf.b r0 = r4.mtopPrefetch
            if (r0 != 0) goto L18
            mtopsdk.mtop.intf.b r0 = new mtopsdk.mtop.intf.b
            vb0.d r1 = new vb0.d
            mtopsdk.mtop.intf.Mtop r2 = r4.mtopInstance
            nb0.a r2 = r2.m61607h()
            vb0.b r2 = r2.f56998w
            r1.<init>(r2)
            r0.<init>(r1)
            r4.mtopPrefetch = r0
        L18:
            r0 = 0
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto L46
            mtopsdk.mtop.domain.MtopRequest r0 = r4.request
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getKey()
            nb0.d r1 = nb0.C19421d.m62241o()
            java.util.Set r1 = r1.f57016f
            if (r1 == 0) goto L36
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L36
            r0 = 1
            goto L37
        L36:
            r0 = 0
        L37:
            mtopsdk.mtop.intf.b r1 = r4.mtopPrefetch
            if (r0 != 0) goto L43
            r2 = 15000(0x3a98, double:7.411E-320)
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 > 0) goto L42
            goto L43
        L42:
            r5 = r2
        L43:
            r1.m61637i(r5)
        L46:
            mtopsdk.mtop.intf.b r5 = r4.mtopPrefetch
            r5.m61635g(r7)
            mtopsdk.mtop.intf.b r5 = r4.mtopPrefetch
            mtopsdk.mtop.intf.b$e r5 = r5.m61633d()
            if (r5 != 0) goto L5d
            mtopsdk.mtop.intf.b r5 = r4.mtopPrefetch
            mtopsdk.mtop.intf.b$c r6 = new mtopsdk.mtop.intf.b$c
            r6.<init>()
            r5.m61636h(r6)
        L5d:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: mtopsdk.mtop.intf.MtopBuilder.prefetch(long, mtopsdk.mtop.intf.b$d):mtopsdk.mtop.intf.MtopBuilder");
    }

    public MtopBuilder(Mtop mtop, Object obj, String str) {
        this(mtop, AbstractC19229c.m61678b(obj), str);
    }
}
