package com.twitter.sdk.android.core.identity;

import a60.C0135j;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.p125uc.webview.export.extension.UCCore;
import com.twitter.sdk.android.core.AbstractC13042k;
import com.twitter.sdk.android.core.AbstractC13043l;
import com.twitter.sdk.android.core.C13056u;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthException;
import com.twitter.sdk.android.core.identity.C13027c;
import com.twitter.sdk.android.core.internal.oauth.OAuth1aService;

/* loaded from: classes5.dex */
public class OAuthActivity extends Activity implements C13027c.c {

    /* renamed from: a */
    public C13027c f38613a;

    /* renamed from: b */
    public ProgressBar f38614b;

    /* renamed from: c */
    public WebView f38615c;

    @Override // com.twitter.sdk.android.core.identity.C13027c.c
    /* renamed from: a */
    public void mo46690a(int i11, Intent intent) {
        setResult(i11, intent);
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        this.f38613a.m46711i(0, new TwitterAuthException("Authorization failed, request was canceled."));
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC13043l.f38671a);
        this.f38614b = (ProgressBar) findViewById(AbstractC13042k.f38669a);
        this.f38615c = (WebView) findViewById(AbstractC13042k.f38670b);
        this.f38614b.setVisibility(bundle != null ? bundle.getBoolean(UCCore.EVENT_PROGRESS, false) : true ? 0 : 8);
        C13027c c13027c = new C13027c(this.f38614b, this.f38615c, (TwitterAuthConfig) getIntent().getParcelableExtra("auth_config"), new OAuth1aService(C13056u.m46791k(), new C0135j()), this);
        this.f38613a = c13027c;
        c13027c.m46717o();
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (this.f38614b.getVisibility() == 0) {
            bundle.putBoolean(UCCore.EVENT_PROGRESS, true);
        }
        super.onSaveInstanceState(bundle);
    }
}
