package p510q7;

import android.taobao.windvane.extra.p020uc.C0352m;
import com.p125uc.webview.export.JsPromptResult;
import com.p125uc.webview.export.JsResult;
import com.p125uc.webview.export.WebView;

/* renamed from: q7.d */
/* loaded from: classes3.dex */
public abstract class AbstractC20392d extends C0352m {

    /* renamed from: g */
    public InterfaceC20390b f60048g;

    /* renamed from: h */
    public String f60049h;

    public AbstractC20392d(InterfaceC20390b interfaceC20390b) {
        this.f60048g = interfaceC20390b;
    }

    @Override // android.taobao.windvane.extra.p020uc.C0352m, com.p125uc.webview.export.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        InterfaceC20390b interfaceC20390b = this.f60048g;
        if (interfaceC20390b != null) {
            return interfaceC20390b.mo64855D0(webView, str, str2, jsResult, this.f60049h);
        }
        return false;
    }

    @Override // android.taobao.windvane.extra.p020uc.C0352m, com.p125uc.webview.export.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        InterfaceC20390b interfaceC20390b = this.f60048g;
        if (interfaceC20390b == null) {
            return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
        }
        if (interfaceC20390b.mo64856D1(webView, str, str2, str3, jsPromptResult, this.f60049h)) {
            return true;
        }
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // com.p125uc.webview.export.WebChromeClient
    public void onProgressChanged(WebView webView, int i11) {
        InterfaceC20390b interfaceC20390b = this.f60048g;
        if (interfaceC20390b != null) {
            interfaceC20390b.mo29811i1(webView, i11, this.f60049h);
        }
        super.onProgressChanged(webView, i11);
    }

    @Override // android.taobao.windvane.extra.p020uc.C0352m, com.p125uc.webview.export.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        InterfaceC20390b interfaceC20390b = this.f60048g;
        if (interfaceC20390b != null) {
            interfaceC20390b.mo29794K(webView, str, this.f60049h);
        }
    }
}
