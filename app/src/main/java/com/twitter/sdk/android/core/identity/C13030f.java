package com.twitter.sdk.android.core.identity;

import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import b60.AbstractC3309f;
import java.net.URI;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: com.twitter.sdk.android.core.identity.f */
/* loaded from: classes5.dex */
public class C13030f extends WebViewClient {

    /* renamed from: a */
    public final String f38633a;

    /* renamed from: b */
    public final a f38634b;

    /* renamed from: com.twitter.sdk.android.core.identity.f$a */
    public interface a {
        /* renamed from: a */
        void mo46706a(WebView webView, String str);

        /* renamed from: b */
        void mo46707b(WebViewException webViewException);

        /* renamed from: c */
        void mo46708c(Bundle bundle);
    }

    public C13030f(String str, a aVar) {
        this.f38633a = str;
        this.f38634b = aVar;
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        this.f38634b.mo46706a(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i11, String str, String str2) {
        super.onReceivedError(webView, i11, str, str2);
        this.f38634b.mo46707b(new WebViewException(i11, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        this.f38634b.mo46707b(new WebViewException(sslError.getPrimaryError(), null, null));
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.startsWith(this.f38633a)) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        TreeMap treeMapM14982b = AbstractC3309f.m14982b(URI.create(str), false);
        Bundle bundle = new Bundle(treeMapM14982b.size());
        for (Map.Entry entry : treeMapM14982b.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        this.f38634b.mo46708c(bundle);
        return true;
    }
}
