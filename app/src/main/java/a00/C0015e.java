package a00;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.PendingIntentCompat;
import n00.AbstractC19276j;
import p00.C20001d;

/* renamed from: a00.e */
/* loaded from: classes.dex */
public class C0015e {

    /* renamed from: a */
    public static final int f20a = AbstractC0019g.f27a;

    /* renamed from: b */
    public static final C0015e f21b = new C0015e();

    /* renamed from: h */
    public static C0015e m31h() {
        return f21b;
    }

    /* renamed from: a */
    public void m32a(Context context) {
        AbstractC0019g.m46a(context);
    }

    /* renamed from: b */
    public int m33b(Context context) {
        return AbstractC0019g.m48c(context);
    }

    /* renamed from: c */
    public Intent m34c(int i11) {
        return mo9d(null, i11, null);
    }

    /* renamed from: d */
    public Intent mo9d(Context context, int i11, String str) {
        if (i11 != 1 && i11 != 2) {
            if (i11 != 3) {
                return null;
            }
            Uri uriFromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(uriFromParts);
            return intent;
        }
        if (context != null && AbstractC19276j.m61922d(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("gcore_");
        sb2.append(f20a);
        sb2.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
        }
        sb2.append("-");
        if (context != null) {
            sb2.append(context.getPackageName());
        }
        sb2.append("-");
        if (context != null) {
            try {
                sb2.append(C20001d.m64268a(context).m64265e(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String string = sb2.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder builderAppendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(string)) {
            builderAppendQueryParameter.appendQueryParameter("pcampaignid", string);
        }
        intent3.setData(builderAppendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* renamed from: e */
    public PendingIntent mo10e(Context context, int i11, int i12) {
        return m35f(context, i11, i12, null);
    }

    /* renamed from: f */
    public PendingIntent m35f(Context context, int i11, int i12, String str) {
        Intent intentMo9d = mo9d(context, i11, str);
        if (intentMo9d == null) {
            return null;
        }
        return PendingIntentCompat.m6717b(context, i12, intentMo9d, 134217728, false);
    }

    /* renamed from: g */
    public String mo11g(int i11) {
        return AbstractC0019g.m49d(i11);
    }

    /* renamed from: i */
    public int mo12i(Context context) {
        return mo13j(context, f20a);
    }

    /* renamed from: j */
    public int mo13j(Context context, int i11) {
        int iM54i = AbstractC0019g.m54i(context, i11);
        if (AbstractC0019g.m55j(context, iM54i)) {
            return 18;
        }
        return iM54i;
    }

    /* renamed from: k */
    public boolean m36k(Context context, int i11) {
        return AbstractC0019g.m55j(context, i11);
    }

    /* renamed from: l */
    public boolean m37l(Context context, String str) {
        return AbstractC0019g.m59n(context, str);
    }

    /* renamed from: m */
    public boolean mo14m(int i11) {
        return AbstractC0019g.m57l(i11);
    }
}
