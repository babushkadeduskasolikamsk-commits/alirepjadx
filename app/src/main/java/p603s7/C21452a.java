package p603s7;

import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* renamed from: s7.a */
/* loaded from: classes3.dex */
public class C21452a extends WebChromeClient {

    /* renamed from: a */
    public InterfaceC21455d f63559a;

    /* renamed from: b */
    public String f63560b;

    public C21452a(InterfaceC21455d interfaceC21455d) {
        this.f63559a = interfaceC21455d;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.message();
        consoleMessage.lineNumber();
        consoleMessage.sourceId();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        InterfaceC21455d interfaceC21455d = this.f63559a;
        if (interfaceC21455d != null) {
            return interfaceC21455d.mo30608b(webView, str, str2, jsResult, this.f63560b);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        InterfaceC21455d interfaceC21455d = this.f63559a;
        if (interfaceC21455d != null) {
            return interfaceC21455d.mo30607a(webView, str, str2, str3, jsPromptResult, this.f63560b);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i11) {
        InterfaceC21455d interfaceC21455d = this.f63559a;
        if (interfaceC21455d != null) {
            interfaceC21455d.mo30609c(webView, i11, this.f63560b);
        }
        super.onProgressChanged(webView, i11);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        InterfaceC21455d interfaceC21455d = this.f63559a;
        if (interfaceC21455d != null) {
            interfaceC21455d.mo30610d(webView, str, this.f63560b);
        }
    }
}
