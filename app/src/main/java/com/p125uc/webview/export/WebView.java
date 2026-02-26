package com.p125uc.webview.export;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.annotations.Reflection;
import com.p125uc.webview.export.extension.CommonExtension;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.extension.UCExtension;
import com.p125uc.webview.export.internal.AbstractC13114a;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.IWebView;
import com.p125uc.webview.export.internal.interfaces.IWebViewOverride;
import com.p125uc.webview.export.internal.interfaces.InvokeObject;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.utility.C13262n;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.ReflectionUtil;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Api
/* loaded from: classes.dex */
public class WebView extends FrameLayout implements IWebViewOverride {
    public static final int CORE_TYPE_ANDROID = 2;
    public static final int CORE_TYPE_U3 = 1;
    public static final int CORE_TYPE_U4 = 3;
    public static final int CREATE_FLAG_FORCE_USING_SYSTEM = 2;
    public static final int CREATE_FLAG_QUICK = 1;
    public static final int DEFAULT_CORE_TYPE = 1;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: a */
    private WebSettings f38828a;

    /* renamed from: b */
    private AbstractC13114a f38829b;

    /* renamed from: c */
    private CommonExtension f38830c;

    /* renamed from: d */
    private UCExtension f38831d;

    /* renamed from: e */
    private boolean f38832e;

    /* renamed from: f */
    private C13078a f38833f;

    /* renamed from: g */
    private int f38834g;

    /* renamed from: h */
    private WebViewCountting f38835h;

    /* renamed from: i */
    private boolean f38836i;
    protected IWebView mWebView;

    /* renamed from: n */
    private RuntimeException f38837n;

    /* renamed from: o */
    private boolean f38838o;
    protected static int[] sInstanceCount = {0, 0, 0, 0};

    /* renamed from: j */
    private static AtomicInteger f38824j = new AtomicInteger();

    /* renamed from: k */
    private static AtomicInteger f38825k = new AtomicInteger();

    /* renamed from: l */
    private static AtomicInteger f38826l = new AtomicInteger();

    /* renamed from: m */
    private static boolean f38827m = true;

    @Api
    /* loaded from: classes5.dex */
    public interface FindListener {
        void onFindResultReceived(int i11, int i12, boolean z11);
    }

    @Api
    /* loaded from: classes5.dex */
    public class HitTestResult {

        @Deprecated
        public static final int ANCHOR_TYPE = 1;
        public static final int EDIT_TEXT_TYPE = 9;
        public static final int EMAIL_TYPE = 4;
        public static final int GEO_TYPE = 3;

        @Deprecated
        public static final int IMAGE_ANCHOR_TYPE = 6;
        public static final int IMAGE_TYPE = 5;
        public static final int PHONE_TYPE = 2;
        public static final int SRC_ANCHOR_TYPE = 7;
        public static final int SRC_IMAGE_ANCHOR_TYPE = 8;
        public static final int UNKNOWN_TYPE = 0;

        /* renamed from: b */
        private IWebView.IHitTestResult f38840b;

        public /* synthetic */ HitTestResult(WebView webView, IWebView.IHitTestResult iHitTestResult, byte b11) {
            this(iHitTestResult);
        }

        public String getExtra() {
            return this.f38840b.getExtra();
        }

        public int getType() {
            return this.f38840b.getType();
        }

        public HitTestResult() {
        }

        private HitTestResult(IWebView.IHitTestResult iHitTestResult) {
            this.f38840b = iHitTestResult;
        }
    }

    @Reflection
    /* loaded from: classes5.dex */
    public static class WebViewCountting {
    }

    @Api
    /* loaded from: classes5.dex */
    public class WebViewTransport {

