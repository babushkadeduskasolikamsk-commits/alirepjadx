package jh0;

import android.content.Context;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* renamed from: jh0.d */
/* loaded from: classes6.dex */
public abstract class AbstractC17515d extends WebViewClient {

    /* renamed from: a */
    public final Context f50610a;

    /* renamed from: b */
    public boolean f50611b = true;

    public AbstractC17515d(Context context) {
        this.f50610a = context;
    }

    /* renamed from: a */
    public String m57237a(int i11) {
        String strM57239c = i11 != -11 ? i11 != -8 ? i11 != -6 ? i11 != -2 ? null : m57239c(AbstractC17518g.f50622f) : m57239c(AbstractC17518g.f50620d) : m57239c(AbstractC17518g.f50628l) : m57239c(AbstractC17518g.f50621e);
        return strM57239c != null ? strM57239c : m57239c(AbstractC17518g.f50629m);
    }

    /* renamed from: b */
    public String m57238b(SslError sslError) {
        int primaryError = sslError.getPrimaryError();
        String strM57239c = primaryError != 0 ? primaryError != 1 ? primaryError != 2 ? primaryError != 3 ? null : m57239c(AbstractC17518g.f50627k) : m57239c(AbstractC17518g.f50625i) : m57239c(AbstractC17518g.f50624h) : m57239c(AbstractC17518g.f50626j);
        if (strM57239c == null && primaryError == 4) {
            strM57239c = m57239c(AbstractC17518g.f50623g);
        }
        return strM57239c != null ? strM57239c : m57239c(AbstractC17518g.f50629m);
    }

    /* renamed from: c */
    public final String m57239c(int i11) {
        return this.f50610a.getString(i11);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        if (this.f50611b) {
            webView.setVisibility(0);
        } else {
            webView.setVisibility(4);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        this.f50611b = false;
        super.onReceivedError(webView, i11, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        this.f50611b = false;
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        this.f50611b = true;
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
