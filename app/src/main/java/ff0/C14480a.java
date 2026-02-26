package ff0;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewDatabase;
import android.widget.ProgressBar;
import ef0.AbstractC14233c;
import ef0.AbstractC14234d;
import ef0.AbstractC14236f;
import p315j$.util.Objects;
import ru.mail.auth.sdk.C21025c;
import ru.mail.auth.sdk.C21026d;
import ru.mail.auth.sdk.MailRuAuthSdk;
import ru.mail.auth.sdk.MailRuSdkServiceActivity;
import ru.mail.auth.sdk.OAuthParams;

/* renamed from: ff0.a */
/* loaded from: classes6.dex */
public class C14480a {

    /* renamed from: a */
    public Context f42827a;

    /* renamed from: b */
    public ProgressBar f42828b;

    /* renamed from: c */
    public WebView f42829c;

    /* renamed from: d */
    public Dialog f42830d;

    /* renamed from: e */
    public OAuthParams f42831e;

    /* renamed from: f */
    public int f42832f;

    /* renamed from: g */
    public String f42833g;

    /* renamed from: h */
    public String f42834h;

    /* renamed from: i */
    public C21025c f42835i;

    /* renamed from: ff0.a$a */
    public class a implements DialogInterface.OnDismissListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            C14480a.this.m50974i();
        }
    }

    /* renamed from: ff0.a$b */
    public class b implements DialogInterface.OnCancelListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            C14480a.this.m50975j(0, null);
        }
    }

    /* renamed from: ff0.a$c */
    public class c extends WebViewClient {
        /* renamed from: a */
        public final boolean m50977a(Uri uri) {
            Uri uri2 = Uri.parse(C14480a.this.f42831e.getRedirectUrl());
            return TextUtils.equals(uri2.getScheme(), uri.getScheme()) && TextUtils.equals(uri2.getAuthority(), uri.getAuthority()) && uri2.getPathSegments().containsAll(uri.getPathSegments());
        }

        /* renamed from: b */
        public final void m50978b(Uri uri) {
            C21026d c21026dM67370a = C21026d.m67370a(C14480a.this.f42835i, uri);
            C14480a.this.m50975j(c21026dM67370a.m67372c(), c21026dM67370a.m67371b());
            C14480a.this.m50973h();
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            C14480a.this.f42828b.setVisibility(4);
            webView.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            C14480a.this.m50975j(1, str);
            C14480a.this.m50973h();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            if (MailRuAuthSdk.m67335b().m67342h()) {
                sslErrorHandler.proceed();
            } else {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
            }
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
            return super.shouldInterceptRequest(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri = Uri.parse(str);
            if (!m50977a(uri)) {
                return false;
            }
            if (MailRuAuthSdk.m67335b().m67342h()) {
                Objects.toString(uri);
            }
            m50978b(uri);
            return true;
        }

        public c() {
        }
    }

    /* renamed from: ff0.a$d */
    public interface d {
        /* renamed from: h */
        void mo50979h(int i11, Intent intent);
    }

    public C14480a(Context context) {
        this(context, MailRuAuthSdk.m67335b().m67339d());
    }

    /* renamed from: g */
    public final void m50972g() {
        WebViewDatabase.getInstance(this.f42827a).clearUsernamePassword();
        WebViewDatabase.getInstance(this.f42827a).clearHttpAuthUsernamePassword();
        WebViewDatabase.getInstance(this.f42827a).clearFormData();
        if (!TextUtils.isEmpty(this.f42834h)) {
            this.f42829c.getSettings().setUserAgentString(this.f42834h);
        }
        WebView.setWebContentsDebuggingEnabled(MailRuAuthSdk.m67335b().m67342h());
        this.f42829c.setLayerType(1, null);
        this.f42829c.getSettings().setJavaScriptEnabled(true);
        this.f42829c.setOverScrollMode(2);
        String string = this.f42835i.m67369i().toString();
        MailRuAuthSdk.m67335b().m67342h();
        this.f42829c.loadUrl(string);
    }

    /* renamed from: h */
    public final void m50973h() {
        Dialog dialog = this.f42830d;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: i */
    public final void m50974i() {
        if (this.f42829c.getContext() instanceof d) {
            ((d) this.f42829c.getContext()).mo50979h(this.f42832f, MailRuSdkServiceActivity.m67347l2(this.f42833g, this.f42835i.m67367g()));
        }
    }

    /* renamed from: j */
    public final void m50975j(int i11, String str) {
        this.f42833g = str;
        this.f42832f = i11;
    }

    /* renamed from: k */
    public void m50976k() {
        this.f42830d = new Dialog(this.f42827a, AbstractC14236f.f42056a);
        View viewInflate = View.inflate(this.f42827a, AbstractC14234d.f42048a, null);
        WebView webView = (WebView) viewInflate.findViewById(AbstractC14233c.f42047b);
        this.f42829c = webView;
        webView.setWebViewClient(new c());
        this.f42828b = (ProgressBar) viewInflate.findViewById(AbstractC14233c.f42046a);
        this.f42830d.setContentView(viewInflate);
        this.f42830d.setOnDismissListener(new a());
        this.f42830d.setOnCancelListener(new b());
        m50972g();
        this.f42830d.show();
    }

    public C14480a(Context context, OAuthParams oAuthParams) {
        this.f42832f = 0;
        this.f42827a = context;
        this.f42831e = oAuthParams;
        this.f42835i = C21025c.m67362c(oAuthParams);
    }
}
