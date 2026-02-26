package p720wt;

import android.os.Bundle;
import android.os.Handler;
import android.taobao.windvane.webview.WVWebView;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.utils.AbstractC8190i;
import java.net.URLEncoder;
import java.util.Locale;
import mr.AbstractC19203a;
import p317j0.InterfaceC17370c;
import p548r9.AbstractC20694c;
import p564rr.AbstractC20866c;
import p754xq.AbstractC23029c;
import p821zn.AbstractC23429a;

/* renamed from: wt.j */
/* loaded from: classes4.dex */
public class C22829j extends AbstractC23029c {

    /* renamed from: J0 */
    public WVWebView f67752J0;

    /* renamed from: K0 */
    public String f67753K0 = "";

    /* renamed from: L0 */
    public ProgressBar f67754L0;

    /* renamed from: wt.j$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f67755a;

        public a(String str) {
            this.f67755a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C22829j.this.f67752J0 != null) {
                C22829j.this.f67752J0.loadUrl(this.f67755a);
            }
        }
    }

    /* renamed from: wt.j$b */
    public class b extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            try {
                C22829j.this.m72467h5();
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i11, String str, String str2) {
            super.onReceivedError(webView, i11, str, str2);
            AbstractC8190i.m30867e("WebViewTranslateFragment", "onReceivedError:" + str2, new Object[0]);
            try {
                if (C22829j.this.m9562Y2()) {
                    AbstractC19203a.m61508a("WEBVIEW_MODULE", "WebViewTranslateFragment", new AkInvokeException(i11, str, str2));
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("WebViewTranslateFragment", e11, new Object[0]);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            try {
                InterfaceC17370c interfaceC17370cM66746c = AbstractC20866c.m66746c(webView);
                C22829j c22829j = C22829j.this;
                return AbstractC20866c.m66754k(interfaceC17370cM66746c, str, c22829j, c22829j.m9576d2());
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
                return false;
            }
        }

        public b() {
        }
    }

    /* renamed from: d5 */
    public static void m72463d5(WebView webView) {
        try {
            webView.stopLoading();
            webView.clearFormData();
            webView.clearAnimation();
            webView.clearDisappearingChildren();
            webView.clearView();
            webView.clearHistory();
            webView.destroyDrawingCache();
            webView.freeMemory();
            webView.destroy();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.mo9509C3(menuItem);
        }
        m72935T4().onBackPressed();
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        WVWebView wVWebView = this.f67752J0;
        if (wVWebView != null) {
            wVWebView.pauseTimers();
        }
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        WVWebView wVWebView = this.f67752J0;
        if (wVWebView != null) {
            wVWebView.resumeTimers();
        }
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "WebViewTranslateFragment";
    }

    /* renamed from: e5 */
    public void m72464e5(String str) {
        this.f67753K0 = str;
    }

    /* renamed from: f5 */
    public final void m72465f5() {
        if (this.f67753K0 != null) {
            try {
                new Locale(C4886a.m20334a());
                new Handler().postDelayed(new a("https://translate.google.com/#view=home&op=translate&sl=auto&tl=auto&text=" + URLEncoder.encode(this.f67753K0, Constants.ENCODING)), 200L);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: g5 */
    public final void m72466g5() {
        ProgressBar progressBar = this.f67754L0;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "WebViewTranslate";
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        return "10821170";
    }

    /* renamed from: h5 */
    public final void m72467h5() {
        ProgressBar progressBar = this.f67754L0;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        m72466g5();
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        m9507B4(true);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
        menu.clear();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.mo9621s3(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(AbstractC22822c.f67742e, (ViewGroup) null);
        this.f67752J0 = (WVWebView) viewInflate.findViewById(AbstractC22821b.f67737o);
        this.f67754L0 = (ProgressBar) viewInflate.findViewById(AbstractC22821b.f67728f);
        this.f67752J0.setVerticalScrollBarEnabled(false);
        WebSettings settings = this.f67752J0.getSettings();
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        settings.setUserAgentString(trafficService != null ? trafficService.getUA(this.f67752J0) : "");
        this.f67752J0.getSettings().setJavaScriptEnabled(true);
        this.f67752J0.getSettings().setCacheMode(2);
        this.f67752J0.getSettings().setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
        this.f67752J0.getSettings().setDomStorageEnabled(true);
        this.f67752J0.getSettings().setSavePassword(false);
        this.f67752J0.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f67752J0.removeJavascriptInterface("accessibility");
        this.f67752J0.removeJavascriptInterface("accessibilityTraversal");
        this.f67752J0.setWebViewClient(AbstractC23429a.m74147a(new b(), "translate_web_page_open"));
        m72465f5();
        return viewInflate;
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        WVWebView wVWebView = this.f67752J0;
        if (wVWebView != null) {
            m72463d5(wVWebView);
        }
    }
}
