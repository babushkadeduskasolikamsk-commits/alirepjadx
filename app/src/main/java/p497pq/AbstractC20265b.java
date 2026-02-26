package p497pq;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.webkit.ConsoleMessage;
import android.widget.ProgressBar;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import com.alibaba.aliexpress.painter.util.AbstractC4103h;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.google.gson.Gson;
import com.p125uc.webview.export.GeolocationPermissions;
import com.p125uc.webview.export.JsPromptResult;
import com.p125uc.webview.export.JsResult;
import com.p125uc.webview.export.WebChromeClient;
import com.p125uc.webview.export.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;
import p510q7.InterfaceC20390b;
import p564rr.AbstractC20866c;
import p745xh.C22991a;
import p754xq.AbstractC23029c;

/* renamed from: pq.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20265b extends AbstractC23029c implements InterfaceC20390b, InterfaceC20279p {

    /* renamed from: L0 */
    public Map f59606L0;

    /* renamed from: O0 */
    public WVUCWebView f59609O0;

    /* renamed from: P0 */
    public String f59610P0;

    /* renamed from: Q0 */
    public CharSequence f59611Q0;

    /* renamed from: W0 */
    public ProgressBar f59617W0;

    /* renamed from: X0 */
    public boolean f59618X0;

    /* renamed from: Y0 */
    public c f59619Y0;

    /* renamed from: Z0 */
    public String f59620Z0;

    /* renamed from: J0 */
    public boolean f59604J0 = false;

    /* renamed from: K0 */
    public String f59605K0 = "";

    /* renamed from: M0 */
    public boolean f59607M0 = false;

    /* renamed from: N0 */
    public boolean f59608N0 = false;

    /* renamed from: R0 */
    public boolean f59612R0 = true;

    /* renamed from: S0 */
    public boolean f59613S0 = true;

    /* renamed from: T0 */
    public final String f59614T0 = "BaseWebViewFragment";

    /* renamed from: U0 */
    public boolean f59615U0 = true;

    /* renamed from: V0 */
    public boolean f59616V0 = false;

    /* renamed from: a1 */
    public final Gson f59621a1 = new Gson();

    /* renamed from: pq.b$a */
    public class a extends AbstractC20267d {
        public a(InterfaceC20390b interfaceC20390b, Activity activity) {
            super(interfaceC20390b, activity);
        }

        @Override // android.taobao.windvane.extra.p020uc.C0352m, com.p125uc.webview.export.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            if (consoleMessage.messageLevel().equals(ConsoleMessage.MessageLevel.ERROR)) {
                AbstractC4103h.m17324b("BaseWebViewFragment", "onConsoleMessage", new Exception("BL-2579 Console message: [\n message=" + consoleMessage.message() + ";\n line=" + consoleMessage.lineNumber() + ";\n sourceId=" + consoleMessage.sourceId() + "\n]"), new Object[0]);
            }
            return super.onConsoleMessage(consoleMessage);
        }

        @Override // com.p125uc.webview.export.WebChromeClient
        public void onGeolocationPermissionsHidePrompt() {
            super.onGeolocationPermissionsHidePrompt();
            AbstractC20265b.this.f59619Y0 = null;
        }

        @Override // android.taobao.windvane.extra.p020uc.C0352m, com.p125uc.webview.export.WebChromeClient
        public void onGeolocationPermissionsShowPrompt(final String str, final GeolocationPermissions.Callback callback) {
            if (AbstractC20265b.this.m64860h5()) {
                callback.invoke(str, true, false);
                return;
            }
            AbstractC20265b.this.f59619Y0 = new c() { // from class: pq.a
                @Override // p497pq.AbstractC20265b.c
                /* renamed from: a */
                public final void mo64852a(boolean z11) {
                    callback.invoke(str, z11, false);
                }
            };
            AbstractC20265b.this.m9610o4(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 0);
        }
    }

    /* renamed from: pq.b$b */
    public class b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ JsResult f59623a;

        public b(JsResult jsResult) {
            this.f59623a = jsResult;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            this.f59623a.confirm();
        }
    }

    /* renamed from: pq.b$c */
    public interface c {
        /* renamed from: a */
        void mo64852a(boolean z11);
    }

    @Override // p510q7.InterfaceC20390b
    /* renamed from: D0 */
    public boolean mo64855D0(WebView webView, String str, String str2, JsResult jsResult, String str3) {
        try {
            if (m9576d2() == null || m9576d2().isFinishing()) {
                return true;
            }
            AlertDialog.Builder positiveButton = new AlertDialog.Builder(m9576d2()).setMessage(str2).setPositiveButton("OK", new b(jsResult));
            positiveButton.setCancelable(false);
            positiveButton.create();
            positiveButton.show();
            return true;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("BaseWebViewFragment", e11, new Object[0]);
            return true;
        }
    }

    @Override // p510q7.InterfaceC20390b
    /* renamed from: D1 */
    public boolean mo64856D1(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult, String str4) {
        if (this.f59615U0 && str3 != null && str3.equals("hw_aecmd:")) {
            try {
                AbstractC20866c.m66754k(AbstractC20866c.m66745b(webView), str2, this, m9576d2());
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
            jsPromptResult.confirm("");
            return true;
        }
        if (str3 == null || !str3.equals("hw_native:")) {
            return false;
        }
        jsPromptResult.confirm("");
        mo29808f0();
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        return this.f59606L0;
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        m64861i5();
    }

    /* renamed from: K */
    public void mo29794K(WebView webView, String str, String str2) {
        if (this.f59612R0 && this.f59613S0 && m9576d2() != null) {
            this.f59611Q0 = str;
            ActionBar actionBarM72936U4 = m72936U4();
            CharSequence charSequence = this.f59611Q0;
            if (charSequence == null || actionBarM72936U4 == null) {
                return;
            }
            actionBarM72936U4.mo1300z(charSequence);
        }
    }

    /* renamed from: d5 */
    public final List m64857d5() {
        JSONArray jSONArray;
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("reload_web_view_urls_2");
        if (jSONObjectM72853l != null && (jSONArray = jSONObjectM72853l.getJSONArray("urls")) != null) {
            Iterator<Object> it = jSONArray.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
        }
        return arrayList;
    }

    /* renamed from: e5 */
    public WebChromeClient m64858e5() {
        return new a(this, mo17147N1());
    }

    /* renamed from: f5 */
    public WebView m64859f5() {
        return this.f59609O0;
    }

    /* renamed from: g5 */
    public boolean mo29809g5() {
        return this.f59618X0;
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return this.f59605K0;
    }

    /* renamed from: h5 */
    public final boolean m64860h5() {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        return (ContextCompat.m6897a(m9619r4(), "android.permission.ACCESS_FINE_LOCATION") == 0) || (ContextCompat.m6897a(m9619r4(), "android.permission.ACCESS_COARSE_LOCATION") == 0);
    }

    /* renamed from: i5 */
    public final void m64861i5() {
        String strM30716a = AbstractC8160a.m30716a();
        if (Objects.equals(strM30716a, this.f59620Z0)) {
            return;
        }
        List listM64857d5 = m64857d5();
        String url = this.f59609O0.getUrl();
        if (m64869q5(url, listM64857d5)) {
            this.f59609O0.loadUrl(url);
            this.f59620Z0 = strM30716a;
        }
    }

    /* renamed from: j5 */
    public void m64862j5(boolean z11) {
        this.f59618X0 = z11;
    }

    /* renamed from: k5 */
    public void m64863k5(boolean z11) {
        WVUCWebView wVUCWebView;
        this.f59616V0 = z11;
        if (!z11 || (wVUCWebView = this.f59609O0) == null) {
            return;
        }
        wVUCWebView.setVerticalScrollBarEnabled(false);
    }

    /* renamed from: l5 */
    public void m64864l5(String str) {
        this.f59605K0 = str;
    }

    /* renamed from: m5 */
    public void m64865m5(boolean z11) {
        ActionBar actionBarM72936U4;
        this.f59613S0 = z11;
        if (m72936U4() == null || z11 || (actionBarM72936U4 = m72936U4()) == null) {
            return;
        }
        actionBarM72936U4.mo1300z("");
    }

    /* renamed from: n5 */
    public void m64866n5(boolean z11) {
        this.f59612R0 = z11;
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return this.f59604J0;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f59620Z0 = AbstractC8160a.m30716a();
    }

    /* renamed from: o5 */
    public void m64867o5() {
        this.f59609O0.getSettings().setSupportZoom(this.f59607M0);
        this.f59609O0.getSettings().setBuiltInZoomControls(this.f59608N0);
        this.f59609O0.getSettings().setUseWideViewPort(true);
        this.f59609O0.getSettings().setLoadWithOverviewMode(true);
    }

    @Override // androidx.fragment.app.Fragment, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        c cVar;
        super.onRequestPermissionsResult(i11, strArr, iArr);
        if (i11 != 0 || (cVar = this.f59619Y0) == null) {
            return;
        }
        cVar.mo64852a(m64860h5());
        this.f59619Y0 = null;
    }

    /* renamed from: p5 */
    public void m64868p5(boolean z11, boolean z12) {
        this.f59607M0 = z11;
        this.f59608N0 = z12;
        m64867o5();
    }

    /* renamed from: q5 */
    public final boolean m64869q5(String str, List list) {
        if (str == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str2 != null && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i1 */
    public void mo29811i1(WebView webView, int i11, String str) {
    }
}
