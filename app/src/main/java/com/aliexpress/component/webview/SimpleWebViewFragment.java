package com.aliexpress.component.webview;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.Vibrator;
import android.taobao.windvane.extra.p020uc.C0353n;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.camera.core.AbstractC0958a0;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.felin.core.refresh.PagerOptimizeSwipeRefreshLayout;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.core.network.shared.interceptors.common.MixerAbIdUtils;
import com.aliexpress.common.apibase.util.CurrencyUtil;
import com.aliexpress.common.apibase.util.JsonHashMap;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.component.webview.C7922a;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.p125uc.webview.export.DownloadListener;
import com.p125uc.webview.export.WebBackForwardList;
import com.p125uc.webview.export.WebHistoryItem;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.WebView;
import com.taobao.accs.AccsClientConfig;
import com.taobao.orange.OrangeConfig;
import com.taobao.process.interaction.utils.MonitorContants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.android.agoo.common.AgooConstants;
import p317j0.InterfaceC17370c;
import p374ku.C18780e;
import p426n7.AbstractC19397a;
import p462oi.AbstractC19674a;
import p497pq.AbstractC20265b;
import p497pq.AbstractC20269f;
import p497pq.AbstractC20270g;
import p497pq.AbstractC20271h;
import p497pq.AbstractC20280q;
import p497pq.C20277n;
import p510q7.AbstractC20389a;
import p510q7.AbstractC20391c;
import p548r9.AbstractC20693b;
import p548r9.AbstractC20694c;
import p563rq.AbstractC20857b;
import p564rr.AbstractC20866c;
import p718wq.AbstractC22815a;
import p745xh.C22991a;
import p754xq.C23030d;
import pr.AbstractC20282b;
import qa.AbstractC20415c;

@SuppressLint({"SetJavaScriptEnabled"})
/* loaded from: classes4.dex */
public class SimpleWebViewFragment extends AbstractC20265b implements C7922a.a, InterfaceC8163a {

    /* renamed from: g1 */
    public C7922a f24378g1;

    /* renamed from: h1 */
    public Vibrator f24379h1;

    /* renamed from: j1 */
    public SoundPool f24381j1;

    /* renamed from: k1 */
    public ViewGroup f24382k1;

    /* renamed from: l1 */
    public RelativeLayout f24383l1;

    /* renamed from: m1 */
    public ImageView f24384m1;

    /* renamed from: n1 */
    public TextView f24385n1;

    /* renamed from: o1 */
    public String f24386o1;

    /* renamed from: u1 */
    public PagerOptimizeSwipeRefreshLayout f24392u1;

    /* renamed from: b1 */
    public final List f24373b1 = AbstractC0958a0.m3789a(new Object[]{"ali.click", "trk.mail.ru", "aliclick.shop", "sl.aliexpress.ru", "vyxy.adj.st"});

    /* renamed from: c1 */
    public final List f24374c1 = AbstractC0958a0.m3789a(new Object[]{"survey-buyer.aliexpress.com"});

    /* renamed from: d1 */
    public WebSettings.ZoomDensity f24375d1 = null;

    /* renamed from: e1 */
    public WebSettings.LayoutAlgorithm f24376e1 = null;

    /* renamed from: f1 */
    public boolean f24377f1 = false;

    /* renamed from: i1 */
    public String f24380i1 = "";

    /* renamed from: p1 */
    public boolean f24387p1 = false;

    /* renamed from: q1 */
    public long f24388q1 = 0;

    /* renamed from: r1 */
    public long f24389r1 = 0;

    /* renamed from: s1 */
    public int f24390s1 = 0;

    /* renamed from: t1 */
    public boolean f24391t1 = false;

    /* renamed from: v1 */
    public String f24393v1 = "";

    /* renamed from: w1 */
    public int f24394w1 = 1;

    /* renamed from: x1 */
    public boolean f24395x1 = false;

    /* renamed from: y1 */
    public boolean f24396y1 = false;

    /* renamed from: z1 */
    public boolean f24397z1 = true;

    /* renamed from: A1 */
    public boolean f24369A1 = false;

    /* renamed from: B1 */
    public BroadcastReceiver f24370B1 = new C7914a();

    /* renamed from: C1 */
    public SwipeRefreshLayout.InterfaceC2817j f24371C1 = new C7915b();

