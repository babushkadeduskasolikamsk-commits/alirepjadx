package com.aliexpress.module.navigation;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.felin.core.common.ContentStatusFrameLayout;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.navigation.service.UrlPreProcessUtil;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import fr.C14536b;
import fr.InterfaceC14535a;
import java.util.HashMap;
import p548r9.AbstractC20694c;
import p607sp.AbstractC21585b;
import ss.AbstractC21592d;

/* loaded from: classes.dex */
public class DispatcherActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public String f24725p0;

    /* renamed from: q0 */
    public final Handler f24726q0 = new Handler();

    /* renamed from: r0 */
    public final InterfaceC14535a f24727r0 = new C8011a();

    /* renamed from: com.aliexpress.module.navigation.DispatcherActivity$a */
    /* loaded from: classes4.dex */
    public class C8011a implements InterfaceC14535a {
        public C8011a() {
        }

        @Override // fr.InterfaceC14535a
        /* renamed from: a */
        public void mo19312a(String str) {
            Nav.m30740h(DispatcherActivity.this).m30750D(str);
            DispatcherActivity.this.finish();
        }

        @Override // fr.InterfaceC14535a
        public void onError() {
        }
    }

    /* renamed from: J2 */
    public final void m30153J2(String str, String str2) {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService == null) {
            return;
        }
        trafficService.trafficRedirect(new C14536b(str, str2, null, 77213), this.f24727r0);
    }

    /* renamed from: K2 */
    public final String m30154K2(String str) {
        if (str == null) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return (!"/app/web-view.htm".equals(uri.getPath()) || uri.getQueryParameter("url") == null) ? str : uri.buildUpon().scheme("aliexpress").authority("goto").path("").build().toString();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return false;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String activityReferrer;
        try {
            getWindow().setBackgroundDrawable(null);
            super.onCreate(bundle);
            String strValueOf = String.valueOf(m29822A2());
            this.f24725p0 = strValueOf;
            if (!strValueOf.startsWith("aliexpress://") && !this.f24725p0.startsWith("aliexpressru://") && !this.f24725p0.startsWith("https://m.aliexpress.com/app/web-view.htm")) {
                finish();
                return;
            }
            TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
            if (trafficService != null) {
                trafficService.trackTrafficEnterAliEvent(this.f24725p0, this);
                activityReferrer = trafficService.getActivityReferrer(this);
            } else {
                activityReferrer = "";
            }
            String strPreProcessUrl = UrlPreProcessUtil.preProcessUrl(this.f24725p0);
            this.f24725p0 = strPreProcessUrl;
            String strM30154K2 = m30154K2(strPreProcessUrl);
            this.f24725p0 = strM30154K2;
            if (trafficService != null) {
                trafficService.setDeepLinkUrl(strM30154K2);
            }
            String str = this.f24725p0;
            if (str != null && str.startsWith("aliexpress://goto")) {
                Uri uri = Uri.parse(this.f24725p0);
                if (uri.getQueryParameter("url") != null || uri.getQueryParameter("target_url") != null) {
                    String queryParameter = uri.getQueryParameter("url");
                    if (queryParameter == null) {
                        queryParameter = uri.getQueryParameter("target_url");
                    }
                    HashMap map = new HashMap();
                    map.put("redirectUrl", queryParameter);
                    map.put("sourceApplication", activityReferrer);
                    TrackUtil.onCommitEvent("Aliexpress_Goto_RedirectUrl", map);
                    if (!AbstractC21592d.m69260d(queryParameter)) {
                        try {
                            Nav.m30740h(this).m30758b().m30750D(queryParameter);
                            finish();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    } else if (queryParameter != null && trafficService != null && trafficService.mustHandleWithAffiliate(queryParameter)) {
                        m30153J2(queryParameter, activityReferrer);
                        setContentView(AbstractC8033j.f24767d);
                        ((ContentStatusFrameLayout) findViewById(AbstractC8032i.f24762a)).setMode(0);
                        return;
                    }
                }
            }
            setContentView(AbstractC8033j.f24764a);
            String str2 = this.f24725p0;
            if (str2 != null && str2.contains("/?")) {
                this.f24725p0 = this.f24725p0.replace("/?", WVUtils.URL_DATA_CHAR);
            }
            Nav.m30740h(this).m30750D(this.f24725p0.trim());
            HashMap map2 = new HashMap();
            map2.put("url", this.f24725p0);
            map2.put("ScreenType", AbstractC21585b.c.m69239c());
            map2.put("sourceApplication", activityReferrer);
            TrackUtil.onCommitEvent("GlobalSiteJsToApp", map2);
            if (trafficService != null) {
                trafficService.trackEvent("open");
            }
            finish();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.f24726q0.removeCallbacksAndMessages(null);
        super.onDestroy();
    }
}
