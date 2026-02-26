package com.p125uc.webview.export.internal;

import android.content.Context;
import android.util.AttributeSet;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.internal.interfaces.IWebView;

@Interface
/* loaded from: classes5.dex */
public abstract class AbstractWebViewFactory {
    public abstract IWebView createWebView(Context context, AttributeSet attributeSet, WebView webView, boolean z11, int[] iArr);
}