    /* renamed from: D1 */
    public Handler f24372D1 = new HandlerC7921h(this);

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$a */
    public class C7914a extends BroadcastReceiver {
        public C7914a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getAction() == null || !intent.getAction().equals("com.alibaba.aliexpresshd.WEB_VIEW_ACTION")) {
                return;
            }
            String strDecode = URLDecoder.decode(intent.getStringExtra("navUrl"));
            SimpleWebViewFragment simpleWebViewFragment = SimpleWebViewFragment.this;
            simpleWebViewFragment.m29790G5(simpleWebViewFragment.m64859f5(), strDecode);
            InterfaceC17370c interfaceC17370cM66745b = AbstractC20866c.m66745b(SimpleWebViewFragment.this.m64859f5());
            SimpleWebViewFragment simpleWebViewFragment2 = SimpleWebViewFragment.this;
            AbstractC20866c.m66754k(interfaceC17370cM66745b, strDecode, simpleWebViewFragment2, simpleWebViewFragment2.m9576d2());
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$b */
    public class C7915b implements SwipeRefreshLayout.InterfaceC2817j {
        public C7915b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.InterfaceC2817j
        /* renamed from: a */
        public void mo13249a() {
            String strM29789F5 = SimpleWebViewFragment.this.m29789F5();
            SimpleWebViewFragment simpleWebViewFragment = SimpleWebViewFragment.this;
            if (simpleWebViewFragment.f59609O0 != null) {
                if (simpleWebViewFragment.f24394w1 == 2) {
                    SimpleWebViewFragment simpleWebViewFragment2 = SimpleWebViewFragment.this;
                    simpleWebViewFragment2.f59609O0.postUrl(strM29789F5, simpleWebViewFragment2.f24393v1.getBytes(Charset.defaultCharset()));
                } else {
                    SimpleWebViewFragment.this.f59609O0.loadUrl(strM29789F5);
                }
                SimpleWebViewFragment.this.f24392u1.setRefreshing(false);
            }
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$c */
    public class ViewOnLongClickListenerC7916c implements View.OnLongClickListener {
        public ViewOnLongClickListenerC7916c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            return false;
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$d */
    public class ViewOnClickListenerC7917d implements View.OnClickListener {
        public ViewOnClickListenerC7917d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SimpleWebViewFragment.this.m9576d2().m9661l1().m9772i1();
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$e */
    public class C7918e implements DownloadListener {
        public C7918e() {
        }

        @Override // com.p125uc.webview.export.DownloadListener
        public void onDownloadStart(String str, String str2, String str3, String str4, long j11) {
            try {
                SimpleWebViewFragment.this.mo9525H4(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$f */
    public class ViewOnKeyListenerC7919f implements View.OnKeyListener {
        public ViewOnKeyListenerC7919f() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i11, KeyEvent keyEvent) {
            WebHistoryItem itemAtIndex;
            String url;
            if (keyEvent.getAction() != 0 || i11 != 4 || !SimpleWebViewFragment.this.f59609O0.canGoBack()) {
                return false;
            }
            if (SimpleWebViewFragment.this.m29795K5()) {
                return true;
            }
            WebBackForwardList webBackForwardListCopyBackForwardList = SimpleWebViewFragment.this.f59609O0.copyBackForwardList();
            int currentIndex = webBackForwardListCopyBackForwardList.getCurrentIndex();
            if (currentIndex > 0 && (itemAtIndex = webBackForwardListCopyBackForwardList.getItemAtIndex(currentIndex - 1)) != null && (url = itemAtIndex.getUrl()) != null && url.contains("login.aliexpress.com/auto_login.htm")) {
                AbstractC8190i.m30867e("SimpleWebViewFragment", "onKey user back, exit webview", new Object[0]);
                return false;
            }
            String originalUrl = SimpleWebViewFragment.this.f59609O0.getOriginalUrl();
            String url2 = SimpleWebViewFragment.this.f59609O0.getUrl();
            AbstractC8190i.m30867e("SimpleWebViewFragment", "onKey orginalUrl: " + originalUrl + ", url: " + url2, new Object[0]);
            if (originalUrl != null && originalUrl.contains("login.aliexpress.com/auto_login.htm")) {
                return false;
            }
            if (originalUrl != null && url2 != null && originalUrl.equals(url2) && url2.contains("m.aliexpress.com/store/storeCoupon.htm")) {
                return false;
            }
            SimpleWebViewFragment.this.f59609O0.goBack();
            return true;
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$g */
    public class C7920g implements ValueCallback {
        public C7920g() {
        }

        @Override // android.webkit.ValueCallback
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onReceiveValue(String str) throws IOException {
            TextUtils.isEmpty(str);
            if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(str.replace("\"", "").replace("'", ""))) {
                SimpleWebViewFragment.this.f59609O0.getWVCallBackContext().fireEvent("wvBackClickEvent", "{}");
                return;
            }
            SimpleWebViewFragment.this.f24397z1 = false;
            try {
                Runtime.getRuntime().exec("input keyevent 4");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: com.aliexpress.component.webview.SimpleWebViewFragment$h */
    public static class HandlerC7921h extends Handler {

        /* renamed from: a */
        public WeakReference f24405a;

        public HandlerC7921h(SimpleWebViewFragment simpleWebViewFragment) {
            this.f24405a = new WeakReference(simpleWebViewFragment);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) this.f24405a.get();
            if (simpleWebViewFragment != null && message.what == 10) {
                SoundPool soundPool = simpleWebViewFragment.f24381j1;
                if (soundPool != null) {
                    soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
                }
                Vibrator vibrator = simpleWebViewFragment.f24379h1;
                if (vibrator != null) {
                    vibrator.vibrate(200L);
                }
                simpleWebViewFragment.m29807W5();
                try {
                    String strM29775Y5 = SimpleWebViewFragment.m29775Y5("EVENT_SHAKE", null);
                    WVUCWebView wVUCWebView = simpleWebViewFragment.f59609O0;
                    if (wVUCWebView != null) {
                        wVUCWebView.loadUrl(strM29775Y5);
                    }
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("SimpleWebViewFragment", e11, new Object[0]);
                }
            }
        }
    }

    /* renamed from: N5 */
    private void m29773N5(final String str) {
        MixerAbIdUtils.m21197f(str, new Function0() { // from class: pq.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f59644a.m29798M5(str);
            }
        });
    }

    /* renamed from: X5 */
    public static String m29774X5(String str, HashMap map) {
        HashMap mapM29441c = AbstractC7863e.m29441c(str);
        try {
            return "javascript:window['Hawe'].nativecb(" + (mapM29441c != null ? (String) mapM29441c.get("_tag") : "") + "," + AbstractC19397a.m62159c(map) + ")";
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewFragment", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: Y5 */
    public static String m29775Y5(String str, JsonHashMap jsonHashMap) {
        try {
            if (jsonHashMap == null) {
                return "javascript:window['Hawe'].nativeTrigger(\"" + str + "\")";
            }
            return "javascript:window['Hawe'].nativeTrigger(\"" + str + "\"," + AbstractC19397a.m62159c(jsonHashMap) + ")";
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewFragment", e11, new Object[0]);
            return null;
        }
    }

    /* renamed from: A5 */
    public final boolean m29784A5() {
        String host;
        String strM29787D5 = m29787D5();
        if (strM29787D5 == null || (host = Uri.parse(strM29787D5).getHost()) == null) {
            return true;
        }
        return !this.f24374c1.contains(host);
    }

    /* renamed from: B5 */
    public void m29785B5() {
        WVJsBridge.getInstance().setEnabled(false);
        this.f59615U0 = false;
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.mo9509C3(menuItem);
        }
        m9576d2().onBackPressed();
        return true;
    }

    /* renamed from: C5 */
    public void m29786C5() {
        WVJsBridge.getInstance().setEnabled(true);
        this.f59615U0 = true;
    }

    /* renamed from: D5 */
    public String m29787D5() {
        WVUCWebView wVUCWebView = this.f59609O0;
        if (wVUCWebView != null) {
            return wVUCWebView.getCurrentUrl();
        }
        return null;
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        if (m29793J5()) {
            m29786C5();
        }
        WVUCWebView wVUCWebView = this.f59609O0;
        if (wVUCWebView != null) {
            wVUCWebView.onPause();
        }
        super.mo9515E3();
        if (this.f24378g1 != null) {
            m29807W5();
        }
    }

    /* renamed from: E5 */
    public String m29788E5() {
        WVUCWebView wVUCWebView = this.f59609O0;
        if (wVUCWebView != null) {
            return wVUCWebView.getTitle();
        }
        return null;
    }

    /* renamed from: F5 */
    public String m29789F5() {
        return this.f59610P0;
    }

    /* renamed from: G5 */
    public final boolean m29790G5(WebView webView, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str != null && str.startsWith("https://m.aliexpress.com/app/sns_register.htm")) {
            HashMap mapM29443e = AbstractC7863e.m29443e(str);
            mapM29443e.put("snsRegister", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            mapM29443e.put("Command", "REGISTER");
            AbstractC22815a.m72455a(m9576d2(), mapM29443e, null);
            return true;
        }
        InterfaceC17370c interfaceC17370cM66745b = AbstractC20866c.m66745b(webView);
        m29799O5(str);
        if (!MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(Uri.parse(str).getQueryParameter("aecmd")) || !AbstractC20280q.m64888b()) {
            return AbstractC20866c.m66754k(interfaceC17370cM66745b, str, this, m9576d2());
        }
        String strM64890d = AbstractC20280q.m64890d(str, "aecmd");
        return !TextUtils.isEmpty(strM64890d) ? AbstractC20866c.m66754k(null, strM64890d, this, m9576d2()) : AbstractC20866c.m66754k(interfaceC17370cM66745b, str, this, m9576d2());
    }

    /* renamed from: H5 */
    public View m29791H5(LayoutInflater layoutInflater) {
        return layoutInflater.inflate(AbstractC20271h.f59641a, (ViewGroup) null);
    }

    @Override // p497pq.AbstractC20265b, p754xq.AbstractC23029c, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        Bundle bundleM29444f;
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onResume start ====", new Object[0]);
        if (m29793J5() && !TextUtils.isEmpty(this.f59610P0)) {
            if (AbstractC20282b.m64893b(this.f59610P0)) {
                m29786C5();
            } else {
                m29785B5();
            }
        }
        try {
            WVUCWebView wVUCWebView = this.f59609O0;
            if (wVUCWebView != null) {
                wVUCWebView.onResume();
                String str = this.f59610P0;
                if (str != null && (bundleM29444f = AbstractC7863e.m29444f(str)) != null && AbstractC8194m.m30880a("YES", bundleM29444f.getString("_reload"))) {
                    this.f59609O0.reload();
                }
                this.f59609O0.resumeTimers();
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewFragment", e11, new Object[0]);
        }
        if (this.f24378g1 != null) {
            m29806V5();
        }
        super.mo9527I3();
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onResume end ====", new Object[0]);
    }

    /* renamed from: I5 */
    public final boolean m29792I5() {
        String str = this.f24380i1;
        return str != null && str.equals("YES");
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        String str = this.f59605K0;
        if (str != null) {
            bundle.putString("PAGE_NAME", str);
        }
        String str2 = this.f59610P0;
        if (str2 != null) {
            bundle.putString("PAGE_URL", str2);
        }
    }

    /* renamed from: J5 */
    public final boolean m29793J5() {
        if (OrangeConfig.getInstance().getConfig("app_config", "webview_white_url_enable", "0").equalsIgnoreCase("1")) {
            return true;
        }
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("app_config");
        if (jSONObjectM72853l == null) {
            return false;
        }
        return "1".equalsIgnoreCase(jSONObjectM72853l.getString("webview_white_url_enable"));
    }

    @Override // p497pq.AbstractC20265b, p510q7.InterfaceC20390b
    /* renamed from: K */
    public void mo29794K(WebView webView, String str, String str2) {
        if (this.f24387p1) {
            this.f24385n1.setText(str);
        } else {
            super.mo29794K(webView, str, str2);
        }
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: K3 */
    public void mo788K3() {
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onStart start ====", new Object[0]);
        super.mo788K3();
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onStart end ====", new Object[0]);
    }

    /* renamed from: K5 */
    public boolean m29795K5() {
        if (!this.f24396y1 || !this.f24397z1) {
            return false;
        }
        this.f59609O0.evaluateJavascript("(function() {if(typeof(_windvane_backControl)!=='undefined') return _windvane_backControl(); else return 'false';})()", new C7920g());
        return true;
    }

    /* renamed from: L5 */
    public final /* synthetic */ Unit m29796L5(String str, Boolean bool) {
        m29773N5(str);
        if (!bool.booleanValue()) {
            TrackUtil.onCommitEvent("sync_cookie_failed_in_web", new HashMap());
        }
        return Unit.INSTANCE;
    }

    @Override // p497pq.InterfaceC20279p
    /* renamed from: M1 */
    public void mo29797M1(String str, String str2, WebSettings.LayoutAlgorithm layoutAlgorithm, WebSettings.ZoomDensity zoomDensity, boolean z11, String str3) {
        m29800P5(str, str2, layoutAlgorithm, zoomDensity);
        this.f24377f1 = z11;
        if (TextUtils.isEmpty(str3) || !str3.equals("YES")) {
            return;
        }
        this.f24392u1.setEnabled(true);
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onViewCreated start ====", new Object[0]);
        super.mo9538M3(view, bundle);
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onViewCreated end ====", new Object[0]);
    }

    /* renamed from: M5 */
    public final /* synthetic */ Unit m29798M5(String str) {
        if (this.f24394w1 == 2) {
            WVUCWebView wVUCWebView = this.f59609O0;
            if (wVUCWebView != null) {
                wVUCWebView.postUrl(this.f59610P0, this.f24393v1.getBytes(Charset.defaultCharset()));
            }
        } else {
            WVUCWebView wVUCWebView2 = this.f59609O0;
            if (wVUCWebView2 != null) {
                wVUCWebView2.loadUrl(str);
            }
        }
        return Unit.INSTANCE;
    }

    /* renamed from: O5 */
    public final void m29799O5(String str) {
        if (this.f24373b1.contains(Uri.parse(this.f59610P0).getHost())) {
            TrackUtil.externalUrl = str;
            AbstractC4750c.m19865a().m19831v(str);
        }
    }

    /* renamed from: P5 */
    public void m29800P5(String str, String str2, WebSettings.LayoutAlgorithm layoutAlgorithm, WebSettings.ZoomDensity zoomDensity) {
        this.f59610P0 = str;
        this.f59611Q0 = str2;
        this.f24376e1 = layoutAlgorithm;
        this.f24375d1 = zoomDensity;
        if (!m29793J5() || TextUtils.isEmpty(this.f59610P0)) {
            return;
        }
        if (AbstractC20282b.m64893b(this.f59610P0)) {
            m29786C5();
        } else {
            m29785B5();
        }
    }

    /* renamed from: Q5 */
    public void m29801Q5(boolean z11) {
        this.f24396y1 = z11;
    }

    /* renamed from: R5 */
    public void m29802R5(boolean z11) {
        this.f24395x1 = z11;
    }

    @Override // p754xq.AbstractC23029c
    /* renamed from: S4 */
    public String mo29645S4() {
        return "SimpleWebViewFragment";
    }

    /* renamed from: S5 */
    public void m29803S5(String str) {
        if (str == null) {
            str = "";
        }
        this.f24393v1 = str;
    }

    /* renamed from: T5 */
    public void m29804T5(int i11) {
        this.f24394w1 = i11;
    }

    /* renamed from: U5 */
    public void m29805U5(String str) {
        this.f24380i1 = str;
        if (this.f24378g1 == null) {
            C7922a c7922a = new C7922a(m9576d2().getApplicationContext());
            this.f24378g1 = c7922a;
            c7922a.m29814a(this);
        }
    }

    /* renamed from: V5 */
    public void m29806V5() {
        if (this.f24378g1 == null) {
            C7922a c7922a = new C7922a(m9576d2().getApplicationContext());
            this.f24378g1 = c7922a;
            c7922a.m29814a(this);
        }
        this.f24378g1.m29815b();
    }

    /* renamed from: W5 */
    public void m29807W5() {
        C7922a c7922a = this.f24378g1;
        if (c7922a != null) {
            c7922a.m29816c();
        }
    }

    @Override // p497pq.InterfaceC20279p
    /* renamed from: f0 */
    public void mo29808f0() {
        ActionBar actionBarM72936U4;
        if (this.f24378g1 != null) {
            m29807W5();
        }
        if (this.f24376e1 != null) {
            this.f59609O0.getSettings().setLayoutAlgorithm(this.f24376e1);
        }
        if (m72936U4() != null && this.f59611Q0 != null && this.f59613S0 && (actionBarM72936U4 = m72936U4()) != null) {
            actionBarM72936U4.mo1300z(this.f59611Q0);
        }
        if (this.f24377f1 && this.f59609O0.isVerticalScrollBarEnabled()) {
            this.f59609O0.setVerticalScrollBarEnabled(false);
        }
        String str = this.f59610P0;
        if (str != null) {
            if (str.contains("_needScales=YES")) {
                this.f59607M0 = true;
            }
            final String htmlUrlForCurrency = CurrencyUtil.getHtmlUrlForCurrency(this.f59610P0);
            if (this.f24395x1) {
                C4855e.f17346a.m20250g().m20230k(new Function1() { // from class: pq.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return this.f59642a.m29796L5(htmlUrlForCurrency, (Boolean) obj);
                    }
                });
            } else {
                m29773N5(htmlUrlForCurrency);
            }
            m64864l5(htmlUrlForCurrency);
        }
    }

    @Override // p497pq.AbstractC20265b
    /* renamed from: g5 */
    public boolean mo29809g5() {
        return super.mo29809g5() && m29812z5() && m29784A5();
    }

    @Override // p497pq.InterfaceC20279p
    /* renamed from: i0 */
    public void mo29810i0(String str) {
        try {
            JsonHashMap jsonHashMap = new JsonHashMap();
            JsonHashMap jsonHashMap2 = new JsonHashMap();
            JsonHashMap jsonHashMap3 = new JsonHashMap();
            jsonHashMap2.put("code", "200");
            jsonHashMap2.put(MonitorContants.MonitorConstantsCallName, "success");
            jsonHashMap3.put("status", str);
            jsonHashMap.put("head", jsonHashMap2);
            jsonHashMap.put(AgooConstants.MESSAGE_BODY, jsonHashMap3);
            String strM29775Y5 = m29775Y5("EVENT_LEAVEPAGE", jsonHashMap);
            m29774X5("EVENT_LEAVEPAGE", jsonHashMap);
            if ("enter".equals(str)) {
                strM29775Y5 = m29775Y5("EVENT_ENTERPAGE", jsonHashMap);
                m29774X5("EVENT_ENTERPAGE", jsonHashMap);
            }
            if (this.f59609O0 != null) {
                AbstractC8190i.m30865c("SimpleWebViewFragment", strM29775Y5, new Object[0]);
                if (this.f24394w1 == 2) {
                    this.f59609O0.postUrl(strM29775Y5, this.f24393v1.getBytes(Charset.defaultCharset()));
                } else {
                    this.f59609O0.loadUrl(strM29775Y5);
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewFragment", e11, new Object[0]);
        }
    }

    @Override // p497pq.AbstractC20265b, p510q7.InterfaceC20390b
    /* renamed from: i1 */
    public void mo29811i1(WebView webView, int i11, String str) {
        MixerAbIdUtils.m21198g(webView.getUrl());
        if (i11 == 100) {
            C23030d.m72944c(this, m29787D5() == null ? null : AbstractC19674a.m62812b(m29787D5()));
        }
        ProgressBar progressBar = this.f59617W0;
        if (progressBar != null) {
            progressBar.setProgress(i11);
            if (i11 == 100) {
                this.f59617W0.setVisibility(8);
            } else if (i11 == 0) {
                this.f59617W0.setVisibility(0);
            }
        }
        super.mo29811i1(webView, i11, str);
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onActivityCreated start ====", new Object[0]);
        super.mo9592i3(bundle);
        ActionBar actionBarM72936U4 = m72936U4();
        if (actionBarM72936U4 != null) {
            actionBarM72936U4.mo1295u(false);
            actionBarM72936U4.mo1294t(true);
        }
        try {
            String host = Uri.parse(this.f59610P0).getHost();
            if (host != null && (host.equals("vyxy.adj.st") || host.equals(Constants.AUTHORITY))) {
                WVUCWebView wVUCWebView = this.f59609O0;
                wVUCWebView.setUserAgentString(wVUCWebView.getUserAgentString().replace(" Version/4.0", ""));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        mo29808f0();
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onActivityCreated end ====", new Object[0]);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: j3 */
    public void mo9595j3(int i11, int i12, Intent intent) {
        WVUCWebView wVUCWebView = this.f59609O0;
        if (wVUCWebView != null) {
            wVUCWebView.onActivityResult(i11, i12, intent);
        }
    }

    @Override // com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: k3 */
    public void mo9598k3(Activity activity) {
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onAttach start ====", new Object[0]);
        super.mo9598k3(activity);
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onAttach end ====", new Object[0]);
    }

    @Override // p497pq.AbstractC20265b, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        if (C18780e.m60429b().m60430a().mo30726d()) {
            AbstractC20693b.m66196a(m9576d2().getApplicationContext(), this.f24370B1, "com.alibaba.aliexpresshd.WEB_VIEW_ACTION");
        }
        this.f24389r1 = System.currentTimeMillis();
        if (m29792I5()) {
            try {
                SoundPool soundPool = new SoundPool(10, 1, 5);
                this.f24381j1 = soundPool;
                soundPool.load(m9576d2(), AbstractC20415c.f60126a, 1);
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
        if (bundle != null) {
            String string = bundle.getString("PAGE_NAME");
            this.f59605K0 = string;
            if (string == null) {
                this.f59605K0 = "";
            }
            String string2 = bundle.getString("PAGE_URL");
            this.f59610P0 = string2;
            if (string2 == null) {
                this.f59610P0 = "";
            }
        }
        m9507B4(true);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(EventBean eventBean) {
    }

    @Override // com.aliexpress.component.webview.C7922a.a
    public void onShake() {
        Message messageObtainMessage = this.f24372D1.obtainMessage();
        messageObtainMessage.what = 10;
        this.f24372D1.sendMessage(messageObtainMessage);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    @Override // androidx.fragment.app.Fragment
    /* renamed from: p3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.animation.Animation mo9612p3(int r10, boolean r11, int r12) {
        /*
            r9 = this;
            boolean r0 = r9.f24387p1
            if (r0 != 0) goto L9
            android.view.animation.Animation r10 = super.mo9612p3(r10, r11, r12)
            return r10
        L9:
            r12 = 4097(0x1001, float:5.741E-42)
            if (r10 != r12) goto L1e
            if (r11 == 0) goto L33
            android.view.animation.TranslateAnimation r0 = new android.view.animation.TranslateAnimation
            r7 = 1
            r8 = 0
            r1 = 1
            r2 = 0
            r3 = 1
            r4 = 0
            r5 = 1
            r6 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L34
        L1e:
            r12 = 8194(0x2002, float:1.1482E-41)
            if (r10 != r12) goto L33
            if (r11 != 0) goto L33
            android.view.animation.TranslateAnimation r0 = new android.view.animation.TranslateAnimation
            r7 = 1
            r8 = 1065353216(0x3f800000, float:1.0)
            r1 = 1
            r2 = 0
            r3 = 1
            r4 = 0
            r5 = 1
            r6 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L34
        L33:
            r0 = 0
        L34:
            if (r0 != 0) goto L3c
            android.view.animation.TranslateAnimation r0 = new android.view.animation.TranslateAnimation
            r10 = 0
            r0.<init>(r10, r10, r10, r10)
        L3c:
            r10 = 300(0x12c, double:1.48E-321)
            r0.setDuration(r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.component.webview.SimpleWebViewFragment.mo9612p3(int, boolean, int):android.view.animation.Animation");
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Resources.NotFoundException {
        int iComplexToDimensionPixelSize;
        int dimensionPixelOffset;
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onCreateView start ====", new Object[0]);
        if (m29792I5()) {
            C7922a c7922a = new C7922a(m9576d2().getApplicationContext());
            this.f24378g1 = c7922a;
            c7922a.m29814a(this);
            this.f24379h1 = (Vibrator) m9576d2().getSystemService("vibrator");
        }
        ViewGroup viewGroup2 = (ViewGroup) m29791H5(layoutInflater);
        this.f24382k1 = viewGroup2;
        this.f59617W0 = (ProgressBar) viewGroup2.findViewById(AbstractC20270g.f59638d);
        this.f59609O0 = (WVUCWebView) this.f24382k1.findViewById(AbstractC20270g.f59640f);
        this.f59609O0.getWvUIModel().m56559g(new TextView(m9576d2()));
        this.f59609O0.setOnLongClickListener(new ViewOnLongClickListenerC7916c());
        PagerOptimizeSwipeRefreshLayout pagerOptimizeSwipeRefreshLayout = (PagerOptimizeSwipeRefreshLayout) this.f24382k1.findViewById(AbstractC20270g.f59639e);
        this.f24392u1 = pagerOptimizeSwipeRefreshLayout;
        pagerOptimizeSwipeRefreshLayout.setColorSchemeResources(AbstractC20857b.f61728c, AbstractC20857b.f61729d, AbstractC20857b.f61730e);
        this.f24392u1.setEnabled(false);
        if (this.f24387p1) {
            TypedValue typedValue = new TypedValue();
            if (m9576d2() != null) {
                dimensionPixelOffset = m9520G2().getDimensionPixelOffset(AbstractC20269f.f59634b);
                iComplexToDimensionPixelSize = (m9576d2() == null || m9576d2().getTheme() == null || !m9576d2().getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) ? 0 : TypedValue.complexToDimensionPixelSize(typedValue.data, m9520G2().getDisplayMetrics());
                if (iComplexToDimensionPixelSize <= 0) {
                    iComplexToDimensionPixelSize = m9520G2().getDimensionPixelOffset(AbstractC20269f.f59633a);
                }
            } else {
                iComplexToDimensionPixelSize = 0;
                dimensionPixelOffset = 0;
            }
            this.f24382k1.setBackgroundColor(m9520G2().getColor(AbstractC20857b.f61727b));
            RelativeLayout relativeLayout = (RelativeLayout) this.f24382k1.findViewById(AbstractC20270g.f59637c);
            this.f24383l1 = relativeLayout;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
                this.f24384m1 = (ImageView) this.f24382k1.findViewById(AbstractC20270g.f59635a);
                this.f24385n1 = (TextView) this.f24382k1.findViewById(AbstractC20270g.f59636b);
                String str = this.f24386o1;
                if (str != null && !TextUtils.isEmpty(str)) {
                    this.f24385n1.setText(this.f24386o1);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
                layoutParams.setMargins(0, dimensionPixelOffset + iComplexToDimensionPixelSize, 0, 0);
                this.f24392u1.setLayoutParams(layoutParams);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                layoutParams2.setMargins(0, AbstractC8182a.m30822a(m9576d2(), 44.0f), 0, 0);
                this.f59609O0.setLayoutParams(layoutParams2);
                this.f24384m1.setOnClickListener(new ViewOnClickListenerC7917d());
            }
        }
        this.f24392u1.setOnRefreshListener(this.f24371C1);
        this.f59609O0.getSettings().setSavePassword(false);
        this.f59609O0.removeJavascriptInterface("searchBoxJavaBridge_");
        this.f59609O0.removeJavascriptInterface("accessibility");
        this.f59609O0.removeJavascriptInterface("accessibilityTraversal");
        if (m9562Y2()) {
            HashMap map = new HashMap();
            TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
            if (trafficService != null) {
                map.put("useragent", trafficService.getUA2(this.f59609O0) + " AER");
            }
            map.put("javascript", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("zoomdensity", "medium");
            map.put("domstorage", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("cachemode", AccsClientConfig.DEFAULT_CONFIGTAG);
            map.put("appcache", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            map.put("appcachepath", m9576d2().getApplicationContext().getCacheDir().getPath());
            AbstractC20389a.m65283a(this.f59609O0, map);
            this.f59609O0.getSettings().setMixedContentMode(0);
        }
        AbstractC20389a.m65285c(this.f59609O0, new C0353n(m9619r4()));
        AbstractC20389a.m65284b(this.f59609O0, m64858e5());
        AbstractC20391c.m65286a(this.f59609O0, new C7918e());
        AbstractC20391c.m65287b(this.f59609O0, new ViewOnKeyListenerC7919f());
        if (this.f59616V0) {
            this.f59609O0.setVerticalScrollBarEnabled(false);
        }
        AbstractC8190i.m30867e("Route.SimpleWebViewFragment", "==== onCreateView end ====", new Object[0]);
        return this.f24382k1;
    }

    @Override // p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        SoundPool soundPool = this.f24381j1;
        if (soundPool != null) {
            soundPool.release();
        }
        WVUCWebView wVUCWebView = this.f59609O0;
        if (wVUCWebView != null) {
            wVUCWebView.setVisibility(8);
            this.f59609O0.removeAllViews();
            if (this.f59609O0.getParent() != null) {
                ((ViewGroup) this.f59609O0.getParent()).removeView(this.f59609O0);
            }
            this.f59609O0.loadUrl("about:blank");
            this.f59609O0.destroy();
            this.f59609O0 = null;
        }
        EventCenter.m30729a().m30737i(this);
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build("webView_destory", 3), 1));
        if (C18780e.m60429b().m60430a().mo30726d()) {
            AbstractC20693b.m66197b(m9576d2().getApplicationContext(), this.f24370B1);
        }
        MixerAbIdUtils.m21199j();
        try {
            super.mo9624t3();
        } catch (Exception unused) {
        }
    }

    /* renamed from: z5 */
    public final boolean m29812z5() {
        return this.f24390s1 >= C20277n.m64879e(this.f59610P0);
    }
}
