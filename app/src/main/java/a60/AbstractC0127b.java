package a60;

import android.content.Context;
import android.content.res.Resources;
import com.twitter.sdk.android.core.C13051p;

/* renamed from: a60.b */
/* loaded from: classes5.dex */
public abstract class AbstractC0127b {
    /* renamed from: a */
    public static String m454a(Context context) {
        int i11 = context.getApplicationContext().getApplicationInfo().icon;
        return i11 > 0 ? context.getResources().getResourcePackageName(i11) : context.getPackageName();
    }

    /* renamed from: b */
    public static int m455b(Context context, String str, String str2) {
        return context.getResources().getIdentifier(str, str2, m454a(context));
    }

    /* renamed from: c */
    public static String m456c(Context context, String str, String str2) {
        Resources resources;
        int iM455b;
        return (context == null || (resources = context.getResources()) == null || (iM455b = m455b(context, str, "string")) <= 0) ? str2 : resources.getString(iM455b);
    }

    /* renamed from: d */
    public static void m457d(String str, String str2) {
        if (C13051p.m46778j()) {
            throw new IllegalStateException(str2);
        }
        C13051p.m46776g().mo46670w(str, str2);
    }
}
