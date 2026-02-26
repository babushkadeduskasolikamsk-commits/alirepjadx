package com.aliexpress.module.webview;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.PowerManager;
import android.provider.Settings;
import android.taobao.windvane.extra.p020uc.WVUCWebView;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.DialogInterfaceC0516c;
import androidx.appcompat.widget.Toolbar;
import androidx.camera.core.AbstractC0958a0;
import androidx.core.view.AbstractC1688l;
import androidx.fragment.app.Fragment;
import ar.AbstractC3083a;
import au.AbstractC3090a;
import ca.DialogC3636a;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.painter.util.AbstractC4101f;
import com.alibaba.aliexpress.painter.widget.RemoteImageView;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.core.analytics.AbstractC4769b0;
import com.aliexpress.aer.core.analytics.C4835z;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.api.pojo.FileServerUploadResult;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.component.photopicker.crop.C7908a;
import com.aliexpress.component.webview.SimpleWebViewFragment;
import com.aliexpress.framework.base.AEBaseOverFlowActivity;
import com.aliexpress.framework.module.adapter.OverflowAdapter;
import com.aliexpress.framework.pojo.MailingAddress;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.webview.service.pojo.SubscribeQueryResult;
import com.aliexpress.module.webview.service.pojo.SubscribeUpdateResult;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8185d;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.p125uc.webview.export.WebSettings;
import com.p125uc.webview.export.cyclone.ErrorCode;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTPageStatus;
import com.taobao.orange.OConstant;
import com.taobao.orange.OrangeConfig;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dk.C14059a;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import kr.AbstractC18764d;
import kr.AbstractC18765e;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p042bq.C3443a;
import p163dq.C14074a;
import p326j9.AbstractC17472v;
import p426n7.AbstractC19397a;
import p473ou.InterfaceC19972b;
import p496pp.C20262c;
import p497pq.AbstractC20280q;
import p497pq.C20268e;
import p497pq.C20277n;
import p497pq.InterfaceC20279p;
import p528qq.C20510b;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20856a;
import p563rq.AbstractC20858c;
import p564rr.AbstractC20866c;
import p625tp.AbstractC21916d;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p720wt.AbstractC22820a;
import p720wt.AbstractC22821b;
import p720wt.AbstractC22822c;
import p720wt.AbstractC22823d;
import p720wt.AbstractC22824e;
import p720wt.C22828i;
import p735x7.InterfaceC22929i;
import p757xt.C23038a;
import p823zp.C23434c;
import pr.AbstractC20282b;
import pr.C20281a;
import su.AbstractC21602a;

/* loaded from: classes4.dex */
public class SimpleWebViewActivity extends AEBaseOverFlowActivity implements InterfaceC19972b, AbstractC21602a.b {

    /* renamed from: n1 */
    public static Map f25049n1 = new HashMap();

    /* renamed from: o1 */
    public static Uri f25050o1;

    /* renamed from: A0 */
    public String f25051A0;

    /* renamed from: B0 */
    public String f25052B0;

    /* renamed from: C0 */
    public String f25053C0;

    /* renamed from: E0 */
    public String f25055E0;

    /* renamed from: H0 */
    public boolean f25058H0;

    /* renamed from: I0 */
    public InterfaceC20279p f25059I0;

    /* renamed from: J0 */
    public WebSettings.LayoutAlgorithm f25060J0;

    /* renamed from: K0 */
    public WebSettings.ZoomDensity f25061K0;

    /* renamed from: S0 */
    public PowerManager f25069S0;

    /* renamed from: T0 */
    public PowerManager.WakeLock f25070T0;

    /* renamed from: U0 */
    public String f25071U0;

    /* renamed from: a1 */
    public String f25077a1;

    /* renamed from: b1 */
    public boolean f25078b1;

    /* renamed from: e1 */
    public String f25081e1;

    /* renamed from: f1 */
    public String f25082f1;

    /* renamed from: g1 */
    public boolean f25083g1;

    /* renamed from: i1 */
    public AppCompatDelegate f25085i1;

    /* renamed from: j1 */
    public C20510b f25086j1;

    /* renamed from: l1 */
    public String f25088l1;

    /* renamed from: s0 */
    public Fragment f25091s0;

    /* renamed from: u0 */
    public String f25093u0;

    /* renamed from: v0 */
    public String f25094v0;

    /* renamed from: w0 */
    public String f25095w0;

    /* renamed from: x0 */
    public String f25096x0;

    /* renamed from: y0 */
    public String f25097y0;

    /* renamed from: z0 */
    public String f25098z0;

    /* renamed from: r0 */
    public final List f25090r0 = AbstractC0958a0.m3789a(new Object[]{"ali.click", "trk.mail.ru", "vyxy.adj.st", "sl.aliexpress.ru"});

    /* renamed from: t0 */
    public Map f25092t0 = new HashMap();

    /* renamed from: D0 */
    public String f25054D0 = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;

    /* renamed from: F0 */
    public boolean f25056F0 = false;

    /* renamed from: G0 */
    public boolean f25057G0 = false;

    /* renamed from: L0 */
    public boolean f25062L0 = false;

    /* renamed from: M0 */
    public boolean f25063M0 = true;

    /* renamed from: N0 */
    public boolean f25064N0 = true;

    /* renamed from: O0 */
    public boolean f25065O0 = false;

    /* renamed from: P0 */
    public boolean f25066P0 = false;

    /* renamed from: Q0 */
    public boolean f25067Q0 = true;

    /* renamed from: R0 */
    public boolean f25068R0 = false;

    /* renamed from: V0 */
    public String f25072V0 = "";

    /* renamed from: W0 */
    public boolean f25073W0 = false;

    /* renamed from: X0 */
    public DialogC3636a f25074X0 = null;

    /* renamed from: Y0 */
    public Handler f25075Y0 = new Handler(Looper.getMainLooper());

    /* renamed from: Z0 */
    public String f25076Z0 = "";

    /* renamed from: c1 */
    public String f25079c1 = "";

    /* renamed from: d1 */
    public int f25080d1 = 1;

    /* renamed from: h1 */
    public String f25084h1 = "ae_js_bridge";

    /* renamed from: k1 */
    public Map f25087k1 = null;

    /* renamed from: m1 */
    public boolean f25089m1 = false;

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$a */
    public class C8138a implements AbstractC1688l.c {
        public C8138a() {
        }

        @Override // androidx.core.view.AbstractC1688l.c
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            return false;
        }

        @Override // androidx.core.view.AbstractC1688l.c
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            Nav.m30740h(SimpleWebViewActivity.this).m30750D("https://m.aliexpress.com/app/search.htm");
            SimpleWebViewActivity.this.overridePendingTransition(AbstractC20856a.f61716c, AbstractC20856a.f61717d);
            return false;
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$b */
    public class RunnableC8139b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Menu f25100a;

        /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$b$a */
        public class a implements InterfaceC22929i {

