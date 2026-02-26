package ru.p590ok.android.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.net.URLEncoder;
import jh0.AbstractC17515d;
import jh0.AbstractC17516e;
import jh0.AbstractC17517f;
import jh0.AbstractC17518g;
import jh0.AbstractC17520i;
import jh0.C17512a;
import ru.p590ok.android.sdk.util.OkAuthType;

/* loaded from: classes6.dex */
public class OkAuthActivity extends Activity {

    /* renamed from: a */
    public String f63163a;

    /* renamed from: b */
    public String f63164b;

    /* renamed from: c */
    public String f63165c;

    /* renamed from: d */
    public String[] f63166d;

    /* renamed from: e */
    public OkAuthType f63167e;

    /* renamed from: f */
    public boolean f63168f;

    /* renamed from: g */
    public boolean f63169g = false;

    /* renamed from: h */
    public WebView f63170h;

    /* renamed from: i */
    public boolean f63171i;

    /* renamed from: ru.ok.android.sdk.OkAuthActivity$a */
    public class DialogInterfaceOnClickListenerC21286a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21286a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            OkAuthActivity.this.m68421f();
        }
    }

    /* renamed from: ru.ok.android.sdk.OkAuthActivity$b */
    public class DialogInterfaceOnClickListenerC21287b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f63173a;

        public DialogInterfaceOnClickListenerC21287b(String str) {
            this.f63173a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            OkAuthActivity.this.m68424i(this.f63173a);
        }
    }

    /* renamed from: ru.ok.android.sdk.OkAuthActivity$c */
    public class C21288c extends AbstractC17515d {
        public C21288c(Context context) {
            super(context);
        }

        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            OkAuthActivity.this.m68429n(m57237a(i11));
        }

        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            OkAuthActivity.this.m68429n(m57238b(sslError));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean shouldOverrideUrlLoading(android.webkit.WebView r19, java.lang.String r20) throws java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 252
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.p590ok.android.sdk.OkAuthActivity.C21288c.shouldOverrideUrlLoading(android.webkit.WebView, java.lang.String):boolean");
        }
    }

    /* renamed from: f */
    public final void m68421f() {
        if (!m68423h()) {
            m68425j(getString(AbstractC17518g.f50631o));
            return;
        }
        OkAuthType okAuthType = this.f63167e;
        OkAuthType okAuthType2 = OkAuthType.NATIVE_SSO;
        if (okAuthType == okAuthType2 || okAuthType == OkAuthType.ANY) {
            if (m68430o()) {
                this.f63169g = true;
                return;
            } else if (this.f63167e == okAuthType2) {
                m68425j(getString(AbstractC17518g.f50632p));
                return;
            }
        }
        OkAuthType okAuthType3 = this.f63167e;
        if (okAuthType3 == OkAuthType.WEBVIEW_OAUTH || okAuthType3 == OkAuthType.ANY) {
            this.f63170h.loadUrl(m68422g());
        }
    }

    /* renamed from: g */
    public final String m68422g() {
        String str = String.format(C17512a.m57220h().m57225g() + "oauth/authorize?client_id=%s&response_type=token&redirect_uri=%s&layout=m&platform=%s", this.f63163a, this.f63165c, "ANDROID");
        String[] strArr = this.f63166d;
        if (strArr == null || strArr.length <= 0) {
            return str;
        }
        return str + "&scope=" + URLEncoder.encode(TextUtils.join(FixedSizeBlockingDeque.SEPERATOR_1, strArr));
    }

    /* renamed from: h */
    public final boolean m68423h() {
        return (this.f63163a == null || this.f63164b == null) ? false : true;
    }

    /* renamed from: i */
    public final void m68424i(String str) {
        Intent intent = new Intent();
        intent.putExtra("error", str);
        setResult(3, intent);
        finish();
    }

    /* renamed from: j */
    public final void m68425j(String str) {
        Intent intent = new Intent();
        intent.putExtra("error", str);
        setResult(2, intent);
        finish();
    }

    /* renamed from: k */
    public final void m68426k(String str, String str2, long j11) {
        AbstractC17520i.m57245f(this, str, str2);
        Intent intent = new Intent();
        intent.putExtra(InsAccessToken.ACCESS_TOKEN, str);
        intent.putExtra("session_secret_key", str2);
        if (j11 > 0) {
            intent.putExtra(InsAccessToken.EXPIRES_IN, j11);
        }
        setResult(-1, intent);
        finish();
    }

    /* renamed from: l */
    public final void m68427l() {
        WebView webView = (WebView) findViewById(AbstractC17516e.f50612a);
        this.f63170h = webView;
        webView.setWebViewClient(new C21288c(this));
        this.f63170h.getSettings().setJavaScriptEnabled(true);
    }

    /* renamed from: m */
    public final ResolveInfo m68428m(Intent intent, String str) {
        intent.setClassName(str, "ru.ok.android.external.LoginExternal");
        return getPackageManager().resolveActivity(intent, 0);
    }

    /* renamed from: n */
    public final void m68429n(String str) {
        if (this.f63171i || isFinishing()) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str);
        builder.setPositiveButton(getString(AbstractC17518g.f50635s), new DialogInterfaceOnClickListenerC21286a());
        builder.setNegativeButton(getString(AbstractC17518g.f50619c), new DialogInterfaceOnClickListenerC21287b(str));
        try {
            builder.show();
        } catch (RuntimeException unused) {
            m68424i(str);
        }
    }

    /* renamed from: o */
    public final boolean m68430o() throws PackageManager.NameNotFoundException {
        boolean z11;
        PackageInfo packageInfo;
        Intent intent = new Intent();
        ResolveInfo resolveInfoM68428m = m68428m(intent, UnitInfoFactory.PACKAGEID_RU_OK);
        if (this.f63168f && resolveInfoM68428m == null) {
            resolveInfoM68428m = m68428m(intent, "ru.ok.android.debug");
        }
        if (resolveInfoM68428m == null) {
            return false;
        }
        try {
            packageInfo = getPackageManager().getPackageInfo(resolveInfoM68428m.activityInfo.packageName, 64);
        } catch (PackageManager.NameNotFoundException unused) {
            z11 = false;
        }
        if (packageInfo != null && packageInfo.versionCode >= 120) {
            z11 = false;
            for (Signature signature : packageInfo.signatures) {
                try {
                    if (signature.toCharsString().equals("3082025b308201c4a00302010202044f6760f9300d06092a864886f70d01010505003071310c300a06035504061303727573310c300a06035504081303737062310c300a0603550407130373706231163014060355040a130d4f646e6f6b6c6173736e696b6931143012060355040b130b6d6f62696c65207465616d311730150603550403130e416e647265792041736c616d6f763020170d3132303331393136333831375a180f32303636313232313136333831375a3071310c300a06035504061303727573310c300a06035504081303737062310c300a0603550407130373706231163014060355040a130d4f646e6f6b6c6173736e696b6931143012060355040b130b6d6f62696c65207465616d311730150603550403130e416e647265792041736c616d6f7630819f300d06092a864886f70d010101050003818d003081890281810080bea15bf578b898805dfd26346b2fbb662889cd6aba3f8e53b5b27c43a984eeec9a5d21f6f11667d987b77653f4a9651e20b94ff10594f76a93a6a36e6a42f4d851847cf1da8d61825ce020b7020cd1bc2eb435b0d416908be9393516ca1976ff736733c1d48ff17cd57f21ad49e05fc99384273efc5546e4e53c5e9f391c430203010001300d06092a864886f70d0101050500038181007d884df69a9748eabbdcfe55f07360433b23606d3b9d4bca03109c3ffb80fccb7809dfcbfd5a466347f1daf036fbbf1521754c2d1d999f9cbc66b884561e8201459aa414677e411e66360c3840ca4727da77f6f042f2c011464e99f34ba7df8b4bceb4fa8231f1d346f4063f7ba0e887918775879e619786728a8078c76647ed")) {
                        z11 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
            if (z11) {
                intent.putExtra("client_id", this.f63163a);
                intent.putExtra("client_secret", "6C6B6397C2BCE5EDB7290039");
                intent.putExtra("redirect_uri", this.f63165c);
                String[] strArr = this.f63166d;
                if (strArr != null && strArr.length > 0) {
                    intent.putExtra("scopes", strArr);
                }
                try {
                    startActivityForResult(intent, 31337);
                } catch (ActivityNotFoundException unused3) {
                    return false;
                }
            }
            return z11;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r6, int r7, android.content.Intent r8) {
        /*
            r5 = this;
            r0 = 31337(0x7a69, float:4.3912E-41)
            if (r6 != r0) goto L40
            r6 = 0
            r5.f63169g = r6
            if (r8 == 0) goto L10
            java.lang.String r6 = "error"
            java.lang.String r6 = r8.getStringExtra(r6)
            goto L12
        L10:
            java.lang.String r6 = ""
        L12:
            r0 = -1
            if (r7 != r0) goto L39
            java.lang.String r7 = "access_token"
            java.lang.String r7 = r8.getStringExtra(r7)
            java.lang.String r0 = "session_secret_key"
            java.lang.String r0 = r8.getStringExtra(r0)
            java.lang.String r1 = "refresh_token"
            java.lang.String r1 = r8.getStringExtra(r1)
            java.lang.String r2 = "expires_in"
            r3 = 0
            long r2 = r8.getLongExtra(r2, r3)
            if (r7 == 0) goto L39
            if (r0 == 0) goto L34
            goto L35
        L34:
            r0 = r1
        L35:
            r5.m68426k(r7, r0, r2)
            goto L3c
        L39:
            r5.m68425j(r6)
        L3c:
            r5.finish()
            return
        L40:
            super.onActivityResult(r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.p590ok.android.sdk.OkAuthActivity.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC17517f.f50615c);
        m68427l();
        if (bundle == null) {
            bundle = getIntent().getExtras();
        }
        this.f63163a = bundle.getString("client_id");
        this.f63164b = bundle.getString("application_key");
        String string = bundle.getString("redirect_uri");
        this.f63165c = string;
        if (string == null) {
            this.f63165c = "okauth://auth";
        }
        this.f63166d = bundle.getStringArray("scopes");
        this.f63167e = (OkAuthType) bundle.getSerializable("auth_type");
        this.f63168f = bundle.getBoolean("allowDebugOkSso");
        boolean z11 = bundle.getBoolean("SSO_STARTED", false);
        this.f63169g = z11;
        if (z11) {
            return;
        }
        m68421f();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (4 != i11) {
            return false;
        }
        m68429n(getString(AbstractC17518g.f50618b));
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        this.f63171i = false;
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString("client_id", this.f63163a);
        bundle.putString("application_key", this.f63164b);
        bundle.putString("redirect_uri", this.f63165c);
        bundle.putStringArray("scopes", this.f63166d);
        bundle.putSerializable("auth_type", this.f63167e);
        bundle.putBoolean("SSO_STARTED", this.f63169g);
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.f63171i = true;
    }
}
