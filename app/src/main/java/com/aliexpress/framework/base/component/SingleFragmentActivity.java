package com.aliexpress.framework.base.component;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.utils.AbstractC8190i;
import p563rq.AbstractC20859d;
import p563rq.AbstractC20860e;
import p790yq.AbstractC23255b;

/* loaded from: classes4.dex */
public abstract class SingleFragmentActivity extends AEBasicActivity {
    /* renamed from: J2 */
    public abstract Fragment m29849J2();

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC20860e.f61757c);
        FragmentManager fragmentManagerM9661l1 = m9661l1();
        Fragment fragmentM9792q0 = fragmentManagerM9661l1.m9792q0("fragment");
        if (fragmentM9792q0 == null) {
            try {
                fragmentM9792q0 = (Fragment) AbstractC23255b.m73619a(m29849J2());
            } catch (Exception e11) {
                AbstractC8190i.m30866d("SingleFragmentActivity", e11, new Object[0]);
                finish();
                return;
            }
        }
        fragmentManagerM9661l1.m9794r().m10025q(AbstractC20859d.f61745a, fragmentM9792q0, "fragment").mo9919h();
    }
}
