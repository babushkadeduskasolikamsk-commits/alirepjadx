package ru.aliexpress.aer.module.aer.pdp.redesign.legacy;

import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.MenuItem;
import androidx.fragment.app.FragmentManager;
import cd0.C3665a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p271hi.AbstractC15142f;
import p364kf.C17759a;
import p548r9.AbstractC20694c;
import p563rq.AbstractC20856a;
import p618t7.C21782c;
import ru.aliexpress.aer.module.aer.pdp.redesign.pdpExperimental.mainView.PdpActivityV3;
import zc0.AbstractC23391a;

/* loaded from: classes3.dex */
public class ProductDetailActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public String f61840p0;

    /* renamed from: q0 */
    public String f61841q0;

    /* renamed from: r0 */
    public String f61842r0;

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        if (AbstractC8194m.m30886g(this.f61840p0)) {
            map.put("productId", this.f61840p0);
        }
        if (AbstractC8194m.m30886g(this.f61842r0)) {
            map.put("ugcchannel", this.f61842r0);
        }
        map.put("_rid", this.f61841q0);
        if (getIntent() != null && getIntent().getExtras() != null) {
            String string = getIntent().getExtras().getString("_t");
            if (AbstractC8194m.m30886g(string)) {
                map.put("_t", string);
            }
        }
        return map;
    }

    /* renamed from: J2 */
    public final String m66793J2(Uri uri) {
        if (uri != null && !TextUtils.isEmpty(uri.getPath())) {
            List<String> pathSegments = uri.getPathSegments();
            if (!pathSegments.isEmpty()) {
                for (String str : pathSegments) {
                    if (m66797N2(str)) {
                        return str;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: K2 */
    public final void m66794K2() {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        if (trafficService != null) {
            trafficService.handleCPSItemClick(getIntent());
        }
    }

    /* renamed from: L2 */
    public final boolean m66795L2(Intent intent) {
        if (intent == null || intent.getData() == null) {
            return false;
        }
        String path = getIntent().getData().getPath();
        return !TextUtils.isEmpty(path) && path.contains("reviews");
    }

    /* renamed from: M2 */
    public final boolean m66796M2() {
        TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
        return trafficService != null && trafficService.getActivityNum() == 1;
    }

    /* renamed from: N2 */
    public final boolean m66797N2(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (!Character.isDigit(cCharAt) && cCharAt != '_') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: O2 */
    public final void m66798O2() {
        Intent intent = new Intent(this, (Class<?>) PdpActivityV3.class);
        if (getIntent() != null && getIntent().getExtras() != null) {
            intent.putExtras(getIntent().getExtras());
        }
        intent.setData(getIntent().getData());
        startActivity(intent);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "Detail";
    }

    @Override // com.aliexpress.framework.base.BaseBusinessActivity
    /* renamed from: o2 */
    public void mo29847o2() {
        Uri data;
        try {
            super.mo29847o2();
            if (getIntent() != null && (data = getIntent().getData()) != null) {
                ((TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class)).trackAffUrl(this, data.toString().replace(WVUtils.URL_SEPARATOR, "/"));
            }
            AbstractC23391a.m74031d(getIntent());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        int iM9817z0 = fragmentManagerM9661l1.m9817z0();
        if (iM9817z0 > 0) {
            String name = fragmentManagerM9661l1.m9814y0(iM9817z0 - 1).getName();
            if (TextUtils.equals(name, "intoProductOptionsSkuNewSelectFragment") || TextUtils.equals(name, "intoShippingPackageFragment") || TextUtils.equals(name, "intoGroupBuyJoiningFragment")) {
                m29835t2().setVisibility(0);
            }
            if (TextUtils.equals(name, "intoConversationDetailFragment")) {
                m29835t2().setTitle("");
            }
            super.onBackPressed();
        } else if (m66796M2()) {
            finish();
            Nav.m30740h(this).m30750D("https://m.aliexpress.com/home.htm");
            TrackUtil.onCommitEvent("APPLINK_ENTER_DETAIL_THEN_MAIN_ACTIVITY", new HashMap());
        } else {
            super.onBackPressed();
        }
        TrackUtil.onUserClick("Detail", "DetailBackPressed", mo17146H0());
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        getWindow().setBackgroundDrawable(new ColorDrawable(-1));
        Intent intent = getIntent();
        if (intent.getData() != null && intent.getData().getAuthority() != null && intent.getData().getAuthority().startsWith("aliexpress.ru")) {
            AbstractC4750c.m19865a().m19831v(intent.getDataString());
        }
        if (!((Boolean) C17759a.m57822R().getValue()).booleanValue() || !m66795L2(intent)) {
            if (AbstractC15142f.m52875c(this)) {
                super.onCreate(bundle);
                m66794K2();
                C3665a.f12522a.m15876f(this, intent);
                finish();
                return;
            }
            super.onCreate(bundle);
            m66794K2();
            m66798O2();
            finish();
            return;
        }
        String strM66793J2 = m66793J2(intent.getData());
        this.f61840p0 = strM66793J2;
        if (!TextUtils.isEmpty(strM66793J2)) {
            intent.putExtra("productId", this.f61840p0);
            intent.putExtra("compositeKey", this.f61840p0);
            super.onCreate(bundle);
            m66794K2();
            if (AbstractC15142f.m52875c(this)) {
                C3665a.f12522a.m15876f(this, intent);
            } else {
                m66798O2();
            }
            Nav.m30740h(this).m30750D("https://aliexpress.ru/item-reviews/" + this.f61840p0 + ".html");
        }
        finish();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC8190i.m30867e("ProductDetailActivity", "onDestroy " + this, new Object[0]);
        C21782c.m69654b().m69655a();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        int iM9817z0 = fragmentManagerM9661l1.m9817z0();
        if (iM9817z0 > 0) {
            String name = fragmentManagerM9661l1.m9814y0(iM9817z0 - 1).getName();
            if (TextUtils.equals(name, "shippingPackageFragment") || TextUtils.equals(name, "intoDetailSupplierInfoFragment") || TextUtils.equals(name, "intoConversationDetailFragment") || TextUtils.equals(name, "intoBuyerFeedbackFragment") || TextUtils.equals(name, "ShippingToFragment") || TextUtils.equals(name, "intoProductOptionsSkuNewSelectFragment") || TextUtils.equals(name, "intoGroupBuyJoiningFragment") || TextUtils.equals(name, "intoShippingPackageFragment") || TextUtils.equals(name, "intoShippingMethodFragment") || TextUtils.equals(name, "intoSelectionFragment")) {
                try {
                    fragmentManagerM9661l1.m9772i1();
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("", e11, new Object[0]);
                }
                if (TextUtils.equals(name, "intoProductOptionsSkuNewSelectFragment") || TextUtils.equals(name, "intoGroupBuyJoiningFragment") || TextUtils.equals(name, "intoShippingPackageFragment")) {
                    m29835t2().setVisibility(0);
                }
                return true;
            }
        }
        if (m66796M2()) {
            finish();
            Nav.m30740h(this).m30750D("https://m.aliexpress.com/home.htm");
            TrackUtil.onCommitEvent("APPLINK_ENTER_DETAIL_THEN_MAIN_ACTIVITY", new HashMap());
        } else {
            finish();
            overridePendingTransition(0, AbstractC20856a.f61715b);
        }
        TrackUtil.onUserClick("Detail", "DetailHomeBack", mo17146H0());
        return true;
    }
}
