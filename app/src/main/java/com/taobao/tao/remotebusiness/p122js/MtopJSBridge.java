package com.taobao.tao.remotebusiness.p122js;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.IRemoteCacheListener;
import com.taobao.tao.remotebusiness.IRemoteListener;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.instanceconfigs.C19216a;
import mtopsdk.mtop.common.MtopCacheEvent;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.AbstractC19224a;
import mtopsdk.mtop.intf.AbstractC19226c;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19418a;
import nb0.C19421d;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.concurrent.ConcurrentHashMap;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
public class MtopJSBridge {
    private static final String AUTO_LOGIN_ONLY = "AutoLoginOnly";
    private static final String AUTO_LOGIN_WITH_MANUAL = "AutoLoginAndManualLogin";
    private static final String DATA_TYPE_JSON = "json";
    private static final String DATA_TYPE_ORIGINAL_JSON = "originaljson";
    static final String TAG = "mtopsdk.MtopJSBridge";
    private static ConcurrentHashMap<String, CopyOnWriteArrayList<JsParams>> sJsParamsMap = new ConcurrentHashMap<>();
    static volatile ScheduledExecutorService scheduledExecutorService;

    public static class DefaultThreadFactory implements ThreadFactory {
        private static final AtomicInteger poolNumber = new AtomicInteger(1);
        private final ThreadGroup group;
        private final String namePrefix;
        private final AtomicInteger threadNumber = new AtomicInteger(1);

        public DefaultThreadFactory() {
            SecurityManager securityManager = System.getSecurityManager();
            this.group = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.namePrefix = "mtop pool-" + poolNumber.getAndIncrement() + "-thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.group, runnable, this.namePrefix + this.threadNumber.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    public static class JsParams {
        Map<String, Object> mJsParamMap;
        IRemoteBaseListener mListener;
        int mTimeout;

        public JsParams(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, int i11) {
            this.mJsParamMap = map;
            this.mListener = iRemoteBaseListener;
            this.mTimeout = i11;
        }
    }

    public interface MtopJSCustomParam {
        public static final String ACCOUNT_SITE = "accountSite";
        public static final String NEED_LOGIN = "needLogin";
        public static final String SESSION_OPTION = "sessionOption";

        public interface Value {
            public static final String NEED_LOGIN_NO = "false";
            public static final String NEED_LOGIN_YES = "true";
            public static final String SESSION_OPTION_AUTOLOGIN_AND_MANUAL = "AutoLoginAndManualLogin";
            public static final String SESSION_OPTION_AUTOLOGIN_ONLY = "AutoLoginOnly";
        }
    }

    public static class MtopJSListener implements IRemoteBaseListener, IRemoteCacheListener {
        private MtopResponse cachedResponse;
        private AtomicBoolean isFinish = new AtomicBoolean(false);
        final IRemoteBaseListener listener;
        private final MtopBusiness mtopBusiness;

