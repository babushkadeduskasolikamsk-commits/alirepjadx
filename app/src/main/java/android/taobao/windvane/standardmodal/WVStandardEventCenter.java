package android.taobao.windvane.standardmodal;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import p142d0.C13871d;
import p317j0.InterfaceC17370c;

/* loaded from: classes.dex */
public class WVStandardEventCenter extends WVApiPlugin {
    public static void postNotificationToJS(InterfaceC17370c interfaceC17370c, String str, String str2) {
        WVCallBackContext.fireEvent(interfaceC17370c, str, str2);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if (!"postNotificationToNative".equals(str)) {
            return false;
        }
        postNotificationToNative(str2, wVCallBackContext);
        return true;
    }

    public void postNotificationToNative(String str, WVCallBackContext wVCallBackContext) {
        C13871d.m49175c().m49180f(3005, str, wVCallBackContext);
        wVCallBackContext.success();
    }

    public static void postNotificationToJS(String str, String str2) {
        C13871d.m49175c().m49180f(3006, str, str2);
    }
}
