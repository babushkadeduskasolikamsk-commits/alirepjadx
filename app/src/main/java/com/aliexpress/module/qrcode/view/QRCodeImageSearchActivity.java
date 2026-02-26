package com.aliexpress.module.qrcode.view;

import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import ru.aliexpress.buyer.core.activity.CoreActivity;

/* loaded from: classes.dex */
public class QRCodeImageSearchActivity extends CoreActivity {
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Nav.m30740h(this).m30748B(Uri.parse("https://m.aliexpress.com/aer/search/image.html"));
        finish();
    }
}
