package com.aliexpress.module.webview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import com.aliexpress.framework.base.AEBaseOverFlowActivity;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.framework.module.adapter.OverflowAdapter;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.media.MessageID;
import com.taobao.accs.AccsClientConfig;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p317j0.InterfaceC17370c;
import p497pq.AbstractC20278o;
import p548r9.AbstractC20694c;
import p563rq.AbstractC20856a;
import p564rr.AbstractC20866c;
import p603s7.AbstractC21454c;
import p603s7.C21457f;
import p603s7.C21458g;
import p603s7.InterfaceC21455d;
import p603s7.InterfaceC21456e;
import p720wt.AbstractC22821b;
import p720wt.AbstractC22822c;
import p720wt.AbstractC22823d;
import p821zn.AbstractC23429a;

@Metadata(m57990d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\b\u0004\n\u0002\b\u0005*\u00029=\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0003R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010$R\u0016\u0010*\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010,\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)R\u0016\u0010.\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010)R\u0016\u00100\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010)R\u0016\u00102\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010)R\u0016\u00104\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010)R\u0016\u00106\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010)R\u0018\u00108\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010$R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?¨\u0006A"}, m57991d2 = {"Lcom/aliexpress/module/webview/SimpleLocalWebViewActivity;", "Lcom/aliexpress/framework/base/AEBaseOverFlowActivity;", "<init>", "()V", "", "N2", "O2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "onPostResume", MessageID.onPause, "onDestroy", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "Lcom/aliexpress/framework/module/adapter/OverflowAdapter$OverflowType;", "L2", "()Lcom/aliexpress/framework/module/adapter/OverflowAdapter$OverflowType;", "onBackPressed", "P2", "M2", "Landroid/taobao/windvane/webview/WVWebView;", "r0", "Landroid/taobao/windvane/webview/WVWebView;", "webView", "", "s0", "Ljava/lang/String;", "data", "t0", ShareConstants.SHARE_TITLE, "u0", "Z", "showTitle", "v0", "fullscreen", "w0", "withCloseIcon", "x0", "isShowMenu", "y0", "scrollHidden", "z0", "isSupportZoom", "A0", "showBuiltInZoomControls", "B0", "headerColor", "com/aliexpress/module/webview/SimpleLocalWebViewActivity$b", "C0", "Lcom/aliexpress/module/webview/SimpleLocalWebViewActivity$b;", "webViewClientInterface", "com/aliexpress/module/webview/SimpleLocalWebViewActivity$a", "D0", "Lcom/aliexpress/module/webview/SimpleLocalWebViewActivity$a;", "webViewChromeClientInterface", "module-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class SimpleLocalWebViewActivity extends AEBaseOverFlowActivity {

    /* renamed from: B0, reason: from kotlin metadata */
    public String headerColor;

    /* renamed from: r0, reason: from kotlin metadata */
    public WVWebView webView;

    /* renamed from: s0, reason: from kotlin metadata */
    public String data;

    /* renamed from: t0, reason: from kotlin metadata */
    public String title;

    /* renamed from: u0, reason: from kotlin metadata */
    public boolean showTitle;

    /* renamed from: v0, reason: from kotlin metadata */
    public boolean fullscreen;

    /* renamed from: w0, reason: from kotlin metadata */
    public boolean withCloseIcon;

    /* renamed from: x0, reason: from kotlin metadata */
    public boolean isShowMenu;

    /* renamed from: y0, reason: from kotlin metadata */
    public boolean scrollHidden;

    /* renamed from: z0, reason: from kotlin metadata */
    public boolean isSupportZoom;

    /* renamed from: A0, reason: from kotlin metadata */
    public boolean showBuiltInZoomControls = true;

    /* renamed from: C0, reason: from kotlin metadata */
    public final C8137b webViewClientInterface = new C8137b();

    /* renamed from: D0, reason: from kotlin metadata */
    public final C8136a webViewChromeClientInterface = new C8136a();

    /* renamed from: com.aliexpress.module.webview.SimpleLocalWebViewActivity$a */
    public static final class C8136a implements InterfaceC21455d {
        public C8136a() {
        }

        @Override // p603s7.InterfaceC21455d
        /* renamed from: a */
        public boolean mo30607a(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult, String str4) {
            InterfaceC17370c interfaceC17370cM66746c = AbstractC20866c.m66746c(webView);
            Intrinsics.checkNotNullExpressionValue(interfaceC17370cM66746c, "convertWvWebViewToIWVWebView(...)");
            return AbstractC20866c.m66752i(interfaceC17370cM66746c, str, str2, str3, jsPromptResult, SimpleLocalWebViewActivity.this);
        }

        @Override // p603s7.InterfaceC21455d
        /* renamed from: b */
        public boolean mo30608b(WebView webView, String str, String str2, JsResult jsResult, String str3) {
            return false;
        }

        @Override // p603s7.InterfaceC21455d
        /* renamed from: c */
        public void mo30609c(WebView webView, int i11, String str) {
        }

        @Override // p603s7.InterfaceC21455d
        /* renamed from: d */
        public void mo30610d(WebView webView, String str, String str2) {
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleLocalWebViewActivity$b */
    public static final class C8137b implements InterfaceC21456e {
        public C8137b() {
        }

        @Override // p603s7.InterfaceC21456e
        /* renamed from: a */
        public void mo30611a(WebView webView, int i11, String str, String str2, String str3) {
        }

        @Override // p603s7.InterfaceC21456e
        /* renamed from: b */
        public void mo30612b(WebView webView, String str, String str2) {
        }

        @Override // p603s7.InterfaceC21456e
        /* renamed from: c */
        public void mo30613c(WebView webView, String str, String str2) {
        }

        @Override // p603s7.InterfaceC21456e
        /* renamed from: d */
        public boolean mo30614d(WebView webView, String str, String str2) {
            Context context;
            if (webView != null) {
                try {
                    context = webView.getContext();
                } catch (Throwable th2) {
                    AbstractC8190i.m30866d(SimpleLocalWebViewActivity.this.f24421K, th2, new Object[0]);
                    return false;
                }
            } else {
                context = null;
            }
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity == null) {
                return false;
            }
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            InterfaceC17370c interfaceC17370cM66746c = AbstractC20866c.m66746c(webView);
            Intrinsics.checkNotNullExpressionValue(interfaceC17370cM66746c, "convertWvWebViewToIWVWebView(...)");
            return AbstractC20866c.m66754k(interfaceC17370cM66746c, str, null, activity);
        }
    }

    /* renamed from: N2 */
    private final void m30603N2() {
        WVWebView wVWebView = (WVWebView) findViewById(AbstractC22821b.f67736n);
        wVWebView.getSettings().setSavePassword(false);
        wVWebView.getSettings().setSupportZoom(this.isSupportZoom);
        wVWebView.getSettings().setBuiltInZoomControls(this.showBuiltInZoomControls);
        wVWebView.getSettings().setUseWideViewPort(true);
        wVWebView.getSettings().setLoadWithOverviewMode(true);
        wVWebView.getSettings().setMixedContentMode(0);
        wVWebView.setVerticalScrollBarEnabled(this.scrollHidden);
        wVWebView.removeJavascriptInterface("searchBoxJavaBridge_");
        wVWebView.removeJavascriptInterface("accessibility");
        wVWebView.removeJavascriptInterface("accessibilityTraversal");
        HashMap map = new HashMap();
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            map.put("useragent", trafficService.getUA(wVWebView));
        }
        map.put("javascript", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("zoomdensity", "medium");
        map.put("domstorage", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
        map.put("cachemode", AccsClientConfig.DEFAULT_CONFIGTAG);
        AbstractC21454c.m68880a(wVWebView, map);
        C21458g c21458g = new C21458g(this);
        c21458g.m68883b(this.webViewClientInterface);
        AbstractC21454c.m68882c(wVWebView, AbstractC23429a.m74147a(c21458g, "simple_social_web_page_open"));
        AbstractC21454c.m68881b(wVWebView, new C21457f(this.webViewChromeClientInterface));
        this.webView = wVWebView;
    }

    /* renamed from: O2 */
    private final void m30604O2() {
        WVWebView wVWebView;
        String str = this.data;
        if (str == null || (wVWebView = this.webView) == null) {
            return;
        }
        wVWebView.loadData(str, "text/html", OConstant.UTF_8);
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity
    /* renamed from: L2 */
    public OverflowAdapter.OverflowType mo29819L2() {
        return OverflowAdapter.OverflowType.WithOutCard;
    }

    /* renamed from: M2 */
    public final void m30605M2() {
        Intent intent = getIntent();
        if (intent != null) {
            this.data = intent.getStringExtra("INTENT_EXTRA_DATA");
            this.title = intent.getStringExtra("_title");
            this.showTitle = intent.getBooleanExtra("showTitleFromWeb", false);
            String stringExtra = intent.getStringExtra("_fullscreenMode");
            this.fullscreen = stringExtra != null ? Boolean.parseBoolean(stringExtra) : false;
            this.headerColor = intent.getStringExtra("header_color");
            String stringExtra2 = intent.getStringExtra("_scrollHiden");
            this.scrollHidden = stringExtra2 != null ? Boolean.parseBoolean(stringExtra2) : false;
            this.isSupportZoom = intent.getBooleanExtra("isSupportZoom", false);
            this.showBuiltInZoomControls = intent.getBooleanExtra("showBuiltInZoomControls", true);
            this.withCloseIcon = intent.getBooleanExtra("withCloseIcon", false);
            this.isShowMenu = intent.getBooleanExtra("isShowMenu", true);
        }
    }

    /* renamed from: P2 */
    public final void m30606P2() {
        Toolbar toolbarM29835t2;
        if (this.fullscreen && (toolbarM29835t2 = m29835t2()) != null) {
            toolbarM29835t2.setVisibility(8);
        }
        ActionBar actionBarM1334T1 = m1334T1();
        if (actionBarM1334T1 != null) {
            actionBarM1334T1.mo1300z(this.showTitle ? this.title : "");
            actionBarM1334T1.mo1295u(false);
            actionBarM1334T1.mo1294t(true);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (this.withCloseIcon) {
            overridePendingTransition(0, AbstractC20856a.f61715b);
        }
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity, com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(AbstractC22822c.f67741d);
        m30605M2();
        m30603N2();
        m30604O2();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (!this.isShowMenu) {
            return true;
        }
        getMenuInflater().inflate(AbstractC22823d.f67746c, menu);
        MenuItem menuItemFindItem = menu.findItem(AbstractC22821b.f67732j);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
        MenuItem menuItemFindItem2 = menu.findItem(AbstractC22821b.f67733k);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(false);
        }
        m29841z2(menu);
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity, com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WVWebView wVWebView = this.webView;
        if (wVWebView != null) {
            try {
                wVWebView.setDrawingCacheEnabled(false);
            } catch (Exception e11) {
                AbstractC8190i.m30866d(this.f24421K, e11, new Object[0]);
            }
            AbstractC20278o.m64886a(wVWebView);
            this.webView = null;
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId != AbstractC22821b.f67731i) {
            return super.onOptionsItemSelected(item);
        }
        try {
            m29817J2();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        WVWebView wVWebView = this.webView;
        if (wVWebView != null) {
            wVWebView.onPause();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        m30606P2();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        WVWebView wVWebView = this.webView;
        if (wVWebView != null) {
            wVWebView.onResume();
        }
    }
}
