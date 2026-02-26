package com.aliexpress.module.shopcart;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4748a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.android.aerShopcartService.AerShopcartService;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.module.shopcart.service.IShopcartNavigationService;
import com.aliexpress.service.nav.Nav;
import p271hi.AbstractC15142f;
import p470or.AbstractC19845a;
import p470or.AbstractC19846b;
import p548r9.AbstractC20694c;
import p657ut.AbstractC22283d;
import p657ut.AbstractC22284e;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* loaded from: classes.dex */
public class ShopingCartActivity extends AEBasicActivity {

    /* renamed from: com.aliexpress.module.shopcart.ShopingCartActivity$a */
    /* loaded from: classes4.dex */
    public class C8085a implements InterfaceC22816b {

        /* renamed from: a */
        public final /* synthetic */ Bundle f24876a;

        public C8085a(Bundle bundle) {
            this.f24876a = bundle;
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            ShopingCartActivity.this.finish();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            ShopingCartActivity.this.m30345K2(this.f24876a);
        }
    }

    /* renamed from: K2 */
    public final void m30345K2(Bundle bundle) {
        Intent intent = getIntent();
        Bundle bundle2 = new Bundle();
        String queryParameter = (intent == null || intent.getData() == null) ? null : intent.getData().getQueryParameter("from");
        if (queryParameter == null) {
            queryParameter = "other";
        }
        bundle2.putString("from", queryParameter);
        IShopcartNavigationService iShopcartNavigationService = (IShopcartNavigationService) AbstractC20694c.getServiceInstance(IShopcartNavigationService.class);
        Fragment shopcartFragment = iShopcartNavigationService != null ? iShopcartNavigationService.getShopcartFragment(bundle2) : null;
        if (shopcartFragment != null && bundle == null) {
            m9661l1().m9794r().m10025q(AbstractC22283d.f66128a, shopcartFragment, "ShopCartFragment").mo9920i();
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        return "Cart";
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(5);
        if (AbstractC15142f.m52875c(this)) {
            super.onCreate(bundle);
            AbstractC19846b.m64086a(Nav.m30740h(this), new AbstractC19845a.b(AbstractC4748a.m19841c(this)));
            finish();
            return;
        }
        super.onCreate(bundle);
        setContentView(AbstractC22284e.f66129a);
        setProgressBarIndeterminateVisibility(false);
        AerShopcartService aerShopcartService = (AerShopcartService) AbstractC20694c.getServiceInstance(AerShopcartService.class);
        if (aerShopcartService != null) {
            if (!aerShopcartService.getAddToCartNeedLogin() || (aerShopcartService.getAddToCartNeedLogin() && C7039f.f22165a.mo26839a())) {
                m30345K2(bundle);
            } else {
                AbstractC22815a.m72455a(this, null, new C8085a(bundle));
            }
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        TrackUtil.onUserClick(getPage(), "Close");
        onBackPressed();
        return true;
    }
}
