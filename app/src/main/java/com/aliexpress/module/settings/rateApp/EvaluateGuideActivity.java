package com.aliexpress.module.settings.rateApp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import p563rq.AbstractC20856a;
import p607sp.AbstractC21585b;
import p756xs.AbstractC23035a;
import p756xs.AbstractC23036b;
import p756xs.AbstractC23037c;

/* loaded from: classes4.dex */
public class EvaluateGuideActivity extends AEBasicActivity implements View.OnClickListener {

    /* renamed from: p0 */
    public Button f24826p0;

    /* renamed from: q0 */
    public Button f24827q0;

    @Override // com.aliexpress.framework.base.AEBasicActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(AbstractC20856a.f61714a, AbstractC20856a.f61715b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != AbstractC23035a.f68383g) {
            if (id2 == AbstractC23035a.f68382f) {
                TrackUtil.onCommitEvent("evaluate_guide_leave_suggestion", new HashMap());
                Nav.m30740h(this).m30750D("https://m.aliexpress.com/app/suggestion.html");
                return;
            }
            return;
        }
        if (!AbstractC8182a.m30842u(this)) {
            TrackUtil.onCommitEvent("evaluate_guide_rate_other", new HashMap());
            ToastUtil.m29425c(this, AbstractC23037c.f68401d, ToastUtil.ToastType.INFO);
            return;
        }
        try {
            TrackUtil.onCommitEvent("evaluate_guide_rate_google_play", new HashMap());
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + AbstractC21585b.b.m69235a())));
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(AbstractC23036b.f68396c);
        this.f24826p0 = (Button) findViewById(AbstractC23035a.f68383g);
        this.f24827q0 = (Button) findViewById(AbstractC23035a.f68382f);
        this.f24826p0.setOnClickListener(this);
        this.f24827q0.setOnClickListener(this);
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // com.aliexpress.framework.base.AEBasicActivity
    /* renamed from: w2 */
    public String mo29838w2() {
        return getString(AbstractC23037c.f68400c);
    }
}
