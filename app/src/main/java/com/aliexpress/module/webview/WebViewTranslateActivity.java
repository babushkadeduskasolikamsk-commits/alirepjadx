package com.aliexpress.module.webview;

import android.os.Bundle;
import com.aliexpress.framework.base.AEBasicActivity;
import p720wt.AbstractC22821b;
import p720wt.AbstractC22822c;
import p720wt.C22829j;

/* loaded from: classes4.dex */
public class WebViewTranslateActivity extends AEBasicActivity {
    @Override // com.aliexpress.framework.base.AEBasicActivity, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC22822c.f67740c);
        String stringExtra = getIntent().getStringExtra("translate_text");
        C22829j c22829j = new C22829j();
        c22829j.m72464e5(stringExtra);
        if (bundle == null) {
            m9661l1().m9794r().m10025q(AbstractC22821b.f67724b, c22829j, "webViewTranslateFragment").mo9919h();
        }
    }
}