        public MtopJSListener(MtopBusiness mtopBusiness, IRemoteBaseListener iRemoteBaseListener) {
            this.mtopBusiness = mtopBusiness;
            this.listener = iRemoteBaseListener;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteCacheListener
        public void onCached(MtopCacheEvent mtopCacheEvent, BaseOutDo baseOutDo, Object obj) {
            if (mtopCacheEvent != null) {
                this.cachedResponse = mtopCacheEvent.getMtopResponse();
            }
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61544b(MtopJSBridge.TAG, "callback onCached");
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(final int i11, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b(MtopJSBridge.TAG, "callback onError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onError(i11, mtopResponse, obj);
                        } catch (Exception e11) {
                            TBSdkLog.m61549g(MtopJSBridge.TAG, "do onError callback error.", e11);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(final int i11, final MtopResponse mtopResponse, final BaseOutDo baseOutDo, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b(MtopJSBridge.TAG, "callback onSuccess");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSuccess(i11, mtopResponse, baseOutDo, obj);
                        } catch (Exception e11) {
                            TBSdkLog.m61549g(MtopJSBridge.TAG, "do onSuccess callback error.", e11);
                        }
                    }
                });
            }
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(final int i11, final MtopResponse mtopResponse, final Object obj) {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b(MtopJSBridge.TAG, "callback onSystemError");
                }
                MtopJSBridge.getScheduledExecutorService().submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.MtopJSListener.3
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            MtopJSListener.this.listener.onSystemError(i11, mtopResponse, obj);
                        } catch (Exception e11) {
                            TBSdkLog.m61549g(MtopJSBridge.TAG, "do onSystemError callback error.", e11);
                        }
                    }
                });
            }
        }

        public void onTimeOut() {
            if (this.isFinish.compareAndSet(false, true)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b(MtopJSBridge.TAG, "callback onTimeOut");
                }
                this.mtopBusiness.cancelRequest();
                try {
                    MtopResponse mtopResponse = this.cachedResponse;
                    if (mtopResponse != null) {
                        this.listener.onSuccess(0, mtopResponse, null, null);
                    } else {
                        this.listener.onSystemError(0, null, null);
                    }
                } catch (Exception e11) {
                    TBSdkLog.m61549g(MtopJSBridge.TAG, "do onTimeOut callback error.", e11);
                }
            }
        }
    }

    public interface MtopJSParam {
        public static final String ACCOUNT_SITE = "accountSite";
        public static final String ALLOW_SWITCH_TO_POST = "allowSwitchToPOST";
        public static final String API = "api";
        public static final String DATA = "data";
        public static final String DATA_TYPE = "dataType";
        public static final String EXT_HEADERS = "ext_headers";
        public static final String EXT_QUERYS = "ext_querys";
        public static final String IGNORE_PREFETCH = "ignorePrefetch";
        public static final String METHOD = "method";
        public static final String MP_HOST = "mpHost";
        public static final String NEED_LOGIN = "needLogin";
        public static final String PAGE_URL = "pageUrl";
        public static final String REFERER = "referer";
        public static final String RETRY_FORBIDDEN = "retryForbidden";
        public static final String SEC_TYPE = "secType";
        public static final String SESSION_OPTION = "sessionOption";
        public static final String TIMEOUT = "timeout";
        public static final String TTID = "ttid";

        @Deprecated
        public static final String USER_AGENT = "user-agent";
        public static final String USER_INFO = "userInfo";

        /* renamed from: V */
        public static final String f38572V = "v";
        public static final String X_UA = "x-ua";

        @Retention(RetentionPolicy.SOURCE)
        public @interface Definition {
        }
    }

    public interface MtopSiteType {
        public static final String DEFAULT = "0";
        public static final String INJECT = "2";
        public static final String TRANSFER = "1";
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.taobao.tao.remotebusiness.MtopBusiness buildMtopBusiness(java.util.Map<java.lang.String, java.lang.Object> r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 793
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.tao.remotebusiness.p122js.MtopJSBridge.buildMtopBusiness(java.util.Map):com.taobao.tao.remotebusiness.MtopBusiness");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void executeRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener, int i11) throws JSONException {
        MtopBusiness mtopBusinessBuildMtopBusiness = buildMtopBusiness(map);
        if (mtopBusinessBuildMtopBusiness == null) {
            iRemoteBaseListener.onSystemError(0, new MtopResponse("ANDROID_SYS_PARSE_JSPARAM_ERROR", "MTOP JSBridge 参数解析错误"), null);
            return;
        }
        TBSdkLog.m61547e(TAG, mtopBusinessBuildMtopBusiness.getSeqNo(), "jsparam jsParamMap." + map);
        if (C19421d.m62241o().m62272x() && C19421d.m62241o().f57022l != null && C19421d.m62241o().f57022l.contains(mtopBusinessBuildMtopBusiness.request.getKey()) && i11 > 3000) {
            int i12 = i11 / 2;
            mtopBusinessBuildMtopBusiness.setSocketTimeoutMilliSecond(i12);
            MtopNetworkProp mtopNetworkProp = mtopBusinessBuildMtopBusiness.mtopProp;
            if (mtopNetworkProp != null) {
                mtopNetworkProp.isTimeoutEnable = true;
            }
            TBSdkLog.m61547e(TAG, mtopBusinessBuildMtopBusiness.getSeqNo(), "[setSocketTimeoutMilliSecond]before=" + i11 + ", after=" + i12);
        }
        final MtopJSListener mtopJSListener = new MtopJSListener(mtopBusinessBuildMtopBusiness, iRemoteBaseListener);
        mtopBusinessBuildMtopBusiness.registerListener((IRemoteListener) mtopJSListener);
        mtopBusinessBuildMtopBusiness.startRequest();
        getScheduledExecutorService().schedule(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.1
            @Override // java.lang.Runnable
            public void run() {
                mtopJSListener.onTimeOut();
            }
        }, i11, TimeUnit.MILLISECONDS);
    }

    public static Mtop getMtopFromAccountSite(Mtop mtop, String str, long j11, boolean z11) {
        if (mtop != null && !AbstractC23171c.m73456c(str)) {
            C19418a c19418aM61607h = mtop.m61607h();
            if (z11) {
                C19216a.m61586c().m61589e(c19418aM61607h.f56980e, c19418aM61607h.f56984i, str);
            } else {
                C19216a.m61586c().m61592h(c19418aM61607h.f56980e, c19418aM61607h.f56984i, str, j11);
            }
        }
        return null;
    }

    public static ScheduledExecutorService getScheduledExecutorService() {
        if (scheduledExecutorService == null) {
            synchronized (MtopJSBridge.class) {
                try {
                    if (scheduledExecutorService == null) {
                        scheduledExecutorService = new ScheduledThreadPoolExecutor(1, new DefaultThreadFactory());
                    }
                } finally {
                }
            }
        }
        return scheduledExecutorService;
    }

    private static boolean mtopInstanceNotExist(Map<String, Object> map, IRemoteBaseListener iRemoteBaseListener, final int i11) throws JSONException {
        if (C19421d.m62241o().m62252c()) {
            try {
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.getString(MtopJSParam.API);
                jSONObject.optString(MtopJSParam.f38572V, "*");
                jSONObject.optString(MtopJSParam.PAGE_URL);
                final String strOptString = jSONObject.optString("accountSite", "");
                if (TextUtils.isEmpty(strOptString)) {
                    Map map2 = AbstractC19226c.f56160a;
                }
                if (AbstractC23171c.m73458e(strOptString) && AbstractC23171c.m73456c(AbstractC19224a.m61628b(strOptString))) {
                    final Mtop mtopM61599f = Mtop.m61599f("INNER");
                    if (getMtopFromAccountSite(mtopM61599f, strOptString, -1L, true) != null) {
                        return false;
                    }
                    CopyOnWriteArrayList<JsParams> copyOnWriteArrayList = sJsParamsMap.get(strOptString);
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.add(new JsParams(map, iRemoteBaseListener, i11));
                        return true;
                    }
                    CopyOnWriteArrayList<JsParams> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                    copyOnWriteArrayList2.add(new JsParams(map, iRemoteBaseListener, i11));
                    sJsParamsMap.put(strOptString, copyOnWriteArrayList2);
                    AbstractC19230d.m61686e(new Runnable() { // from class: com.taobao.tao.remotebusiness.js.MtopJSBridge.2
                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            MtopJSBridge.getMtopFromAccountSite(mtopM61599f, strOptString, i11, false);
                            CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) MtopJSBridge.sJsParamsMap.get(strOptString);
                            Iterator it = copyOnWriteArrayList3.iterator();
                            while (it.hasNext()) {
                                JsParams jsParams = (JsParams) it.next();
                                MtopJSBridge.executeRequest(jsParams.mJsParamMap, jsParams.mListener, jsParams.mTimeout);
                            }
                            copyOnWriteArrayList3.clear();
                            MtopJSBridge.sJsParamsMap.remove(strOptString);
                        }
                    });
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void sendMtopRequest(Map<String, Object> map, @NonNull IRemoteBaseListener iRemoteBaseListener) {
        if (iRemoteBaseListener == null) {
            TBSdkLog.m61546d(TAG, "illegal param listener.");
            return;
        }
        if (map == null || map.isEmpty()) {
            TBSdkLog.m61546d(TAG, "illegal param jsParamMap.");
            iRemoteBaseListener.onSystemError(0, new MtopResponse("ANDROID_SYS_ILLEGAL_JSPARAM_ERROR", "MTOP JSBridge 参数错误"), null);
            return;
        }
        int i11 = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL;
        try {
            int iIntValue = ((Integer) map.get(MtopJSParam.TIMEOUT)).intValue();
            if (iIntValue >= 0) {
                i11 = 60000;
                if (iIntValue <= 60000) {
                    i11 = iIntValue;
                }
            }
        } catch (Exception unused) {
            TBSdkLog.m61546d(TAG, "parse timeout (jsParam field) error.");
        }
        if (mtopInstanceNotExist(map, iRemoteBaseListener, i11)) {
            return;
        }
        executeRequest(map, iRemoteBaseListener, i11);
    }
}
