package com.aliexpress.module.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import p317j0.InterfaceC17370c;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20856a;
import p563rq.AbstractC20858c;
import p564rr.AbstractC20866c;
import p625tp.AbstractC21913a;
import p720wt.AbstractC22821b;
import p720wt.AbstractC22822c;
import p821zn.AbstractC23429a;

/* loaded from: classes4.dex */
public class PayWebViewActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public byte[] f25024p0;

    /* renamed from: q0 */
    public String f25025q0;

    /* renamed from: r0 */
    public Intent f25026r0;

    /* renamed from: s0 */
    public int f25027s0;

    /* renamed from: t0 */
    public String f25028t0;

    /* renamed from: u0 */
    public WebView f25029u0;

    /* renamed from: v0 */
    public String f25030v0;

    /* renamed from: com.aliexpress.module.webview.PayWebViewActivity$a */
    public class C8133a extends WebChromeClient {
        public C8133a() {
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            ActionBar actionBarM1334T1 = PayWebViewActivity.this.m1334T1();
            if (TextUtils.isEmpty(str) || actionBarM1334T1 == null) {
                return;
            }
            actionBarM1334T1.mo1300z(str);
        }
    }

    /* renamed from: com.aliexpress.module.webview.PayWebViewActivity$c */
    public class C8135c extends WebView implements InterfaceC17370c {
        public C8135c(Context context) {
            super(context);
        }

        @Override // p317j0.InterfaceC17370c
        public Context _getContext() {
            return null;
        }

        @Override // p317j0.InterfaceC17370c
        public boolean _post(Runnable runnable) {
            return false;
        }

        @Override // p317j0.InterfaceC17370c
        public void addJsObject(String str, Object obj) {
        }

        @Override // p317j0.InterfaceC17370c
        public void clearCache() {
            super.clearCache(true);
        }

        @Override // p317j0.InterfaceC17370c
        public void evaluateJavascript(String str) {
        }

        @Override // p317j0.InterfaceC17370c
        public void fireEvent(String str, String str2) {
        }

        @Override // p317j0.InterfaceC17370c
        public String getDataOnActive() {
            return null;
        }

        @Override // p317j0.InterfaceC17370c
        public Object getJsObject(String str) {
            return null;
        }

        @Override // p317j0.InterfaceC17370c
        public String getUserAgentString() {
            return null;
        }

        @Override // p317j0.InterfaceC17370c
        public View getView() {
            return this;
        }

        @Override // p317j0.InterfaceC17370c
        public void hideLoadingView() {
        }

        @Override // p317j0.InterfaceC17370c
        public void setDataOnActive(String str) {
        }

        @Override // android.webkit.WebView, android.view.View
        public void setOverScrollMode(int i11) {
            try {
                super.setOverScrollMode(i11);
            } catch (Throwable th2) {
                PayWebViewActivity.this.m30600S2("bizError", 0, PayWebViewActivity.this.m30598Q2(th2), "");
            }
        }

        @Override // p317j0.InterfaceC17370c
        public void showLoadingView() {
        }
    }

    /* renamed from: O2 */
    private WebViewClient m30596O2() {
        return AbstractC23429a.m74147a(new C8134b(), "pay_web_page_open");
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        map.put("url", this.f25025q0);
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: P2 */
    public final boolean m30597P2(WebView webView, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return AbstractC20866c.m66755l((webView == 0 || !(webView instanceof InterfaceC17370c)) ? null : (InterfaceC17370c) webView, str, null, this, true);
    }

    /* renamed from: Q2 */
    public final String m30598Q2(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            Throwable cause = th2.getCause();
            if (cause == null) {
                th2.printStackTrace(printWriter);
            }
            while (cause != null) {
                cause.printStackTrace(printWriter);
                cause = cause.getCause();
            }
            printWriter.close();
            return stringWriter.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: R2 */
    public final void m30599R2() {
        try {
            HashMap map = new HashMap();
            map.put("url", this.f25025q0);
            map.put("utdid", AbstractC20679a.m66169c(this));
            map.put("pmntId", this.f25030v0);
            if (this.f25027s0 != 2) {
                TrackUtil.onCommitEvent("payment_redirect_get_url", map);
            } else {
                map.put("data", this.f25028t0);
                TrackUtil.onCommitEvent("payment_redirect_post_url", map);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: S2 */
    public final void m30600S2(String str, int i11, String str2, String str3) {
        m30601T2(str, i11, str2, str3, true);
    }

    /* renamed from: T2 */
    public final void m30601T2(String str, int i11, String str2, String str3, boolean z11) {
        if (!z11 && str3 != null) {
            try {
                if (str3.endsWith("/favicon.ico")) {
                    return;
                }
            } catch (Throwable unused) {
                return;
            }
        }
        HashMap map = new HashMap();
        map.put("utdid", AbstractC20679a.m66169c(this));
        map.put("url", this.f25025q0);
        map.put(ShareConstants.SHARE_SCENE, str);
        map.put("errorCode", String.valueOf(i11));
        map.put("description", str2);
        map.put("failingUrl", str3);
        map.put("pmntId", this.f25030v0);
        map.put("mainFrame", String.valueOf(z11));
        if (this.f25027s0 != 2) {
            TrackUtil.onCommitEvent("payment_load_get_url_failed", map);
        } else {
            map.put("data", this.f25028t0);
            TrackUtil.onCommitEvent("payment_load_post_url_failed", map);
        }
    }

    /* renamed from: U2 */
    public final void m30602U2(String str) {
        try {
            HashMap map = new HashMap();
            map.put("url", this.f25025q0);
            map.put("utdid", AbstractC20679a.m66169c(this));
            map.put("pmntId", this.f25030v0);
            map.put("loadingUrl", str);
            if (this.f25027s0 != 2) {
                TrackUtil.onCommitEvent("payment_loading_get_url", map);
            } else {
                map.put("data", this.f25028t0);
                TrackUtil.onCommitEvent("payment_loading_post_url", map);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "payWebView";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Bundle extras;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Intent intent = getIntent();
        this.f25026r0 = intent;
        if (intent != null && (extras = intent.getExtras()) != null) {
            this.f25025q0 = extras.getString("url");
            this.f25027s0 = extras.getInt("httpRequestMetod", 1);
            String string = extras.getString("postParameter");
            this.f25028t0 = string;
            if (TextUtils.isEmpty(string)) {
                this.f25028t0 = "";
            }
            if (this.f25027s0 == 2) {
                this.f25024p0 = this.f25028t0.getBytes(Charset.defaultCharset());
            }
            this.f25030v0 = extras.getString("paymentId");
            m30599R2();
        }
        String strValueOf = String.valueOf(this.f25027s0);
        int i11 = this.f25027s0;
        if (i11 == 1) {
            strValueOf = "HttpGet";
        } else if (i11 == 2) {
            strValueOf = "HttpPost";
        }
        AbstractC8190i.m30867e("PayWebView", "onCreate mMethod: " + strValueOf + ", mUrl: " + this.f25025q0 + ", mPostData: " + this.f25028t0, new Object[0]);
        C8135c c8135c = new C8135c(this);
        this.f25029u0 = c8135c;
        c8135c.setWebChromeClient(new WebChromeClient());
        this.f25029u0.getSettings().setSupportZoom(true);
        this.f25029u0.getSettings().setBuiltInZoomControls(true);
        this.f25029u0.getSettings().setLoadWithOverviewMode(true);
        this.f25029u0.getSettings().setSupportMultipleWindows(true);
        this.f25029u0.getSettings().setSavePassword(false);
        this.f25029u0.getSettings().setAllowFileAccess(true);
        this.f25029u0.getSettings().setSaveFormData(false);
        this.f25029u0.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        this.f25029u0.setVerticalScrollbarOverlay(true);
        this.f25029u0.getSettings().setDomStorageEnabled(true);
        this.f25029u0.getSettings().setCacheMode(-1);
        this.f25029u0.setWebViewClient(m30596O2());
        this.f25029u0.setWebChromeClient(new C8133a());
        this.f25029u0.getSettings().setJavaScriptEnabled(true);
        setContentView(AbstractC22822c.f67738a);
        ((FrameLayout) findViewById(AbstractC22821b.f67725c)).addView(this.f25029u0);
        if (this.f25027s0 == 2) {
            AbstractC8190i.m30867e("PayWebView", "postUrl mUrl:" + this.f25025q0, new Object[0]);
            this.f25029u0.postUrl(this.f25025q0, this.f25024p0);
            return;
        }
        if (this.f25025q0 != null) {
            AbstractC8190i.m30867e("PayWebView", "loadUrl mUrl:" + this.f25025q0, new Object[0]);
            this.f25029u0.loadUrl(this.f25025q0);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.f25029u0;
        if (webView != null) {
            webView.setVisibility(8);
            this.f25029u0.removeAllViews();
            if (this.f25029u0.getParent() != null) {
                ((ViewGroup) this.f25029u0.getParent()).removeView(this.f25029u0);
            }
            this.f25029u0.loadUrl("about:blank");
            this.f25029u0.destroy();
            this.f25029u0 = null;
        }
        super.onDestroy();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        overridePendingTransition(0, AbstractC20856a.f61715b);
        finish();
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity
    /* renamed from: v2 */
    public Drawable mo29837v2() {
        return getResources().getDrawable(AbstractC20858c.f61738f);
    }

    /* renamed from: com.aliexpress.module.webview.PayWebViewActivity$b */
    public class C8134b extends WebViewClient {
        public C8134b() {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            AbstractC8190i.m30867e("PayWebView", "onReceivedError1 errCode: " + i11 + ", failingUrl: " + str2 + ", description: " + str, new Object[0]);
            PayWebViewActivity.this.m30600S2("onReceivedError1", i11, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
            String reasonPhrase;
            boolean zIsForMainFrame;
            super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
            int statusCode = -1;
            String string = "";
            if (webResourceResponse != null) {
                try {
                    statusCode = webResourceResponse.getStatusCode();
                    reasonPhrase = webResourceResponse.getReasonPhrase();
                } catch (Throwable unused) {
                    reasonPhrase = "";
                    zIsForMainFrame = true;
                    int i11 = statusCode;
                    String str = reasonPhrase;
                    String str2 = string;
                    AbstractC8190i.m30867e("PayWebView", "onReceivedHttpError errCode: " + i11 + ", failingUrl: " + str2 + ", description: " + str, new Object[0]);
                    PayWebViewActivity.this.m30601T2("onReceivedHttpError", i11, str, str2, zIsForMainFrame);
                }
            } else {
                reasonPhrase = "";
            }
            try {
                string = webResourceRequest.getUrl().toString();
                zIsForMainFrame = webResourceRequest.isForMainFrame();
            } catch (Throwable unused2) {
                zIsForMainFrame = true;
                int i112 = statusCode;
                String str3 = reasonPhrase;
                String str22 = string;
                AbstractC8190i.m30867e("PayWebView", "onReceivedHttpError errCode: " + i112 + ", failingUrl: " + str22 + ", description: " + str3, new Object[0]);
                PayWebViewActivity.this.m30601T2("onReceivedHttpError", i112, str3, str22, zIsForMainFrame);
            }
            int i1122 = statusCode;
            String str32 = reasonPhrase;
            String str222 = string;
            AbstractC8190i.m30867e("PayWebView", "onReceivedHttpError errCode: " + i1122 + ", failingUrl: " + str222 + ", description: " + str32, new Object[0]);
            PayWebViewActivity.this.m30601T2("onReceivedHttpError", i1122, str32, str222, zIsForMainFrame);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            String url;
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            int primaryError = -1;
            if (sslError != null) {
                try {
                    primaryError = sslError.getPrimaryError();
                    url = sslError.getUrl();
                } catch (Throwable unused) {
                }
            } else {
                url = "";
            }
            AbstractC8190i.m30867e("PayWebView", "onReceivedSslError errCode: " + primaryError + ", failingUrl: " + url + ", description: ", new Object[0]);
            PayWebViewActivity.this.m30600S2("onReceivedSslError", primaryError, "", url);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            try {
                if (!webResourceRequest.isForMainFrame() && webResourceRequest.getUrl().getPath().endsWith("/favicon.ico")) {
                    return new WebResourceResponse("image/png", null, null);
                }
            } catch (Exception unused) {
            }
            return null;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                if (str.startsWith(AbstractC21913a.f65243c) || str.startsWith(AbstractC21913a.f65244d)) {
                    String strReplace = str.replace(AbstractC21913a.f65243c, "").replace(AbstractC21913a.f65244d, "");
                    if (strReplace.startsWith("http:/") || !strReplace.startsWith("http://")) {
                        str = strReplace.replace("http:/", "http://");
                    }
                    if (strReplace.startsWith("https:/") || !strReplace.startsWith("https://")) {
                        str = strReplace.replace("https:/", "https://");
                    }
                }
                PayWebViewActivity.this.m30602U2(str);
                return PayWebViewActivity.this.m30597P2(webView, str);
            } catch (Exception e11) {
                e11.printStackTrace();
                AbstractC8190i.m30866d("", e11, new Object[0]);
                String message = e11.getMessage();
                AbstractC8190i.m30867e("PayWebView", "shouldOverrideUrlLoading exception: " + e11.toString(), new Object[0]);
                PayWebViewActivity.this.m30600S2("shouldOverrideUrlLoading", -1, message, str);
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r8
  0x0023: PHI (r8v9 int) = (r8v1 int), (r8v1 int), (r8v3 int) binds: [B:3:0x0006, B:5:0x000c, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onReceivedError(android.webkit.WebView r8, android.webkit.WebResourceRequest r9, android.webkit.WebResourceError r10) {
            /*
                r7 = this;
                super.onReceivedError(r8, r9, r10)
                r8 = -1
                java.lang.String r0 = ""
                if (r10 == 0) goto L23
                int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L21
                r2 = 23
                if (r1 < r2) goto L23
                int r8 = r10.getErrorCode()     // Catch: java.lang.Throwable -> L21
                java.lang.CharSequence r1 = r10.getDescription()     // Catch: java.lang.Throwable -> L21
                if (r1 == 0) goto L23
                java.lang.CharSequence r10 = r10.getDescription()     // Catch: java.lang.Throwable -> L21
                java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L21
                goto L24
            L21:
                r10 = r0
                goto L35
            L23:
                r10 = r0
            L24:
                android.net.Uri r1 = r9.getUrl()     // Catch: java.lang.Throwable -> L35
                java.lang.String r0 = r1.toString()     // Catch: java.lang.Throwable -> L35
                boolean r9 = r9.isForMainFrame()     // Catch: java.lang.Throwable -> L35
                r6 = r9
            L31:
                r3 = r8
                r4 = r10
                r5 = r0
                goto L38
            L35:
                r9 = 1
                r6 = 1
                goto L31
            L38:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder
                r8.<init>()
                java.lang.String r9 = "onReceivedError2 errCode: "
                r8.append(r9)
                r8.append(r3)
                java.lang.String r9 = ", failingUrl: "
                r8.append(r9)
                r8.append(r5)
                java.lang.String r9 = ", description: "
                r8.append(r9)
                r8.append(r4)
                java.lang.String r8 = r8.toString()
                r9 = 0
                java.lang.Object[] r9 = new java.lang.Object[r9]
                java.lang.String r10 = "PayWebView"
                com.aliexpress.service.utils.AbstractC8190i.m30867e(r10, r8, r9)
                com.aliexpress.module.webview.PayWebViewActivity r1 = com.aliexpress.module.webview.PayWebViewActivity.this
                java.lang.String r2 = "onReceivedError2"
                com.aliexpress.module.webview.PayWebViewActivity.m30594M2(r1, r2, r3, r4, r5, r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.webview.PayWebViewActivity.C8134b.onReceivedError(android.webkit.WebView, android.webkit.WebResourceRequest, android.webkit.WebResourceError):void");
        }
    }
}
