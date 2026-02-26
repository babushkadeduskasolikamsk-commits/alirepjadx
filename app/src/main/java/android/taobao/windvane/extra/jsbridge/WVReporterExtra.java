package android.taobao.windvane.extra.jsbridge;

import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.api.WVReporter;
import org.json.JSONException;

/* loaded from: classes.dex */
public class WVReporterExtra extends WVReporter {
    @Override // android.taobao.windvane.jsbridge.api.WVReporter, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException {
        if (!"reportPerformanceCheckResult".equals(str)) {
            return false;
        }
        reportPerformanceCheckResult(wVCallBackContext, str2);
        return super.execute(str, str2, wVCallBackContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void reportPerformanceCheckResult(android.taobao.windvane.jsbridge.WVCallBackContext r12, java.lang.String r13) throws org.json.JSONException {
        /*
            r11 = this;
            java.lang.String r0 = ""
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L55
            r1.<init>(r13)     // Catch: java.lang.Exception -> L55
            java.lang.String r13 = "score"
            r2 = 0
            long r6 = r1.optLong(r13, r2)     // Catch: java.lang.Exception -> L55
            java.lang.String r13 = "version"
            java.lang.String r8 = r1.optString(r13, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r13 = "result"
            java.lang.String r10 = r1.optString(r13, r0)     // Catch: java.lang.Exception -> L55
            java.lang.String r13 = "detail"
            java.lang.String r13 = r1.optString(r13, r0)     // Catch: java.lang.Exception -> L55
            j0.c r0 = r11.mWebView     // Catch: java.lang.Exception -> L55
            java.lang.String r5 = r0.getUrl()     // Catch: java.lang.Exception -> L55
            r0 = 0
            j0.c r1 = r11.mWebView     // Catch: java.lang.Throwable -> L3b
            boolean r2 = r1 instanceof android.taobao.windvane.webview.WVWebView     // Catch: java.lang.Throwable -> L3b
            if (r2 == 0) goto L33
            android.taobao.windvane.webview.WVWebView r1 = (android.taobao.windvane.webview.WVWebView) r1     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r1.f1084a     // Catch: java.lang.Throwable -> L3b
            goto L3b
        L33:
            boolean r2 = r1 instanceof android.taobao.windvane.extra.p020uc.WVUCWebView     // Catch: java.lang.Throwable -> L3b
            if (r2 == 0) goto L3b
            android.taobao.windvane.extra.uc.WVUCWebView r1 = (android.taobao.windvane.extra.p020uc.WVUCWebView) r1     // Catch: java.lang.Throwable -> L3b
            java.lang.String r0 = r1.bizCode     // Catch: java.lang.Throwable -> L3b
        L3b:
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L55
            if (r1 == 0) goto L58
            boolean r2 = r1.isHierarchical()     // Catch: java.lang.Exception -> L55
            if (r2 == 0) goto L58
            java.lang.String r2 = "wvBizCode"
            java.lang.String r1 = r1.getQueryParameter(r2)     // Catch: java.lang.Exception -> L55
            boolean r2 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L55
            if (r2 != 0) goto L58
            r9 = r1
            goto L59
        L55:
            r0 = move-exception
            r13 = r0
            goto L8b
        L58:
            r9 = r0
        L59:
            q.q r0 = p502q.C20327n.getPerformanceMonitor()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L66
            q.q r4 = p502q.C20327n.getPerformanceMonitor()     // Catch: java.lang.Exception -> L55
            r4.didPerformanceCheckResult(r5, r6, r8, r9, r10)     // Catch: java.lang.Exception -> L55
        L66:
            boolean r0 = p235g0.AbstractC14671l.m51726h()     // Catch: java.lang.Exception -> L55
            if (r0 == 0) goto L87
            java.lang.String r0 = "WindVaneWebPerfCheck"
            java.lang.String r1 = "WindVaneWebPerfCheck: %s|%d|%s"
            java.lang.Long r2 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Exception -> L55
            r3 = 3
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L55
            r4 = 0
            r3[r4] = r5     // Catch: java.lang.Exception -> L55
            r4 = 1
            r3[r4] = r2     // Catch: java.lang.Exception -> L55
            r2 = 2
            r3[r2] = r13     // Catch: java.lang.Exception -> L55
            java.lang.String r13 = java.lang.String.format(r1, r3)     // Catch: java.lang.Exception -> L55
            android.util.Log.e(r0, r13)     // Catch: java.lang.Exception -> L55
        L87:
            r12.success()     // Catch: java.lang.Exception -> L55
            goto L9c
        L8b:
            android.taobao.windvane.jsbridge.WVResult r0 = new android.taobao.windvane.jsbridge.WVResult
            r0.<init>()
            java.lang.String r1 = "msg"
            java.lang.String r13 = r13.getMessage()
            r0.addData(r1, r13)
            r12.error(r0)
        L9c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.extra.jsbridge.WVReporterExtra.reportPerformanceCheckResult(android.taobao.windvane.jsbridge.WVCallBackContext, java.lang.String):void");
    }
}
