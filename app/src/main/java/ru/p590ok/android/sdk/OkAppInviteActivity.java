package ru.p590ok.android.sdk;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.security.NoSuchAlgorithmException;
import jh0.AbstractC17516e;
import jh0.AbstractC17517f;
import jh0.AbstractC17518g;
import jh0.C17512a;
import org.json.JSONException;
import org.json.JSONObject;
import ru.p590ok.android.sdk.AbstractWidgetActivity;

/* loaded from: classes6.dex */
public class OkAppInviteActivity extends AbstractWidgetActivity {
    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: b */
    public int mo68408b() {
        return AbstractC17518g.f50630n;
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: d */
    public String mo68410d() {
        return "WidgetInvite";
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: g */
    public void mo68413g(String str) {
        C17512a c17512aM57220h = C17512a.m57220h();
        Intent intent = new Intent();
        if (c17512aM57220h != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if ("ok".equalsIgnoreCase(jSONObject.optString("code"))) {
                    intent.putExtra(IWaStat.KEY_VERIFY_RESULT, jSONObject.toString());
                } else {
                    intent.putExtra("error", jSONObject.getString("message"));
                }
            } catch (JSONException unused) {
                intent.putExtra("error", str);
            }
        }
        setResult(-1, intent);
        finish();
    }

    /* renamed from: h */
    public int mo68414h() {
        return AbstractC17517f.f50613a;
    }

    /* renamed from: i */
    public final void m68415i() {
        WebView webView = (WebView) findViewById(AbstractC17516e.f50612a);
        webView.setWebViewClient(new AbstractWidgetActivity.C21285c(this));
        webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws NoSuchAlgorithmException {
        super.onCreate(bundle);
        setContentView(mo68414h());
        m68415i();
        ((WebView) findViewById(AbstractC17516e.f50612a)).loadUrl(m68411e(null));
    }
}
