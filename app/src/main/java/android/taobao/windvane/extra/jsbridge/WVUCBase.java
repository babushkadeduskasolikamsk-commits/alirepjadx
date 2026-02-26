package android.taobao.windvane.extra.jsbridge;

import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.p125uc.webview.export.extension.UCCore;
import p235g0.AbstractC14671l;

/* loaded from: classes3.dex */
public class WVUCBase extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"onLowMemory".equals(str) || !WVUCWebView.getUCSDKSupport()) {
            return false;
        }
        try {
            UCCore.onLowMemory();
            wVCallBackContext.success();
            return true;
        } catch (Exception e11) {
            wVCallBackContext.error("Only UCSDKSupport !");
            AbstractC14671l.m51719a("WVUCBase", "UCCore :: onLowMemory error : " + e11.getMessage());
            return false;
        }
    }
}
