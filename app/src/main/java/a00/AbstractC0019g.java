package a00;

import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.UserManager;
import android.util.Log;
import com.alipay.alipaysecuritysdk.rds.constant.DictionaryKeys;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import d00.AbstractC13910m;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import n00.AbstractC19276j;
import n00.AbstractC19284r;
import p00.C20001d;

/* renamed from: a00.g */
/* loaded from: classes.dex */
public abstract class AbstractC0019g {

    /* renamed from: a */
    public static final int f27a = 12451000;

    /* renamed from: c */
    public static boolean f29c = false;

    /* renamed from: d */
    public static boolean f30d = false;

    /* renamed from: b */
    public static final AtomicBoolean f28b = new AtomicBoolean();

    /* renamed from: e */
    public static final AtomicBoolean f31e = new AtomicBoolean();

    /* renamed from: a */
    public static void m46a(Context context) {
        if (f28b.getAndSet(true)) {
            return;
        }
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
            if (notificationManager != null) {
                notificationManager.cancel(10436);
            }
        } catch (SecurityException unused) {
        }
    }

    /* renamed from: b */
    public static void m47b(Context context, int i11) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        int iMo13j = C0015e.m31h().mo13j(context, i11);
        if (iMo13j != 0) {
            Intent intentMo9d = C0015e.m31h().mo9d(context, iMo13j, "e");
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo13j).length() + 46);
            sb2.append("GooglePlayServices not available due to error ");
            sb2.append(iMo13j);
            Log.e("GooglePlayServicesUtil", sb2.toString());
            if (intentMo9d != null) {
                throw new GooglePlayServicesRepairableException(iMo13j, "Google Play Services not available", intentMo9d);
            }
            throw new GooglePlayServicesNotAvailableException(iMo13j);
        }
    }

    /* renamed from: c */
    public static int m48c(Context context) {
        try {
            return context.getPackageManager().getPackageInfo("com.google.android.gms", 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    /* renamed from: d */
    public static String m49d(int i11) {
        return ConnectionResult.m33984Q0(i11);
    }

    /* renamed from: e */
    public static Context m50e(Context context) {
        try {
            return context.createPackageContext("com.google.android.gms", 3);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static Resources m51f(Context context) {
        try {
            return context.getPackageManager().getResourcesForApplication("com.google.android.gms");
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: g */
    public static boolean m52g(Context context) {
        if (!f30d) {
            try {
                PackageInfo packageInfoM64265e = C20001d.m64268a(context).m64265e("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                C0021h.m66a(context);
                if (packageInfoM64265e == null || C0021h.m67d(packageInfoM64265e, false) || !C0021h.m67d(packageInfoM64265e, true)) {
                    f29c = false;
                } else {
                    f29c = true;
                }
                f30d = true;
            } catch (PackageManager.NameNotFoundException unused) {
                f30d = true;
            } catch (Throwable th2) {
                f30d = true;
                throw th2;
            }
        }
        return f29c || !AbstractC19276j.m61920b();
    }

    /* renamed from: h */
    public static int m53h(Context context) {
        return m54i(context, f27a);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b9  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m54i(android.content.Context r11, int r12) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: a00.AbstractC0019g.m54i(android.content.Context, int):int");
    }

    /* renamed from: j */
    public static boolean m55j(Context context, int i11) {
        if (i11 == 18) {
            return true;
        }
        if (i11 == 1) {
            return m59n(context, "com.google.android.gms");
        }
        return false;
    }

    /* renamed from: k */
    public static boolean m56k(Context context) {
        Object systemService = context.getSystemService(DictionaryKeys.V2_USER);
        AbstractC13910m.m49335l(systemService);
        Bundle applicationRestrictions = ((UserManager) systemService).getApplicationRestrictions(context.getPackageName());
        return applicationRestrictions != null && MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES.equals(applicationRestrictions.getString("restricted_profile"));
    }

    /* renamed from: l */
    public static boolean m57l(int i11) {
        return i11 == 1 || i11 == 2 || i11 == 3 || i11 == 9;
    }

    /* renamed from: m */
    public static boolean m58m(Context context, int i11, String str) {
        return AbstractC19284r.m61946b(context, i11, str);
    }

    /* renamed from: n */
    public static boolean m59n(Context context, String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        boolean zEquals = str.equals("com.google.android.gms");
        try {
            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().getAppPackageName())) {
                    return true;
                }
            }
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 8192);
        } catch (PackageManager.NameNotFoundException | Exception unused) {
        }
        return zEquals ? applicationInfo.enabled : applicationInfo.enabled && !m56k(context);
    }
}
