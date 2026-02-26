package com.p125uc.webview.export.internal.interfaces;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.annotations.Interface;

@Interface
/* loaded from: classes5.dex */
public interface ICookieManager {
    boolean acceptCookie();

    boolean acceptThirdPartyCookies(WebView webView);

    boolean allowFileSchemeCookiesImpl();

    void flush();

    String getCookie(String str);

    boolean hasCookies();

    void removeAllCookies(ValueCallback<Boolean> valueCallback);

    void removeSessionCookies(ValueCallback<Boolean> valueCallback);

    void setAcceptCookie(boolean z11);

    void setAcceptFileSchemeCookiesImpl(boolean z11);

    void setAcceptThirdPartyCookies(WebView webView, boolean z11);

    void setCookie(String str, String str2);

    void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback);
}
