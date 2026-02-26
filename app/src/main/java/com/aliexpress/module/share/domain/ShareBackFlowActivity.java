package com.aliexpress.module.share.domain;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OrangeConfig;
import p326j9.AbstractC17461k;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes4.dex */
public class ShareBackFlowActivity extends CoreActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getIntent() == null || getIntent().getData() == null) {
            finish();
            return;
        }
        String queryParameter = getIntent().getData().getQueryParameter("redirectUrl");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = getIntent().getData().getQueryParameter("rdtUrl");
        }
        if (TextUtils.isEmpty(queryParameter)) {
            finish();
            return;
        }
        String config = OrangeConfig.getInstance().getConfig("ae_android_share_backflow_decode", "openDecode", "false");
        if (Boolean.parseBoolean(config)) {
            queryParameter = Uri.decode(queryParameter);
        } else if (!queryParameter.startsWith("http://") && !queryParameter.startsWith("https://")) {
            queryParameter = Uri.decode(queryParameter);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("isFromShareBackFlowActivity", true);
        AbstractC17461k.m57049f(ShareLog.TAG, "share back origin url = " + queryParameter);
        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
        String queryParameter2 = getIntent().getData().getQueryParameter("businessType");
        if (!TextUtils.isEmpty(queryParameter2)) {
            builderBuildUpon.appendQueryParameter("businessType", queryParameter2);
            bundle2.putString("businessType", queryParameter2);
        }
        String queryParameter3 = getIntent().getData().getQueryParameter("spreadType");
        if (!TextUtils.isEmpty(queryParameter3)) {
            builderBuildUpon.appendQueryParameter("spreadType", queryParameter3);
            bundle2.putString("spreadType", queryParameter3);
        }
        String queryParameter4 = getIntent().getData().getQueryParameter("invitationCode");
        String queryParameter5 = Uri.parse(queryParameter).getQueryParameter("invitationCode");
        if (!TextUtils.isEmpty(queryParameter4)) {
            builderBuildUpon.appendQueryParameter("invitationCode", queryParameter4);
            bundle2.putString("invitationCode", queryParameter4);
        } else if (!TextUtils.isEmpty(queryParameter5)) {
            builderBuildUpon.appendQueryParameter("invitationCode", queryParameter5);
            bundle2.putString("invitationCode", queryParameter5);
        }
        String queryParameter6 = getIntent().getData().getQueryParameter("tt");
        if (!TextUtils.isEmpty(queryParameter6)) {
            builderBuildUpon.appendQueryParameter("tt", queryParameter6);
            bundle2.putString("tt", queryParameter6);
        }
        AbstractC17461k.m57049f(ShareLog.TAG, "share back to open url = " + builderBuildUpon.toString());
        if (AbstractC8194m.m30886g(queryParameter)) {
            if ((queryParameter.startsWith("http://") || queryParameter.startsWith("https://")) && !Boolean.parseBoolean(config)) {
                Nav.m30740h(this).m30755I(bundle2).m30750D(builderBuildUpon.toString());
            } else {
                Nav.m30740h(this).m30755I(bundle2).m30750D(Uri.decode(builderBuildUpon.toString()));
            }
        }
        finish();
    }
}
