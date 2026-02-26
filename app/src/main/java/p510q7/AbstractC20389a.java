package p510q7;

import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8194m;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.p125uc.webview.export.WebViewClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;

/* renamed from: q7.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20389a {
    /* renamed from: a */
    public static void m65283a(WebView webView, HashMap map) {
        WebSettings settings = webView.getSettings();
        String str = (String) map.get("useragent");
        if (AbstractC8194m.m30886g(str)) {
            settings.setUserAgentString(str);
        }
        if (AbstractC8194m.m30886g((String) map.get("javascript"))) {
            settings.setJavaScriptEnabled(true);
        }
        String str2 = (String) map.get("domstorage");
        if (AbstractC8194m.m30886g(str2) && str2.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setDomStorageEnabled(true);
        }
        String str3 = (String) map.get("cachemode");
        if (AbstractC8194m.m30886g(str3)) {
            if (str3.equalsIgnoreCase(AccsClientConfig.DEFAULT_CONFIGTAG)) {
                settings.setCacheMode(-1);
            } else if (str3.equalsIgnoreCase(Constants.NORMAL)) {
                settings.setCacheMode(0);
            } else if (str3.equalsIgnoreCase("nocacheelsenetwork")) {
                settings.setCacheMode(1);
            } else if (str3.equalsIgnoreCase("nocache")) {
                settings.setCacheMode(2);
            } else if (str3.equalsIgnoreCase("cacheonly")) {
                settings.setCacheMode(3);
            }
        }
        String str4 = (String) map.get("supportzoom");
        if (AbstractC8194m.m30886g(str4) && str4.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setSupportZoom(true);
        }
        String str5 = (String) map.get("usewideviewport");
        if (AbstractC8194m.m30886g(str5) && str5.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setUseWideViewPort(true);
        }
        String str6 = (String) map.get("overviewmode");
        if (AbstractC8194m.m30886g(str6) && str6.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setLoadWithOverviewMode(true);
        }
        String str7 = (String) map.get("appcache");
        if (AbstractC8194m.m30886g(str7)) {
            if (str7.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
                settings.setAppCacheEnabled(true);
            } else if (str7.equalsIgnoreCase("false")) {
                settings.setAppCacheEnabled(false);
            }
        }
        String str8 = (String) map.get("appcachepath");
        if (AbstractC8194m.m30886g(str8)) {
            settings.setAppCachePath(str8);
        }
    }

    /* renamed from: b */
    public static void m65284b(WebView webView, WebChromeClient webChromeClient) {
        if (webView == null || webChromeClient == null) {
            return;
        }
        webView.setWebChromeClient(webChromeClient);
    }

    /* renamed from: c */
    public static void m65285c(WebView webView, WebViewClient webViewClient) {
        if (webView == null || webViewClient == null) {
            return;
        }
        webView.setWebViewClient(webViewClient);
    }
}
