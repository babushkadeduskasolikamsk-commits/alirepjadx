package com.aliexpress.module.windvane.plugin;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.aliexpress.module.navigation.service.INavigationService;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.Map;
import org.json.JSONObject;
import p426n7.AbstractC19397a;
import p548r9.AbstractC20694c;

/* loaded from: classes.dex */
public class AliCommHybridPlugin extends WVApiPlugin {
    private static final String TAG = "AliCommHybridPlugin";
    private static AliCommHybridPlugin callback;

    public static void setAliCallback(AliCommHybridPlugin aliCommHybridPlugin) {
        callback = aliCommHybridPlugin;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        WVResult postId;
        if (TextUtils.isEmpty(str)) {
            postId = null;
        } else {
            if (!"setPostData".equals(str)) {
                return false;
            }
            AbstractC8190i.m30867e(TAG, "setPostData:" + str2, new Object[0]);
            postId = setPostId(str2);
        }
        if (postId == null) {
            return true;
        }
        WVResult wVResult = new WVResult();
        wVResult.setData(new JSONObject());
        wVCallBackContext.success(wVResult);
        return true;
    }

    public synchronized WVResult setPostId(String str) {
        try {
            Map<String, String> map = (Map) AbstractC19397a.m62158b(str, Map.class);
            INavigationService iNavigationService = (INavigationService) AbstractC20694c.getServiceInstance(INavigationService.class);
            if (iNavigationService != null) {
                iNavigationService.putAll(map);
            }
            if (callback == null) {
                return new WVResult();
            }
            return new WVResult();
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
