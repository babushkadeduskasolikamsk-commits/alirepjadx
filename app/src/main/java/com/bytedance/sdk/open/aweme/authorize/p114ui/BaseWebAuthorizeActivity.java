package com.bytedance.sdk.open.aweme.authorize.p114ui;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.open.aweme.authorize.model.Authorization;
import com.bytedance.sdk.open.aweme.common.model.BaseReq;
import com.bytedance.sdk.open.aweme.common.model.BaseResp;
import com.p125uc.webview.export.extension.UCCore;
import p198ew.AbstractC14305a;
import p198ew.AbstractC14307c;
import p722wv.InterfaceC22837a;
import p759xv.AbstractC23042b;

/* loaded from: classes4.dex */
public abstract class BaseWebAuthorizeActivity extends Activity implements InterfaceC22837a {

    /* renamed from: d */
    public WebView f26131d;

    /* renamed from: e */
    public Authorization.Request f26132e;

    /* renamed from: f */
    public AlertDialog f26133f;

    /* renamed from: g */
    public RelativeLayout f26134g;

    /* renamed from: h */
    public RelativeLayout f26135h;

    /* renamed from: i */
    public FrameLayout f26136i;

    /* renamed from: j */
    public int f26137j;

    /* renamed from: k */
    public boolean f26138k;

    /* renamed from: n */
    public Context f26141n;

    /* renamed from: o */
    public ImageView f26142o;

    /* renamed from: a */
    public int f26128a = -12;

    /* renamed from: b */
    public int f26129b = -13;

    /* renamed from: c */
    public int f26130c = -15;

    /* renamed from: l */
    public boolean f26139l = false;

