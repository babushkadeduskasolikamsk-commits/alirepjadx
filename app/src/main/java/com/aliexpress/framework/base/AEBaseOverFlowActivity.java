package com.aliexpress.framework.base;

import android.os.Build;
import android.os.Bundle;
import com.alibaba.felin.core.popup.IcsListPopupWindow;
import com.aliexpress.framework.module.adapter.OverflowAdapter;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20862g;
import p564rr.AbstractC20866c;

/* loaded from: classes4.dex */
public abstract class AEBaseOverFlowActivity extends AEBasicActivity {

    /* renamed from: p0 */
    public IcsListPopupWindow f24417p0;

    /* renamed from: q0 */
    public OverflowAdapter f24418q0;

    /* renamed from: J2 */
    public void m29817J2() {
        AbstractC20866c.m66753j(this, this.f24417p0, AbstractC20859d.f61750f);
    }

    /* renamed from: K2 */
    public void m29818K2() {
        IcsListPopupWindow icsListPopupWindow = new IcsListPopupWindow(this);
        this.f24417p0 = icsListPopupWindow;
        if (Build.VERSION.SDK_INT < 23) {
            icsListPopupWindow.m18218r(AbstractC20862g.f61790b);
        }
        OverflowAdapter overflowAdapter = new OverflowAdapter(this, mo29819L2(), getPage());
        this.f24418q0 = overflowAdapter;
        AbstractC20866c.m66749f(this, this.f24417p0, overflowAdapter);
        this.f24417p0.m18216p(this.f24418q0);
    }

    /* renamed from: L2 */
    public abstract OverflowAdapter.OverflowType mo29819L2();

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m29818K2();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.framework.base.BaseBusinessActivity, com.aliexpress.service.app.BaseActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            IcsListPopupWindow icsListPopupWindow = this.f24417p0;
            if (icsListPopupWindow != null && icsListPopupWindow.m18213m()) {
                this.f24417p0.m18209i();
            }
        } catch (Exception unused) {
        }
        super.onDestroy();
    }
}
