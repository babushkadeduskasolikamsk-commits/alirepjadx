package p603s7;

import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.AccsClientConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;

/* renamed from: s7.c */
/* loaded from: classes3.dex */
public abstract class AbstractC21454c {
    /* renamed from: a */
    public static void m68880a(WebView webView, HashMap map) {
        WebSettings settings = webView.getSettings();
        String str = (String) map.get("useragent");
        if (AbstractC8194m.m30886g(str)) {
            settings.setUserAgentString(str);
        }
        if (AbstractC8194m.m30886g((String) map.get("javascript"))) {
            settings.setJavaScriptEnabled(true);
        }
        String str2 = (String) map.get("zoomdensity");
        if (AbstractC8194m.m30886g(str2)) {
            if (str2.equalsIgnoreCase("far")) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.FAR);
            } else if (str2.equalsIgnoreCase("medium")) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
            } else if (str2.equalsIgnoreCase("close")) {
                settings.setDefaultZoom(WebSettings.ZoomDensity.CLOSE);
            }
        }
        String str3 = (String) map.get("domstorage");
        if (AbstractC8194m.m30886g(str3) && str3.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setDomStorageEnabled(true);
        }
        String str4 = (String) map.get("cachemode");
        if (AbstractC8194m.m30886g(str4)) {
            if (str4.equalsIgnoreCase(AccsClientConfig.DEFAULT_CONFIGTAG)) {
                settings.setCacheMode(-1);
            } else if (str4.equalsIgnoreCase(Constants.NORMAL)) {
                settings.setCacheMode(0);
            } else if (str4.equalsIgnoreCase("nocacheelsenetwork")) {
                settings.setCacheMode(1);
            } else if (str4.equalsIgnoreCase("nocache")) {
                settings.setCacheMode(2);
            } else if (str4.equalsIgnoreCase("cacheonly")) {
                settings.setCacheMode(3);
            }
        }
        String str5 = (String) map.get("supportzoom");
        if (AbstractC8194m.m30886g(str5) && str5.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setSupportZoom(true);
        }
        String str6 = (String) map.get("usewideviewport");
        if (AbstractC8194m.m30886g(str6) && str6.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setUseWideViewPort(true);
        }
        String str7 = (String) map.get("overviewmode");
        if (AbstractC8194m.m30886g(str7) && str7.equalsIgnoreCase(MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES)) {
            settings.setLoadWithOverviewMode(true);
        }
    }

    /* renamed from: b */
    public static void m68881b(WebView webView, WebChromeClient webChromeClient) {
        if (webView == null || webChromeClient == null) {
            return;
        }
        webView.setWebChromeClient(webChromeClient);
    }

    /* renamed from: c */
    public static void m68882c(WebView webView, WebViewClient webViewClient) {
        if (webView == null || webViewClient == null) {
            return;
        }
        webView.setWebViewClient(webViewClient);
    }
}
