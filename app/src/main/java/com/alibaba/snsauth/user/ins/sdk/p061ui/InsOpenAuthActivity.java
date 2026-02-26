package com.alibaba.snsauth.user.ins.sdk.p061ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.alibaba.snsauth.user.ins.sdk.model.TokenInfo;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import p230fw.AbstractC14646a;
import p230fw.AbstractC14647b;
import p414mb.C19084d;
import p550rb.AbstractC20723a;
import p622tb.InterfaceC21833a;
import p642ub.C22197a;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import sb.AbstractC21502a;
import sb.AbstractC21503b;

/* loaded from: classes4.dex */
public class InsOpenAuthActivity extends CoreActivity {

    /* renamed from: E */
    public String f16261E;

    /* renamed from: F */
    public WebView f16262F;

    /* renamed from: G */
    public ProgressBar f16263G;

    /* renamed from: D */
    public boolean f16260D = true;

    /* renamed from: H */
    public String f16264H = C19084d.m61182a("instagramAuthKey");

    /* renamed from: I */
    public String f16265I = C19084d.m61182a("instagramAuthSecret");

    /* renamed from: J */
    public String f16266J = C19084d.m61182a("instagramRedirectUrl");

    /* renamed from: com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity$a */
    public class C4492a extends WebViewClient {

        /* renamed from: com.alibaba.snsauth.user.ins.sdk.ui.InsOpenAuthActivity$a$a */
        public class a implements InterfaceC21833a {

            /* renamed from: a */
            public final /* synthetic */ Intent f16268a;

            public a(Intent intent) {
                this.f16268a = intent;
            }

            @Override // p622tb.InterfaceC21833a
            /* renamed from: a */
            public void mo18855a(C22197a c22197a) {
                InsOpenAuthActivity.this.m18865o2(this.f16268a, c22197a.f65840a, c22197a.f65841b);
                InsOpenAuthActivity.this.setResult(1, this.f16268a);
                InsOpenAuthActivity.this.f16263G.setVisibility(8);
                InsOpenAuthActivity.this.finish();
            }

            @Override // p622tb.InterfaceC21833a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onResult(TokenInfo tokenInfo) {
                if (tokenInfo.getAccess_token() == null || tokenInfo.getAccess_token().isEmpty()) {
                    return;
                }
                String access_token = tokenInfo.getAccess_token();
                this.f16268a.putExtra(InsAccessToken.ACCESS_TOKEN, access_token);
                if (tokenInfo.getUser() != null) {
                    AbstractC20723a.m66323h(access_token, tokenInfo.getUser().getId());
                } else {
                    AbstractC20723a.m66323h(access_token, null);
                }
                InsOpenAuthActivity.this.setResult(0, this.f16268a);
                InsOpenAuthActivity.this.f16263G.setVisibility(8);
                InsOpenAuthActivity.this.finish();
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            InsOpenAuthActivity.this.f16263G.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            InsOpenAuthActivity.this.f16263G.setVisibility(8);
            Intent intent = new Intent();
            InsOpenAuthActivity.this.m18865o2(intent, -101, str);
            InsOpenAuthActivity.this.setResult(1, intent);
            InsOpenAuthActivity.this.finish();
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith(InsOpenAuthActivity.this.f16266J)) {
                if (!str.startsWith("https://play.google.com/store/apps/details?")) {
                    return false;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=com.instagram.android"));
                intent.setPackage("com.android.vending");
                intent.addFlags(268435456);
                if (intent.resolveActivityInfo(InsOpenAuthActivity.this.getPackageManager(), 65536) != null) {
                    InsOpenAuthActivity.this.startActivity(intent);
                } else {
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.instagram.android"));
                    intent2.addFlags(268435456);
                    InsOpenAuthActivity.this.startActivity(intent2);
                }
                return true;
            }
            Intent intent3 = new Intent();
            if (str.contains("code")) {
                String strSubstring = str.split("=")[1];
                if (strSubstring.endsWith("#_")) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                }
                InsOpenAuthActivity.this.f16263G.setVisibility(0);
                AbstractC21502a.m69011b(InsOpenAuthActivity.this.f16264H, InsOpenAuthActivity.this.f16265I, InsOpenAuthActivity.this.f16266J, strSubstring, new a(intent3));
            } else if (str.contains("error")) {
                String[] strArrSplit = str.split("=");
                InsOpenAuthActivity.this.m18865o2(intent3, -101, strArrSplit[strArrSplit.length - 1]);
                InsOpenAuthActivity.this.setResult(1, intent3);
                InsOpenAuthActivity.this.f16263G.setVisibility(8);
                InsOpenAuthActivity.this.finish();
            }
            return true;
        }

        public C4492a() {
        }
    }

    /* renamed from: n2 */
    private void m18863n2() {
        WebView webView = (WebView) findViewById(AbstractC14646a.f43496b);
        this.f16262F = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f16262F.clearCache(true);
        this.f16262F.setWebViewClient(new C4492a());
        CookieManager.getInstance().removeAllCookies(null);
        if (this.f16260D) {
            this.f16261E = AbstractC21503b.m69017a(this.f16264H, this.f16266J);
        } else {
            this.f16261E = AbstractC21503b.m69018b(this.f16264H, this.f16266J);
        }
        this.f16262F.loadUrl(this.f16261E);
    }

    /* renamed from: m2 */
    public final void m18864m2() {
        ProgressBar progressBar = (ProgressBar) findViewById(AbstractC14646a.f43495a);
        this.f16263G = progressBar;
        progressBar.setVisibility(0);
    }

    /* renamed from: o2 */
    public final void m18865o2(Intent intent, int i11, String str) {
        intent.putExtra("error_code", i11);
        intent.putExtra("error_msg", str);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("error_code", -102);
        intent.putExtra("error_msg", "login is canceled");
        setResult(2, intent);
        try {
            super.onBackPressed();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC14647b.f43497a);
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("forceShowEnglish")) {
            this.f16260D = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(intent.getStringExtra("forceShowEnglish"));
        }
        m18864m2();
        m18863n2();
    }
}
