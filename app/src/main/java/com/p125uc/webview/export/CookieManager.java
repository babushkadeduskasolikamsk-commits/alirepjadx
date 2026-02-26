package com.p125uc.webview.export;

import android.webkit.ValueCallback;
import com.p125uc.webview.export.annotations.Api;
import com.p125uc.webview.export.internal.SDKFactory;
import com.p125uc.webview.export.internal.interfaces.ICookieManager;
import java.util.HashMap;

@Api
/* loaded from: classes5.dex */
public class CookieManager {

    /* renamed from: a */
    private static HashMap<Integer, CookieManager> f38789a;

    /* renamed from: b */
    private ICookieManager f38790b;

    private CookieManager(ICookieManager iCookieManager) {
        this.f38790b = iCookieManager;
    }

    /* renamed from: a */
    private static synchronized CookieManager m46849a(int i11) throws RuntimeException {
        CookieManager cookieManager;
        try {
            if (f38789a == null) {
                f38789a = new HashMap<>();
            }
            cookieManager = f38789a.get(Integer.valueOf(i11));
            if (cookieManager == null) {
                cookieManager = new CookieManager(SDKFactory.m46928b(i11));
                f38789a.put(Integer.valueOf(i11), cookieManager);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return cookieManager;
    }

    public static boolean allowFileSchemeCookies() {
        return getInstance().f38790b.allowFileSchemeCookiesImpl();
    }

    public static CookieManager getInstance() {
        return m46849a(SDKFactory.m46940e());
    }

    public static void setAcceptFileSchemeCookies(boolean z11) {
        getInstance().f38790b.setAcceptFileSchemeCookiesImpl(z11);
    }

    public boolean acceptCookie() {
        return this.f38790b.acceptCookie();
    }

    public boolean acceptThirdPartyCookies(WebView webView) {
        return this.f38790b.acceptThirdPartyCookies(webView);
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("doesn't implement Cloneable");
    }

    public void flush() {
        this.f38790b.flush();
    }

    public String getCookie(String str) {
        return this.f38790b.getCookie(str);
    }

    public boolean hasCookies() {
        return this.f38790b.hasCookies();
    }

    public void removeAllCookies(ValueCallback<Boolean> valueCallback) {
        this.f38790b.removeAllCookies(valueCallback);
    }

    public void removeSessionCookies(ValueCallback<Boolean> valueCallback) {
        this.f38790b.removeSessionCookies(valueCallback);
    }

    public void setAcceptCookie(boolean z11) {
        this.f38790b.setAcceptCookie(z11);
    }

    public void setAcceptThirdPartyCookies(WebView webView, boolean z11) {
        this.f38790b.setAcceptThirdPartyCookies(webView, z11);
    }

    public void setCookie(String str, String str2) {
        this.f38790b.setCookie(str, str2);
    }

    public String toString() {
        return "CookieManager@" + hashCode() + "[" + this.f38790b + "]";
    }

    public static CookieManager getInstance(WebView webView) {
        return m46849a(webView.getCurrentViewCoreType());
    }

    public void setCookie(String str, String str2, ValueCallback<Boolean> valueCallback) {
        this.f38790b.setCookie(str, str2, valueCallback);
    }
}
