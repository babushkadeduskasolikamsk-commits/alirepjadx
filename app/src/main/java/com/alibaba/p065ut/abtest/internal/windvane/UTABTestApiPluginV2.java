package com.alibaba.p065ut.abtest.internal.windvane;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.UTABTest;
import com.alibaba.p065ut.abtest.Variation;
import com.alibaba.p065ut.abtest.VariationSet;
import java.util.HashMap;
import org.json.JSONObject;
import p551rc.AbstractC20728d;

/* loaded from: classes4.dex */
public class UTABTestApiPluginV2 extends WVApiPlugin {
    public static final String API_NAME = "WVABTestApi";
    private static final String TAG = "UTABTestApiPluginV2";

    private void activate(String str, WVCallBackContext wVCallBackContext) throws Exception {
        getVariations(1, str, wVCallBackContext);
    }

    private void activateServer(String str, WVCallBackContext wVCallBackContext) throws Exception {
        if (TextUtils.isEmpty(str)) {
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(1001).toJsonString());
                return;
            }
            return;
        }
        String strOptString = new JSONObject(str).optString("data");
        if (TextUtils.isEmpty(strOptString)) {
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(1001).toJsonString());
            }
        } else {
            UTABTest.activateServer(strOptString);
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(0).toJsonString());
            }
        }
    }

    private void getVariations(int i11, String str, WVCallBackContext wVCallBackContext) throws Exception {
        if (TextUtils.isEmpty(str)) {
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(1001).toJsonString());
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("component");
        String strOptString2 = jSONObject.optString("module");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(1001).toJsonString());
                return;
            }
            return;
        }
        VariationSet variationSetActivate = i11 == 1 ? UTABTest.activate(strOptString, strOptString2) : UTABTest.getVariations(strOptString, strOptString2);
        HashMap map = new HashMap();
        for (Variation variation : variationSetActivate) {
            map.put(variation.getName(), variation.getValue(null));
        }
        WVActivateApiResponseData wVActivateApiResponseData = new WVActivateApiResponseData();
        if (variationSetActivate.getExperimentBucketId() <= 0 && map.isEmpty()) {
            if (wVCallBackContext != null) {
                wVCallBackContext.success(new WVApiResponse(1000).toJsonString());
                return;
            }
            return;
        }
        wVActivateApiResponseData.setExperimentBucketId(variationSetActivate.getExperimentBucketId());
        wVActivateApiResponseData.setExperimentId(variationSetActivate.getExperimentId());
        wVActivateApiResponseData.setExperimentReleaseId(variationSetActivate.getExperimentReleaseId());
        wVActivateApiResponseData.setVariations(map);
        if (wVCallBackContext != null) {
            wVCallBackContext.success(new WVApiResponse(wVActivateApiResponseData).toJsonString());
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        try {
            if (TextUtils.equals("activate", str)) {
                activate(str2, wVCallBackContext);
                return true;
            }
            if (!TextUtils.equals("activateServer", str)) {
                return false;
            }
            activateServer(str2, wVCallBackContext);
            return true;
        } catch (Exception e11) {
            AbstractC20728d.m66353k(TAG, "WindVane Api " + str + " 执行错误！", e11);
            if (wVCallBackContext == null) {
                return false;
            }
            wVCallBackContext.success(new WVApiResponse(1000).toJsonString());
            return false;
        }
    }
}
