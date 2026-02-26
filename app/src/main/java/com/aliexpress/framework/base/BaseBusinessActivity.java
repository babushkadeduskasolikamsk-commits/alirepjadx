package com.aliexpress.framework.base;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.LayoutInflaterFactory2C0515b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.app.BaseActivity;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import com.p129ut.mini.UTAnalytics;
import com.taobao.orange.OConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p473ou.InterfaceC19972b;
import p548r9.AbstractC20694c;
import p607sp.AbstractC21585b;
import p789yp.InterfaceC23252a;
import p789yp.InterfaceC23253b;

/* loaded from: classes.dex */
public class BaseBusinessActivity extends BaseActivity implements InterfaceC19972b, InterfaceC23253b {

    /* renamed from: H */
    public ArrayList f24438H;

    /* renamed from: I */
    public AppCompatDelegate f24439I;

    /* renamed from: com.aliexpress.framework.base.BaseBusinessActivity$a */
    /* loaded from: classes4.dex */
    public class RunnableC7925a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ BusinessResult f24440a;

        public RunnableC7925a(BusinessResult businessResult) {
            this.f24440a = businessResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BaseBusinessActivity.this.m29846m2()) {
                BaseBusinessActivity.this.mo29833n2(this.f24440a);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    /* renamed from: R1 */
    public AppCompatDelegate mo1333R1() {
        return m29844k2();
    }

    @Override // p789yp.InterfaceC23253b
    /* renamed from: V */
    public void mo29842V(InterfaceC23252a interfaceC23252a) {
        if (this.f24438H == null) {
            this.f24438H = new ArrayList();
        }
        if (interfaceC23252a != null) {
            this.f24438H.add(interfaceC23252a);
        }
    }

    @Override // p473ou.InterfaceC19972b
    /* renamed from: Z */
    public final void mo29843Z(BusinessResult businessResult) {
        if (businessResult != null && m29846m2()) {
            if (AbstractC8192k.m30875b()) {
                mo29833n2(businessResult);
            } else {
                runOnUiThread(new RunnableC7925a(businessResult));
            }
        }
    }

    /* renamed from: k2 */
    public AppCompatDelegate m29844k2() {
        if (this.f24439I == null) {
            this.f24439I = LayoutInflaterFactory2C0515b.m1507R(this, m29845l2());
        }
        return this.f24439I;
    }

    /* renamed from: l2 */
    public AppCompatDelegate m29845l2() {
        return super.mo1333R1();
    }

    /* renamed from: m2 */
    public boolean m29846m2() {
        return !isFinishing();
    }

    /* renamed from: n2 */
    public void mo29833n2(BusinessResult businessResult) {
    }

    /* renamed from: o2 */
    public void mo29847o2() {
        Uri data;
        TrafficService trafficService;
        try {
            Intent intent = getIntent();
            if (intent == null || (data = intent.getData()) == null || !data.toString().startsWith(OConstant.HTTP)) {
                return;
            }
            Set<String> queryParameterNames = data.getQueryParameterNames();
            HashMap map = new HashMap();
            boolean z11 = intent.getExtras() != null && intent.getExtras().getBoolean("isFromShareBackFlowActivity");
            for (String str : queryParameterNames) {
                if (!TextUtils.isEmpty(data.getQueryParameter(str)) && !data.getQueryParameter(str).equals("null")) {
                    intent.putExtra(str, data.getQueryParameter(str));
                    if ("businessType".equals(str) || "spreadType".equals(str) || "srcSns".equals(str)) {
                        if ("srcSns".equals(str) && "sns_More".equals(data.getQueryParameter(str)) && data.getQueryParameter("tt") != null) {
                            map.put("sharesdk_" + str, data.getQueryParameter("tt"));
                        } else {
                            map.put("sharesdk_" + str, data.getQueryParameter(str));
                        }
                    }
                    if (z11) {
                        map.put(str, data.getQueryParameter(str));
                    }
                }
            }
            if (map.size() != 0) {
                UTAnalytics.getInstance().getDefaultTracker().updatePageProperties(this, map);
            }
            if (TextUtils.isEmpty(intent.getStringExtra("navPreMark")) && (trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class)) != null) {
                trafficService.trackEvent("open");
            }
            if ("android.intent.action.VIEW".equals(intent.getAction())) {
                String string = data.toString();
                Set<String> categories = intent.getCategories();
                if (string == null || categories == null) {
                    return;
                }
                if (categories.contains("android.intent.category.DEFAULT") || categories.contains("android.intent.category.BROWSABLE")) {
                    HashMap map2 = new HashMap();
                    map2.put("url", data.toString());
                    map2.put("ScreenType", AbstractC21585b.c.m69239c());
                    TrafficService trafficService2 = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
                    map2.put("sourceApplication", trafficService2 != null ? trafficService2.getActivityReferrer(this) : "");
                    TrackUtil.onCommitEvent("GlobalSiteToApp", map2);
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m29848p2();
    }

    @Override // com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ArrayList arrayList = this.f24438H;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC23252a) it.next()).onResume();
            }
        }
    }

    /* renamed from: p2 */
    public void m29848p2() {
        ArrayList arrayList = this.f24438H;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC23252a) it.next()).onDestroy();
            }
            this.f24438H.clear();
        }
    }
}
