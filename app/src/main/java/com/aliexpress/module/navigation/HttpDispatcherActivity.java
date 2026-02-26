package com.aliexpress.module.navigation;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.felin.core.common.ContentStatusFrameLayout;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.home.service.IHomeService;
import com.aliexpress.module.navigation.service.UrlPreProcessUtil;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import fr.C14536b;
import fr.InterfaceC14535a;
import java.util.HashMap;
import java.util.Map;
import p548r9.AbstractC20694c;
import p625tp.AbstractC21913a;
import sh.C21545a;
import ss.AbstractC21592d;

/* loaded from: classes4.dex */
public class HttpDispatcherActivity extends AEBasicActivity {

    /* renamed from: s0 */
    public static final String f24736s0 = "HttpDispatcherActivity";

    /* renamed from: p0 */
    public String f24737p0;

    /* renamed from: q0 */
    public boolean f24738q0 = false;

    /* renamed from: r0 */
    public final InterfaceC14535a f24739r0 = new C8019a();

    /* renamed from: com.aliexpress.module.navigation.HttpDispatcherActivity$a */
    public class C8019a implements InterfaceC14535a {
        public C8019a() {
        }

        @Override // fr.InterfaceC14535a
        /* renamed from: a */
        public void mo19312a(String str) {
            Nav.m30740h(HttpDispatcherActivity.this).m30750D(str);
            HttpDispatcherActivity.this.m30166K2();
        }

        @Override // fr.InterfaceC14535a
        public void onError() {
            Nav.m30740h(HttpDispatcherActivity.this).m30750D("https://m.aliexpress.com/home.htm");
            HttpDispatcherActivity.this.m30166K2();
        }
    }

    /* renamed from: O2 */
    private void m30165O2(String str, String str2) {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService == null) {
            return;
        }
        trafficService.trafficRedirect(new C14536b(str, str2, mo17148S0(), 77212), this.f24739r0);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        map.put("URL", this.f24737p0);
        AbstractC8190i.m30867e("HttpDispatcher TRACK_PARAM_URL", this.f24737p0, new Object[0]);
        return map;
    }

    /* renamed from: K2 */
    public final void m30166K2() {
        finish();
        overridePendingTransition(0, 0);
    }

    /* renamed from: L2 */
    public final boolean m30167L2(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        if (str.startsWith("http://s.click.aliexpress") || str.startsWith("https://s.click.aliexpress") || str.startsWith("aliexpress://")) {
            try {
                if ("N".equals(Uri.parse(str).getQueryParameter("need_stay"))) {
                    return false;
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("Traffic.TrafficGateway", e11, new Object[0]);
            }
        }
        return true;
    }

    /* renamed from: M2 */
    public final String m30168M2(String str) {
        if (str.startsWith(AbstractC21913a.f65243c)) {
            str = str.replace(AbstractC21913a.f65243c, "");
        }
        return str.startsWith(AbstractC21913a.f65244d) ? str.replace(AbstractC21913a.f65244d, "") : str;
    }

    /* renamed from: N2 */
    public final String m30169N2(String str) {
        return UrlPreProcessUtil.preProcessUrl(m30168M2(str));
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return f24736s0;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String activityReferrer;
        super.onCreate(bundle);
        String strValueOf = String.valueOf(m29822A2());
        this.f24737p0 = strValueOf;
        if (!AbstractC21592d.m69259c(strValueOf)) {
            finish();
            return;
        }
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            trafficService.trackTrafficEnterHttpEvent(this.f24737p0, this);
            activityReferrer = trafficService.getActivityReferrer(this);
        } else {
            activityReferrer = "";
        }
        AbstractC8190i.m30867e("Traffic.TrafficGateway", "deeplink url: " + this.f24737p0, new Object[0]);
        if (trafficService != null) {
            trafficService.setDeepLinkUrl(this.f24737p0);
        }
        String strM30169N2 = m30169N2(this.f24737p0);
        this.f24737p0 = strM30169N2;
        Uri uri = Uri.parse(strM30169N2);
        if (!"https://www.aliexpress.com".equals(this.f24737p0) && !"http://www.aliexpress.com".equals(this.f24737p0) && !"https://sale.aliexpress.com".equals(this.f24737p0) && !"http://sale.aliexpress.com".equals(this.f24737p0) && !"https://m.aliexpress.com".equals(this.f24737p0) && !"http://m.aliexpress.com".equals(this.f24737p0) && !"https://www.aliexpress.ru".equals(this.f24737p0) && !"http://www.aliexpress.ru".equals(this.f24737p0)) {
            if (!("https://sale." + C21545a.m69153a("sale")).equals(this.f24737p0)) {
                if (!("http://sale." + C21545a.m69153a("sale")).equals(this.f24737p0) && !"https://m.aliexpress.ru".equals(this.f24737p0) && !"http://m.aliexpress.ru".equals(this.f24737p0) && !"s.click.aliexpress.com".equals(uri.getHost()) && !"a.aliexpress.com".equals(uri.getHost())) {
                    String str = this.f24737p0;
                    if (str != null && trafficService != null && trafficService.mustHandleWithAffiliate(str)) {
                        m30165O2(this.f24737p0, activityReferrer);
                        setContentView(AbstractC8033j.f24767d);
                        ((ContentStatusFrameLayout) findViewById(AbstractC8032i.f24762a)).setMode(0);
                        return;
                    }
                    IHomeService iHomeService = (IHomeService) AbstractC20694c.getServiceInstance(IHomeService.class);
                    if (iHomeService == null || !iHomeService.isMainOpened()) {
                        setContentView(AbstractC8033j.f24766c);
                    }
                    Nav.m30740h(this).m30750D(this.f24737p0);
                    if (iHomeService == null || !iHomeService.isMainOpened()) {
                        return;
                    }
                    m30166K2();
                    return;
                }
            }
        }
        Nav.m30740h(this).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        IHomeService iHomeService;
        super.onResume();
        if (this.f24738q0) {
            if (m30167L2(this.f24737p0) && (iHomeService = (IHomeService) AbstractC20694c.getServiceInstance(IHomeService.class)) != null) {
                AbstractC8190i.m30863a("Traffic.TrafficGateway", " service.isMainOpened = " + iHomeService.isMainOpened(), new Object[0]);
                if (!iHomeService.isMainOpened()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("needInterrupt", true);
                    Nav.m30740h(this).m30755I(bundle).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
                }
            }
            m30166K2();
        }
        this.f24738q0 = true;
    }
}
