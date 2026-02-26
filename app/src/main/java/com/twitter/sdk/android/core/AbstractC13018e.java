package com.twitter.sdk.android.core;

import android.content.Context;
import android.content.Intent;

/* renamed from: com.twitter.sdk.android.core.e */
/* loaded from: classes5.dex */
public abstract class AbstractC13018e {
    /* renamed from: a */
    public static boolean m46678a(Context context, Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
