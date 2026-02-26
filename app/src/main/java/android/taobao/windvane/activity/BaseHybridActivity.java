package android.taobao.windvane.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.taobao.windvane.webview.ParamsParcelable;
import android.taobao.windvane.webview.WVViewController;
import android.taobao.windvane.webview.WVWebView;
import android.webkit.WebView;

@Deprecated
/* loaded from: classes3.dex */
public abstract class BaseHybridActivity extends Activity implements Handler.Callback {

    /* renamed from: a */
    public Handler f702a;

    /* renamed from: b */
    public WVViewController f703b;

    /* renamed from: c */
    public WebView f704c;

    /* renamed from: d */
    public String f705d = null;

    /* renamed from: e */
    public byte[] f706e = null;

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        return false;
    }

    @Override // android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        WebView webView = this.f704c;
        if (webView == null || !(webView instanceof WVWebView)) {
            return;
        }
        ((WVWebView) webView).m1116i(i11, i12, intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        ParamsParcelable paramsParcelable = (ParamsParcelable) intent.getParcelableExtra("PARAMS");
        this.f705d = intent.getStringExtra("URL");
        this.f706e = intent.getByteArrayExtra("DATA");
        this.f702a = new Handler(Looper.getMainLooper(), this);
        WVViewController wVViewController = new WVViewController(this);
        this.f703b = wVViewController;
        wVViewController.m1105b(paramsParcelable);
        this.f704c = this.f703b.getWebview();
    }

    @Override // android.app.Activity
    public void onDestroy() {
        this.f703b.m1104a();
        this.f703b = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onPause() {
        WebView webView = this.f704c;
        if (webView != null) {
            webView.onPause();
        }
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        WebView webView = this.f704c;
        if (webView != null) {
            webView.onResume();
        }
        super.onResume();
    }
}
