package com.taobao.mtop.statplugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WindVaneInterface;
import anetwork.channel.stat.AbstractC3076b;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.taobao.mtop.UTAdapter;
import java.util.HashMap;
import java.util.Iterator;
import mtopsdk.common.util.TBSdkLog;
import org.json.JSONException;
import org.json.JSONObject;
import ya0.AbstractC23171c;

/* loaded from: classes.dex */
public class MtopStatPlugin extends WVApiPlugin {
    public static final String API_SERVER_NAME = "MtopStatPlugin";
    private static final String TAG = "mtopsdk.MtopStatPlugin";

    public static void register() {
        WVPluginManager.registerPlugin(API_SERVER_NAME, (Class<? extends WVApiPlugin>) MtopStatPlugin.class);
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h(TAG, "register MtopStatPlugin succeed!");
        }
    }

    @WindVaneInterface
    public void commitUT(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        HashMap map;
        try {
            if (TBSdkLog.m61553k()) {
                TBSdkLog.m61544b(TAG, "[commitUT] params=" + str);
            }
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString(DictionaryKeys.V2_PAGENAME);
            int i11 = jSONObject.getInt("eventId");
            String strOptString = jSONObject.optString("arg1");
            String strOptString2 = jSONObject.optString("arg2");
            String strOptString3 = jSONObject.optString("arg3");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("args");
            if (jSONObjectOptJSONObject != null) {
                map = new HashMap();
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String string2 = itKeys.next().toString();
                    map.put(string2, jSONObjectOptJSONObject.optString(string2));
                }
            } else {
                map = null;
            }
            UTAdapter.commit(string, i11, strOptString, strOptString2, strOptString3, map);
            wVCallBackContext.success();
        } catch (JSONException e11) {
            TBSdkLog.m61549g(TAG, "JSON解析失败", e11);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e12) {
            TBSdkLog.m61549g(TAG, "发生异常", e12);
            wVCallBackContext.error("发生异常");
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if ("get".equals(str)) {
            getStat(wVCallBackContext, str2);
            return true;
        }
        if (!"commitUT".equals(str)) {
            return false;
        }
        commitUT(wVCallBackContext, str2);
        return true;
    }

    @WindVaneInterface
    public void getStat(WVCallBackContext wVCallBackContext, String str) throws JSONException {
        try {
            String string = new JSONObject(str).getString("url");
            String str2 = AbstractC3076b.m14439a().get(string);
            if (TBSdkLog.m61553k()) {
                TBSdkLog.m61544b(TAG, "[getStat] url=" + string + " stat=" + str2);
            }
            if (AbstractC23171c.m73458e(str)) {
                wVCallBackContext.success(str2);
            } else {
                wVCallBackContext.error(str2);
            }
        } catch (JSONException e11) {
            TBSdkLog.m61549g(TAG, "JSON解析失败", e11);
            wVCallBackContext.error("JSON解析失败");
        } catch (Exception e12) {
            TBSdkLog.m61549g(TAG, "发生异常", e12);
            wVCallBackContext.error("发生异常");
        }
    }
}
