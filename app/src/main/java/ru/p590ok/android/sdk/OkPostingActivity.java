package ru.p590ok.android.sdk;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.taobao.tao.log.TLogConstant;
import jh0.AbstractC17516e;
import jh0.AbstractC17517f;
import jh0.AbstractC17518g;
import jh0.C17512a;
import org.json.JSONException;
import org.json.JSONObject;
import ru.p590ok.android.sdk.AbstractWidgetActivity;

/* loaded from: classes6.dex */
public class OkPostingActivity extends AbstractWidgetActivity {
    /* renamed from: h */
    private void m68431h() {
        WebView webView = (WebView) findViewById(AbstractC17516e.f50612a);
        webView.setWebViewClient(new AbstractWidgetActivity.C21285c(this));
        webView.getSettings().setJavaScriptEnabled(true);
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: b */
    public int mo68408b() {
        return AbstractC17518g.f50634r;
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: d */
    public String mo68410d() {
        return "WidgetMediatopicPost";
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity
    /* renamed from: g */
    public void mo68413g(String str) {
        C17512a c17512aM57220h = C17512a.m57220h();
        Intent intent = new Intent();
        if (c17512aM57220h != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if ("error".equals(jSONObject.getString("type"))) {
                    intent.putExtra("error", jSONObject.getString("message"));
                } else {
                    intent.putExtra(IWaStat.KEY_VERIFY_RESULT, jSONObject.toString());
                }
            } catch (JSONException unused) {
                intent.putExtra("error", str);
            }
        }
        setResult(-1, intent);
        finish();
    }

    @Override // ru.p590ok.android.sdk.AbstractWidgetActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC17517f.f50616d);
        m68431h();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f63157d.put("st.attachment", extras.getString("attachment"));
            this.f63157d.put("st.utext", extras.getBoolean("utext", false) ? "on" : TLogConstant.TLOG_MODULE_OFF);
        }
        ((WebView) findViewById(AbstractC17516e.f50612a)).loadUrl(m68411e(null));
    }
}
