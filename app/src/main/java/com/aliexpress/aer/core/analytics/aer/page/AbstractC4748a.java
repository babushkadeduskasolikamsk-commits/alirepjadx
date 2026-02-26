package com.aliexpress.aer.core.analytics.aer.page;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.adjust.sdk.Constants;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import se.AbstractC21520b;

/* renamed from: com.aliexpress.aer.core.analytics.aer.page.a */
/* loaded from: classes.dex */
public abstract class AbstractC4748a {
    /* renamed from: a */
    public static final String m19839a(Intent intent) {
        Uri.Builder builderBuildUpon;
        Set<String> setKeySet;
        Object obj;
        Uri data = intent.getData();
        if (data != null && (builderBuildUpon = data.buildUpon()) != null) {
            Bundle extras = intent.getExtras();
            if (extras != null && (setKeySet = extras.keySet()) != null) {
                for (String str : setKeySet) {
                    Uri data2 = intent.getData();
                    if ((data2 != null ? data2.getQueryParameter(str) : null) == null) {
                        Bundle extras2 = intent.getExtras();
                        String string = (extras2 == null || (obj = extras2.get(str)) == null) ? null : obj.toString();
                        if (!Intrinsics.areEqual(str, Constants.REFERRER) && string != null) {
                            builderBuildUpon.appendQueryParameter(str, string);
                        }
                    }
                }
            }
            Uri uriBuild = builderBuildUpon.build();
            if (uriBuild != null) {
                return uriBuild.toString();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static final String m19840b(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        String strM69057b = AbstractC21520b.m69057b(fragment);
        if (strM69057b != null) {
            return StringsKt.substringBefore$default(strM69057b, '?', (String) null, 2, (Object) null);
        }
        return null;
    }

    /* renamed from: c */
    public static final String m19841c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intent intent = activity.getIntent();
        if (intent != null) {
            return m19842d(intent);
        }
        return null;
    }

    /* renamed from: d */
    public static final String m19842d(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        String stringExtra = intent.getStringExtra(Constants.DEEPLINK);
        if (stringExtra == null) {
            return m19839a(intent);
        }
        intent.removeExtra(Constants.DEEPLINK);
        return stringExtra;
    }
}
