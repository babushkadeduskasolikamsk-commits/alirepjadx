package p603s7;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: s7.b */
/* loaded from: classes3.dex */
public class C21453b extends WebViewClient {

    /* renamed from: a */
    public InterfaceC21456e f63561a;

    /* renamed from: b */
    public String f63562b;

    public C21453b(InterfaceC21456e interfaceC21456e) {
        this.f63561a = interfaceC21456e;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        InterfaceC21456e interfaceC21456e = this.f63561a;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30613c(webView, str, this.f63562b);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        InterfaceC21456e interfaceC21456e = this.f63561a;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30612b(webView, str, this.f63562b);
        }
        try {
            webView.loadUrl("javascript: var allLinks = document.getElementsByTagName('a');if (allLinks) { var i; for (i=0; i<allLinks.length; i++){ var link = allLinks[i]; var target = link.getAttribute('target');  if (target && target == '_blank'){ link.setAttribute('target','_self'); var found = link.href.indexOf('?'); if (found > 0){ link.setAttribute('href',link.href+'&aecmd=true'); } else { link.setAttribute('href',link.href+'?aecmd=true'); }}}}");
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        super.onReceivedError(webView, i11, str, str2);
        InterfaceC21456e interfaceC21456e = this.f63561a;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30611a(webView, i11, str, str2, this.f63562b);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        InterfaceC21456e interfaceC21456e = this.f63561a;
        return interfaceC21456e != null ? interfaceC21456e.mo30614d(webView, str, this.f63562b) : super.shouldOverrideUrlLoading(webView, str);
    }
}
