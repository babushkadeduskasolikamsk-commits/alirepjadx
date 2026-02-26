package com.p125uc.webview.export.internal.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.print.PrintDocumentAdapter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.p125uc.webview.export.DownloadListener;
import com.p125uc.webview.export.WebBackForwardList;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebMessage;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.WebViewClient;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.internal.interfaces.ICommonExtension;
import com.p125uc.webview.export.internal.interfaces.IUCExtension;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.IWebViewOverride;

@Interface
/* loaded from: classes5.dex */
public class WebViewAndroid extends WebView implements IWebView {

    /* renamed from: a */
    private com.p125uc.webview.export.WebView f39016a;

    /* renamed from: b */
    private IWebViewOverride f39017b;

    /* renamed from: com.uc.webview.export.internal.android.WebViewAndroid$a */
    public class C13116a implements IWebView.IHitTestResult {

        /* renamed from: b */
        private WebView.HitTestResult f39019b;

        public /* synthetic */ C13116a(WebViewAndroid webViewAndroid, WebView.HitTestResult hitTestResult, byte b11) {
            this(hitTestResult);
        }

        @Override // com.uc.webview.export.internal.interfaces.IWebView.IHitTestResult
        public final String getExtra() {
            return this.f39019b.getExtra();
        }

        @Override // com.uc.webview.export.internal.interfaces.IWebView.IHitTestResult
        public final int getType() {
            return this.f39019b.getType();
        }

        private C13116a(WebView.HitTestResult hitTestResult) {
            this.f39019b = hitTestResult;
        }
    }

    public WebViewAndroid(Context context, AttributeSet attributeSet, com.p125uc.webview.export.WebView webView) {
        super(context, attributeSet);
        this.f39016a = webView;
        setWebViewClient(new C13136t(webView, new WebViewClient()));
        getSettings().setSavePassword(false);
        IWaStat.WaStat.stat(IWaStat.KEY_SYSTEM_NEW_WEBVIEW_PV);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void clearClientCertPreferencesNoStatic(Runnable runnable) {
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreComputeScroll();
        } else {
            super.computeScroll();
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public WebBackForwardList copyBackForwardListInner() {
        android.webkit.WebBackForwardList webBackForwardListCopyBackForwardList = super.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            return new C13124h(webBackForwardListCopyBackForwardList);
        }
        return null;
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        return super.createPrintDocumentAdapter(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    @TargetApi(23)
    public Object createWebMessageChannelInner() {
        WebMessagePort[] webMessagePortArrCreateWebMessageChannel = super.createWebMessageChannel();
        if (webMessagePortArrCreateWebMessageChannel == null) {
            return null;
        }
        C13130n[] c13130nArr = new C13130n[webMessagePortArrCreateWebMessageChannel.length];
        for (int i11 = 0; i11 < webMessagePortArrCreateWebMessageChannel.length; i11++) {
            c13130nArr[i11] = new C13130n(webMessagePortArrCreateWebMessageChannel[i11]);
        }
        return c13130nArr;
    }

    @Override // android.webkit.WebView, com.p125uc.webview.export.internal.interfaces.IWebView
    public void destroy() {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreDestroy();
        } else {
            super.destroy();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        return iWebViewOverride != null ? iWebViewOverride.coreDispatchTouchEvent(motionEvent) : super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreDraw(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // android.webkit.WebView, com.p125uc.webview.export.internal.interfaces.IWebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // android.webkit.WebView, com.p125uc.webview.export.internal.interfaces.IWebView
    public void findAllAsync(String str) {
        super.findAllAsync(str);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public ICommonExtension getCommonExtension() {
        return this;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public IWebView.IHitTestResult getHitTestResultInner() {
        WebView.HitTestResult hitTestResult = super.getHitTestResult();
        if (hitTestResult != null) {
            return new C13116a(this, hitTestResult, (byte) 0);
        }
        return null;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public IWebViewOverride getOverrideObject() {
        return this.f39017b;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public WebSettings getSettingsInner() {
        return new C13132p(super.getSettings());
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public IUCExtension getUCExtension() {
        return null;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public View getView() {
        return this;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void notifyForegroundChanged(boolean z11) {
    }

    @Override // android.webkit.WebView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
        }
    }

    @Override // android.webkit.WebView, android.view.View, com.p125uc.webview.export.internal.interfaces.IWebView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnScrollChanged(i11, i12, i13, i14);
        } else {
            super.onScrollChanged(i11, i12, i13, i14);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i11) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnVisibilityChanged(view, i11);
        } else {
            super.onVisibilityChanged(view, i11);
        }
    }

    @Override // android.view.View
    @TargetApi(9)
    public boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        return iWebViewOverride != null ? iWebViewOverride.coreOverScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11) : super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void postVisualStateCallback(long j11, WebView.AbstractC13079b abstractC13079b) {
        if (Build.VERSION.SDK_INT >= 23) {
            super.postVisualStateCallback(j11, new C13135s(this, abstractC13079b));
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    @TargetApi(23)
    public void postWebMessageInner(WebMessage webMessage, Uri uri) {
        super.postWebMessage(new C13129m(webMessage), uri);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreRequestLayout();
        } else {
            super.requestLayout();
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public WebBackForwardList restoreStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListRestoreState = super.restoreState(bundle);
        if (webBackForwardListRestoreState == null) {
            return null;
        }
        return new C13124h(webBackForwardListRestoreState);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public WebBackForwardList saveStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListSaveState = super.saveState(bundle);
        if (webBackForwardListSaveState == null) {
            return null;
        }
        return new C13124h(webBackForwardListSaveState);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void setDownloadListener(DownloadListener downloadListener) {
        if (downloadListener == null) {
            super.setDownloadListener((android.webkit.DownloadListener) null);
        } else {
            super.setDownloadListener(new C13117a(downloadListener));
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void setFindListener(WebView.FindListener findListener) {
        super.setFindListener(findListener == null ? null : new C13134r(this, findListener));
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void setOverrideObject(IWebViewOverride iWebViewOverride) {
        this.f39017b = iWebViewOverride;
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreSetVisibility(i11);
        } else {
            super.setVisibility(i11);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient == null) {
            super.setWebChromeClient((android.webkit.WebChromeClient) null);
        } else {
            super.setWebChromeClient(new C13125i(this.f39016a, webChromeClient));
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null) {
            webViewClient = new WebViewClient();
        }
        setWebViewClient(new C13136t(this.f39016a, webViewClient));
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superComputeScroll() {
        super.computeScroll();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superDestroy() {
        super.destroy();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public boolean superDispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superDraw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superOnConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    public void superOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityEvent(accessibilityEvent);
        } else {
            onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    public void superOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        } else {
            onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superOnScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superOnVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public boolean superOverScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        return super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
    }

    public boolean superPerformAccessibilityAction(int i11, Bundle bundle) {
        IWebViewOverride iWebViewOverride = this.f39017b;
        if (iWebViewOverride != null) {
            return iWebViewOverride.corePerformAccessibilityAction(i11, bundle);
        }
        return false;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superRequestLayout() {
        super.requestLayout();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebView
    public void superSetVisibility(int i11) {
        super.setVisibility(i11);
    }
}
