package com.alibaba.wireless.security.open.middletier.p066fc.p067ui;

import android.content.Context;
import android.taobao.windvane.extra.p020uc.C0353n;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IBXWebview;
import com.p125uc.webview.export.DownloadListener;
import com.p125uc.webview.export.WebView;

/* loaded from: classes4.dex */
public class BXWVWebview extends WVUCWebView implements IBXWebview {

    /* renamed from: a */
    IUrlVerifyCallback f16532a;

    public BXWVWebview(Context context, String str) {
        super(context);
        this.f16532a = null;
        getSettings().setTextZoom(100);
        try {
            removeJavascriptInterface("searchBoxJavaBridge_");
            removeJavascriptInterface("accessibility");
            removeJavascriptInterface("accessibilityTraversal");
        } catch (Throwable unused) {
        }
    }

    @Override // com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IBXWebview
    public void bxDestroy() {
        setVisibility(8);
        removeAllViews();
        coreDestroy();
    }

    @Override // com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IBXWebview
    public void bxLoadUrl(String str) {
        loadUrl(str);
    }

    @Override // com.alibaba.wireless.security.open.middletier.p066fc.p067ui.IBXWebview
    public void bxSetUp(Context context, IUrlVerifyCallback iUrlVerifyCallback, final IBXWebview.IBXDownloadService iBXDownloadService) {
        this.f16532a = iUrlVerifyCallback;
        setWebViewClient(new C0353n(context) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.BXWVWebview.1
            @Override // android.taobao.windvane.extra.p020uc.C0353n, com.p125uc.webview.export.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                IUrlVerifyCallback iUrlVerifyCallback2 = BXWVWebview.this.f16532a;
                if (iUrlVerifyCallback2 == null || !iUrlVerifyCallback2.shouldOverrideUrlLoading(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                return true;
            }
        });
        if (iBXDownloadService != null) {
            setDownloadListener(new DownloadListener(this) { // from class: com.alibaba.wireless.security.open.middletier.fc.ui.BXWVWebview.2
                @Override // com.p125uc.webview.export.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
                    iBXDownloadService.startDownload(str, str3);
                }
            });
        }
    }
}