            /* renamed from: a */
            public final /* synthetic */ MenuItem f25102a;

            public a(MenuItem menuItem) {
                this.f25102a = menuItem;
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: a */
            public boolean mo22429a(ImageView imageView, Object obj) {
                this.f25102a.setVisible(true);
                return false;
            }

            @Override // p735x7.InterfaceC22929i
            /* renamed from: b */
            public boolean mo22430b(ImageView imageView) {
                return false;
            }
        }

        /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$b$b */
        public class b implements View.OnClickListener {
            public b() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Nav.m30740h(SimpleWebViewActivity.this).m30750D(SimpleWebViewActivity.this.f25082f1);
            }
        }

        public RunnableC8139b(Menu menu) {
            this.f25100a = menu;
        }

        @Override // java.lang.Runnable
        public void run() {
            MenuItem menuItemFindItem = this.f25100a.findItem(AbstractC22821b.f67729g);
            RemoteImageView remoteImageView = (RemoteImageView) menuItemFindItem.getActionView().findViewById(AbstractC22821b.f67730h);
            remoteImageView.m17340o(new a(menuItemFindItem));
            menuItemFindItem.getActionView().setOnClickListener(new b());
            remoteImageView.m17328c(true).m17335j(SimpleWebViewActivity.this.f25081e1);
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$c */
    public class C8140c implements InterfaceC22816b {
        public C8140c() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            C23038a.m72957f().m72959h(SimpleWebViewActivity.this.f24432X, SimpleWebViewActivity.this, !r2.m30652o3(), SimpleWebViewActivity.this.f25072V0);
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$d */
    public class RunnableC8141d implements Runnable {
        public RunnableC8141d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SimpleWebViewActivity.this.m30632U2();
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$e */
    public class C8142e implements MessageQueue.IdleHandler {

        /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$e$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SimpleWebViewActivity.this.m30632U2();
            }
        }

        public C8142e() {
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            SimpleWebViewActivity.this.f25075Y0.postDelayed(new a(), 200L);
            return false;
        }
    }

    /* renamed from: com.aliexpress.module.webview.SimpleWebViewActivity$f */
    public class RunnableC8143f implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f25109a;

        public RunnableC8143f(int i11) {
            this.f25109a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20866c.m66744a(SimpleWebViewActivity.this, this.f25109a, 400, null);
        }
    }