    /* renamed from: m */
    public boolean f26140m = false;

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$a */
    public class ViewOnClickListenerC8451a implements View.OnClickListener {
        public ViewOnClickListenerC8451a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebAuthorizeActivity.this.m31944p(-2);
        }
    }

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$b */
    public class DialogInterfaceOnClickListenerC8452b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SslErrorHandler f26144a;

        public DialogInterfaceOnClickListenerC8452b(SslErrorHandler sslErrorHandler) {
            this.f26144a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            BaseWebAuthorizeActivity.this.m31945q(this.f26144a);
        }
    }

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$c */
    public class DialogInterfaceOnClickListenerC8453c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ SslErrorHandler f26146a;

        public DialogInterfaceOnClickListenerC8453c(SslErrorHandler sslErrorHandler) {
            this.f26146a = sslErrorHandler;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            BaseWebAuthorizeActivity.this.m31939d(this.f26146a);
        }
    }

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$d */
    public class ViewOnClickListenerC8454d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f26148a;

        public ViewOnClickListenerC8454d(int i11) {
            this.f26148a = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebAuthorizeActivity.this.m31944p(this.f26148a);
        }
    }

    /* renamed from: com.bytedance.sdk.open.aweme.authorize.ui.BaseWebAuthorizeActivity$e */
    public final class C8455e extends WebViewClient {
        public C8455e() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            BaseWebAuthorizeActivity baseWebAuthorizeActivity = BaseWebAuthorizeActivity.this;
            baseWebAuthorizeActivity.f26138k = false;
            WebView webView2 = baseWebAuthorizeActivity.f26131d;
            if (webView2 == null || webView2.getProgress() != 100) {
                return;
            }
            BaseWebAuthorizeActivity.this.m31938A();
            if (BaseWebAuthorizeActivity.this.f26137j == 0) {
                BaseWebAuthorizeActivity baseWebAuthorizeActivity2 = BaseWebAuthorizeActivity.this;
                if (baseWebAuthorizeActivity2.f26140m) {
                    return;
                }
                AbstractC14307c.m50458c(baseWebAuthorizeActivity2.f26131d, 0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            BaseWebAuthorizeActivity baseWebAuthorizeActivity = BaseWebAuthorizeActivity.this;
            if (baseWebAuthorizeActivity.f26138k) {
                return;
            }
            baseWebAuthorizeActivity.f26137j = 0;
            BaseWebAuthorizeActivity baseWebAuthorizeActivity2 = BaseWebAuthorizeActivity.this;
            baseWebAuthorizeActivity2.f26138k = true;
            baseWebAuthorizeActivity2.m31952z();
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            BaseWebAuthorizeActivity.this.f26137j = i11;
            BaseWebAuthorizeActivity baseWebAuthorizeActivity = BaseWebAuthorizeActivity.this;
            baseWebAuthorizeActivity.m31950x(baseWebAuthorizeActivity.f26130c);
            BaseWebAuthorizeActivity.this.f26140m = true;
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            BaseWebAuthorizeActivity.this.m31951y(sslErrorHandler, sslError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!BaseWebAuthorizeActivity.this.mo31931o()) {
                BaseWebAuthorizeActivity baseWebAuthorizeActivity = BaseWebAuthorizeActivity.this;
                baseWebAuthorizeActivity.m31950x(baseWebAuthorizeActivity.f26128a);
            } else {
                if (BaseWebAuthorizeActivity.this.m31940j(str)) {
                    return true;
                }
                BaseWebAuthorizeActivity.this.f26131d.loadUrl(str);
            }
            return true;
        }
    }

    /* renamed from: m */
    private void m31937m() {
        this.f26135h = (RelativeLayout) findViewById(getResources().getIdentifier("tiktok_open_rl_container", "id", getPackageName()));
        int identifier = getResources().getIdentifier("tiktok_open_header_view", "id", getPackageName());
        this.f26134g = (RelativeLayout) findViewById(identifier);
        ImageView imageView = (ImageView) findViewById(getResources().getIdentifier("tiktok_cancel", "id", getPackageName()));
        this.f26142o = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC8451a());
        mo31933w();
        FrameLayout frameLayout = (FrameLayout) findViewById(getResources().getIdentifier("tiktok_open_loading_group", "id", getPackageName()));
        this.f26136i = frameLayout;
        View viewMo31929h = mo31929h(frameLayout);
        if (viewMo31929h != null) {
            this.f26136i.removeAllViews();
            this.f26136i.addView(viewMo31929h);
        }
        m31943n(this);
        if (this.f26131d.getParent() != null) {
            ((ViewGroup) this.f26131d.getParent()).removeView(this.f26131d);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f26131d.getLayoutParams();
        layoutParams.addRule(3, identifier);
        this.f26131d.setLayoutParams(layoutParams);
        this.f26131d.setVisibility(4);
        this.f26135h.addView(this.f26131d);
    }

    /* renamed from: A */
    public void m31938A() {
        AbstractC14307c.m50458c(this.f26136i, 8);
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: Q0 */
    public void mo18884Q0(BaseReq baseReq) {
        if (baseReq instanceof Authorization.Request) {
            Authorization.Request request = (Authorization.Request) baseReq;
            this.f26132e = request;
            request.redirectUri = "https://" + mo31927f() + "/oauth/authorize/callback/";
            setRequestedOrientation(-1);
        }
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: T */
    public void mo18885T(BaseResp baseResp) {
    }

    @Override // p722wv.InterfaceC22837a
    /* renamed from: a0 */
    public void mo18886a0(Intent intent) {
    }

    /* renamed from: d */
    public void m31939d(SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        m31950x(this.f26130c);
        this.f26140m = true;
    }

    /* renamed from: e */
    public abstract String mo31926e();

    /* renamed from: f */
    public abstract String mo31927f();

    /* renamed from: g */
    public abstract String mo31928g();

    /* renamed from: h */
    public View mo31929h(ViewGroup viewGroup) {
        return null;
    }

    /* renamed from: i */
    public abstract boolean mo31930i(Intent intent, InterfaceC22837a interfaceC22837a);

    @Override // android.app.Activity
    public boolean isDestroyed() {
        try {
            return super.isDestroyed();
        } catch (Throwable unused) {
            return this.f26139l;
        }
    }

    /* renamed from: j */
    public final boolean m31940j(String str) throws NumberFormatException {
        Authorization.Request request;
        String str2;
        int i11;
        if (TextUtils.isEmpty(str) || (request = this.f26132e) == null || (str2 = request.redirectUri) == null || !str.startsWith(str2)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("code");
        String queryParameter2 = uri.getQueryParameter("state");
        String queryParameter3 = uri.getQueryParameter("scopes");
        if (!TextUtils.isEmpty(queryParameter)) {
            m31948t(queryParameter, queryParameter2, queryParameter3, 0);
            return true;
        }
        String queryParameter4 = uri.getQueryParameter("errCode");
        if (TextUtils.isEmpty(queryParameter4)) {
            i11 = -1;
        } else {
            try {
                i11 = Integer.parseInt(queryParameter4);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        m31946r("", i11);
        return false;
    }

    /* renamed from: k */
    public final void m31941k() {
        Authorization.Request request = this.f26132e;
        if (request == null) {
            finish();
            return;
        }
        if (!mo31931o()) {
            this.f26140m = true;
            m31950x(this.f26128a);
        } else {
            m31952z();
            this.f26131d.setWebViewClient(new C8455e());
            this.f26131d.loadUrl(AbstractC23042b.m72964a(this, request, mo31928g(), mo31926e()));
        }
    }

    /* renamed from: l */
    public void m31942l() {
    }

    /* renamed from: n */
    public void m31943n(Context context) {
        this.f26131d = new WebView(context);
        this.f26131d.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        WebSettings settings = this.f26131d.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setCacheMode(-1);
    }

    /* renamed from: o */
    public abstract boolean mo31931o();

    @Override // android.app.Activity
    public void onBackPressed() {
        m31946r("", -2);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f26141n = this;
        mo31930i(getIntent(), this);
        setContentView(getResources().getIdentifier("tiktok_layout_open_web_authorize", "layout", getPackageName()));
        m31937m();
        m31942l();
        m31941k();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f26139l = true;
        WebView webView = this.f26131d;
        if (webView != null) {
            ViewParent parent = webView.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(this.f26131d);
            }
            this.f26131d.stopLoading();
            this.f26131d.setWebViewClient(null);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }

    /* renamed from: p */
    public void m31944p(int i11) {
        m31946r("", i11);
    }

    /* renamed from: q */
    public void m31945q(SslErrorHandler sslErrorHandler) {
        if (sslErrorHandler != null) {
            sslErrorHandler.proceed();
        }
    }

    /* renamed from: r */
    public final void m31946r(String str, int i11) {
        m31947s(str, null, i11);
    }

    /* renamed from: s */
    public final void m31947s(String str, String str2, int i11) {
        Authorization.Response response = new Authorization.Response();
        response.authCode = str;
        response.errorCode = i11;
        response.state = str2;
        mo31932u(this.f26132e, response);
        finish();
    }

    /* renamed from: t */
    public final void m31948t(String str, String str2, String str3, int i11) {
        Authorization.Response response = new Authorization.Response();
        response.authCode = str;
        response.errorCode = i11;
        response.state = str2;
        response.grantedPermissions = str3;
        mo31932u(this.f26132e, response);
        finish();
    }

    /* renamed from: u */
    public abstract void mo31932u(Authorization.Request request, BaseResp baseResp);

    /* renamed from: v */
    public boolean m31949v(String str, Authorization.Request request, BaseResp baseResp) {
        if (baseResp == null || this.f26141n == null || !baseResp.checkArgs()) {
            return false;
        }
        Bundle bundle = new Bundle();
        baseResp.toBundle(bundle);
        String packageName = this.f26141n.getPackageName();
        String strM50452a = TextUtils.isEmpty(request.callerLocalEntry) ? AbstractC14305a.m50452a(packageName, str) : request.callerLocalEntry;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(packageName, strM50452a));
        intent.putExtras(bundle);
        intent.addFlags(32768);
        intent.addFlags(67108864);
        intent.addFlags(UCCore.VERIFY_POLICY_PAK_QUICK);
        try {
            this.f26141n.startActivity(intent);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: w */
    public void mo31933w() {
        RelativeLayout relativeLayout = this.f26135h;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundColor(Color.parseColor("#ffffff"));
        }
    }

    /* renamed from: x */
    public void m31950x(int i11) {
        AlertDialog alertDialog = this.f26133f;
        if (alertDialog == null || !alertDialog.isShowing()) {
            if (this.f26133f == null) {
                View viewInflate = LayoutInflater.from(this).inflate(getResources().getIdentifier("tiktok_layout_open_network_error_dialog", "layout", getPackageName()), (ViewGroup) null, false);
                viewInflate.findViewById(getResources().getIdentifier("tiktok_open_auth_tv_confirm", "id", getPackageName())).setOnClickListener(new ViewOnClickListenerC8454d(i11));
                this.f26133f = new AlertDialog.Builder(new ContextThemeWrapper(this, R.style.Theme.Holo)).setView(viewInflate).setCancelable(false).create();
            }
            this.f26133f.show();
        }
    }

    /* renamed from: y */
    public void m31951y(SslErrorHandler sslErrorHandler, SslError sslError) {
        try {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(this.f26141n).create();
            String string = this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_error", "string", getPackageName()));
            int primaryError = sslError.getPrimaryError();
            if (primaryError == 0) {
                string = this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_notyetvalid", "string", getPackageName()));
            } else if (primaryError == 1) {
                string = this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_expired", "string", getPackageName()));
            } else if (primaryError == 2) {
                string = this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_mismatched", "string", getPackageName()));
            } else if (primaryError == 3) {
                string = this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_untrusted", "string", getPackageName()));
            }
            String str = string + this.f26141n.getString(getResources().getIdentifier("tiktok_open_ssl_continue", "string", getPackageName()));
            alertDialogCreate.setTitle(getResources().getIdentifier("tiktok_open_ssl_warning", "string", getPackageName()));
            alertDialogCreate.setTitle(str);
            int identifier = getResources().getIdentifier("tiktok_open_ssl_ok", "string", getPackageName());
            int identifier2 = getResources().getIdentifier("tiktok_open_ssl_cancel", "string", getPackageName());
            alertDialogCreate.setButton(-1, this.f26141n.getString(identifier), new DialogInterfaceOnClickListenerC8452b(sslErrorHandler));
            alertDialogCreate.setButton(-2, this.f26141n.getString(identifier2), new DialogInterfaceOnClickListenerC8453c(sslErrorHandler));
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
        } catch (Exception unused) {
            m31945q(sslErrorHandler);
        }
    }

    /* renamed from: z */
    public void m31952z() {
        AbstractC14307c.m50458c(this.f26136i, 0);
    }
}
