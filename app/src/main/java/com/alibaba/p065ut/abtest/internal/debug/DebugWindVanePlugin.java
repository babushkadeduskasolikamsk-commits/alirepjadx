package com.alibaba.p065ut.abtest.internal.debug;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import mc.C19089b;
import org.json.JSONException;
import p551rc.AbstractC20727c;
import p551rc.AbstractC20728d;
import p551rc.C20735k;

/* loaded from: classes4.dex */
public class DebugWindVanePlugin extends WVApiPlugin {
    public static final String API_SERVER_NAME = "WVUTABDebug";
    private static final String TAG = "DebugWindVanePlugin";

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        AbstractC20728d.m66348f(TAG, "action=" + str + ", params=" + str2 + ", callback=" + wVCallBackContext);
        if (!TextUtils.equals("startRealtimeDebug", str)) {
            if (!TextUtils.equals("getContextValue", str)) {
                return false;
            }
            if (wVCallBackContext != null) {
                WVResult wVResult = new WVResult();
                wVResult.addData("utdid", C20735k.m66399c().m66402d());
                wVResult.addData("userid", C19089b.m61191i().m61204n());
                wVResult.addData("usernick", C19089b.m61191i().m61205o());
                wVCallBackContext.success(wVResult);
            }
            return true;
        }
        C19089b.m61191i().m61210t(true);
        if (!TextUtils.isEmpty(str2)) {
            Debug debug = (Debug) AbstractC20727c.m66338a(str2, Debug.class);
            if (debug == null) {
                AbstractC20728d.m66350h(TAG, "开启实时调试失败，参数错误。params=" + str2);
                if (wVCallBackContext != null) {
                    wVCallBackContext.error();
                }
                return true;
            }
            C19089b.m61191i().m61200j().mo69023c(debug);
            if (wVCallBackContext != null) {
                wVCallBackContext.success();
            }
        } else if (wVCallBackContext != null) {
            wVCallBackContext.error();
        }
        return true;
    }
}
