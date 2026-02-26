package com.taobao.mtop.wvplugin;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.IRemoteBaseListener;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.C19231e;
import mtopsdk.network.domain.NetworkStats;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vb0.InterfaceC22479b;
import ya0.AbstractC23171c;

/* loaded from: classes5.dex */
class MtopBridge {
    private static final String CODE = "code";
    private static final String MODULE = "mtopsdk";
    private static final String MONITOR_POINT = "jsStats";
    private static final int NOTIFY_RESULT = 500;
    private static final String RET = "ret";
    private static final String RETCODE = "retCode";
    private static final String TAG = "mtopsdk.MtopBridge";
    private static AtomicBoolean registerFlag = new AtomicBoolean(false);
    private static ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(1);
    private Handler mHandler = new Handler(Looper.getMainLooper()) { // from class: com.taobao.mtop.wvplugin.MtopBridge.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what == 500 && (message.obj instanceof MtopResult)) {
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m61544b(MtopBridge.TAG, "call result, retString: " + ((MtopResult) message.obj).toString());
                }
                MtopWVPlugin mtopWVPlugin = (MtopWVPlugin) MtopBridge.this.wvPluginRef.get();
                if (mtopWVPlugin != null) {
                    try {
                        mtopWVPlugin.wvCallback((MtopResult) message.obj);
                    } catch (Exception e11) {
                        TBSdkLog.m61549g(MtopBridge.TAG, "execute  plugin.wvCallback error.", e11);
                    }
                }
            }
        }
    };
    private WeakReference<MtopWVPlugin> wvPluginRef;

    public class MtopBridgeListener implements IRemoteBaseListener {
        private Map<String, Object> jsParamMap;
        private WVCallBackContext wvCallBackContext;

        public MtopBridgeListener(WVCallBackContext wVCallBackContext, Map<String, Object> map) {
            this.wvCallBackContext = wVCallBackContext;
            this.jsParamMap = map;
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onError(int i11, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteListener
        public void onSuccess(int i11, MtopResponse mtopResponse, BaseOutDo baseOutDo, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }

        @Override // com.taobao.tao.remotebusiness.IRemoteBaseListener
        public void onSystemError(int i11, MtopResponse mtopResponse, Object obj) {
            MtopBridge mtopBridge = MtopBridge.this;
            mtopBridge.dispatchToMainThread(mtopBridge.parseResult(this.wvCallBackContext, mtopResponse, this.jsParamMap));
        }
    }

    public MtopBridge(MtopWVPlugin mtopWVPlugin) {
        this.wvPluginRef = null;
        this.wvPluginRef = new WeakReference<>(mtopWVPlugin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchToMainThread(MtopResult mtopResult) {
        if (mtopResult == null) {
            return;
        }
        this.mHandler.obtainMessage(500, mtopResult).sendToTarget();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> parseJSParams(FrontEndParams frontEndParams) {
        HashMap map = null;
        if (frontEndParams != null && !AbstractC23171c.m73456c(frontEndParams.jsParam)) {
            try {
                JSONObject jSONObject = new JSONObject(frontEndParams.jsParam);
                HashMap map2 = new HashMap();
                try {
                    map2.put(MtopJSBridge.MtopJSParam.API, jSONObject.getString(MtopJSBridge.MtopJSParam.API));
                    map2.put(MtopJSBridge.MtopJSParam.f38572V, jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "*"));
                    map2.put("data", jSONObject.optJSONObject("param"));
                    boolean zOptBoolean = !jSONObject.isNull("needLogin") ? jSONObject.optBoolean("needLogin") : jSONObject.optInt("ecode", 0) != 0;
                    String strOptString = jSONObject.optString("sessionOption");
                    map2.put("needLogin", Boolean.valueOf(zOptBoolean));
                    map2.put("sessionOption", strOptString);
                    String strOptString2 = "GET";
                    if (!jSONObject.isNull("method")) {
                        strOptString2 = jSONObject.optString("method");
                    } else if (jSONObject.optInt("post", 0) != 0) {
                        strOptString2 = "POST";
                    }
                    map2.put("method", strOptString2);
                    map2.put(MtopJSBridge.MtopJSParam.DATA_TYPE, !jSONObject.isNull(MtopJSBridge.MtopJSParam.DATA_TYPE) ? jSONObject.optString(MtopJSBridge.MtopJSParam.DATA_TYPE) : jSONObject.optString("type"));
                    map2.put(MtopJSBridge.MtopJSParam.SEC_TYPE, Integer.valueOf(!jSONObject.isNull(MtopJSBridge.MtopJSParam.SEC_TYPE) ? jSONObject.optInt(MtopJSBridge.MtopJSParam.SEC_TYPE) : jSONObject.optInt("isSec", 0)));
                    boolean zIsNull = jSONObject.isNull(MtopJSBridge.MtopJSParam.TIMEOUT);
                    int i11 = SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL;
                    int iOptInt = !zIsNull ? jSONObject.optInt(MtopJSBridge.MtopJSParam.TIMEOUT, SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL) : jSONObject.optInt("timer", SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_SUCCESS_LOGIN_RESULT_IS_NULL);
                    if (iOptInt >= 0) {
                        i11 = 60000;
                        if (iOptInt <= 60000) {
                            i11 = iOptInt;
                        }
                    }
                    map2.put(MtopJSBridge.MtopJSParam.TIMEOUT, Integer.valueOf(i11));
                    map2.put(MtopJSBridge.MtopJSParam.EXT_HEADERS, jSONObject.optJSONObject(MtopJSBridge.MtopJSParam.EXT_HEADERS));
                    map2.put(MtopJSBridge.MtopJSParam.USER_AGENT, frontEndParams.userAgent);
                    map2.put("ttid", jSONObject.optString("ttid"));
                    map2.put(MtopJSBridge.MtopJSParam.PAGE_URL, frontEndParams.pageUrl);
                    map2.put(MtopJSBridge.MtopJSParam.EXT_QUERYS, jSONObject.optJSONObject(MtopJSBridge.MtopJSParam.EXT_QUERYS));
                    map2.put(MtopJSBridge.MtopJSParam.MP_HOST, jSONObject.optString(MtopJSBridge.MtopJSParam.MP_HOST));
                    map2.put(MtopJSBridge.MtopJSParam.X_UA, frontEndParams.userAgent);
                    return map2;
                } catch (Throwable th2) {
                    th = th2;
                    map = map2;
                    TBSdkLog.m61549g(TAG, "parseJSParams error.params =" + frontEndParams.jsParam, th);
                    return map;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MtopResult parseResult(WVCallBackContext wVCallBackContext, MtopResponse mtopResponse, Map<String, Object> map) throws JSONException {
        if (wVCallBackContext == null) {
            TBSdkLog.m61546d(TAG, "[parseResult]WVCallBackContext is null, webview may be destroyed , mtopJsParamsMap:" + map);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = map != null ? (String) map.get(MtopJSBridge.MtopJSParam.API) : "";
        String str2 = map != null ? (String) map.get(MtopJSBridge.MtopJSParam.f38572V) : "";
        MtopResult mtopResult = new MtopResult(wVCallBackContext);
        if (mtopResponse == null) {
            TBSdkLog.m61546d(TAG, "[parseResult]MP_TIME_OUT. mtopJsParamsMap:" + map);
            commitMtopJSStat(str, str2, ShareConstants.PARAMS_INVALID, MtopWVPlugin.TIME_OUT, null);
            mtopResult.addData("code", ShareConstants.PARAMS_INVALID);
            mtopResult.addData("ret", new JSONArray().put(MtopWVPlugin.TIME_OUT));
            return mtopResult;
        }
        String strValueOf = String.valueOf(mtopResponse.getResponseCode());
        mtopResult.addData("code", strValueOf);
        if (mtopResponse.isSessionInvalid()) {
            commitMtopJSStat(str, str2, strValueOf, "ERR_SID_INVALID", mtopResponse.getRetCode());
            mtopResult.addData("ret", new JSONArray().put("ERR_SID_INVALID"));
            return mtopResult;
        }
        mtopResult.addData("ret", new JSONArray().put("HY_FAILED"));
        try {
            if (mtopResponse.getBytedata() != null) {
                JSONObject jSONObject = new JSONObject(new String(mtopResponse.getBytedata(), OConstant.UTF_8));
                mtopResult.setData(jSONObject);
                jSONObject.put("code", strValueOf);
                jSONObject.put("isFromCache", mtopResponse.getSource() != MtopResponse.ResponseSource.NETWORK_REQUEST ? "1" : "0");
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject.put(UCCore.EVENT_STAT, jSONObject2);
                    C19231e mtopStat = mtopResponse.getMtopStat();
                    if (mtopStat == null || mtopStat.m61700p() == null) {
                        jSONObject2.put("oneWayTime", 0);
                        jSONObject2.put("recDataSize", 0);
                    } else {
                        NetworkStats networkStatsM61700p = mtopStat.m61700p();
                        jSONObject2.put("oneWayTime", networkStatsM61700p.oneWayTime_ANet);
                        jSONObject2.put("recDataSize", networkStatsM61700p.recvSize);
                    }
                } catch (Exception e11) {
                    TBSdkLog.m61546d(TAG, "[parseResult] parse network stats error" + e11.toString());
                }
                commitMtopJSStat(str, str2, strValueOf, mtopResponse.getRetCode(), mtopResponse.getRetCode());
            } else {
                mtopResult.addData(RETCODE, mtopResponse.getRetCode());
                commitMtopJSStat(str, str2, strValueOf, "HY_FAILED", mtopResponse.getRetCode());
            }
            if (mtopResponse.isApiSuccess()) {
                mtopResult.setSuccess(true);
            }
        } catch (Exception unused) {
            if (TBSdkLog.m61553k()) {
                TBSdkLog.m61546d(TAG, "[parseResult] mtop response parse fail, content: " + mtopResponse);
            }
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b(TAG, "parseResult cost time(ms):" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return mtopResult;
    }

    public void commitMtopJSStat(String str, String str2, String str3, String str4, String str5) {
        try {
            InterfaceC22479b interfaceC22479b = Mtop.instance("INNER", (Context) null).m61607h().f56998w;
            if (interfaceC22479b == null) {
                return;
            }
            if (registerFlag.compareAndSet(false, true)) {
                HashSet hashSet = new HashSet();
                hashSet.add(MtopJSBridge.MtopJSParam.API);
                hashSet.add(MtopJSBridge.MtopJSParam.f38572V);
                hashSet.add("ret");
                hashSet.add("code");
                hashSet.add(RETCODE);
                interfaceC22479b.mo71757b(MODULE, MONITOR_POINT, hashSet, null, false);
            }
            HashMap map = new HashMap();
            map.put(MtopJSBridge.MtopJSParam.API, str);
            map.put(MtopJSBridge.MtopJSParam.f38572V, str2);
            map.put("ret", str4);
            map.put("code", str3);
            map.put(RETCODE, str5);
            interfaceC22479b.mo71756a(MODULE, MONITOR_POINT, map, null);
        } catch (Throwable th2) {
            TBSdkLog.m61549g(TAG, "commitMtopJSStat error.", th2);
        }
    }

    public void sendRequest(final WVCallBackContext wVCallBackContext, final String str) {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
            TBSdkLog.m61544b(TAG, "MtopBridge JSParams: " + str);
        }
        final FrontEndParams frontEndParams = new FrontEndParams(str);
        MtopWVPlugin mtopWVPlugin = this.wvPluginRef.get();
        if (mtopWVPlugin != null) {
            frontEndParams.userAgent = mtopWVPlugin.getUserAgent();
            frontEndParams.pageUrl = mtopWVPlugin.getCurrentUrl();
        }
        scheduledExecutorService.submit(new Runnable() { // from class: com.taobao.mtop.wvplugin.MtopBridge.2
            @Override // java.lang.Runnable
            public void run() throws JSONException {
                Map jSParams;
                try {
                    jSParams = MtopBridge.this.parseJSParams(frontEndParams);
                } catch (Exception e11) {
                    e = e11;
                    jSParams = null;
                }
                try {
                    if (jSParams != null) {
                        MtopJSBridge.sendMtopRequest(jSParams, MtopBridge.this.new MtopBridgeListener(wVCallBackContext, jSParams));
                        return;
                    }
                    TBSdkLog.m61546d(MtopBridge.TAG, "MtopBridge parseJSParams failed. params:" + str);
                    MtopBridge.this.commitMtopJSStat(null, null, "MtopBridge parseJSParams failed.", "HY_PARAM_ERR", null);
                    MtopResult mtopResult = new MtopResult(wVCallBackContext);
                    mtopResult.addData("ret", new JSONArray().put("HY_PARAM_ERR"));
                    mtopResult.addData("code", "MtopBridge parseJSParams failed.");
                    MtopBridge.this.dispatchToMainThread(mtopResult);
                } catch (Exception e12) {
                    e = e12;
                    TBSdkLog.m61549g(MtopBridge.TAG, "MtopJSBridge sendMtopRequest failed.params:" + str, e);
                    MtopBridge.this.commitMtopJSStat(jSParams != null ? (String) jSParams.get(MtopJSBridge.MtopJSParam.API) : null, jSParams != null ? (String) jSParams.get(MtopJSBridge.MtopJSParam.f38572V) : null, "MtopJSBridge sendMtopRequest failed.", "HY_FAILED", null);
                    MtopResult mtopResult2 = new MtopResult(wVCallBackContext);
                    mtopResult2.addData("ret", new JSONArray().put("HY_FAILED"));
                    mtopResult2.addData("code", "MtopJSBridge sendMtopRequest failed.");
                    MtopBridge.this.dispatchToMainThread(mtopResult2);
                }
            }
        });
    }

    public void setWvPluginRef(MtopWVPlugin mtopWVPlugin) {
        this.wvPluginRef = new WeakReference<>(mtopWVPlugin);
    }
}
