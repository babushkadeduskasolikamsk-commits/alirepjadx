package ru.p590ok.android.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.KeyEvent;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import jh0.AbstractC17515d;
import jh0.AbstractC17516e;
import jh0.AbstractC17518g;
import jh0.C17512a;
import jh0.InterfaceC17519h;
import kh0.AbstractC17770a;
import kh0.AbstractC17772c;
import kotlin.text.Typography;

/* loaded from: classes6.dex */
public abstract class AbstractWidgetActivity extends Activity {

    /* renamed from: f */
    public static final HashMap f63153f;

    /* renamed from: a */
    public String f63154a;

    /* renamed from: b */
    public String f63155b;

    /* renamed from: c */
    public String f63156c;

    /* renamed from: d */
    public final HashMap f63157d = new HashMap();

    /* renamed from: e */
    public boolean f63158e = true;

    /* renamed from: ru.ok.android.sdk.AbstractWidgetActivity$a */
    public class DialogInterfaceOnClickListenerC21283a implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21283a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) throws NoSuchAlgorithmException {
            ((WebView) AbstractWidgetActivity.this.findViewById(AbstractC17516e.f50612a)).loadUrl(AbstractWidgetActivity.this.m68411e(null));
        }
    }

    /* renamed from: ru.ok.android.sdk.AbstractWidgetActivity$b */
    public class DialogInterfaceOnClickListenerC21284b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f63160a;

        public DialogInterfaceOnClickListenerC21284b(String str) {
            this.f63160a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            AbstractWidgetActivity.this.mo68413g(this.f63160a);
        }
    }

    /* renamed from: ru.ok.android.sdk.AbstractWidgetActivity$c */
    public final class C21285c extends AbstractC17515d {
        public C21285c(Context context) {
            super(context);
        }

        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            AbstractWidgetActivity.this.m68412f(m57237a(i11));
        }

        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
            AbstractWidgetActivity.this.m68412f(m57238b(sslError));
        }

        @Override // jh0.AbstractC17515d, android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith(AbstractWidgetActivity.this.m68409c())) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
            AbstractWidgetActivity.this.mo68413g(AbstractC17772c.m57919e(str).getString(IWaStat.KEY_VERIFY_RESULT));
            return true;
        }
    }

    static {
        HashMap map = new HashMap();
        f63153f = map;
        map.put("st.popup", "on");
        map.put("st.silent", "on");
    }

    /* renamed from: a */
    public final String m68407a() {
        return C17512a.m57220h().m57225g() + "dk?st.cmd=" + mo68410d() + "&st.access_token=" + this.f63155b + "&st.app=" + this.f63154a + "&st.return=" + m68409c();
    }

    /* renamed from: b */
    public abstract int mo68408b();

    /* renamed from: c */
    public final String m68409c() {
        return "okwidget://" + mo68410d().toLowerCase();
    }

    /* renamed from: d */
    public abstract String mo68410d();

    /* renamed from: e */
    public String m68411e(HashMap map) throws NoSuchAlgorithmException {
        TreeMap treeMap = new TreeMap();
        for (Map.Entry entry : this.f63157d.entrySet()) {
            treeMap.put(entry.getKey(), entry.getValue());
        }
        treeMap.put("st.return", m68409c());
        StringBuilder sb2 = new StringBuilder(200);
        StringBuilder sb3 = new StringBuilder(m68407a());
        for (Map.Entry entry2 : treeMap.entrySet()) {
            if (InterfaceC17519h.f50637a.contains(entry2.getKey())) {
                sb2.append((String) entry2.getKey());
                sb2.append('=');
                sb2.append((String) entry2.getValue());
            }
            if (!((String) entry2.getKey()).equals("st.return")) {
                sb3.append(Typography.amp);
                sb3.append((String) entry2.getKey());
                sb3.append('=');
                sb3.append(AbstractC17772c.m57917c((String) entry2.getValue()));
            }
        }
        String strM57897a = AbstractC17770a.m57897a(((Object) sb2) + this.f63156c);
        if (map == null) {
            map = f63153f;
        }
        for (Map.Entry entry3 : map.entrySet()) {
            sb3.append(Typography.amp);
            sb3.append((String) entry3.getKey());
            sb3.append('=');
            sb3.append((String) entry3.getValue());
        }
        sb3.append("&st.signature=");
        sb3.append(strM57897a);
        return sb3.toString();
    }

    /* renamed from: f */
    public final void m68412f(String str) {
        if (!this.f63158e) {
            mo68413g(str);
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(str);
        builder.setPositiveButton(getString(AbstractC17518g.f50635s), new DialogInterfaceOnClickListenerC21283a());
        builder.setNegativeButton(getString(AbstractC17518g.f50619c), new DialogInterfaceOnClickListenerC21284b(str));
        try {
            builder.show();
        } catch (RuntimeException unused) {
            mo68413g(str);
        }
    }

    /* renamed from: g */
    public abstract void mo68413g(String str);

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        HashMap map;
        super.onCreate(bundle);
        this.f63157d.clear();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f63154a = extras.getString("appId");
            this.f63155b = extras.getString(InsAccessToken.ACCESS_TOKEN);
            this.f63156c = extras.getString("session_secret_key");
            if (extras.containsKey("widget_args") && (map = (HashMap) extras.getSerializable("widget_args")) != null) {
                this.f63157d.putAll(map);
            }
            if (extras.containsKey("widget_retry_allowed")) {
                this.f63158e = extras.getBoolean("widget_retry_allowed", true);
            }
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (4 != i11) {
            return false;
        }
        m68412f(getString(mo68408b()));
        return true;
    }
}
