package ru.mail.libverify.utils.permissions;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Bundle;
import bh0.AbstractC3402a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

@TargetApi(23)
/* loaded from: classes6.dex */
public class ShadowActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            requestPermissions(getIntent().getStringArrayExtra("permissions"), getIntent().getIntExtra(CommonUrlParts.REQUEST_ID, 0));
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        AbstractC3402a.m15233a(i11, strArr, iArr);
        finish();
    }
}
