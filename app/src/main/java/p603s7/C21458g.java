package p603s7;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.WebView;
import com.aliexpress.service.utils.AbstractC8190i;
import p317j0.C17377j;

/* renamed from: s7.g */
/* loaded from: classes3.dex */
public class C21458g extends C17377j {

    /* renamed from: f */
    public InterfaceC21456e f63565f;

    /* renamed from: g */
    public String f63566g;

    public C21458g(Context context) {
        super(context);
        this.f63565f = null;
    }

    /* renamed from: b */
    public void m68883b(InterfaceC21456e interfaceC21456e) {
        this.f63565f = interfaceC21456e;
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        AbstractC8190i.m30867e("WindVaneWebViewClient", this + " onLoadResource url: " + str, new Object[0]);
        InterfaceC21456e interfaceC21456e = this.f63565f;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30613c(webView, str, this.f63566g);
        }
    }

    @Override // p317j0.C17377j, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        AbstractC8190i.m30867e("WindVaneWebViewClient", this + " onPageFinished url: " + str, new Object[0]);
        InterfaceC21456e interfaceC21456e = this.f63565f;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30612b(webView, str, this.f63566g);
        }
    }

    @Override // p317j0.C17377j, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        AbstractC8190i.m30867e("WindVaneWebViewClient", this + " onPageStarted url: " + str, new Object[0]);
    }

    @Override // p317j0.C17377j, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        super.onReceivedError(webView, i11, str, str2);
        AbstractC8190i.m30867e("WindVaneWebViewClient", this + " onReceivedError errorCode: " + i11 + " description: " + str + " failingUrl: " + str2, new Object[0]);
        InterfaceC21456e interfaceC21456e = this.f63565f;
        if (interfaceC21456e != null) {
            interfaceC21456e.mo30611a(webView, i11, str, str2, this.f63566g);
        }
    }

    @Override // p317j0.C17377j, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        AbstractC8190i.m30867e("WindVaneWebViewClient", this + " shouldOverrideUrlLoading url: " + str, new Object[0]);
        InterfaceC21456e interfaceC21456e = this.f63565f;
        return interfaceC21456e != null ? interfaceC21456e.mo30614d(webView, str, this.f63566g) : super.shouldOverrideUrlLoading(webView, str);
    }
}
