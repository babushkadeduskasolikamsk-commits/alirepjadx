package com.aliexpress.module.traffic;

import android.app.Activity;
import android.content.Intent;
import android.net.ParseException;
import android.net.Uri;
import android.os.Build;
import com.aliexpress.module.traffic.service.interf.ITrafficManager;

/* renamed from: com.aliexpress.module.traffic.q */
/* loaded from: classes.dex */
public final class C8121q implements ITrafficManager {
    /* renamed from: a */
    public final Uri m30560a(Activity activity) {
        return Build.VERSION.SDK_INT >= 22 ? activity.getReferrer() : m30561b(activity);
    }

    /* renamed from: b */
    public final Uri m30561b(Activity activity) {
        Intent intent = activity.getIntent();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (stringExtra != null) {
            try {
                return Uri.parse(stringExtra);
            } catch (ParseException unused) {
            }
        }
        return null;
    }

    @Override // com.aliexpress.module.traffic.service.interf.ITrafficManager
    public String getActivityReferrer(Activity activity) {
        Uri uriM30560a;
        String string = (activity == null || (uriM30560a = m30560a(activity)) == null) ? "" : uriM30560a.toString();
        return string == null ? "" : string;
    }
}
