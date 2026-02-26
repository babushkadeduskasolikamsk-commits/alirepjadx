package com.taobao.tao.remotebusiness;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.remotebusiness.listener.MtopListenerProxyFactory;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.ApiID;
import mtopsdk.mtop.common.InterfaceC19218b;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.ApiTypeEnum;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.JsonTypeEnum;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.domain.ProtocolEnum;
import mtopsdk.mtop.intf.C19225b;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.util.C19231e;
import vb0.AbstractC22480c;
import ya0.AbstractC23171c;

/* loaded from: classes.dex */
public class MtopBusiness extends MtopBuilder {
    public static final int MAX_RETRY_TIMES = 3;
    private static final String TAG = "mtopsdk.MtopBusiness";
    private static AtomicInteger seqGen = new AtomicInteger(0);
    private ApiID apiID;
    public String authParam;
    public Class<?> clazz;
    public boolean isCached;
    private boolean isCancelled;
    private boolean isErrorNotifyAfterCache;
    public InterfaceC19218b listener;
    private MtopResponse mtopResponse;
    private boolean needAuth;
    public long onBgFinishTime;
    public long reqStartTime;

    @Deprecated
    public Object requestContext;
    protected int requestType;
    protected int retryTime;
    public long sendStartTime;
    private final String seqNo;
    public boolean showAuthUI;
    private boolean showLoginUI;
    private boolean syncRequestFlag;

