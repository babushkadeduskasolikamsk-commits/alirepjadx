package p055c9;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.adjust.sdk.Constants;
import com.p129ut.device.UTDevice;
import java.io.UnsupportedEncodingException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import p212f9.AbstractC14458c;
import p326j9.AbstractC17453c;
import p326j9.AbstractC17466p;
import p326j9.AbstractC17472v;
import p326j9.AbstractC17474x;

/* renamed from: c9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC3631b {

    /* renamed from: a */
    public static C3632c f12458a;

    /* renamed from: a */
    public static void m15780a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("Alvin3", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("UTCommon", 0);
        if (sharedPreferences2 == null || sharedPreferences == null) {
            return;
        }
        String string = sharedPreferences.getString("EI", null);
        String string2 = sharedPreferences.getString("SI", null);
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2)) {
            return;
        }
        String string3 = sharedPreferences2.getString("EI", null);
        String string4 = sharedPreferences2.getString("SI", null);
        if (!string.equals(string3)) {
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.putString("EI", string);
            editorEdit.commit();
        }
        if (string2.equals(string4)) {
            return;
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
        editorEdit2.putString("SI", string2);
        editorEdit2.commit();
    }

    /* renamed from: b */
    public static C3632c m15781b(Context context) {
        if (context == null) {
            return null;
        }
        C3632c c3632cM15783d = m15783d(context);
        c3632cM15783d.m15806u(UTDevice.getUtdid(context));
        if (AbstractC17472v.m57098f(c3632cM15783d.m15786a())) {
            c3632cM15783d.m15797l(AbstractC17466p.m57073a(context));
        }
        if (AbstractC17472v.m57098f(c3632cM15783d.m15787b())) {
            c3632cM15783d.m15798m(AbstractC17466p.m57074b(context));
        }
        return c3632cM15783d;
    }

    /* renamed from: c */
    public static synchronized C3632c m15782c(Context context) {
        TimeZone timeZone;
        C3632c c3632c = f12458a;
        if (c3632c != null) {
            return c3632c;
        }
        if (context == null) {
            return null;
        }
        C3632c c3632cM15781b = m15781b(context);
        if (c3632cM15781b != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager == null) {
                    return null;
                }
                c3632cM15781b.m15796k(Build.MODEL);
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                    String str = packageInfo.versionName;
                    c3632cM15781b.m15807v("" + packageInfo.versionCode);
                    c3632cM15781b.m15790e(str);
                } catch (Exception unused) {
                    c3632cM15781b.m15807v("Unknown");
                    c3632cM15781b.m15790e("Unknown");
                }
                c3632cM15781b.m15791f(Build.BRAND);
                c3632cM15781b.m15800o("Android");
                if (m15784e()) {
                    c3632cM15781b.m15800o("aliyunos");
                }
                c3632cM15781b.m15801p(Build.VERSION.RELEASE);
                Configuration configuration = new Configuration();
                Settings.System.getConfiguration(context.getContentResolver(), configuration);
                Locale locale = configuration.locale;
                if (locale != null) {
                    c3632cM15781b.m15793h(locale.getCountry());
                    c3632cM15781b.m15799n(configuration.locale.toString());
                    Calendar calendar = Calendar.getInstance(configuration.locale);
                    if (calendar == null || (timeZone = calendar.getTimeZone()) == null) {
                        c3632cM15781b.m15805t("8");
                    } else {
                        c3632cM15781b.m15805t("" + (timeZone.getRawOffset() / Constants.ONE_HOUR));
                    }
                } else {
                    c3632cM15781b.m15793h("Unknown");
                    c3632cM15781b.m15799n("Unknown");
                    c3632cM15781b.m15805t("8");
                }
                try {
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                    int i11 = displayMetrics.widthPixels;
                    int i12 = displayMetrics.heightPixels;
                    c3632cM15781b.m15804s(i11);
                    c3632cM15781b.m15803r(i12);
                    if (i11 > i12) {
                        int i13 = i11 ^ i12;
                        i12 ^= i13;
                        i11 = i13 ^ i12;
                    }
                    c3632cM15781b.m15802q(i12 + "*" + i11);
                } catch (Exception unused2) {
                    c3632cM15781b.m15802q("Unknown");
                }
                c3632cM15781b.m15788c(AbstractC14458c.m50903c(context));
                c3632cM15781b.m15789d(AbstractC14458c.m50903c(context));
                String networkOperatorName = telephonyManager.getNetworkOperatorName();
                if (AbstractC17472v.m57098f(networkOperatorName)) {
                    networkOperatorName = "";
                }
                c3632cM15781b.m15792g(networkOperatorName);
                c3632cM15781b.m15794i(AbstractC17474x.m57103a());
            } catch (Exception unused3) {
                return null;
            }
        }
        f12458a = c3632cM15781b;
        return c3632cM15781b;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0096  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p055c9.C3632c m15783d(android.content.Context r8) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p055c9.AbstractC3631b.m15783d(android.content.Context):c9.c");
    }

    /* renamed from: e */
    public static boolean m15784e() {
        String property = System.getProperty("java.vm.name");
        return (property != null && property.toLowerCase().contains("lemur")) || System.getProperty("ro.yunos.version") != null;
    }

    /* renamed from: f */
    public static void m15785f(Context context, String str, String str2) {
        C3634e c3634eM15809b;
        String strM57021i;
        if (context == null || AbstractC17472v.m57098f(str) || AbstractC17472v.m57098f(str2) || (c3634eM15809b = AbstractC3633d.m15809b(context)) == null) {
            return;
        }
        String strM57021i2 = null;
        try {
            strM57021i = AbstractC17453c.m57021i(str.getBytes(Constants.ENCODING));
        } catch (UnsupportedEncodingException e11) {
            e = e11;
            strM57021i = null;
        }
        try {
            strM57021i2 = AbstractC17453c.m57021i(str2.getBytes(Constants.ENCODING));
        } catch (UnsupportedEncodingException e12) {
            e = e12;
            e.printStackTrace();
            if (AbstractC17472v.m57098f(strM57021i)) {
                return;
            } else {
                return;
            }
        }
        if (AbstractC17472v.m57098f(strM57021i) || AbstractC17472v.m57098f(strM57021i2)) {
            return;
        }
        c3634eM15809b.m15813d("EI", strM57021i);
        c3634eM15809b.m15813d("SI", strM57021i2);
        c3634eM15809b.m15810a();
    }
}
