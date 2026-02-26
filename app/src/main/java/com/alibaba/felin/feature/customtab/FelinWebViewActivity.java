package com.alibaba.felin.feature.customtab;

import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import qa.AbstractC20413a;
import qa.AbstractC20414b;

/* loaded from: classes4.dex */
public class FelinWebViewActivity extends AppCompatActivity {

    /* renamed from: C */
    public static final String f15358C = FelinWebViewActivity.class.getName() + ".EXTRA_TITLE";

    /* renamed from: D */
    public static final String f15359D = FelinWebViewActivity.class.getName() + ".EXTRA_URL";

    /* renamed from: com.alibaba.felin.feature.customtab.FelinWebViewActivity$a */
    public class C4399a extends WebViewClient {

        /* renamed from: a */
        public final /* synthetic */ ActionBar f15360a;

        public C4399a(ActionBar actionBar) {
            this.f15360a = actionBar;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            ActionBar actionBar = this.f15360a;
            if (actionBar != null) {
                actionBar.mo1300z(webView.getTitle());
                this.f15360a.mo1298x(str);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC20414b.f60125a);
        String stringExtra = getIntent().getStringExtra(f15358C);
        String stringExtra2 = getIntent().getStringExtra(f15359D);
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1294t(true);
            if (stringExtra != null) {
                actionBarM1334T1.mo1300z(stringExtra);
                actionBarM1334T1.mo1298x(stringExtra2);
            } else {
                actionBarM1334T1.mo1300z(stringExtra2);
            }
        }
        WebView webView = (WebView) findViewById(AbstractC20413a.f60124a);
        webView.loadUrl(stringExtra2);
        if (stringExtra == null) {
            webView.setWebViewClient(new C4399a(actionBarM1334T1));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
