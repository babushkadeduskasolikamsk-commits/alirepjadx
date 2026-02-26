package p603s7;

import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import p317j0.C17376i;

/* renamed from: s7.f */
/* loaded from: classes3.dex */
public class C21457f extends C17376i {

    /* renamed from: d */
    public InterfaceC21455d f63563d;

    /* renamed from: e */
    public String f63564e;

    public C21457f(InterfaceC21455d interfaceC21455d) {
        this.f63563d = interfaceC21455d;
    }

    @Override // p317j0.C17376i, android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        InterfaceC21455d interfaceC21455d = this.f63563d;
        if (interfaceC21455d != null) {
            return interfaceC21455d.mo30608b(webView, str, str2, jsResult, this.f63564e);
        }
        return false;
    }

    @Override // p317j0.C17376i, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        InterfaceC21455d interfaceC21455d = this.f63563d;
        if (interfaceC21455d == null) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        if (interfaceC21455d.mo30607a(webView, str, str2, str3, jsPromptResult, this.f63564e)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // p317j0.C17376i, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i11) {
        InterfaceC21455d interfaceC21455d = this.f63563d;
        if (interfaceC21455d != null) {
            interfaceC21455d.mo30609c(webView, i11, this.f63564e);
        }
        super.onProgressChanged(webView, i11);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        InterfaceC21455d interfaceC21455d = this.f63563d;
        if (interfaceC21455d != null) {
            interfaceC21455d.mo30610d(webView, str, this.f63564e);
        }
    }
}