        /* renamed from: b */
        private WebView f38842b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f38842b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f38842b = webView;
        }
    }

    /* renamed from: com.uc.webview.export.WebView$a */
    /* loaded from: classes5.dex */
    public static class C13078a extends MutableContextWrapper {

        /* renamed from: a */
        WebView f38843a;

        public C13078a(Context context, WebView webView) {
            super(context);
            if (context == null) {
                throw new IllegalArgumentException("Base context can not be null.");
            }
            this.f38843a = webView;
        }

        @Override // android.content.MutableContextWrapper
        public final void setBaseContext(Context context) {
            super.setBaseContext(context);
            WebView webView = this.f38843a;
            if (webView != null) {
                WebView.m46855a(webView, this);
            }
        }
    }

    /* renamed from: com.uc.webview.export.WebView$b */
    /* loaded from: classes5.dex */
    public static abstract class AbstractC13079b {
    }

    public WebView(Context context) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, false, (byte) 0);
    }

    public static <T extends WebView> void asyncNew(Class<T> cls, Class<?>[] clsArr, Object[] objArr, ValueCallback<Pair<T, Throwable>> valueCallback) {
        C13262n.m47368a(new RunnableC13108e(cls, clsArr, objArr, valueCallback));
    }

    /* renamed from: d */
    private void m46858d() {
        if (this.mWebView == null) {
            if (this.f38837n == null) {
                throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.");
            }
            throw new IllegalStateException("WebView had destroyed,forbid it's interfaces to be called.", this.f38837n);
        }
    }

    /* renamed from: e */
    private static void m46859e() {
        C13264p.m47390a((Map<String, String>) new C13080a());
    }

    public static void enableSlowWholeDocumentDraw() {
        SDKFactory.m46953m();
    }

    /* renamed from: f */
    private void m46860f() {
        if (this.f38838o) {
            new RuntimeException("add or remove view in export.WebView.draw").printStackTrace();
        }
    }

    public static int getCoreType() {
        return SDKFactory.m46940e();
    }

    public static void setWebContentsDebuggingEnabled(boolean z11) {
        if (getCoreType() != 2) {
            UCCore.notifyCoreEvent(100, new Boolean(z11));
            return;
        }
        try {
            android.webkit.WebView.setWebContentsDebuggingEnabled(z11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void addJavascriptInterface(Object obj, String str) {
        m46858d();
        this.mWebView.addJavascriptInterface(obj, str);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        m46860f();
        super.addView(view, layoutParams);
    }

    public boolean canGoBack() {
        m46858d();
        return this.mWebView.canGoBack();
    }

    public boolean canGoBackOrForward(int i11) {
        m46858d();
        return this.mWebView.canGoBackOrForward(i11);
    }

    public boolean canGoForward() {
        m46858d();
        return this.mWebView.canGoForward();
    }

    @Deprecated
    public Picture capturePicture() {
        m46858d();
        return this.mWebView.capturePicture();
    }

    public void clearCache(boolean z11) {
        m46858d();
        this.mWebView.clearCache(z11);
    }

    public void clearFormData() {
        m46858d();
        this.mWebView.clearFormData();
    }

    public void clearHistory() {
        m46858d();
        this.mWebView.clearHistory();
    }

    public void clearMatches() {
        m46858d();
        this.mWebView.clearMatches();
    }

    public void clearSslPreferences() {
        m46858d();
        this.mWebView.clearSslPreferences();
    }

    @Override // android.view.View
    public final void computeScroll() {
        super.computeScroll();
    }

    public WebBackForwardList copyBackForwardList() {
        m46858d();
        return this.mWebView.copyBackForwardListInner();
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreComputeScroll() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superComputeScroll();
        }
    }

    public void coreDestroy() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superDestroy();
        }
    }

    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superDispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreDraw(Canvas canvas) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superDraw(canvas);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreOnConfigurationChanged(Configuration configuration) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnConfigurationChanged(configuration);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (this.mWebView != null) {
            accessibilityEvent.setClassName(WebView.class.getName());
            ((InvokeObject) this.mWebView).invoke(2, new Object[]{accessibilityEvent});
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        if (this.mWebView != null) {
            accessibilityNodeInfo.setClassName(WebView.class.getName());
            ((InvokeObject) this.mWebView).invoke(1, new Object[]{accessibilityNodeInfo});
        }
    }

    public void coreOnScrollChanged(int i11, int i12, int i13, int i14) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnScrollChanged(i11, i12, i13, i14);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreOnVisibilityChanged(View view, int i11) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superOnVisibilityChanged(view, i11);
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public boolean coreOverScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.superOverScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
        }
        return false;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public boolean corePerformAccessibilityAction(int i11, Bundle bundle) {
        if (this.mWebView != null) {
            return Boolean.parseBoolean(((InvokeObject) this.mWebView).invoke(3, new Object[]{Integer.valueOf(i11), bundle}).toString());
        }
        return false;
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreRequestLayout() {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superRequestLayout();
        }
    }

    @Override // com.p125uc.webview.export.internal.interfaces.IWebViewOverride
    public void coreSetVisibility(int i11) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.superSetVisibility(i11);
        }
    }

    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        if (SDKFactory.m46931b() && getCoreType() == 3) {
            IWebView iWebView = this.mWebView;
            if (iWebView instanceof InvokeObject) {
                return (PrintDocumentAdapter) ((InvokeObject) iWebView).invoke(11, new Object[]{str});
            }
        }
        return null;
    }

    public WebMessagePort[] createWebMessageChannel() {
        m46858d();
        Object objCreateWebMessageChannelInner = this.mWebView.createWebMessageChannelInner();
        if (objCreateWebMessageChannelInner instanceof WebMessagePort[]) {
            return (WebMessagePort[]) objCreateWebMessageChannelInner;
        }
        return null;
    }

    public void destroy() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        synchronized (this) {
            if (this.f38836i) {
                throw new RuntimeException("destroy() already called.");
            }
            this.f38836i = true;
            this.f38835h = null;
        }
        this.f38837n = new RuntimeException("This is the stack of destroying WebView, isAttachedToWindow:" + isAttachedToWindow());
        this.mWebView.destroy();
        if (this.f38834g == 3) {
            f38826l.decrementAndGet();
        } else {
            f38825k.decrementAndGet();
        }
        this.mWebView = null;
        this.f38828a = null;
        this.f38829b = null;
        this.f38830c = null;
        this.f38831d = null;
        C13078a c13078a = this.f38833f;
        if (c13078a != null) {
            Context baseContext = c13078a.getBaseContext();
            if (baseContext != null) {
                try {
                    Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                        declaredField.set(c13078a, baseContext.getApplicationContext());
                    }
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                } catch (NoSuchFieldException e12) {
                    e12.printStackTrace();
                }
            }
            if (c13078a.f38843a != null) {
                c13078a.f38843a = null;
            }
            this.f38833f = null;
        }
        f38824j.decrementAndGet();
        m46859e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        m46858d();
        return this.mWebView.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    public void documentHasImages(Message message) {
        m46858d();
        this.mWebView.documentHasImages(message);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (isDestroied()) {
            return;
        }
        try {
            this.f38838o = true;
            super.draw(canvas);
            this.f38838o = false;
        } catch (Throwable th2) {
            this.f38838o = false;
            Log.e("WebView", "Exception happens in Webview.draw", th2);
            throw th2;
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        m46858d();
        this.mWebView.evaluateJavascript(str, valueCallback);
    }

    public void findAllAsync(String str) {
        m46858d();
        this.mWebView.findAllAsync(str);
    }

    public void findNext(boolean z11) {
        m46858d();
        this.mWebView.findNext(z11);
    }

    public void flingScroll(int i11, int i12) {
        m46858d();
        this.mWebView.flingScroll(i11, i12);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return WebView.class.getName();
    }

    public SslCertificate getCertificate() {
        m46858d();
        return this.mWebView.getCertificate();
    }

    public CommonExtension getCommonExtension() {
        return this.f38830c;
    }

    public int getContentHeight() {
        m46858d();
        return this.mWebView.getContentHeight();
    }

    public View getCoreView() {
        m46858d();
        return this.mWebView.getView();
    }

    public int getCurrentViewCoreType() {
        return this.f38834g;
    }

    public Bitmap getFavicon() {
        m46858d();
        return this.mWebView.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        m46858d();
        if (this.mWebView.getHitTestResultInner() != null) {
            return new HitTestResult(this, this.mWebView.getHitTestResultInner(), (byte) 0);
        }
        return null;
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        m46858d();
        return this.mWebView.getHttpAuthUsernamePassword(str, str2);
    }

    public String getOriginalUrl() {
        m46858d();
        return this.mWebView.getOriginalUrl();
    }

    public int getProgress() {
        m46858d();
        return this.mWebView.getProgress();
    }

    @Deprecated
    public float getScale() {
        m46858d();
        return this.mWebView.getScale();
    }

    public WebSettings getSettings() {
        m46858d();
        return this.f38828a;
    }

    public String getTitle() {
        m46858d();
        return this.mWebView.getTitle();
    }

    public UCExtension getUCExtension() {
        return this.f38831d;
    }

    public String getUrl() {
        m46858d();
        return this.mWebView.getUrl();
    }

    public void goBack() {
        m46858d();
        this.mWebView.goBack();
    }

    public void goBackOrForward(int i11) {
        m46858d();
        this.mWebView.goBackOrForward(i11);
    }

    public void goForward() {
        m46858d();
        this.mWebView.goForward();
    }

    public void invokeZoomPicker() {
        m46858d();
        this.mWebView.invokeZoomPicker();
    }

    public boolean isDestroied() {
        return this.f38836i || this.mWebView == null;
    }

    @Override // android.view.View
    public boolean isHorizontalScrollBarEnabled() {
        m46858d();
        return this.mWebView.isHorizontalScrollBarEnabled();
    }

    public boolean isPrivateBrowsingEnabled() {
        Boolean bool = (Boolean) ((InvokeObject) this.mWebView).invoke(8, null);
        return bool != null && bool.booleanValue();
    }

    @Override // android.view.View
    public boolean isVerticalScrollBarEnabled() {
        m46858d();
        return this.mWebView.isVerticalScrollBarEnabled();
    }

    public void loadData(String str, String str2, String str3) {
        m46858d();
        this.mWebView.loadData(str, str2, str3);
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        m46858d();
        this.mWebView.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    public void loadUrl(String str) {
        m46858d();
        this.mWebView.loadUrl(str);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        IWebView iWebView = this.mWebView;
        if (iWebView == null || this.f38829b == null) {
            return;
        }
        AbstractC13114a.m46962a(iWebView);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            return iWebView.onCreateInputConnection(editorInfo);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        AbstractC13114a abstractC13114a;
        super.onDetachedFromWindow();
        IWebView iWebView = this.mWebView;
        if (iWebView == null || (abstractC13114a = this.f38829b) == null) {
            return;
        }
        abstractC13114a.mo46965b(iWebView);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent == null || (motionEvent.getSource() & 8194) != 8194) {
            return zOnInterceptTouchEvent;
        }
        return false;
    }

    public void onPause() {
        m46858d();
        this.mWebView.onPause();
    }

    public void onResume() {
        m46858d();
        this.mWebView.onResume();
    }

    @Override // android.view.View
    public final void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        AbstractC13114a abstractC13114a;
        super.onSizeChanged(i11, i12, i13, i14);
        if (this.mWebView == null || (abstractC13114a = this.f38829b) == null) {
            return;
        }
        abstractC13114a.mo46963a(i11, i12);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i11) {
        AbstractC13114a abstractC13114a;
        super.onWindowVisibilityChanged(i11);
        IWebView iWebView = this.mWebView;
        if (iWebView == null || (abstractC13114a = this.f38829b) == null) {
            return;
        }
        abstractC13114a.mo46964a(iWebView, i11);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        return super.overScrollBy(i11, i12, i13, i14, i15, i16, i17, i18, z11);
    }

    public boolean pageDown(boolean z11) {
        m46858d();
        return this.mWebView.pageDown(z11);
    }

    public boolean pageUp(boolean z11) {
        m46858d();
        return this.mWebView.pageUp(z11);
    }

    public void pauseTimers() {
        m46858d();
        this.mWebView.pauseTimers();
    }

    public void postUrl(String str, byte[] bArr) {
        m46858d();
        this.mWebView.postUrl(str, bArr);
    }

    public void postVisualStateCallback(long j11, AbstractC13079b abstractC13079b) {
        this.mWebView.postVisualStateCallback(j11, abstractC13079b);
    }

    public void postWebMessage(WebMessage webMessage, Uri uri) {
        m46858d();
        this.mWebView.postWebMessageInner(webMessage, uri);
    }

    public void reload() {
        m46858d();
        this.mWebView.reload();
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        m46860f();
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        m46860f();
        super.removeAllViewsInLayout();
    }

    public void removeJavascriptInterface(String str) {
        m46858d();
        try {
            this.mWebView.removeJavascriptInterface(str);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        m46860f();
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i11) {
        m46860f();
        super.removeViewAt(i11);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        m46860f();
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i11, int i12) {
        m46860f();
        super.removeViews(i11, i12);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i11, int i12) {
        m46860f();
        super.removeViewsInLayout(i11, i12);
    }

    public void requestFocusNodeHref(Message message) {
        m46858d();
        this.mWebView.requestFocusNodeHref(message);
    }

    public void requestImageRef(Message message) {
        m46858d();
        this.mWebView.requestImageRef(message);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        m46858d();
        return this.mWebView.restoreStateInner(bundle);
    }

    public void resumeTimers() {
        m46858d();
        this.mWebView.resumeTimers();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        m46858d();
        return this.mWebView.saveStateInner(bundle);
    }

    public void saveWebArchive(String str) {
        m46858d();
        this.mWebView.saveWebArchive(str);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        super.setBackgroundColor(i11);
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setBackgroundColor(i11);
        }
    }

    public void setDownloadListener(DownloadListener downloadListener) {
        m46858d();
        this.mWebView.setDownloadListener(downloadListener);
    }

    public void setFindListener(FindListener findListener) {
        m46858d();
        this.mWebView.setFindListener(findListener);
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean z11) {
        m46858d();
        this.mWebView.setHorizontalScrollBarEnabled(z11);
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        m46858d();
        this.mWebView.setHttpAuthUsernamePassword(str, str2, str3, str4);
    }

    public void setInitialScale(int i11) {
        m46858d();
        this.mWebView.setInitialScale(i11);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (getCoreView() == null || layoutParams.height >= 0) {
            return;
        }
        getCoreView().setLayoutParams(new FrameLayout.LayoutParams(layoutParams));
    }

    public void setNetworkAvailable(boolean z11) {
        m46858d();
        this.mWebView.setNetworkAvailable(z11);
    }

    @Override // android.view.View
    public void setOnKeyListener(View.OnKeyListener onKeyListener) {
        m46858d();
        if (onKeyListener != null) {
            this.mWebView.setOnKeyListener(new ViewOnKeyListenerC13107d(this, onKeyListener));
        } else {
            this.mWebView.setOnKeyListener(null);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        m46858d();
        if (onLongClickListener != null) {
            this.mWebView.setOnLongClickListener(new ViewOnLongClickListenerC13081b(this, onLongClickListener));
        } else {
            this.mWebView.setOnLongClickListener(null);
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        m46858d();
        if (onTouchListener != null) {
            this.mWebView.setOnTouchListener(new ViewOnTouchListenerC13103c(this, onTouchListener));
        } else {
            this.mWebView.setOnTouchListener(null);
        }
    }

    @Override // android.view.View
    public final void setOverScrollMode(int i11) {
        if (this.mWebView == null || getCoreType() == 1) {
            return;
        }
        this.mWebView.setOverScrollMode(i11);
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i11) {
        IWebView iWebView = this.mWebView;
        if (iWebView != null) {
            iWebView.setScrollBarStyle(i11);
        }
        super.setScrollBarStyle(i11);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean z11) {
        m46858d();
        this.mWebView.setVerticalScrollBarEnabled(z11);
    }

    public void setVerticalScrollbarOverlay(boolean z11) {
        m46858d();
        this.mWebView.setVerticalScrollbarOverlay(z11);
    }

    @Override // android.view.View
    public final void setVisibility(int i11) {
        super.setVisibility(i11);
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        m46858d();
        this.mWebView.setWebChromeClient(webChromeClient);
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        m46858d();
        this.mWebView.setWebViewClient(webViewClient);
    }

    public void stopLoading() {
        m46858d();
        this.mWebView.stopLoading();
    }

    public void zoomBy(float f11) {
        m46858d();
        double d11 = f11;
        if (d11 < 0.01d) {
            throw new IllegalArgumentException("zoomFactor must be greater than 0.01.");
        }
        if (d11 > 100.0d) {
            throw new IllegalArgumentException("zoomFactor must be less than 100.");
        }
        if (getCoreType() != 2) {
            ((InvokeObject) this.mWebView).invoke(7, new Object[]{Float.valueOf(f11)});
            return;
        }
        try {
            ReflectionUtil.invoke(getCoreView(), "zoomBy", new Class[]{Float.TYPE}, new Object[]{Float.valueOf(f11)});
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public boolean zoomIn() {
        m46858d();
        return this.mWebView.zoomIn();
    }

    public boolean zoomOut() {
        m46858d();
        return this.mWebView.zoomOut();
    }

    public WebView(Context context, boolean z11) throws RuntimeException {
        this(context, null, R.attr.webViewStyle, z11, (byte) 0);
    }

    /* renamed from: a */
    public static /* synthetic */ void m46855a(WebView webView, Context context) {
        IWebView iWebView = webView.mWebView;
        if (iWebView == null || iWebView.getUCExtension() == null) {
            return;
        }
        webView.mWebView.getUCExtension().invoke(25, new Object[]{context});
    }

    public WebView(Context context, AttributeSet attributeSet) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, false, (byte) 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        m46860f();
        super.addView(view, i11);
    }

    public void loadUrl(String str, Map<String, String> map) {
        m46858d();
        this.mWebView.loadUrl(str, map);
    }

    public void saveWebArchive(String str, boolean z11, ValueCallback<String> valueCallback) {
        m46858d();
        this.mWebView.saveWebArchive(str, z11, valueCallback);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z11) throws RuntimeException {
        this(context, attributeSet, R.attr.webViewStyle, z11, (byte) 0);
    }

    public WebView(Context context, AttributeSet attributeSet, int i11) throws RuntimeException {
        this(context, attributeSet, i11, false, (byte) 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        m46860f();
        super.addView(view, i11, layoutParams);
    }

    public WebView(Context context, AttributeSet attributeSet, boolean z11, int i11) throws RuntimeException {
        this(context, attributeSet, i11, z11, (byte) 0);
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i11, boolean z11) throws RuntimeException {
        this(context, attributeSet, i11, false, (byte) 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        m46860f();
        super.addView(view);
    }

    private WebView(Context context, AttributeSet attributeSet, int i11, boolean z11, byte b11) throws RuntimeException {
        super(context, attributeSet, i11);
        this.f38828a = null;
        this.f38829b = null;
        this.f38832e = true;
        this.f38835h = new WebViewCountting();
        this.f38836i = false;
        this.f38837n = null;
        this.f38838o = false;
        if (context != null) {
            if (f38827m) {
                Log.e("ucstartup", "new export WebView start");
                C13233b.m47169a(526);
            }
            C13078a c13078a = new C13078a(context, this);
            this.f38833f = c13078a;
            int[] iArr = new int[1];
            IWebView iWebViewM46920a = SDKFactory.m46920a(c13078a, attributeSet, this, z11, iArr);
            this.mWebView = iWebViewM46920a;
            iWebViewM46920a.setOverrideObject(this);
            int i12 = iArr[0];
            this.f38834g = i12;
            int[] iArr2 = sInstanceCount;
            iArr2[i12] = iArr2[i12] + 1;
            this.f38829b = SDKFactory.m46918a(i12, this.f38833f.getApplicationContext());
            WebSettings settingsInner = this.mWebView.getSettingsInner();
            this.f38828a = settingsInner;
            settingsInner.setMixedContentMode(0);
            if (attributeSet == null) {
                addView(this.mWebView.getView(), new FrameLayout.LayoutParams(-1, -1));
            } else if (SDKFactory.m46952l()) {
                addView(this.mWebView.getView());
            } else {
                addView(this.mWebView.getView(), generateLayoutParams(attributeSet));
            }
            this.f38830c = new CommonExtension(this.mWebView);
            this.f38831d = SDKFactory.m46917a(context, this.mWebView, this.f38834g);
            if (!SDKFactory.f38982f) {
                setWillNotDraw(false);
            }
            if (this.f38834g == 3) {
                IWebView iWebView = this.mWebView;
                if (iWebView instanceof InvokeObject) {
                    ((InvokeObject) iWebView).invoke(9, null);
                }
            }
            if (f38827m) {
                f38827m = false;
                C13233b.m47169a(527);
                Log.e("ucstartup", "new export WebView finish");
            }
            f38824j.incrementAndGet();
            if (this.f38834g == 3) {
                f38826l.incrementAndGet();
            } else {
                f38825k.incrementAndGet();
            }
            m46859e();
            return;
        }
        throw new IllegalArgumentException("Invalid context argument");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, int i12) {
        m46860f();
        super.addView(view, i11, i12);
    }
}
