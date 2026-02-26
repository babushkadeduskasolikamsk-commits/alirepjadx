package p317j0;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import p142d0.C13871d;
import p235g0.AbstractC14671l;
import p235g0.AbstractC14672m;

/* renamed from: j0.i */
/* loaded from: classes3.dex */
public class C17376i extends WebChromeClient {

    /* renamed from: b */
    public Context f50329b;

    /* renamed from: a */
    public WebChromeClient f50328a = null;

    /* renamed from: c */
    public InterfaceC17370c f50330c = null;

    /* renamed from: j0.i$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50331a;

        static {
            int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
            f50331a = iArr;
            try {
                iArr[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f50331a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f50331a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f50331a[ConsoleMessage.MessageLevel.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f50331a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C17376i() {
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (C13871d.m49175c().m49178d(2001).f41218a) {
            return true;
        }
        String strMessage = consoleMessage.message();
        if (!TextUtils.isEmpty(strMessage) && strMessage.startsWith("hybrid://")) {
            AbstractC14671l.m51719a("WVWebChromeClient", "Call from console.log");
            if (this.f50330c != null) {
                WVJsBridge.getInstance().callMethod(this.f50330c, strMessage);
                return true;
            }
        }
        if (strMessage == null || !strMessage.startsWith("wvNativeCallback")) {
            if (AbstractC14671l.m51726h()) {
                int i11 = a.f50331a[consoleMessage.messageLevel().ordinal()];
                if (i11 == 1) {
                    AbstractC14671l.m51721c("WVWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else if (i11 == 2) {
                    AbstractC14671l.m51724f("WVWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else if (i11 != 3) {
                    AbstractC14671l.m51721c("WVWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                } else {
                    AbstractC14671l.m51741w("WVWebChromeClient", "onConsoleMessage: %s at %s: %s", consoleMessage.message(), consoleMessage.sourceId(), String.valueOf(consoleMessage.lineNumber()));
                }
            }
            WebChromeClient webChromeClient = this.f50328a;
            return webChromeClient != null ? webChromeClient.onConsoleMessage(consoleMessage) : super.onConsoleMessage(consoleMessage);
        }
        String strSubstring = strMessage.substring(strMessage.indexOf("/") + 1);
        int iIndexOf = strSubstring.indexOf("/");
        String strSubstring2 = strSubstring.substring(0, iIndexOf);
        String strSubstring3 = strSubstring.substring(iIndexOf + 1);
        ValueCallback valueCallbackM51743b = AbstractC14672m.m51743b(strSubstring2);
        if (valueCallbackM51743b != null) {
            valueCallbackM51743b.onReceiveValue(strSubstring3);
            AbstractC14672m.m51742a(strSubstring2);
        } else {
            AbstractC14671l.m51722d("WVWebChromeClient", "NativeCallback failed: " + strSubstring3);
        }
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j11, long j12, long j13, WebStorage.QuotaUpdater quotaUpdater) {
        if (j12 < 20971520) {
            quotaUpdater.updateQuota(j12);
        } else {
            quotaUpdater.updateQuota(j11);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        super.onGeolocationPermissionsShowPrompt(str, callback);
        callback.invoke(str, true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51729k("WVWebChromeClient", "onJsPrompt: %s; defaultValue: %s; url: %s", str2, str3, str);
        }
        if ((webView instanceof InterfaceC17370c) && C13871d.m49175c().m49179e(2003, (InterfaceC17370c) webView, str, str2, str3, jsPromptResult).f41218a) {
            return true;
        }
        if (str3 != null && str3.equals("wv_hybrid:")) {
            WVJsBridge.getInstance().callMethod((WVWebView) webView, str2);
            jsPromptResult.confirm("");
            return true;
        }
        WebChromeClient webChromeClient = this.f50328a;
        if (webChromeClient != null) {
            return webChromeClient.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i11) {
        super.onProgressChanged(webView, i11);
    }

    public C17376i(Context context) {
        this.f50329b = context;
    }
}
