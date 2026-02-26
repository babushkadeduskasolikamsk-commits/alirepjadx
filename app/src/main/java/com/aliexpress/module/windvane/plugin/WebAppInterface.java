package com.aliexpress.module.windvane.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import androidx.fragment.app.Fragment;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.module.webview.SimpleWebViewActivity;

/* loaded from: classes.dex */
public class WebAppInterface extends WVApiPlugin {
    private void enableHookNativeBack(String str, WVCallBackContext wVCallBackContext) {
        Context context = this.mContext;
        if (context != null && (context instanceof SimpleWebViewActivity)) {
            Fragment fragmentM30638a3 = ((SimpleWebViewActivity) context).m30638a3();
            if (fragmentM30638a3 instanceof SimpleWebViewFragment) {
                ((SimpleWebViewFragment) fragmentM30638a3).m29801Q5(true);
            }
        }
        wVCallBackContext.success("ok");
    }

    private void pop(String str, WVCallBackContext wVCallBackContext) {
        WVResult wVResult = new WVResult();
        Context context = this.mContext;
        if (context != null && (context instanceof SimpleWebViewActivity)) {
            Fragment fragmentM30638a3 = ((SimpleWebViewActivity) context).m30638a3();
            if ((fragmentM30638a3 instanceof SimpleWebViewFragment) && !((SimpleWebViewFragment) fragmentM30638a3).f59609O0.back()) {
                ((SimpleWebViewActivity) this.mContext).finish();
            }
        }
        wVCallBackContext.success(wVResult);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("enableHookNativeBack".equals(str)) {
            enableHookNativeBack(str2, wVCallBackContext);
            return true;
        }
        if (!"pop".equals(str)) {
            return true;
        }
        pop(str2, wVCallBackContext);
        return true;
    }
}
