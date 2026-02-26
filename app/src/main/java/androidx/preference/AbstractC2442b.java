package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: androidx.preference.b */
/* loaded from: classes.dex */
public abstract class AbstractC2442b {
    /* renamed from: a */
    public static SharedPreferences m11462a(Context context) {
        return context.getSharedPreferences(m11464c(context), m11463b());
    }

    /* renamed from: b */
    public static int m11463b() {
        return 0;
    }

    /* renamed from: c */
    public static String m11464c(Context context) {
        return context.getPackageName() + "_preferences";
    }
}
