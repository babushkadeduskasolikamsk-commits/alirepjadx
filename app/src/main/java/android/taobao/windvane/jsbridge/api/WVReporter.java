package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p502q.C20327n;

/* loaded from: classes.dex */
public class WVReporter extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("reportError".equals(str)) {
            reportError(wVCallBackContext, str2);
            return true;
        }
        if (!"reportDomLoad".equals(str)) {
            return false;
        }
        reportDomLoad(wVCallBackContext, str2);
        return true;
    }

    public synchronized void reportDomLoad(WVCallBackContext wVCallBackContext, String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String url = wVCallBackContext.getWebview().getUrl();
                long jOptLong = jSONObject.optLong("time", 0L);
                long jOptLong2 = jSONObject.optLong("firstByte", 0L);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (next.startsWith("self_")) {
                        long jOptLong3 = jSONObject.optLong(next);
                        if (C20327n.getPerformanceMonitor() != null) {
                            C20327n.getPerformanceMonitor().didPageOccurSelfDefinedEvent(url, next.substring(5), jOptLong3);
                        }
                    }
                }
                if (C20327n.getPerformanceMonitor() != null) {
                    C20327n.getPerformanceMonitor().didPageDomLoadAtTime(url, jOptLong);
                    C20327n.getPerformanceMonitor().didPageReceiveFirstByteAtTime(url, jOptLong2);
                }
                wVCallBackContext.success();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void reportError(WVCallBackContext wVCallBackContext, String str) {
        try {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String url = wVCallBackContext.getWebview().getUrl();
                if (C20327n.getErrorMonitor() != null) {
                    C20327n.getErrorMonitor().didOccurJSError(url, jSONObject.optString("msg"), jSONObject.optString("file"), jSONObject.optString("line"));
                }
                wVCallBackContext.success();
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
