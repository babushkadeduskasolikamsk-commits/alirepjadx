package com.aliexpress.aer.gid;

import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink;
import com.aliexpress.service.nav.Nav;
import kotlin.Metadata;
import ru.aliexpress.buyer.core.activity.CoreActivity;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/gid/RedirectGidActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "module-aer-gid_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class RedirectGidActivity extends CoreActivity {
    public RedirectGidActivity() {
        super(0, 1, null);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String dataString;
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        if (intent == null || (dataString = intent.getDataString()) == null) {
            finish();
        } else {
            Nav.m30740h(this).m30750D(new AerWebViewDeeplink.C7624a(dataString).m28953d(false).m28951b());
            finish();
        }
    }
}