    public MtopBusiness(@NonNull Mtop mtop, InterfaceC19086a interfaceC19086a, String str) {
        super(mtop, interfaceC19086a, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.seqNo = genSeqNo();
    }

    public static MtopBusiness build(Mtop mtop, InterfaceC19086a interfaceC19086a, String str) {
        return new MtopBusiness(mtop, interfaceC19086a, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090 A[Catch: all -> 0x008e, TryCatch #0 {all -> 0x008e, blocks: (B:22:0x007e, B:24:0x0082, B:28:0x0099, B:30:0x009f, B:32:0x00a8, B:34:0x00af, B:27:0x0090), top: B:45:0x007e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void doErrorCallback(mtopsdk.mtop.domain.MtopResponse r6, com.taobao.tao.remotebusiness.IRemoteListener r7) {
        /*
            r5 = this;
            r0 = 1
            java.lang.String r1 = "mtopsdk.MtopBusiness"
            if (r6 != 0) goto L26
            mtopsdk.common.util.TBSdkLog$LogEnable r2 = mtopsdk.common.util.TBSdkLog.LogEnable.ErrorEnable
            boolean r2 = mtopsdk.common.util.TBSdkLog.m61552j(r2)
            if (r2 == 0) goto L7c
            java.lang.String r2 = r5.seqNo
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "mtopResponse is null."
            r3.append(r4)
            mtopsdk.mtop.domain.MtopRequest r4 = r5.request
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            mtopsdk.common.util.TBSdkLog.m61551i(r1, r2, r3)
            goto L7c
        L26:
            boolean r2 = r6.isSessionInvalid()
            if (r2 == 0) goto L4d
            mtopsdk.common.util.TBSdkLog$LogEnable r2 = mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable
            boolean r2 = mtopsdk.common.util.TBSdkLog.m61552j(r2)
            if (r2 == 0) goto L7c
            java.lang.String r2 = r5.seqNo
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "session invalid error."
            r3.append(r4)
            mtopsdk.mtop.domain.MtopRequest r4 = r5.request
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            mtopsdk.common.util.TBSdkLog.m61551i(r1, r2, r3)
            goto L7c
        L4d:
            boolean r2 = r6.isMtopServerError()
            if (r2 != 0) goto L5c
            boolean r2 = r6.isMtopSdkError()
            if (r2 == 0) goto L5a
            goto L5c
        L5a:
            r0 = 0
            goto L7c
        L5c:
            mtopsdk.common.util.TBSdkLog$LogEnable r2 = mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable
            boolean r2 = mtopsdk.common.util.TBSdkLog.m61552j(r2)
            if (r2 == 0) goto L7c
            java.lang.String r2 = r5.seqNo
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "mtopServerError or mtopSdkError."
            r3.append(r4)
            mtopsdk.mtop.domain.MtopRequest r4 = r5.request
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            mtopsdk.common.util.TBSdkLog.m61551i(r1, r2, r3)
        L7c:
            if (r0 == 0) goto L90
            boolean r2 = r7 instanceof com.taobao.tao.remotebusiness.IRemoteBaseListener     // Catch: java.lang.Throwable -> L8e
            if (r2 == 0) goto L90
            com.taobao.tao.remotebusiness.IRemoteBaseListener r7 = (com.taobao.tao.remotebusiness.IRemoteBaseListener) r7     // Catch: java.lang.Throwable -> L8e
            int r2 = r5.requestType     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r3 = r5.getReqContext()     // Catch: java.lang.Throwable -> L8e
            r7.onSystemError(r2, r6, r3)     // Catch: java.lang.Throwable -> L8e
            goto L99
        L8e:
            r6 = move-exception
            goto Lbc
        L90:
            int r2 = r5.requestType     // Catch: java.lang.Throwable -> L8e
            java.lang.Object r3 = r5.getReqContext()     // Catch: java.lang.Throwable -> L8e
            r7.onError(r2, r6, r3)     // Catch: java.lang.Throwable -> L8e
        L99:
            vb0.a r7 = vb0.AbstractC22480c.m71760c()     // Catch: java.lang.Throwable -> L8e
            if (r7 == 0) goto Lc3
            java.util.HashMap r7 = new java.util.HashMap     // Catch: java.lang.Throwable -> L8e
            r7.<init>()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r2 = "key_data_response"
            if (r6 == 0) goto Lad
            java.lang.String r6 = r6.getApi()     // Catch: java.lang.Throwable -> L8e
            goto Laf
        Lad:
            java.lang.String r6 = "response null"
        Laf:
            r7.put(r2, r6)     // Catch: java.lang.Throwable -> L8e
            vb0.a r6 = vb0.AbstractC22480c.m71760c()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r2 = "TYPE_ERROR_CALLBACK"
            r6.mo71755a(r2, r7)     // Catch: java.lang.Throwable -> L8e
            goto Lc3
        Lbc:
            java.lang.String r7 = r5.seqNo
            java.lang.String r2 = "listener onError callback error"
            mtopsdk.common.util.TBSdkLog.m61548f(r1, r7, r2, r6)
        Lc3:
            mtopsdk.common.util.TBSdkLog$LogEnable r6 = mtopsdk.common.util.TBSdkLog.LogEnable.InfoEnable
            boolean r6 = mtopsdk.common.util.TBSdkLog.m61552j(r6)
            if (r6 == 0) goto Le8
            java.lang.String r6 = r5.seqNo
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r2 = "listener onError callback, "
            r7.append(r2)
            if (r0 == 0) goto Ldc
            java.lang.String r0 = "sys error"
            goto Lde
        Ldc:
            java.lang.String r0 = "biz error"
        Lde:
            r7.append(r0)
            java.lang.String r7 = r7.toString()
            mtopsdk.common.util.TBSdkLog.m61551i(r1, r6, r7)
        Le8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.tao.remotebusiness.MtopBusiness.doErrorCallback(mtopsdk.mtop.domain.MtopResponse, com.taobao.tao.remotebusiness.IRemoteListener):void");
    }

    private String genSeqNo() {
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append("MB");
        sb2.append(seqGen.incrementAndGet());
        sb2.append('.');
        sb2.append(this.stat.f56217V);
        return sb2.toString();
    }

    private String getRequestLogInfo(String str, MtopBusiness mtopBusiness) {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append(str);
        sb2.append(" [");
        if (mtopBusiness != null) {
            sb2.append("apiName=");
            sb2.append(mtopBusiness.request.getApiName());
            sb2.append(";version=");
            sb2.append(mtopBusiness.request.getVersion());
            sb2.append(";requestType=");
            sb2.append(mtopBusiness.getRequestType());
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder addCacheKeyParamBlackList(List list) {
        return addCacheKeyParamBlackList((List<String>) list);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public ApiID asyncRequest() {
        startRequest();
        return this.apiID;
    }

    public void cancelRequest() {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i(TAG, this.seqNo, getRequestLogInfo("cancelRequest.", this));
        }
        this.isCancelled = true;
        ApiID apiID = this.apiID;
        if (apiID != null) {
            try {
                apiID.cancelApiCall();
            } catch (Throwable th2) {
                TBSdkLog.m61561s(TAG, this.seqNo, getRequestLogInfo("cancelRequest failed.", this), th2);
            }
        }
    }

    public void doFinish(MtopResponse mtopResponse, BaseOutDo baseOutDo) {
        if (this.syncRequestFlag) {
            this.mtopResponse = mtopResponse;
            synchronized (this.listener) {
                try {
                    this.listener.notify();
                } catch (Exception e11) {
                    String str = this.seqNo;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("[doFinish]syncRequest do notify Exception. apiKey=");
                    sb2.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
                    TBSdkLog.m61548f(TAG, str, sb2.toString(), e11);
                }
            }
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            StringBuilder sb3 = new StringBuilder(32);
            sb3.append("doFinish request=");
            sb3.append(this.request);
            if (mtopResponse != null) {
                sb3.append(", retCode=");
                sb3.append(mtopResponse.getRetCode());
            }
            TBSdkLog.m61551i(TAG, this.seqNo, sb3.toString());
        }
        if (this.isCancelled) {
            TBSdkLog.m61560r(TAG, this.seqNo, "request is cancelled,don't callback listener.");
            return;
        }
        InterfaceC19218b interfaceC19218b = this.listener;
        if (!(interfaceC19218b instanceof IRemoteListener)) {
            String str2 = this.seqNo;
            StringBuilder sb4 = new StringBuilder();
            sb4.append("listener did't implement IRemoteBaseListener.apiKey=");
            sb4.append(mtopResponse != null ? mtopResponse.getFullKey() : "");
            TBSdkLog.m61547e(TAG, str2, sb4.toString());
            return;
        }
        IRemoteListener iRemoteListener = (IRemoteListener) interfaceC19218b;
        if (mtopResponse == null || !mtopResponse.isApiSuccess()) {
            if (!this.isCached || this.isErrorNotifyAfterCache) {
                doErrorCallback(mtopResponse, iRemoteListener);
                return;
            } else {
                TBSdkLog.m61551i(TAG, this.seqNo, "listener onCached callback,doNothing in doFinish()");
                return;
            }
        }
        long jM61695j = this.stat.m61695j();
        C19231e c19231e = this.stat;
        c19231e.f56214S0 = jM61695j - c19231e.f56189G;
        c19231e.f56215T0 = jM61695j - c19231e.f56268z;
        c19231e.f56210Q0 = this.mtopContext.f432d.handler != null;
        try {
            iRemoteListener.onSuccess(this.requestType, mtopResponse, baseOutDo, getReqContext());
            if (AbstractC22480c.m71760c() != null) {
                HashMap map = new HashMap();
                map.put("key_data_response", mtopResponse.getApi());
                AbstractC22480c.m71760c().mo71755a("TYPE_CALLBACK", map);
            }
        } catch (Throwable th2) {
            TBSdkLog.m61548f(TAG, this.seqNo, "listener onSuccess callback error", th2);
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i(TAG, this.seqNo, "listener onSuccess callback.");
        }
    }

    public int getRequestType() {
        return this.requestType;
    }

    public int getRetryTime() {
        return this.retryTime;
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder headers(Map map) {
        return headers((Map<String, String>) map);
    }

    public boolean isNeedAuth() {
        return this.needAuth || this.authParam != null;
    }

    public boolean isShowLoginUI() {
        return this.showLoginUI;
    }

    public boolean isTaskCanceled() {
        return this.isCancelled;
    }

    @Deprecated
    public MtopBusiness registerListener(InterfaceC19218b interfaceC19218b) {
        this.listener = interfaceC19218b;
        return this;
    }

    public void retryRequest() {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i(TAG, this.seqNo, getRequestLogInfo("retryRequest.", this));
        }
        if (this.retryTime >= 3) {
            this.retryTime = 0;
            doFinish(this.mtopContext.f431c, null);
        } else {
            cancelRequest();
            startRequest(this.requestType, this.clazz);
            this.retryTime++;
        }
    }

    public MtopBusiness setErrorNotifyAfterCache(boolean z11) {
        this.isErrorNotifyAfterCache = z11;
        return this;
    }

    @Deprecated
    public void setErrorNotifyNeedAfterCache(boolean z11) {
        setErrorNotifyAfterCache(z11);
    }

    public MtopBusiness setNeedAuth(String str, boolean z11) {
        this.authParam = str;
        this.showAuthUI = z11;
        this.needAuth = true;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("[setNeedAuth] authParam=");
            sb2.append(str);
            sb2.append(", showAuthUI=");
            sb2.append(z11);
            sb2.append(", needAuth=");
            sb2.append(this.needAuth);
            TBSdkLog.m61545c(TAG, this.seqNo, sb2.toString());
        }
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder setOpenTracingContext(Map map) {
        return setOpenTracingContext((Map<String, String>) map);
    }

    public MtopBusiness setPriorityData(Map<String, String> map) {
        this.mtopProp.priorityData = map;
        return this;
    }

    public MtopBusiness setPriorityFlag(boolean z11) {
        this.mtopProp.priorityFlag = z11;
        return this;
    }

    public MtopBusiness showLoginUI(boolean z11) {
        this.showLoginUI = z11;
        return this;
    }

    public void startRequest() {
        startRequest(0, null);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopResponse syncRequest() {
        MtopRequest mtopRequest = this.request;
        String key = mtopRequest != null ? mtopRequest.getKey() : "";
        if (AbstractC19213c.m61578k()) {
            TBSdkLog.m61547e(TAG, this.seqNo, "do syncRequest in UI main thread!");
        }
        this.syncRequestFlag = true;
        if (this.listener == null) {
            this.listener = new IRemoteBaseListener() { // from class: com.taobao.tao.remotebusiness.MtopBusiness.1
                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onError(int i11, MtopResponse mtopResponse, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteListener
                public void onSuccess(int i11, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
                }

                @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
                public void onSystemError(int i11, MtopResponse mtopResponse, Object obj) {
                }
            };
        }
        startRequest();
        synchronized (this.listener) {
            try {
            } catch (InterruptedException unused) {
                TBSdkLog.m61547e(TAG, this.seqNo, "syncRequest InterruptedException. apiKey=" + key);
            } catch (Exception unused2) {
                TBSdkLog.m61547e(TAG, this.seqNo, "syncRequest do wait Exception. apiKey=" + key);
            }
            if (this.mtopResponse == null) {
                this.listener.wait(60000L);
            }
        }
        if (this.mtopResponse == null) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61560r(TAG, this.seqNo, "syncRequest timeout. apiKey=" + key);
            }
            cancelRequest();
        }
        MtopResponse mtopResponse = this.mtopResponse;
        return mtopResponse != null ? mtopResponse : handleAsyncTimeoutException();
    }

    public static MtopBusiness build(Mtop mtop, InterfaceC19086a interfaceC19086a) {
        return build(mtop, interfaceC19086a, (String) null);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addCacheKeyParamBlackList(List<String> list) {
        return (MtopBusiness) super.addCacheKeyParamBlackList((List) list);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addHttpQueryParameter(String str, String str2) {
        return (MtopBusiness) super.addHttpQueryParameter(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness addListener(InterfaceC19218b interfaceC19218b) {
        this.listener = interfaceC19218b;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addMteeUa(String str) {
        return (MtopBusiness) super.addMteeUa(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness addOpenApiParams(String str, String str2) {
        return (MtopBusiness) super.addOpenApiParams(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness allowSwitchToPOST(boolean z11) {
        return (MtopBusiness) super.allowSwitchToPOST(z11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness enableProgressListener() {
        return (MtopBusiness) super.enableProgressListener();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness forceRefreshCache() {
        return (MtopBusiness) super.forceRefreshCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness handler(Handler handler) {
        return (MtopBusiness) super.handler(handler);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness headers(Map<String, String> map) {
        return (MtopBusiness) super.headers((Map) map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public /* bridge */ /* synthetic */ MtopBuilder prefetch(long j11, List list, C19225b.d dVar) {
        return prefetch(j11, (List<String>) list, dVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetchComparator(C19225b.e eVar) {
        return (MtopBusiness) super.prefetchComparator(eVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness protocol(ProtocolEnum protocolEnum) {
        return (MtopBusiness) super.protocol(protocolEnum);
    }

    public MtopBusiness registerListener(IRemoteListener iRemoteListener) {
        this.listener = iRemoteListener;
        return this;
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqContext(Object obj) {
        return (MtopBusiness) super.reqContext(obj);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness reqMethod(MethodEnum methodEnum) {
        return (MtopBusiness) super.reqMethod(methodEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness retryTime(int i11) {
        return (MtopBusiness) super.retryTime(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness securitySignDegraded(boolean z11) {
        return (MtopBusiness) super.securitySignDegraded(z11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizTopic(String str) {
        return (MtopBusiness) super.setBizTopic(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCacheControlNoCache() {
        return (MtopBusiness) super.setCacheControlNoCache();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setConnectionTimeoutMilliSecond(int i11) {
        return (MtopBusiness) super.setConnectionTimeoutMilliSecond(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setJsonType(JsonTypeEnum jsonTypeEnum) {
        return (MtopBusiness) super.setJsonType(jsonTypeEnum);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setNetInfo(int i11) {
        return (MtopBusiness) super.setNetInfo(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setOpenTracingContext(Map<String, String> map) {
        return (MtopBusiness) super.setOpenTracingContext((Map) map);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPTraceId(String str) {
        return (MtopBusiness) super.setPTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageIndex(int i11) {
        return (MtopBusiness) super.setPageIndex(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageName(String str) {
        return (MtopBusiness) super.setPageName(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setPageUrl(String str) {
        return (MtopBusiness) super.setPageUrl(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqAppKey(String str, String str2) {
        return (MtopBusiness) super.setReqAppKey(str, str2);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqBizExt(String str) {
        return (MtopBusiness) super.setReqBizExt(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqSource(int i11) {
        return (MtopBusiness) super.setReqSource(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setReqUserId(String str) {
        return (MtopBusiness) super.setReqUserId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setSocketTimeoutMilliSecond(int i11) {
        return (MtopBusiness) super.setSocketTimeoutMilliSecond(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setTraceId(String str) {
        return (MtopBusiness) super.setTraceId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUnitStrategy(String str) {
        return (MtopBusiness) super.setUnitStrategy(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setUserInfo(@Nullable String str) {
        return (MtopBusiness) super.setUserInfo(str);
    }

    public void startRequest(Class<?> cls) {
        startRequest(0, cls);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness ttid(String str) {
        return (MtopBusiness) super.ttid(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useCache() {
        return (MtopBusiness) super.useCache();
    }

    @Deprecated
    public static MtopBusiness build(InterfaceC19086a interfaceC19086a, String str) {
        return build(Mtop.instance((Context) null, str), interfaceC19086a, str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness setBizId(int i11) {
        return (MtopBusiness) super.setBizId(i11);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str) {
        return (MtopBusiness) super.setCustomDomain(str);
    }

    public void startRequest(int i11, Class<?> cls) {
        if (this.request == null) {
            TBSdkLog.m61547e(TAG, this.seqNo, "MtopRequest is null!");
            return;
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61551i(TAG, this.seqNo, "startRequest " + this.request);
        }
        this.reqStartTime = System.currentTimeMillis();
        this.isCancelled = false;
        this.isCached = false;
        this.clazz = cls;
        this.requestType = i11;
        Object obj = this.requestContext;
        if (obj != null) {
            reqContext(obj);
        }
        InterfaceC19218b interfaceC19218b = this.listener;
        if (interfaceC19218b != null && !this.isCancelled) {
            super.addListener(MtopListenerProxyFactory.getMtopListenerProxy(this, interfaceC19218b));
        }
        mtopCommitStatData(false);
        this.sendStartTime = System.currentTimeMillis();
        this.apiID = super.asyncRequest();
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness useWua() {
        return (MtopBusiness) super.useWua();
    }

    @Deprecated
    public static MtopBusiness build(InterfaceC19086a interfaceC19086a) {
        return build(Mtop.instance(null), interfaceC19086a);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j11, List<String> list, C19225b.d dVar) {
        return (MtopBusiness) super.prefetch(j11, (List) list, dVar);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setBizId(String str) {
        return (MtopBusiness) super.setBizId(str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness setCustomDomain(String str, String str2, String str3) {
        return (MtopBusiness) super.setCustomDomain(str, str2, str3);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    @Deprecated
    public MtopBusiness useWua(int i11) {
        return (MtopBusiness) super.useWua(i11);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest, String str) {
        return new MtopBusiness(mtop, mtopRequest, str);
    }

    @Override // mtopsdk.mtop.intf.MtopBuilder
    public MtopBusiness prefetch(long j11, C19225b.d dVar) {
        return (MtopBusiness) super.prefetch(j11, dVar);
    }

    public static MtopBusiness build(Mtop mtop, MtopRequest mtopRequest) {
        return build(mtop, mtopRequest, (String) null);
    }

    /* renamed from: prefetch, reason: merged with bridge method [inline-methods] */
    public MtopBusiness m74284prefetch() {
        return (MtopBusiness) super.prefetch(0L, (C19225b.d) null);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest, String str) {
        return build(Mtop.instance((Context) null, str), mtopRequest, str);
    }

    @Deprecated
    public static MtopBusiness build(MtopRequest mtopRequest) {
        return build(Mtop.instance(null), mtopRequest, (String) null);
    }

    public MtopBusiness setNeedAuth(@NonNull String str, String str2, boolean z11) {
        MtopNetworkProp mtopNetworkProp = this.mtopProp;
        mtopNetworkProp.apiType = ApiTypeEnum.ISV_OPEN_API;
        mtopNetworkProp.isInnerOpen = true;
        if (AbstractC23171c.m73458e(str)) {
            this.mtopProp.openAppKey = str;
        }
        this.authParam = str2;
        this.showAuthUI = z11;
        this.needAuth = true;
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("[setNeedAuth] openAppKey=");
            sb2.append(str);
            sb2.append(", bizParam=");
            sb2.append(str2);
            sb2.append(", showAuthUI=");
            sb2.append(z11);
            sb2.append(", needAuth=");
            sb2.append(this.needAuth);
            sb2.append(", isInnerOpen=true");
            TBSdkLog.m61545c(TAG, this.seqNo, sb2.toString());
        }
        return this;
    }

    public MtopBusiness(@NonNull Mtop mtop, MtopRequest mtopRequest, String str) {
        super(mtop, mtopRequest, str);
        this.isCancelled = false;
        this.retryTime = 0;
        this.requestType = 0;
        this.requestContext = null;
        this.showLoginUI = true;
        this.isErrorNotifyAfterCache = false;
        this.authParam = null;
        this.showAuthUI = true;
        this.needAuth = false;
        this.isCached = false;
        this.reqStartTime = 0L;
        this.onBgFinishTime = 0L;
        this.sendStartTime = 0L;
        this.mtopResponse = null;
        this.syncRequestFlag = false;
        this.seqNo = genSeqNo();
    }
}
