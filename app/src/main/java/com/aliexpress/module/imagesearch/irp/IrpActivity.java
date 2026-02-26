package com.aliexpress.module.imagesearch.irp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.aliexpress.service.nav.Nav;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import s30.C21415i;

/* loaded from: classes.dex */
public class IrpActivity extends CoreActivity {
    /* renamed from: h2 */
    public final String m30055h2() {
        String string;
        Intent intent = getIntent();
        if (intent == null) {
            return null;
        }
        Bundle extras = intent.getExtras();
        if (extras != null && (string = extras.getString("imageurl")) != null) {
            return string;
        }
        Uri uri = (Uri) intent.getParcelableExtra("uri");
        if (uri != null) {
            return uri.toString();
        }
        String stringExtra = intent.getStringExtra("localpath");
        return stringExtra != null ? stringExtra : intent.getStringExtra("imageurl");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String strM30055h2 = m30055h2();
        String stringExtra = getIntent().getStringExtra("searchTrigger");
        if (strM30055h2 == null) {
            IrpFirebaseCrashlytics.m30060a(C21415i.m68740b(), getIntent().getExtras(), getIntent().getData());
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("searchTrigger", stringExtra);
        Nav.m30740h(this).m30755I(bundle2).m30748B(Uri.parse("https://m.aliexpress.com/aer/search/imageResult.html?imageurl=" + strM30055h2));
        finish();
    }
}
