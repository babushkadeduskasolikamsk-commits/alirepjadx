package com.google.android.gms.measurement.internal;

import a00.AbstractC0023i;
import android.content.Context;
import android.content.res.Resources;

/* renamed from: com.google.android.gms.measurement.internal.w6 */
/* loaded from: classes5.dex */
public abstract class AbstractC10720w6 {
    /* renamed from: a */
    public static String m37657a(Context context) {
        try {
            return context.getResources().getResourcePackageName(AbstractC0023i.f40a);
        } catch (Resources.NotFoundException unused) {
            return context.getPackageName();
        }
    }

    /* renamed from: b */
    public static final String m37658b(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier("google_app_id", "string", str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static final Boolean m37659c(String str, Resources resources, String str2) {
        int identifier = resources.getIdentifier("google_analytics_force_disable_updates", "bool", str2);
        if (identifier == 0) {
            return null;
        }
        try {
            return Boolean.valueOf(resources.getBoolean(identifier));
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }
}
