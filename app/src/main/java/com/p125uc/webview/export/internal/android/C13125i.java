package com.p125uc.webview.export.internal.android;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.p125uc.webview.export.GeolocationPermissions;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.internal.interfaces.CommonDef;
import com.p125uc.webview.export.internal.interfaces.IOpenFileChooser;
import com.uc.webview.export.WebView.WebViewTransport;

/* renamed from: com.uc.webview.export.internal.android.i */
/* loaded from: classes5.dex */
final class C13125i extends WebChromeClientCompatibility implements IOpenFileChooser {

    /* renamed from: com.uc.webview.export.internal.android.i$a */
    public class a implements WebChromeClient.CustomViewCallback {

        /* renamed from: b */
        private WebChromeClient.CustomViewCallback f39027b;

        public a(WebChromeClient.CustomViewCallback customViewCallback) {
            this.f39027b = customViewCallback;
        }

        @Override // com.uc.webview.export.WebChromeClient.CustomViewCallback
        public final void onCustomViewHidden() {
            WebChromeClient.CustomViewCallback customViewCallback = this.f39027b;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        }
    }

    /* renamed from: com.uc.webview.export.internal.android.i$b */
    public class b implements GeolocationPermissions.Callback {

        /* renamed from: b */
        private GeolocationPermissions.Callback f39029b;

        public b(GeolocationPermissions.Callback callback) {
            this.f39029b = callback;
        }

        @Override // com.uc.webview.export.GeolocationPermissions.Callback
        public final void invoke(String str, boolean z11, boolean z12) {
            GeolocationPermissions.Callback callback = this.f39029b;
            if (callback != null) {
                callback.invoke(str, z11, z12);
            }
        }
    }

    public C13125i(WebView webView, com.p125uc.webview.export.WebChromeClient webChromeClient) {
        this.f39012a = webView;
        this.f39013b = webChromeClient;
    }

    /* renamed from: a */
    private void m46966a(ValueCallback<Uri> valueCallback, String str, String str2) {
        if (this.f39013b.onShowFileChooser(this.f39012a, new C13127k(this, valueCallback), new C13128l(this, str, str2))) {
            return;
        }
        this.f39013b.openFileChooser(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return this.f39013b.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        return this.f39013b.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        this.f39013b.getVisitedHistory(valueCallback);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(android.webkit.WebView webView) {
        this.f39013b.onCloseWindow(this.f39012a);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.f39013b.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(android.webkit.WebView webView, boolean z11, boolean z12, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        com.p125uc.webview.export.WebView webView2 = this.f39012a;
        webView2.getClass();
        WebView.WebViewTransport webViewTransport2 = webView2.new WebViewTransport();
        Message messageObtain = Message.obtain(new HandlerC13126j(this, Looper.getMainLooper()));
        messageObtain.obj = webViewTransport2;
        CommonDef.sOnCreateWindowType = 1;
        boolean zOnCreateWindow = this.f39013b.onCreateWindow(this.f39012a, z11, z12, messageObtain);
        CommonDef.sOnCreateWindowType = 0;
        if (webViewTransport2.getWebView() == null) {
            webViewTransport.setWebView(null);
        } else {
            webViewTransport.setWebView((android.webkit.WebView) webViewTransport2.getWebView().getCoreView());
        }
        if (webViewTransport.getWebView() != null) {
            message.sendToTarget();
        }
        return zOnCreateWindow;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        this.f39013b.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        this.f39013b.onGeolocationPermissionsShowPrompt(str, new b(callback));
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.f39013b.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f39013b.onJsAlert(this.f39012a, str, str2, new C13121e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f39013b.onJsBeforeUnload(this.f39012a, str, str2, new C13121e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f39013b.onJsConfirm(this.f39012a, str, str2, new C13121e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(android.webkit.WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return this.f39013b.onJsPrompt(this.f39012a, str, str2, str3, new C13120d(jsPromptResult));
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(android.webkit.WebView webView, int i11) {
        this.f39013b.onProgressChanged(this.f39012a, i11);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(android.webkit.WebView webView, Bitmap bitmap) {
        this.f39013b.onReceivedIcon(this.f39012a, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(android.webkit.WebView webView, String str) {
        this.f39013b.onReceivedTitle(this.f39012a, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(android.webkit.WebView webView, String str, boolean z11) {
        this.f39013b.onReceivedTouchIconUrl(this.f39012a, str, z11);
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(android.webkit.WebView webView) {
        this.f39013b.onRequestFocus(this.f39012a);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f39013b.onShowCustomView(view, new a(customViewCallback));
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        m46966a(valueCallback, str, str2);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        m46966a(valueCallback, str, null);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback) {
        m46966a(valueCallback, null, null);
    }
}