    /* renamed from: G3 */
    private void m30615G3() {
        if (!TextUtils.isEmpty(this.f25052B0)) {
            FrameLayout frameLayout = (FrameLayout) findViewById(AbstractC22821b.f67723a);
            if (frameLayout != null && "0".equals(this.f25053C0)) {
                frameLayout.setForeground(null);
            }
            try {
                if (!this.f25052B0.startsWith("#")) {
                    this.f25052B0 = "#" + this.f25052B0;
                }
                AbstractC20866c.m66744a(this, Color.parseColor(this.f25052B0), 0, null);
                return;
            } catch (Exception e11) {
                AbstractC8190i.m30866d("SimpleWebViewActivity", e11, new Object[0]);
                return;
            }
        }
        if (TextUtils.isEmpty(this.f25093u0)) {
            return;
        }
        try {
            Uri uri = Uri.parse(this.f25093u0);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter("header_color");
                if (TextUtils.isEmpty(queryParameter)) {
                    return;
                }
                FrameLayout frameLayout2 = (FrameLayout) findViewById(AbstractC22821b.f67723a);
                if (frameLayout2 != null && "0".equals(this.f25053C0)) {
                    frameLayout2.setForeground(null);
                }
                new Handler().postDelayed(new RunnableC8143f(Color.parseColor(queryParameter)), 300L);
            }
        } catch (Exception e12) {
            AbstractC8190i.m30866d("SimpleWebViewActivity", e12, new Object[0]);
        }
    }

    /* renamed from: A3 */
    public void m30624A3(Uri uri, Uri uri2) {
        C7908a.m29748d(uri, uri2).m29749a().m29751e(this, 6709);
    }

    /* renamed from: B3 */
    public final void m30625B3() {
        if (m30654q3()) {
            if (C7039f.f22165a.mo26839a()) {
                C23038a.m72957f().m72959h(this.f24432X, this, !m30652o3(), this.f25072V0);
            } else {
                AbstractC22815a.m72456b(this, new C8140c());
            }
        }
    }

    /* renamed from: C3 */
    public final void m30626C3() {
        String strM49710g = C14059a.m49704b().m49710g("h5_url_not_valid_tip_type", "3");
        strM49710g.getClass();
        if (strM49710g.equals("2")) {
            m30656s3();
        } else if (strM49710g.equals("3")) {
            m30663z3();
        } else {
            m30661x3();
        }
    }

    /* renamed from: D3 */
    public final void m30627D3(String str, Map map) {
        try {
            map.put("loginId", C7039f.f22165a.m26850i().loginId);
        } catch (IllegalStateException e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        TrackUtil.onCommitEvent("Event_WEBVIEW_UPLOAD_FAILED", map);
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: E1 */
    public void mo17646E1(int i11, List list) {
    }

    /* renamed from: E3 */
    public final Map m30628E3(String str) throws JSONException {
        HashMap map = new HashMap();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!AbstractC17472v.m57098f(next)) {
                    String string = jSONObject.getString(next);
                    if (!AbstractC17472v.m57098f(string)) {
                        map.put(next, string);
                    }
                }
            }
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    /* renamed from: F3 */
    public final void m30629F3() {
        MenuItem menuItemFindItem = m29835t2().getMenu().findItem(AbstractC22821b.f67734l);
        if (menuItemFindItem == null) {
            return;
        }
        if (m30652o3()) {
            menuItemFindItem.setIcon(AbstractC22820a.f67722b);
        } else {
            menuItemFindItem.setIcon(AbstractC22820a.f67721a);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        try {
            this.f25092t0.putAll(m30644g3(m30642e3()));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        return this.f25092t0;
    }

    /* renamed from: H3 */
    public final void m30630H3(BusinessResult businessResult) {
        SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        map2.put("code", 500);
        map2.put("message", "error");
        map3.put("errorCode", 500);
        map3.put("errorMsg", "upload image failed.");
        map.put("head", map2);
        map.put(AgooConstants.MESSAGE_BODY, map3);
        try {
            simpleWebViewFragment.f59609O0.loadUrl("javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map) + ")");
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        HashMap map4 = new HashMap();
        if (businessResult != null) {
            map4.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(businessResult));
        }
        m30627D3("Event_WEBVIEW_UPLOAD_FAILED", map4);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public boolean mo17155I0() {
        return false;
    }

    /* renamed from: I3 */
    public final void m30631I3(File file) {
        if (MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equalsIgnoreCase(OrangeConfig.getInstance().getConfig("app_config", "h5_use_filebroker_upload", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES))) {
            C3443a.m15325f().m50131d(new C23434c(ErrorCode.DECOMPRESS_UNFINISHED, this).m74173p("iTaoAppImageRule").m74174q(file.getPath()).m74171n(this.f25084h1).m74172o("filebroker.aliexpress.com").m50148g(this).mo50147f());
            return;
        }
        C20262c c20262c = new C20262c();
        c20262c.m64849j("iTaoAppImageRule");
        c20262c.m64848i(m30637Z2());
        c20262c.m64847h(f25049n1);
        C3443a.m15325f().m50129b(ErrorCode.DECOMPRESS_UNFINISHED, mo29831j1(), c20262c, this);
    }

    @Override // su.AbstractC21602a.b
    /* renamed from: L */
    public void mo17657L(int i11, List list) {
        if (i11 == 201 && !AbstractC21602a.m69290j(this, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            AbstractC20866c.m66756m(this, false);
        }
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity
    /* renamed from: L2 */
    public OverflowAdapter.OverflowType mo29819L2() {
        return OverflowAdapter.OverflowType.WithOutCard;
    }

    @Override // com.aliexpress.framework.base.BaseBusinessActivity, androidx.appcompat.app.AppCompatActivity
    /* renamed from: R1 */
    public AppCompatDelegate mo1333R1() {
        if (this.f25085i1 == null) {
            if (C5291c.m21535r().m15243f()) {
                this.f25085i1 = m29844k2();
            } else {
                this.f25085i1 = m29845l2();
            }
        }
        return this.f25085i1;
    }

    /* renamed from: U2 */
    public final void m30632U2() {
        Toolbar toolbarM29835t2;
        View viewFindViewById;
        if (m30654q3() && (viewFindViewById = (toolbarM29835t2 = m29835t2()).findViewById(AbstractC22821b.f67734l)) != null) {
            DialogC3636a dialogC3636a = this.f25074X0;
            if (dialogC3636a != null && dialogC3636a.isShowing()) {
                this.f25074X0.cancel();
            }
            this.f25074X0 = AbstractC3090a.m14450a(this, "promotion_first_guide_prefix", viewFindViewById, toolbarM29835t2);
        }
    }

    /* renamed from: V2 */
    public final void m30633V2() {
        try {
            if (m30653p3()) {
                return;
            }
            this.f25091s0.m9549S2().setLayerType(1, null);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* renamed from: W2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m30634W2() {
        /*
            r9 = this;
            android.content.Intent r0 = r9.getIntent()
            java.lang.String r1 = "layoutAlgorithm"
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            com.uc.webview.export.WebSettings$LayoutAlgorithm r0 = (com.uc.webview.export.WebSettings.LayoutAlgorithm) r0
            r9.f25060J0 = r0
            android.content.Intent r0 = r9.getIntent()
            java.lang.String r1 = "zoomDensity"
            java.io.Serializable r0 = r0.getSerializableExtra(r1)
            com.uc.webview.export.WebSettings$ZoomDensity r0 = (com.uc.webview.export.WebSettings.ZoomDensity) r0
            r9.f25061K0 = r0
            java.lang.String r0 = r9.f25096x0
            r1 = 8
            if (r0 == 0) goto L31
            boolean r0 = com.aliexpress.service.utils.AbstractC8185d.m30853b(r0)
            if (r0 == 0) goto L31
            androidx.appcompat.widget.Toolbar r0 = r9.m29835t2()
            if (r0 == 0) goto L31
            r0.setVisibility(r1)
        L31:
            java.lang.String r0 = r9.f25055E0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6e
            java.lang.String r0 = r9.f25055E0
            boolean r0 = com.aliexpress.service.utils.AbstractC8185d.m30853b(r0)
            if (r0 == 0) goto L6e
            boolean r0 = p607sp.AbstractC21585b.c.m69242f()
            if (r0 == 0) goto L6e
            androidx.appcompat.widget.Toolbar r0 = r9.m29835t2()
            if (r0 == 0) goto L6e
            r0.setVisibility(r1)
            p702w9.C22713b.m72321i(r9)
            r1 = 0
            p702w9.C22713b.m72320h(r9, r1)
            w9.b r1 = p702w9.C22713b.m72317d()
            r1.m72322c(r0, r9)
            android.view.Window r0 = r9.getWindow()
            r1 = 1024(0x400, float:1.435E-42)
            r0.setFlags(r1, r1)
            qq.b r0 = new qq.b
            r0.<init>(r9)
            r9.f25086j1 = r0
        L6e:
            java.lang.String r0 = r9.f25093u0
            if (r0 == 0) goto Lb5
            java.lang.String r1 = "https://sale.aliexpress.com/__pc/CyxT7ceRHZ.htm?usewv=YES"
            boolean r0 = r0.startsWith(r1)
            if (r0 != 0) goto L9e
            java.lang.String r0 = r9.f25093u0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "https://sale."
            r1.append(r2)
            java.lang.String r2 = "sale"
            java.lang.String r2 = sh.C21545a.m69153a(r2)
            r1.append(r2)
            java.lang.String r2 = "/__pc/CyxT7ceRHZ.htm?usewv=YES"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.startsWith(r1)
            if (r0 == 0) goto Lb5
        L9e:
            boolean r0 = p607sp.AbstractC21585b.c.m69241e()
            if (r0 == 0) goto Laa
            r0 = 11
            r9.setRequestedOrientation(r0)
            goto Lb5
        Laa:
            boolean r0 = p607sp.AbstractC21585b.c.m69242f()
            if (r0 == 0) goto Lb5
            r0 = 12
            r9.setRequestedOrientation(r0)
        Lb5:
            java.lang.String r0 = r9.f25097y0
            r9.m30646i3(r0)
            java.lang.String r0 = r9.f25051A0
            if (r0 == 0) goto Lc9
            java.lang.String r1 = "true"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto Lc9
            r0 = 1
            r9.f25057G0 = r0
        Lc9:
            androidx.fragment.app.Fragment r0 = r9.f25091s0
            boolean r1 = r0 instanceof com.aliexpress.component.webview.SimpleWebViewFragment
            if (r1 == 0) goto Ld6
            com.aliexpress.component.webview.SimpleWebViewFragment r0 = (com.aliexpress.component.webview.SimpleWebViewFragment) r0
            boolean r1 = r9.f25065O0
            r0.m29802R5(r1)
        Ld6:
            androidx.fragment.app.Fragment r0 = r9.f25091s0
            boolean r1 = r0 instanceof p497pq.InterfaceC20279p
            if (r1 == 0) goto Lf0
            r2 = r0
            pq.p r2 = (p497pq.InterfaceC20279p) r2
            r9.f25059I0 = r2
            java.lang.String r3 = r9.f25093u0
            java.lang.String r4 = r9.f25094v0
            com.uc.webview.export.WebSettings$LayoutAlgorithm r5 = r9.f25060J0
            com.uc.webview.export.WebSettings$ZoomDensity r6 = r9.f25061K0
            boolean r7 = r9.f25057G0
            java.lang.String r8 = r9.f25098z0
            r2.mo29797M1(r3, r4, r5, r6, r7, r8)
        Lf0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.module.webview.SimpleWebViewActivity.m30634W2():void");
    }

    /* renamed from: X2 */
    public final boolean m30635X2(Menu menu) {
        if (TextUtils.isEmpty(this.f25082f1) || TextUtils.isEmpty(this.f25081e1)) {
            return false;
        }
        getMenuInflater().inflate(AbstractC22823d.f67745b, menu);
        runOnUiThread(new RunnableC8139b(menu));
        return true;
    }

    /* renamed from: Y2 */
    public final void m30636Y2() {
        if (this.f25094v0 != null) {
            ((SimpleWebViewFragment) this.f25091s0).m64866n5(false);
        }
        String str = this.f25071U0;
        if (str != null && AbstractC8185d.m30853b(str)) {
            ((SimpleWebViewFragment) this.f25091s0).m29805U5(this.f25071U0);
        }
        ((SimpleWebViewFragment) this.f25091s0).m64863k5(this.f25068R0);
        ((SimpleWebViewFragment) this.f25091s0).m29800P5(this.f25093u0, this.f25094v0, null, null);
    }

    /* renamed from: Z2 */
    public final String m30637Z2() {
        StringBuffer stringBuffer = new StringBuffer();
        String string = Settings.Secure.getString(getContentResolver(), "android_id");
        int length = 29 - string.length();
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (length > 0 && strValueOf.length() > length) {
            strValueOf = strValueOf.substring(strValueOf.length() - length, strValueOf.length());
        }
        stringBuffer.append(string);
        stringBuffer.append(strValueOf);
        stringBuffer.append(".jpg");
        return stringBuffer.toString();
    }

    /* renamed from: a3 */
    public Fragment m30638a3() {
        return this.f25091s0;
    }

    /* renamed from: b3 */
    public final void m30639b3() {
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        if (C4835z.m20183a("OldWebView", stringExtra, new Runnable() { // from class: wt.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f67750a.m30655r3();
            }
        })) {
            return;
        }
        if (!C20268e.f59631a.m64874a(getIntent().getDataString())) {
            this.f25093u0 = stringExtra;
        }
        if (TextUtils.isEmpty(this.f25093u0) && getIntent().getData() != null) {
            this.f25093u0 = getIntent().getData().toString();
        }
        AbstractC4884d.m20322d(this.f25093u0, getIntent());
        if (!TextUtils.isEmpty(this.f25093u0)) {
            this.f25093u0 = C22828i.f67751b.m53460c(this.f25093u0);
            int iM60393a = AbstractC18765e.m60393a(this);
            Uri uri = Uri.parse(this.f25093u0);
            if (uri != null && TextUtils.isEmpty(uri.getQueryParameter("statusBarHeight"))) {
                this.f25093u0 = uri.buildUpon().appendQueryParameter("statusBarHeight", String.valueOf(iM60393a)).build().toString();
            }
        }
        m30645h3(intent);
        this.f25066P0 = intent.getBooleanExtra("bypayss_url_whitelist_interception_4_aepay", false);
        if (!TextUtils.isEmpty(this.f25093u0)) {
            if (this.f25093u0.startsWith("aliexpress://") || this.f25093u0.startsWith("aecmd://")) {
                Nav.m30740h(this).m30750D(this.f25093u0);
                finish();
                return;
            }
            if (this.f25093u0.startsWith(AbstractC3083a.f11235a)) {
                HashMap map = new HashMap();
                map.put("url", this.f25093u0);
                TrackUtil.onCommitEvent("EVENT_URL_NO_SCHEME", map);
                this.f25093u0 = AbstractC3083a.f11236b + this.f25093u0;
            }
            if (C5291c.m21521d().m21498c()) {
                this.f25093u0 = this.f25093u0.replace("http://", "https://");
            }
        }
        if (AbstractC8185d.m30853b(this.f25054D0) && !this.f25066P0 && !AbstractC20282b.m64897f(this.f25093u0)) {
            m30647j3();
        }
        this.f25094v0 = intent.getStringExtra("_title");
        this.f25056F0 = intent.getBooleanExtra("showTitleFromWeb", false);
        this.f25096x0 = intent.getStringExtra("_fullscreenMode");
        this.f25055E0 = intent.getStringExtra("_immersiveMode");
        String stringExtra2 = intent.getStringExtra("_landscape");
        if (stringExtra2 == null) {
            stringExtra2 = "false";
        }
        this.f25097y0 = stringExtra2;
        this.f25052B0 = intent.getStringExtra("header_color");
        this.f25053C0 = intent.getStringExtra("hasShadow");
        this.f25065O0 = AbstractC8185d.m30853b(intent.getStringExtra("_needSyncLoginCookie"));
        this.f25051A0 = intent.getStringExtra("_scrollHiden");
        this.f25098z0 = intent.getStringExtra("_usePullRefresh");
        this.f25095w0 = intent.getStringExtra("from");
        this.f25058H0 = getIntent().getBooleanExtra("isSupportZoom", false);
        this.f25062L0 = getIntent().getBooleanExtra("withCloseIcon", false);
        this.f25064N0 = getIntent().getBooleanExtra("isShowMenu", true);
        this.f25063M0 = getIntent().getBooleanExtra("showBuiltInZoomControls", true);
        this.f25068R0 = getIntent().getBooleanExtra("game", false);
        this.f25071U0 = getIntent().getStringExtra("_shakeMode");
        this.f25072V0 = getIntent().getStringExtra("_subscribeType");
        this.f25076Z0 = getIntent().getStringExtra("_needAppear");
        this.f25080d1 = getIntent().getIntExtra("httpRequestMetod", 1);
        this.f25079c1 = getIntent().getStringExtra("postParameter");
        try {
            HashMap mapM29441c = AbstractC7863e.m29441c(this.f25093u0);
            if (mapM29441c != null) {
                String str = (String) mapM29441c.get("_from");
                if (!TextUtils.isEmpty(str)) {
                    Properties properties = new Properties();
                    properties.put("from", str);
                    TrackUtil.commitEvent("ARFROMSRC", properties);
                }
                String str2 = this.f25055E0;
                if (str2 == null) {
                    str2 = (String) mapM29441c.get("_immersiveMode");
                }
                this.f25055E0 = str2;
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: c3 */
    public int m30640c3() {
        return AbstractC22822c.f67739b;
    }

    /* renamed from: d3 */
    public final String m30641d3(String str) {
        if (AbstractC8194m.m30883d(str)) {
            str = "H5AppPage";
        }
        int iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR);
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* renamed from: e3 */
    public String m30642e3() {
        return this.f25093u0;
    }

    /* renamed from: f3 */
    public final String m30643f3(String str) {
        int iIndexOf;
        return (!TextUtils.isEmpty(str) && str.contains(WVUtils.URL_DATA_CHAR) && (iIndexOf = str.indexOf(WVUtils.URL_DATA_CHAR)) > 0) ? str.substring(0, iIndexOf) : str;
    }

    /* renamed from: g3 */
    public final Map m30644g3(String str) {
        HashMap map = new HashMap();
        if (AbstractC8194m.m30886g(str)) {
            String[] strArrSplit = str.split("#");
            if (strArrSplit.length > 1) {
                map.put("H5P_anchor", strArrSplit[1]);
            }
            String str2 = strArrSplit[0];
            if (str2.indexOf(WVUtils.URL_DATA_CHAR) > 0) {
                for (String str3 : str2.substring(strArrSplit[0].indexOf(WVUtils.URL_DATA_CHAR) + 1).split("&")) {
                    String[] strArrSplit2 = str3.split("=");
                    if (strArrSplit2.length >= 2) {
                        map.put("H5P_" + strArrSplit2[0], AbstractC8194m.m30886g(strArrSplit2[1]) ? strArrSplit2[1] : "_blank_");
                    } else {
                        map.put("H5P_" + strArrSplit2[0], "_blank_");
                    }
                }
            }
        }
        Map map2 = this.f25087k1;
        if (map2 != null) {
            map.putAll(map2);
        }
        return map;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return m30641d3(m30642e3());
    }

    /* renamed from: h3 */
    public final void m30645h3(Intent intent) {
        HashMap mapM29441c;
        String stringExtra = intent.getStringExtra("_useWhiteList");
        if (TextUtils.isEmpty(stringExtra) && (mapM29441c = AbstractC7863e.m29441c(this.f25093u0)) != null) {
            stringExtra = (String) mapM29441c.get("_useWhiteList");
        }
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f25054D0 = stringExtra;
    }

    /* renamed from: i3 */
    public final void m30646i3(String str) {
        if (AbstractC8185d.m30853b(str)) {
            if (getRequestedOrientation() != 0) {
                setRequestedOrientation(0);
            }
        } else if (getRequestedOrientation() != 1) {
            setRequestedOrientation(1);
        }
    }

    /* renamed from: j3 */
    public final void m30647j3() {
        HashMap map = new HashMap();
        map.put("url", this.f25093u0);
        TrackUtil.onCommitEvent("EVENT_NOT_ALIEXPRESS_URL", map);
        if (C20281a.m64891a(this.f25093u0) && C5291c.m21536s().m21498c()) {
            return;
        }
        m30626C3();
    }

    /* renamed from: k3 */
    public final void m30648k3() {
        Fragment fragment = this.f25091s0;
        if (fragment == null || !(fragment instanceof SimpleWebViewFragment)) {
            return;
        }
        SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) fragment;
        String strM29787D5 = simpleWebViewFragment.m29787D5();
        String strM29788E5 = this.f25094v0;
        if (TextUtils.isEmpty(strM29788E5)) {
            strM29788E5 = simpleWebViewFragment.m29788E5();
        }
        if (TextUtils.isEmpty(strM29788E5)) {
            strM29788E5 = strM29787D5;
        }
        if (TextUtils.isEmpty(strM29787D5)) {
            return;
        }
        Nav.m30740h(this).m30750D(AbstractC20280q.m64887a(AbstractC20280q.m64887a(AbstractC20280q.m64887a("aecmd://webapp/share", ShareConstants.SHARE_TITLE, strM29788E5), "content", strM29788E5), "url", strM29787D5));
    }

    /* renamed from: l3 */
    public void m30649l3(BusinessResult businessResult) {
        SubscribeQueryResult subscribeQueryResult;
        if (businessResult.mResultCode != 0 || (subscribeQueryResult = (SubscribeQueryResult) businessResult.getData()) == null) {
            return;
        }
        this.f25073W0 = subscribeQueryResult.hasSubscribed;
        m30629F3();
    }

    /* renamed from: m3 */
    public void m30650m3(BusinessResult businessResult) {
        SubscribeUpdateResult subscribeUpdateResult;
        if (businessResult.mResultCode == 0 && (subscribeUpdateResult = (SubscribeUpdateResult) businessResult.getData()) != null && subscribeUpdateResult.success) {
            this.f25073W0 = !this.f25073W0;
            m30629F3();
            if (this.f25073W0) {
                ToastUtil.m29426d(this, AbstractC22824e.f67748b, ToastUtil.ToastType.INFO);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity
    /* renamed from: n2 */
    public void mo29833n2(BusinessResult businessResult) {
        super.mo29833n2(businessResult);
        int i11 = businessResult.f25195id;
        if (i11 == 1610) {
            m30650m3(businessResult);
        } else if (i11 == 1611) {
            m30649l3(businessResult);
        } else {
            if (i11 != 2007) {
                return;
            }
            m30651n3(businessResult);
        }
    }

    /* renamed from: n3 */
    public void m30651n3(BusinessResult businessResult) {
        String str;
        if (businessResult.mResultCode != 0) {
            SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("code", 500);
            map2.put("message", "error");
            map3.put("errorCode", 500);
            map3.put("errorMsg", "upload image failed.");
            map.put("head", map2);
            map.put(AgooConstants.MESSAGE_BODY, map3);
            try {
                simpleWebViewFragment.f59609O0.loadUrl("javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map) + ")");
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
            HashMap map4 = new HashMap();
            map4.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(businessResult));
            m30627D3("Event_WEBVIEW_UPLOAD_FAILED", map4);
            return;
        }
        if (businessResult.getData() instanceof FileServerUploadResult) {
            FileServerUploadResult fileServerUploadResult = (FileServerUploadResult) businessResult.getData();
            SimpleWebViewFragment simpleWebViewFragment2 = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            if (fileServerUploadResult != null) {
                try {
                    HashMap map5 = new HashMap();
                    str = "Event_WEBVIEW_UPLOAD_FAILED";
                    try {
                        HashMap map6 = new HashMap();
                        map6.put("code", 200);
                        map5.put("head", map6);
                        map5.put(AgooConstants.MESSAGE_BODY, fileServerUploadResult);
                        String str2 = "javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map5) + ")";
                        simpleWebViewFragment2.f59609O0.loadUrl(str2);
                        AbstractC8190i.m30863a("resultUrl", str2, new Object[0]);
                    } catch (Exception e12) {
                        e = e12;
                        AbstractC8190i.m30866d("", e, new Object[0]);
                        HashMap map7 = new HashMap();
                        map7.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(e));
                        m30627D3(str, map7);
                        return;
                    }
                } catch (Exception e13) {
                    e = e13;
                    str = "Event_WEBVIEW_UPLOAD_FAILED";
                    AbstractC8190i.m30866d("", e, new Object[0]);
                    HashMap map72 = new HashMap();
                    map72.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(e));
                    m30627D3(str, map72);
                    return;
                }
            } else {
                str = "Event_WEBVIEW_UPLOAD_FAILED";
            }
            HashMap map8 = new HashMap();
            map8.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(businessResult));
            m30627D3("Event_WEBVIEW_UPLOAD_SUCC", map8);
            return;
        }
        if (businessResult.getData() instanceof FileServerUploadResult3) {
            FileServerUploadResult3 fileServerUploadResult3 = (FileServerUploadResult3) businessResult.getData();
            if (!"0".equals(fileServerUploadResult3.code)) {
                m30630H3(businessResult);
                return;
            }
            SimpleWebViewFragment simpleWebViewFragment3 = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            FileServerUploadResult fileServerUploadResult2 = new FileServerUploadResult();
            fileServerUploadResult2.code = fileServerUploadResult3.code;
            fileServerUploadResult2.fs_url = fileServerUploadResult3.filename;
            fileServerUploadResult2.hash = fileServerUploadResult3.hash;
            fileServerUploadResult2.height = fileServerUploadResult3.height;
            fileServerUploadResult2.size = String.valueOf(fileServerUploadResult3.size);
            fileServerUploadResult2.url = fileServerUploadResult3.url;
            fileServerUploadResult2.width = fileServerUploadResult3.width;
            try {
                HashMap map9 = new HashMap();
                HashMap map10 = new HashMap();
                map10.put("code", 200);
                map9.put("head", map10);
                map9.put(AgooConstants.MESSAGE_BODY, fileServerUploadResult2);
                String str3 = "javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map9) + ")";
                simpleWebViewFragment3.f59609O0.loadUrl(str3);
                AbstractC8190i.m30863a("resultUrl", str3, new Object[0]);
                HashMap map11 = new HashMap();
                map11.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(businessResult));
                m30627D3("Event_WEBVIEW_UPLOAD_SUCC", map11);
            } catch (Exception e14) {
                AbstractC8190i.m30866d("", e14, new Object[0]);
                HashMap map12 = new HashMap();
                map12.put(IWaStat.KEY_VERIFY_RESULT, AbstractC19397a.m62159c(e14));
                m30627D3("Event_WEBVIEW_UPLOAD_FAILED", map12);
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        try {
            return true ^ this.f25090r0.contains(Uri.parse(m30642e3()).getHost());
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: o3 */
    public boolean m30652o3() {
        return this.f25073W0;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) throws IOException {
        Intent intent2;
        Integer numValueOf = Integer.valueOf(SecExceptionCode.SEC_ERROR_DYN_STORE_INVALID_PARAM);
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1) {
            if (i12 != 2001) {
                intent2 = intent;
                SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                HashMap map3 = new HashMap();
                map2.put("code", numValueOf);
                map2.put("message", "user not select image");
                map3.put("errorCode", numValueOf);
                map3.put("errorMsg", "user not select image");
                map.put("head", map2);
                map.put(AgooConstants.MESSAGE_BODY, map3);
                try {
                    String str = "javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map) + ")";
                    simpleWebViewFragment.f59609O0.loadUrl(str);
                    AbstractC8190i.m30863a("resultUrl", str, new Object[0]);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
            } else if (i11 == 2001) {
                intent2 = intent;
                ArrayList<String> stringArrayListExtra = intent2.getStringArrayListExtra("list");
                this.f25088l1 = intent2.getStringExtra("_tag");
                boolean booleanExtra = intent2.getBooleanExtra("needCrop", false);
                this.f25078b1 = booleanExtra;
                if (booleanExtra) {
                    if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                        String str2 = stringArrayListExtra.get(0);
                        if (AbstractC8194m.m30886g(str2)) {
                            File file = new File(getCacheDir().getAbsolutePath() + "/temp/" + AbstractC18764d.m60387d(this));
                            File file2 = new File(file.getParent());
                            if (!file2.exists()) {
                                file2.mkdirs();
                            }
                            f25050o1 = Uri.fromFile(file);
                            m30624A3(Uri.fromFile(new File(str2)), f25050o1);
                        }
                    }
                } else if (stringArrayListExtra != null && stringArrayListExtra.size() > 0) {
                    for (int i13 = 0; i13 < stringArrayListExtra.size(); i13++) {
                        String str3 = stringArrayListExtra.get(i13);
                        if (AbstractC8194m.m30886g(str3)) {
                            File file3 = new File(str3);
                            if (AbstractC4101f.m17317i(str3, 1000, 204800)) {
                                file3 = AbstractC4101f.m17309a(getApplicationContext(), str3, System.currentTimeMillis() + "_com.jpg", 1000, 204800);
                            }
                            f25049n1.clear();
                            if (file3 != null) {
                                f25049n1.put(file3.getName(), file3);
                                m30631I3(file3);
                                HashMap map4 = new HashMap();
                                map4.put(IWaStat.KEY_VERIFY_RESULT, file3.getPath());
                                m30627D3("Event_WEBVIEW_UPLOAD_COMM_SUSS", map4);
                            } else {
                                HashMap map5 = new HashMap();
                                map5.put(IWaStat.KEY_VERIFY_RESULT, str3);
                                m30627D3("Event_WEBVIEW_UPLOAD_COMM_FAILED", map5);
                            }
                        }
                    }
                }
            }
            ((SimpleWebViewFragment) this.f25091s0).mo9595j3(i11, i12, intent2);
        }
        if (i11 == 2 && intent != null) {
            MailingAddress mailingAddress = (MailingAddress) intent.getSerializableExtra("addressObj");
            SimpleWebViewFragment simpleWebViewFragment2 = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            HashMap map6 = new HashMap();
            HashMap map7 = new HashMap();
            map7.put("code", 200);
            map7.put("message", "success");
            map6.put("head", map7);
            map6.put(AgooConstants.MESSAGE_BODY, mailingAddress);
            String str4 = "javascript:window['Hawe'].nativecb(" + this.f25088l1 + "," + AbstractC19397a.m62159c(map6) + ")";
            simpleWebViewFragment2.f59609O0.loadUrl(str4);
            AbstractC8190i.m30863a("resultUrl", str4, new Object[0]);
        } else if (i11 == 6709) {
            try {
                if (intent.getExtras() != null && AbstractC8182a.m30847z()) {
                    Uri uriM29747c = C7908a.m29747c(intent);
                    File file4 = new File(uriM29747c.getPath());
                    if (AbstractC4101f.m17317i(uriM29747c.getPath(), 1000, 204800)) {
                        file4 = AbstractC4101f.m17309a(getApplicationContext(), uriM29747c.getPath(), System.currentTimeMillis() + "_com.jpg", 1000, 204800);
                    }
                    f25049n1.clear();
                    if (file4 != null) {
                        f25049n1.put(file4.getName(), file4);
                        m30631I3(file4);
                        HashMap map8 = new HashMap();
                        map8.put(IWaStat.KEY_VERIFY_RESULT, file4.getPath());
                        m30627D3("Event_WEBVIEW_UPLOAD_COMM_SUSS", map8);
                    } else {
                        HashMap map9 = new HashMap();
                        map9.put(IWaStat.KEY_VERIFY_RESULT, uriM29747c.getPath());
                        m30627D3("Event_WEBVIEW_UPLOAD_COMM_FAILED", map9);
                    }
                }
            } catch (Exception e12) {
                AbstractC8190i.m30866d("", e12, new Object[0]);
            }
        }
        intent2 = intent;
        ((SimpleWebViewFragment) this.f25091s0).mo9595j3(i11, i12, intent2);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment fragment = this.f25091s0;
        if ((fragment instanceof SimpleWebViewFragment) && ((SimpleWebViewFragment) fragment).m29795K5()) {
            return;
        }
        super.onBackPressed();
        if (this.f25062L0) {
            overridePendingTransition(0, AbstractC20856a.f61715b);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.appcompat.app.AppCompatActivity, androidx.view.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        DialogC3636a dialogC3636a;
        super.onConfigurationChanged(configuration);
        AbstractC8190i.m30865c("SimpleWebViewActivity", "config changed", new Object[0]);
        m30646i3(this.f25097y0);
        if (m30654q3() && (dialogC3636a = this.f25074X0) != null && dialogC3636a.isShowing()) {
            this.f25074X0.cancel();
            Looper.myQueue().addIdleHandler(new C8142e());
        }
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity, com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String config;
        try {
            super.onCreate(bundle);
            try {
                config = OrangeConfig.getInstance().getConfig("AeWindVane", "useSysWebView", "");
            } catch (Throwable unused) {
            }
            boolean zEqualsIgnoreCase = !TextUtils.isEmpty(config) ? config.equalsIgnoreCase("1") : false;
            WVUCWebView.setUseSystemWebView(zEqualsIgnoreCase);
            m30639b3();
            setContentView(m30640c3());
            String stringExtra = getIntent().getStringExtra(ShareConstants.SHARE_TITLE);
            UTAnalytics.getInstance().getDefaultTracker().updatePageStatus(this, UTPageStatus.UT_H5_IN_WebView);
            if (this.f25095w0 != null) {
                try {
                    HashMap map = new HashMap();
                    if (stringExtra != null) {
                        map.put("lp", stringExtra);
                    }
                    String str = this.f25093u0;
                    if (str != null) {
                        map.put("url", str);
                    }
                    TrackUtil.onUserClick(getPage(), "simpleWebviewPush", map);
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
            }
            SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            this.f25091s0 = simpleWebViewFragment;
            boolean z11 = this.f25056F0;
            if (z11) {
                simpleWebViewFragment.m64865m5(z11);
            } else if (this.f25094v0 != null) {
                simpleWebViewFragment.m64866n5(false);
            }
            simpleWebViewFragment.m64862j5(C20277n.m64878c(this.f25093u0));
            String stringExtra2 = getIntent().getStringExtra("_needLogo");
            if (stringExtra2 != null) {
                m29826E2(stringExtra2);
                simpleWebViewFragment.m64865m5(false);
                this.f25067Q0 = false;
            }
            m30633V2();
            m30634W2();
            simpleWebViewFragment.m64868p5(this.f25058H0, this.f25063M0);
            simpleWebViewFragment.m29804T5(this.f25080d1);
            simpleWebViewFragment.m29803S5(this.f25079c1);
            this.f25092t0 = new HashMap();
            if (getIntent().hasExtra("productId")) {
                this.f25092t0.put("productId", getIntent().getStringExtra("productId"));
            }
            if (getIntent().hasExtra("adminSeq")) {
                this.f25092t0.put("adminSeq", getIntent().getStringExtra("adminSeq"));
            }
            if (getIntent().hasExtra("promotionId")) {
                this.f25092t0.put("promotionId", getIntent().getStringExtra("promotionId"));
            }
            if (this.f25068R0) {
                m30636Y2();
            }
            if (m30654q3()) {
                m30657t3();
                m30662y3();
            }
        } catch (Exception e12) {
            AbstractC8190i.m30866d("", e12, new Object[0]);
        }
        if (!TextUtils.isEmpty(this.f25093u0)) {
            HashMap mapM29441c = AbstractC7863e.m29441c(this.f25093u0);
            if (mapM29441c != null && mapM29441c.containsKey("_rightAction")) {
                String str2 = (String) mapM29441c.get("_rightAction");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        String[] strArrSplit = URLDecoder.decode(str2, OConstant.UTF_8).split(",");
                        if (strArrSplit.length >= 2) {
                            this.f25082f1 = strArrSplit[1];
                            this.f25081e1 = strArrSplit[0];
                        }
                    } catch (UnsupportedEncodingException e13) {
                        e13.printStackTrace();
                    }
                }
            }
            if (mapM29441c != null && mapM29441c.containsKey("_addShare")) {
                this.f25083g1 = "NO".equalsIgnoreCase((String) mapM29441c.get("_addShare"));
            }
        }
        if (AbstractC20280q.m64889c()) {
            return;
        }
        this.f25083g1 = true;
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (m30635X2(menu) || !this.f25067Q0 || !this.f25064N0) {
            return true;
        }
        if (m30654q3()) {
            getMenuInflater().inflate(AbstractC22823d.f67744a, menu);
        } else {
            getMenuInflater().inflate(AbstractC22823d.f67746c, menu);
        }
        MenuItem menuItemFindItem = menu.findItem(AbstractC22821b.f67732j);
        menuItemFindItem.setVisible(false);
        if (getIntent() == null || !getIntent().getBooleanExtra("extra_hide_search_menu", false)) {
            AbstractC1688l.m7649g(menuItemFindItem, new C8138a());
        } else {
            menuItemFindItem.setVisible(false);
        }
        m29841z2(menu);
        MenuItem menuItemFindItem2 = menu.findItem(AbstractC22821b.f67733k);
        if (menuItemFindItem2 != null) {
            menuItemFindItem2.setVisible(!this.f25083g1);
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBaseOverFlowActivity, com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WVUCWebView wVUCWebView;
        String strM30643f3;
        super.onDestroy();
        try {
            this.f25089m1 = false;
            SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
            if (simpleWebViewFragment == null || (wVUCWebView = simpleWebViewFragment.f59609O0) == null || wVUCWebView.getUrl() == null || (strM30643f3 = m30643f3(simpleWebViewFragment.f59609O0.getUrl())) == null) {
                return;
            }
            C14074a.m49734c().remove("H5UTPARAMS", strM30643f3);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewActivity", e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == AbstractC22821b.f67734l) {
            m30625B3();
            return true;
        }
        if (itemId != AbstractC22821b.f67731i) {
            if (itemId == AbstractC22821b.f67729g) {
                return true;
            }
            if (itemId != AbstractC22821b.f67733k) {
                return super.onOptionsItemSelected(menuItem);
            }
            m30648k3();
            return true;
        }
        try {
            m29817J2();
            HashMap map = new HashMap();
            map.put("deviceId", AbstractC20679a.m66169c(this));
            TrackUtil.onUserClick("QualityPicks", "OverflowOnQualityPicks", map);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.f25068R0) {
            try {
                PowerManager.WakeLock wakeLock = this.f25070T0;
                if (wakeLock != null) {
                    wakeLock.release();
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("", e11, new Object[0]);
            }
        }
        if ((this.f25091s0 instanceof InterfaceC20279p) && !TextUtils.isEmpty(this.f25076Z0)) {
            EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC21916d.f65250a, 100)));
        }
        this.f25089m1 = true;
        C20510b c20510b = this.f25086j1;
        if (c20510b != null) {
            c20510b.m65560i();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        m30615G3();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        try {
            super.onRequestPermissionsResult(i11, strArr, iArr);
            AbstractC21602a.m69285e(i11, strArr, iArr, this);
        } catch (Exception unused) {
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        WVUCWebView wVUCWebView;
        if (this.f25089m1) {
            try {
                SimpleWebViewFragment simpleWebViewFragment = (SimpleWebViewFragment) m9661l1().m9789p0(AbstractC22821b.f67726d);
                if (simpleWebViewFragment != null && (wVUCWebView = simpleWebViewFragment.f59609O0) != null && wVUCWebView.getUrl() != null) {
                    String str = C14074a.m49734c().get("H5UTPARAMS", m30643f3(simpleWebViewFragment.f59609O0.getUrl()));
                    if (!TextUtils.isEmpty(str)) {
                        Map mapM30628E3 = m30628E3(str);
                        this.f25087k1 = mapM30628E3;
                        if (mapM30628E3 != null) {
                            mapM30628E3.remove("pageId");
                            this.f25087k1.remove("referPageId");
                        }
                    }
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("SimpleWebView", e11, new Object[0]);
            }
        }
        super.onResume();
        try {
            if (this.f25068R0) {
                PowerManager powerManager = (PowerManager) getSystemService("power");
                this.f25069S0 = powerManager;
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870922, "SimpleWebViewActivity");
                this.f25070T0 = wakeLockNewWakeLock;
                wakeLockNewWakeLock.acquire();
            }
            if ((this.f25091s0 instanceof InterfaceC20279p) && !TextUtils.isEmpty(this.f25076Z0)) {
                InterfaceC20279p interfaceC20279p = (InterfaceC20279p) this.f25091s0;
                this.f25059I0 = interfaceC20279p;
                this.f25077a1 = "enter";
                interfaceC20279p.mo29810i0("enter");
            }
        } catch (Exception e12) {
            AbstractC8190i.m30866d("SimpleWebView", e12, new Object[0]);
        }
        HashMap map = new HashMap();
        map.put("url", getPage());
        TrackUtil.onCommitEvent("H5_CTRL_WEB_VIEW", map);
        C20510b c20510b = this.f25086j1;
        if (c20510b != null) {
            c20510b.m65554b();
        }
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        Fragment fragment = this.f25091s0;
        if ((fragment instanceof SimpleWebViewFragment) && ((SimpleWebViewFragment) fragment).mo29809g5()) {
            finish();
        }
    }

    /* renamed from: p3 */
    public final boolean m30653p3() {
        try {
            String strM30827f = AbstractC8182a.m30827f();
            if (!strM30827f.equalsIgnoreCase("vx3") && !strM30827f.equalsIgnoreCase("u65gt")) {
                if (!strM30827f.equalsIgnoreCase("p89")) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return true;
        }
    }

    /* renamed from: q3 */
    public final boolean m30654q3() {
        return !TextUtils.isEmpty(this.f25072V0);
    }

    /* renamed from: r3 */
    public final /* synthetic */ void m30655r3() {
        Toast.makeText(this, getString(AbstractC4769b0.f17154a), 0).show();
        finish();
    }

    /* renamed from: s3 */
    public final void m30656s3() {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.f25093u0)));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SimpleWebViewActivity", e11, new Object[0]);
        }
        finish();
    }

    /* renamed from: t3 */
    public final void m30657t3() {
        if (m30654q3()) {
            C23038a.m72957f().m72958g(this.f24432X, this, this.f25072V0);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity
    /* renamed from: u2 */
    public boolean mo29836u2() {
        return super.mo29836u2();
    }

    /* renamed from: u3 */
    public void m30658u3(String str, String str2) {
        String str3;
        String str4 = null;
        try {
            HashMap mapM29441c = AbstractC7863e.m29441c(URLDecoder.decode(str2, Constants.ENCODING));
            str3 = (String) mapM29441c.get("selectedAddressId");
            try {
                str4 = (String) mapM29441c.get("targetLang");
            } catch (Exception e11) {
                e = e11;
                AbstractC8190i.m30866d("", e, new Object[0]);
                m30659v3(str, str3, str4);
            }
        } catch (Exception e12) {
            e = e12;
            str3 = null;
        }
        m30659v3(str, str3, str4);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity
    /* renamed from: v2 */
    public Drawable mo29837v2() {
        return this.f25062L0 ? getResources().getDrawable(AbstractC20858c.f61738f) : super.mo29837v2();
    }

    /* renamed from: v3 */
    public void m30659v3(String str, String str2, String str3) {
        this.f25088l1 = str;
        Bundle bundle = new Bundle();
        bundle.putBoolean("isFromOrder", true);
        bundle.putString("selAddressId", str2);
        bundle.putString("targetLang", str3);
        Nav.m30740h(this).m30755I(bundle).m30763g(2).m30750D("https://ilogisticsaddress.aliexpress.com/addressList.htm");
    }

    /* renamed from: w3 */
    public void m30660w3(String str) {
        this.f25097y0 = str;
    }

    /* renamed from: x3 */
    public final void m30661x3() {
        try {
            DialogInterfaceC0516c.a aVar = new DialogInterfaceC0516c.a(this);
            aVar.m1524j(MessageFormat.format(getString(AbstractC22824e.f67749c), this.f25093u0));
            aVar.m1531q(getString(AbstractC22824e.f67747a), new DialogInterface.OnClickListener() { // from class: wt.h
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    dialogInterface.dismiss();
                }
            });
            aVar.m1515a().show();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: y3 */
    public final void m30662y3() {
        if (m30654q3() && getResources().getConfiguration().getLayoutDirection() != 1 && DialogC3636a.m15819f(this, "promotion_first_guide_prefix")) {
            this.f25075Y0.postDelayed(new RunnableC8141d(), 500L);
        }
    }

    /* renamed from: z3 */
    public final void m30663z3() {
        try {
            ToastUtil.m29423a(this, MessageFormat.format(getString(AbstractC22824e.f67749c), this.f25093u0), 0);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
