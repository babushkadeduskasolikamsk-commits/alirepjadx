package com.alibaba.aliexpress.android.search.nav;

import android.os.Bundle;
import com.aliexpress.framework.base.AEBasicActivity;
import p271hi.AbstractC15142f;
import p806z6.C23338a;

/* loaded from: classes.dex */
public class SearchActivity extends AEBasicActivity {
    @Override // com.aliexpress.framework.base.AEBasicActivity, com.aliexpress.service.app.BaseCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!AbstractC15142f.m52875c(null)) {
            C23338a.m73857f(this);
        } else {
            C23338a.m73856e(this, getIntent());
            finish();
        }
    }
}
