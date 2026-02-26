package com.p129ut.mini.core;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import com.alibaba.fastjson.JSON;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHybridHelper;
import com.p129ut.mini.internal.UTTeamWork;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17472v;
import p775ya.AbstractC23168a;

/* loaded from: classes.dex */
public class WVUserTrack extends WVApiPlugin {
    private boolean isEmpty(String str) {
        return str == null || "".equals(str);
    }

    private Map<String, String> transStringToMap(String str) throws JSONException {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!AbstractC17472v.m57098f(next)) {
                    String string = jSONObject.getString(next);
                    if (!AbstractC17472v.m57098f(string)) {
                        map.put(next, string);
                    }
                }
            }
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws IllegalAccessException, JSONException, InstantiationException, NumberFormatException {
        if ("toUT".equals(str)) {
            toUT(str2, wVCallBackContext);
            return true;
        }
        if ("toUT2".equalsIgnoreCase(str)) {
            toUT2(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnUTRealtimeDebug".equals(str)) {
            turnOnUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffUTRealtimeDebug".equals(str)) {
            turnOffUTRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOnRealtimeDebug".equals(str)) {
            turnOnAppMonitorRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("turnOffRealtimeDebug".equals(str)) {
            turnOffAppMonitorRealtimeDebug(str2, wVCallBackContext);
            return true;
        }
        if ("selfCheck".equals(str)) {
            selfCheck(str2, wVCallBackContext);
            return true;
        }
        if ("skipPage".equals(str)) {
            AbstractC17461k.m57049f("WVUserTrack", "skipPage");
            try {
                UTAnalytics.getInstance().getDefaultTracker().skipPage(this.mContext);
            } catch (Throwable unused) {
            }
            return true;
        }
        if (!"updateNextPageUtparam".equals(str)) {
            return false;
        }
        AbstractC17461k.m57049f("WVUserTrack", "updateNextPageUtparam params", str2);
        try {
            UTAnalytics.getInstance().getDefaultTracker().updateNextPageUtparam(str2);
            wVCallBackContext.success();
        } catch (Throwable unused2) {
            wVCallBackContext.error();
        }
        return true;
    }

    public final void selfCheck(String str, WVCallBackContext wVCallBackContext) throws JSONException {
        if (isEmpty(str)) {
            return;
        }
        try {
            String strSelfCheck = UTAnalytics.getInstance().selfCheck(JSON.parseObject(str).get("utap_sample").toString());
            WVResult wVResult = new WVResult();
            wVResult.addData(IWaStat.KEY_VERIFY_RESULT, strSelfCheck);
            wVCallBackContext.success(wVResult);
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
    }

    public final void toUT(String str, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException, NumberFormatException {
        Map<String, String> mapTransStringToMap;
        if (this.mContext != null && (mapTransStringToMap = transStringToMap(str)) != null) {
            UTHybridHelper.getInstance().h5UT(mapTransStringToMap, this.mContext);
        }
        wVCallBackContext.success();
    }

    public void toUT2(String str, WVCallBackContext wVCallBackContext) throws IllegalAccessException, InstantiationException, NumberFormatException {
        Map<String, String> mapTransStringToMap;
        if (this.mContext != null && (mapTransStringToMap = transStringToMap(str)) != null) {
            UTHybridHelper.getInstance().h5UT2(mapTransStringToMap, this.mContext);
        }
        wVCallBackContext.success();
    }

    public final void turnOffAppMonitorRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            AbstractC23168a.m73444j();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOffUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        try {
            UTTeamWork.getInstance().turnOffRealTimeDebug();
        } catch (com.alibaba.fastjson.JSONException unused) {
            wVCallBackContext.error();
        }
        wVCallBackContext.success();
    }

    public final void turnOnAppMonitorRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    AbstractC23168a.m73445k(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }

    public final void turnOnUTRealtimeDebug(String str, WVCallBackContext wVCallBackContext) {
        if (!isEmpty(str)) {
            try {
                com.alibaba.fastjson.JSONObject object = JSON.parseObject(str);
                Set<String> setKeySet = object.keySet();
                HashMap map = new HashMap();
                if (setKeySet != null && setKeySet.size() > 0) {
                    for (String str2 : setKeySet) {
                        map.put(str2, object.get(str2).toString());
                    }
                    UTTeamWork.getInstance().turnOnRealTimeDebug(map);
                }
            } catch (com.alibaba.fastjson.JSONException unused) {
                wVCallBackContext.error();
            }
        }
        wVCallBackContext.success();
    }
}
