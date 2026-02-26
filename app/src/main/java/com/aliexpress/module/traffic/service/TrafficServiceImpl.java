package com.aliexpress.module.traffic.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.aliexpress.module.traffic.AbstractC8109e;
import com.aliexpress.module.traffic.AbstractC8131w;
import com.aliexpress.module.traffic.C8106b;
import com.aliexpress.module.traffic.C8110f;
import com.aliexpress.module.traffic.C8117m;
import com.aliexpress.module.traffic.C8123s;
import com.aliexpress.module.traffic.util.AffiliateUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import er.InterfaceC14288a;
import er.InterfaceC14289b;
import java.net.URI;
import java.util.Map;

/* loaded from: classes.dex */
public class TrafficServiceImpl extends ITrafficService {
    private static final String TAG = "TrafficServiceImpl";

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void affiliates2sStat(Context context, String str) {
        AffiliateUtil.m30581a(context, str);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void deepLinkControllerInit(Context context) {
        C8106b.m30447b().m30449d(context);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public int getActivityNum() {
        return C8117m.m30545h().m30546f();
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public String getActivityReferrer(Activity activity) {
        return C8123s.m30564c().getActivityReferrer(activity);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void getAdid(InterfaceC14288a interfaceC14288a) {
        C8110f.m30473h(null).m30476e(interfaceC14288a);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public String getInstallReferrer() {
        return C8123s.m30564c().m30567b();
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public String getOutsideSrcApp() {
        return C8123s.m30565d();
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public String getUA(WebView webView) {
        return AbstractC8109e.m30464b(webView);
    }

    @Override // p548r9.AbstractC20694c
    public void init(Application application) {
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public boolean isAffiHomeUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            if ("mbest.aliexpress.com".equals(uriCreate.getHost()) || "best.aliexpress.com".equals(uriCreate.getHost())) {
                if (!TextUtils.isEmpty(uriCreate.getPath()) && !"/m/promote.htm".equals(uriCreate.getPath()) && !"/m/promote.html".equals(uriCreate.getPath()) && !"/affiliate/home.htm".equals(uriCreate.getPath())) {
                    if ("/affiliate/home.html".equals(uriCreate.getPath())) {
                    }
                }
                return true;
            }
            return false;
        } catch (Exception e11) {
            AbstractC8190i.m30866d(TAG, e11, new Object[0]);
            return false;
        }
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public boolean isLimitAdTrackingEnabled(Context context) {
        return C8110f.m30473h(context).mo30475b();
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void setDeepLinkUrl(String str) {
        C8123s.m30564c().m30573j(str);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void setTrafficTrackMap(Map<String, String> map) {
        AbstractC8131w.m30590a(map);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void trackAffUrl(Context context, String str) {
        AffiliateUtil.m30584d(context, str);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void trackEvent(String str) {
        AbstractC8109e.m30467e(str);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public String getAdid(Context context) {
        return C8110f.m30473h(context).mo30474a();
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void isLimitAdTrackingEnabled(Context context, InterfaceC14289b interfaceC14289b) {
        C8110f.m30473h(context).m30478i(interfaceC14289b);
    }

    @Override // com.aliexpress.module.traffic.service.ITrafficService
    public void getAdid(Context context, InterfaceC14288a interfaceC14288a) {
        C8110f.m30473h(context).m30476e(interfaceC14288a);
    }
}
