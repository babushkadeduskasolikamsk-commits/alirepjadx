package com.p125uc.webview.export.internal.interfaces;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.DownloadListener;
import com.p125uc.webview.export.WebBackForwardList;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebMessage;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.WebViewClient;
import com.p125uc.webview.export.annotations.Interface;
import java.util.Map;

@Interface
/* loaded from: classes5.dex */
public interface IWebView extends ICommonExtension {

    @Interface
    public interface IHitTestResult {
        String getExtra();

        int getType();
    }

    @Interface
    public interface IWebViewTransport {
        IWebView getWebView();

        void setWebView(IWebView iWebView);
    }

    void addJavascriptInterface(Object obj, String str);

    boolean canGoBack();

    boolean canGoBackOrForward(int i11);

    boolean canGoForward();

    @Deprecated
    Picture capturePicture();

    void clearCache(boolean z11);

    void clearClientCertPreferencesNoStatic(Runnable runnable);

    void clearFormData();

    void clearHistory();

    void clearMatches();

    void clearSslPreferences();

    WebBackForwardList copyBackForwardListInner();

    Object createWebMessageChannelInner();

    void destroy();

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    void documentHasImages(Message message);

    void evaluateJavascript(String str, ValueCallback<String> valueCallback);

    void findAllAsync(String str);

    void findNext(boolean z11);

    void flingScroll(int i11, int i12);

    SslCertificate getCertificate();

    ICommonExtension getCommonExtension();

    int getContentHeight();

    Bitmap getFavicon();

    IHitTestResult getHitTestResultInner();

    String[] getHttpAuthUsernamePassword(String str, String str2);

    String getOriginalUrl();

    IWebViewOverride getOverrideObject();

    int getProgress();

    float getScale();

    WebSettings getSettingsInner();

    String getTitle();

    IUCExtension getUCExtension();

    String getUrl();

    View getView();

    void goBack();

    void goBackOrForward(int i11);

    void goForward();

    void invokeZoomPicker();

    boolean isHorizontalScrollBarEnabled();

    boolean isVerticalScrollBarEnabled();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void loadUrl(String str, Map<String, String> map);

    void notifyForegroundChanged(boolean z11);

    InputConnection onCreateInputConnection(EditorInfo editorInfo);

    void onPause();

    void onResume();

    boolean pageDown(boolean z11);

    boolean pageUp(boolean z11);

    void pauseTimers();

    void postUrl(String str, byte[] bArr);

    void postVisualStateCallback(long j11, WebView.AbstractC13079b abstractC13079b);

    void postWebMessageInner(WebMessage webMessage, Uri uri);

    void reload();

    void removeJavascriptInterface(String str);

    void requestFocusNodeHref(Message message);

    void requestImageRef(Message message);

    WebBackForwardList restoreStateInner(Bundle bundle);

    void resumeTimers();

    WebBackForwardList saveStateInner(Bundle bundle);

    void saveWebArchive(String str);

    void saveWebArchive(String str, boolean z11, ValueCallback<String> valueCallback);

    void setBackgroundColor(int i11);

    void setDownloadListener(DownloadListener downloadListener);

    void setFindListener(WebView.FindListener findListener);

    void setHorizontalScrollBarEnabled(boolean z11);

    void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4);

    void setInitialScale(int i11);

    void setLayerType(int i11, Paint paint);

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setNetworkAvailable(boolean z11);

    void setOnKeyListener(View.OnKeyListener onKeyListener);

    void setOnLongClickListener(View.OnLongClickListener onLongClickListener);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setOverScrollMode(int i11);

    void setOverrideObject(IWebViewOverride iWebViewOverride);

    void setScrollBarStyle(int i11);

    void setVerticalScrollBarEnabled(boolean z11);

    void setVerticalScrollbarOverlay(boolean z11);

    void setWebChromeClient(WebChromeClient webChromeClient);

    void setWebViewClient(WebViewClient webViewClient);

    void stopLoading();

    void superComputeScroll();

    void superDestroy();

    boolean superDispatchTouchEvent(MotionEvent motionEvent);

    void superDraw(Canvas canvas);

    void superOnConfigurationChanged(Configuration configuration);

    void superOnScrollChanged(int i11, int i12, int i13, int i14);

    void superOnVisibilityChanged(View view, int i11);

    boolean superOverScrollBy(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11);

    void superRequestLayout();

    void superSetVisibility(int i11);

    boolean zoomIn();

    boolean zoomOut();
}
