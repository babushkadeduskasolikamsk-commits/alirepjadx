package com.twitter.sdk.android.core.identity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.twitter.sdk.android.core.AbstractC13014a;
import com.twitter.sdk.android.core.C13049n;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.TwitterAuthToken;
import com.twitter.sdk.android.core.TwitterException;
import com.twitter.sdk.android.core.identity.C13030f;
import com.twitter.sdk.android.core.internal.oauth.OAuth1aService;
import com.twitter.sdk.android.core.internal.oauth.OAuthResponse;

/* renamed from: com.twitter.sdk.android.core.identity.c */
/* loaded from: classes5.dex */
public class C13027c implements C13030f.a {

    /* renamed from: a */
    public final c f38625a;

    /* renamed from: b */
    public TwitterAuthToken f38626b;

    /* renamed from: c */
    public final ProgressBar f38627c;

    /* renamed from: d */
    public final WebView f38628d;

    /* renamed from: e */
    public final TwitterAuthConfig f38629e;

    /* renamed from: f */
    public final OAuth1aService f38630f;

    /* renamed from: com.twitter.sdk.android.core.identity.c$a */
    public class a extends AbstractC13014a {
        public a() {
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to get request token", twitterException);
            C13027c.this.m46711i(1, new TwitterAuthException("Failed to get request token"));
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            C13027c c13027c = C13027c.this;
            c13027c.f38626b = ((OAuthResponse) c13049n.f38688a).f38652a;
            String strM46736h = c13027c.f38630f.m46736h(C13027c.this.f38626b);
            C13051p.m46776g().mo46667d("Twitter", "Redirecting user to web view to complete authorization flow");
            C13027c c13027c2 = C13027c.this;
            c13027c2.m46716n(c13027c2.f38628d, new C13030f(C13027c.this.f38630f.m46734f(C13027c.this.f38629e), C13027c.this), strM46736h, new C13029e());
        }
    }

    /* renamed from: com.twitter.sdk.android.core.identity.c$b */
    public class b extends AbstractC13014a {
        public b() {
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: c */
        public void mo18894c(TwitterException twitterException) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to get access token", twitterException);
            C13027c.this.m46711i(1, new TwitterAuthException("Failed to get access token"));
        }

        @Override // com.twitter.sdk.android.core.AbstractC13014a
        /* renamed from: d */
        public void mo18895d(C13049n c13049n) {
            Intent intent = new Intent();
            OAuthResponse oAuthResponse = (OAuthResponse) c13049n.f38688a;
            intent.putExtra("screen_name", oAuthResponse.f38653b);
            intent.putExtra(InsAccessToken.USER_ID, oAuthResponse.f38654c);
            intent.putExtra("tk", oAuthResponse.f38652a.token);
            intent.putExtra("ts", oAuthResponse.f38652a.secret);
            C13027c.this.f38625a.mo46690a(-1, intent);
        }
    }

    /* renamed from: com.twitter.sdk.android.core.identity.c$c */
    public interface c {
        /* renamed from: a */
        void mo46690a(int i11, Intent intent);
    }

    public C13027c(ProgressBar progressBar, WebView webView, TwitterAuthConfig twitterAuthConfig, OAuth1aService oAuth1aService, c cVar) {
        this.f38627c = progressBar;
        this.f38628d = webView;
        this.f38629e = twitterAuthConfig;
        this.f38630f = oAuth1aService;
        this.f38625a = cVar;
    }

    @Override // com.twitter.sdk.android.core.identity.C13030f.a
    /* renamed from: a */
    public void mo46706a(WebView webView, String str) {
        m46709g();
        webView.setVisibility(0);
    }

    @Override // com.twitter.sdk.android.core.identity.C13030f.a
    /* renamed from: b */
    public void mo46707b(WebViewException webViewException) {
        m46712j(webViewException);
        m46710h();
    }

    @Override // com.twitter.sdk.android.core.identity.C13030f.a
    /* renamed from: c */
    public void mo46708c(Bundle bundle) {
        m46713k(bundle);
        m46710h();
    }

    /* renamed from: g */
    public final void m46709g() {
        this.f38627c.setVisibility(8);
    }

    /* renamed from: h */
    public final void m46710h() {
        this.f38628d.stopLoading();
        m46709g();
    }

    /* renamed from: i */
    public void m46711i(int i11, TwitterAuthException twitterAuthException) {
        Intent intent = new Intent();
        intent.putExtra("auth_error", twitterAuthException);
        this.f38625a.mo46690a(i11, intent);
    }

    /* renamed from: j */
    public final void m46712j(WebViewException webViewException) {
        C13051p.m46776g().mo46669e("Twitter", "OAuth web view completed with an error", webViewException);
        m46711i(1, new TwitterAuthException("OAuth web view completed with an error"));
    }

    /* renamed from: k */
    public final void m46713k(Bundle bundle) {
        String string;
        C13051p.m46776g().mo46667d("Twitter", "OAuth web view completed successfully");
        if (bundle != null && (string = bundle.getString("oauth_verifier")) != null) {
            C13051p.m46776g().mo46667d("Twitter", "Converting the request token to an access token.");
            this.f38630f.m46739l(m46714l(), this.f38626b, string);
            return;
        }
        C13051p.m46776g().mo46669e("Twitter", "Failed to get authorization, bundle incomplete " + bundle, null);
        m46711i(1, new TwitterAuthException("Failed to get authorization, bundle incomplete"));
    }

    /* renamed from: l */
    public AbstractC13014a m46714l() {
        return new b();
    }

    /* renamed from: m */
    public AbstractC13014a m46715m() {
        return new a();
    }

    /* renamed from: n */
    public void m46716n(WebView webView, WebViewClient webViewClient, String str, WebChromeClient webChromeClient) {
        WebSettings settings = webView.getSettings();
        settings.setAllowFileAccess(false);
        settings.setJavaScriptEnabled(false);
        settings.setSaveFormData(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setWebViewClient(webViewClient);
        webView.loadUrl(str);
        webView.setVisibility(4);
        webView.setWebChromeClient(webChromeClient);
    }

    /* renamed from: o */
    public void m46717o() {
        C13051p.m46776g().mo46667d("Twitter", "Obtaining request token to start the sign in flow");
        this.f38630f.m46740m(m46715m());
    }
}
