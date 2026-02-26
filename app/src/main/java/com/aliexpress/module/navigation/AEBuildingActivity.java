package com.aliexpress.module.navigation;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import com.aliexpress.framework.base.AEBasicActivity;
import p720wt.AbstractC22821b;

/* loaded from: classes4.dex */
public class AEBuildingActivity extends AEBasicActivity {
    /* renamed from: L2 */
    public final /* synthetic */ void m30095L2(View view) {
        super.onBackPressed();
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC8033j.f24765b);
        ((Toolbar) findViewById(AbstractC22821b.f67735m)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.module.navigation.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f24741a.m30095L2(view);
            }
        });
        if (bundle == null) {
            String stringExtra = getIntent().getStringExtra("url");
            Bundle bundle2 = new Bundle();
            bundle2.putString("url", stringExtra);
            C8024b c8024b = new C8024b();
            c8024b.m9642z4(bundle2);
            m9661l1().m9794r().m10025q(AbstractC8032i.f24763b, c8024b, "aeBuildingFragment").mo9919h();
        }
    }
}
