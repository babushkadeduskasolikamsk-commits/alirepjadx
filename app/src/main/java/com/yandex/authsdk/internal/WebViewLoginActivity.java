package com.yandex.authsdk.internal;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.yandex.authsdk.YandexAuthOptions;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0017¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m57991d2 = {"Lcom/yandex/authsdk/internal/WebViewLoginActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "d", "", "url", "e", "(Ljava/lang/String;)V", "Lcom/yandex/authsdk/internal/b;", "a", "Lcom/yandex/authsdk/internal/b;", "loginHandler", "Lcom/yandex/authsdk/YandexAuthOptions;", "b", "Lcom/yandex/authsdk/YandexAuthOptions;", "options", "Landroid/webkit/WebView;", "c", "Landroid/webkit/WebView;", "webView", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class WebViewLoginActivity extends Activity {

    /* renamed from: a, reason: from kotlin metadata */
    public C13389b loginHandler;

    /* renamed from: b, reason: from kotlin metadata */
    public YandexAuthOptions options;

    /* renamed from: c, reason: from kotlin metadata */
    public WebView webView;

    /* renamed from: com.yandex.authsdk.internal.WebViewLoginActivity$a */
    public final class C13386a extends WebViewClient {
        public C13386a() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            C13389b c13389b = WebViewLoginActivity.this.loginHandler;
            YandexAuthOptions yandexAuthOptions = null;
            if (c13389b == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loginHandler");
                c13389b = null;
            }
            YandexAuthOptions yandexAuthOptions2 = WebViewLoginActivity.this.options;
            if (yandexAuthOptions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
            } else {
                yandexAuthOptions = yandexAuthOptions2;
            }
            if (c13389b.m47832b(yandexAuthOptions, url)) {
                WebViewLoginActivity.this.m47820e(url);
            } else {
                super.onPageStarted(view, url, bitmap);
            }
        }
    }

    /* renamed from: d */
    public final void m47819d() {
        CookieManager.getInstance().removeAllCookies(null);
        CookieManager.getInstance().flush();
    }

    /* renamed from: e */
    public final void m47820e(String url) {
        C13389b c13389b = this.loginHandler;
        if (c13389b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginHandler");
            c13389b = null;
        }
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(url)");
        setResult(-1, c13389b.m47833c(uri));
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        YandexAuthOptions yandexAuthOptions = (YandexAuthOptions) AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_OPTIONS", YandexAuthOptions.class);
        if (yandexAuthOptions == null) {
            finish();
            return;
        }
        this.options = yandexAuthOptions;
        this.loginHandler = new C13389b(new C13393f(this), new Function0<String>() { // from class: com.yandex.authsdk.internal.WebViewLoginActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                return string;
            }
        }, new C13394g());
        if (savedInstanceState == null) {
            m47819d();
        }
        WebView webView = new WebView(this);
        webView.setWebViewClient(new C13386a());
        webView.getSettings().setJavaScriptEnabled(true);
        C13389b c13389b = this.loginHandler;
        if (c13389b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginHandler");
            c13389b = null;
        }
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "intent");
        webView.loadUrl(c13389b.m47831a(intent2));
        this.webView = webView;
        setContentView(webView);
    }

    @Override // android.app.Activity
    public void onDestroy() {
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.destroy();
        super.onDestroy();
    }
}
