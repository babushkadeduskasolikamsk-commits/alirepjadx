package com.p130vk.api.sdk.p131ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.google.firebase.messaging.Constants;
import com.p125uc.webview.export.extension.UCCore;
import com.p130vk.api.sdk.AbstractC13304a;
import com.p130vk.api.sdk.AbstractC13305b;
import com.p130vk.api.sdk.C13292VK;
import com.p130vk.api.sdk.InterfaceC13329k;
import com.p130vk.api.sdk.utils.C13373j;
import com.p130vk.api.sdk.utils.VKUtils;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import d60.C13975e;
import e60.AbstractC14172a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(m57990d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 (2\u00020\u0001:\u0002\u001a\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, m57991d2 = {"Lcom/vk/api/sdk/ui/VKWebViewAuthActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "", "k", "()Ljava/util/Map;", "onDestroy", "i", "m", "", "n", "()Z", "p", "o", "Landroid/net/Uri;", "uri", "l", "(Landroid/net/Uri;)V", "Landroid/webkit/WebView;", "a", "Landroid/webkit/WebView;", "webView", "Landroid/widget/ProgressBar;", "b", "Landroid/widget/ProgressBar;", UCCore.EVENT_PROGRESS, "Ld60/e;", "c", "Ld60/e;", "params", "j", "()Ljava/lang/String;", "redirectUrl", "d", "core_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public class VKWebViewAuthActivity extends Activity {

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static InterfaceC13329k.b f39782e;

    /* renamed from: a, reason: from kotlin metadata */
    public WebView webView;

    /* renamed from: b, reason: from kotlin metadata */
    public ProgressBar progress;

    /* renamed from: c, reason: from kotlin metadata */
    public C13975e params;

    /* renamed from: com.vk.api.sdk.ui.VKWebViewAuthActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Intent m47737a(Context ctx, C13975e params) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(params, "params");
            Intent intentPutExtra = new Intent(ctx, (Class<?>) VKWebViewAuthActivity.class).putExtra("vk_auth_params", params.m49500d());
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(ctx, VKWebViewAut…ARAMS, params.toBundle())");
            return intentPutExtra;
        }

        /* renamed from: b */
        public final InterfaceC13329k.b m47738b() {
            return VKWebViewAuthActivity.f39782e;
        }

        /* renamed from: c */
        public final void m47739c(InterfaceC13329k.b bVar) {
            VKWebViewAuthActivity.f39782e = bVar;
        }

        /* renamed from: d */
        public final void m47740d(Activity activity, C13975e params, int i11) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(params, "params");
            activity.startActivityForResult(m47737a(activity, params), i11);
        }

        /* renamed from: e */
        public final void m47741e(Context context, String validationUrl) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(validationUrl, "validationUrl");
            Intent intentPutExtra = new Intent(context, (Class<?>) VKWebViewAuthActivity.class).putExtra("vk_validation_url", validationUrl);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(context, VKWebVie…ATION_URL, validationUrl)");
            if (AbstractC14172a.m50126b(context) == null) {
                intentPutExtra.addFlags(268435456);
            }
            context.startActivity(intentPutExtra);
        }

        public Companion() {
        }
    }

    /* renamed from: com.vk.api.sdk.ui.VKWebViewAuthActivity$b */
    public final class C13360b extends WebViewClient {

        /* renamed from: a */
        public boolean f39786a;

        /* renamed from: b */
        public final /* synthetic */ VKWebViewAuthActivity f39787b;

        public C13360b(VKWebViewAuthActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this.f39787b = this$0;
        }

        /* renamed from: a */
        public final boolean m47742a(String str) {
            int i11 = 0;
            if (str == null) {
                return false;
            }
            if (this.f39787b.m47734n()) {
                Uri uri = Uri.parse(StringsKt.replace$default(str, "#", WVUtils.URL_DATA_CHAR, false, 4, (Object) null));
                if (uri.getQueryParameter("success") != null) {
                    VKWebViewAuthActivity vKWebViewAuthActivity = this.f39787b;
                    Intrinsics.checkNotNullExpressionValue(uri, "uri");
                    vKWebViewAuthActivity.m47732l(uri);
                } else if (uri.getQueryParameter("cancel") != null) {
                    this.f39787b.m47735o();
                }
                return false;
            }
            String strM47730j = this.f39787b.m47730j();
            if (strM47730j != null && !StringsKt.startsWith$default(str, strM47730j, false, 2, (Object) null)) {
                return false;
            }
            Intent intent = new Intent("com.vk.auth-token");
            String strSubstring = str.substring(StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null) + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            intent.putExtra("extra-token-data", strSubstring);
            Map mapM47760d = VKUtils.m47760d(strSubstring);
            if (mapM47760d == null || (!mapM47760d.containsKey("error") && !mapM47760d.containsKey("cancel"))) {
                i11 = -1;
            }
            this.f39787b.setResult(i11, intent);
            this.f39787b.m47735o();
            return true;
        }

        /* renamed from: b */
        public final void m47743b(int i11) {
            this.f39786a = true;
            Intent intent = new Intent();
            intent.putExtra("vw_login_error", i11);
            this.f39787b.setResult(0, intent);
            this.f39787b.finish();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (this.f39786a) {
                return;
            }
            this.f39787b.m47736p();
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            m47742a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError webResourceError) {
            int errorCode;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(request, "request");
            super.onReceivedError(view, request, webResourceError);
            String string = request.getUrl().toString();
            Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
            if (Build.VERSION.SDK_INT < 23 || webResourceError == null) {
                errorCode = -1;
            } else {
                webResourceError.getDescription().toString();
                errorCode = webResourceError.getErrorCode();
            }
            WebView webView = this.f39787b.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            if (Intrinsics.areEqual(webView.getUrl(), string)) {
                m47743b(errorCode);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return m47742a(String.valueOf(webResourceRequest == null ? null : webResourceRequest.getUrl()));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return m47742a(str);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            WebView webView2 = this.f39787b.webView;
            if (webView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView2 = null;
            }
            if (Intrinsics.areEqual(webView2.getUrl(), str2)) {
                m47743b(i11);
            }
        }
    }

    /* renamed from: i */
    public final void m47729i() {
        WebView webView = this.webView;
        WebView webView2 = null;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.setWebViewClient(new C13360b(this));
        webView.setVerticalScrollBarEnabled(false);
        webView.setVisibility(4);
        webView.setOverScrollMode(2);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView2 = webView3;
        }
        webView2.getSettings().setJavaScriptEnabled(true);
    }

    /* renamed from: j */
    public final String m47730j() {
        if (m47734n()) {
            return getIntent().getStringExtra("vk_validation_url");
        }
        C13975e c13975e = this.params;
        if (c13975e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            c13975e = null;
        }
        return c13975e.m49498b();
    }

    /* renamed from: k */
    public Map m47731k() {
        C13975e c13975e = this.params;
        C13975e c13975e2 = null;
        if (c13975e == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            c13975e = null;
        }
        Pair pairM57998to = TuplesKt.m57998to("client_id", String.valueOf(c13975e.m49497a()));
        C13975e c13975e3 = this.params;
        if (c13975e3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
            c13975e3 = null;
        }
        Pair pairM57998to2 = TuplesKt.m57998to("scope", c13975e3.m49499c());
        C13975e c13975e4 = this.params;
        if (c13975e4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("params");
        } else {
            c13975e2 = c13975e4;
        }
        return MapsKt.mapOf(pairM57998to, pairM57998to2, TuplesKt.m57998to("redirect_uri", c13975e2.m49498b()), TuplesKt.m57998to("response_type", "token"), TuplesKt.m57998to(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "mobile"), TuplesKt.m57998to(MtopJSBridge.MtopJSParam.f38572V, C13292VK.m47452m()), TuplesKt.m57998to("revoke", "1"));
    }

    /* renamed from: l */
    public final void m47732l(Uri uri) {
        InterfaceC13329k.b bVarM47566a;
        if (uri.getQueryParameter(InsAccessToken.ACCESS_TOKEN) != null) {
            String queryParameter = uri.getQueryParameter(InsAccessToken.ACCESS_TOKEN);
            String queryParameter2 = uri.getQueryParameter("secret");
            String queryParameter3 = uri.getQueryParameter(InsAccessToken.USER_ID);
            bVarM47566a = new InterfaceC13329k.b(queryParameter2, queryParameter, queryParameter3 == null ? null : Integer.valueOf(Integer.parseInt(queryParameter3)));
        } else {
            bVarM47566a = InterfaceC13329k.b.f39683e.m47566a();
        }
        f39782e = bVarM47566a;
        m47735o();
    }

    /* renamed from: m */
    public final void m47733m() {
        String string;
        try {
            if (m47734n()) {
                string = getIntent().getStringExtra("vk_validation_url");
                if (string == null) {
                    throw new IllegalStateException("There is no vk_validation_url key inside");
                }
            } else {
                Uri.Builder builderBuildUpon = Uri.parse("https://oauth.vk.com/authorize").buildUpon();
                for (Map.Entry entry : m47731k().entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
                }
                string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "{\n                val ur….toString()\n            }");
            }
            WebView webView = this.webView;
            if (webView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webView");
                webView = null;
            }
            webView.loadUrl(string);
        } catch (Exception e11) {
            e11.printStackTrace();
            setResult(0);
            finish();
        }
    }

    /* renamed from: n */
    public final boolean m47734n() {
        return getIntent().getStringExtra("vk_validation_url") != null;
    }

    /* renamed from: o */
    public final void m47735o() {
        C13373j.f39822a.m47794b();
        finish();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC13305b.f39637a);
        View viewFindViewById = findViewById(AbstractC13304a.f39636b);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(R.id.webView)");
        this.webView = (WebView) viewFindViewById;
        View viewFindViewById2 = findViewById(AbstractC13304a.f39635a);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(R.id.progress)");
        this.progress = (ProgressBar) viewFindViewById2;
        C13975e c13975eM49502a = C13975e.f41465d.m49502a(getIntent().getBundleExtra("vk_auth_params"));
        if (c13975eM49502a != null) {
            this.params = c13975eM49502a;
        } else if (!m47734n()) {
            finish();
        }
        m47729i();
        m47733m();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        WebView webView = this.webView;
        if (webView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
            webView = null;
        }
        webView.destroy();
        C13373j.f39822a.m47794b();
        super.onDestroy();
    }

    /* renamed from: p */
    public final void m47736p() {
        ProgressBar progressBar = this.progress;
        WebView webView = null;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(UCCore.EVENT_PROGRESS);
            progressBar = null;
        }
        progressBar.setVisibility(8);
        WebView webView2 = this.webView;
        if (webView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webView");
        } else {
            webView = webView2;
        }
        webView.setVisibility(0);
    }
}
