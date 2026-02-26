package com.aliexpress.service.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import p335jj.AbstractC17525a;

/* renamed from: com.aliexpress.service.utils.a */
/* loaded from: classes.dex */
public abstract class AbstractC8182a {

    /* renamed from: a */
    public static int f25209a = -1;

    /* renamed from: b */
    public static int f25210b = -1;

    /* renamed from: A */
    public static boolean m30818A(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        return connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork()).hasTransport(4);
    }

    /* renamed from: B */
    public static boolean m30819B(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.getType() == 1;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: C */
    public static boolean m30820C() {
        int i11 = f25210b;
        if (i11 == 1) {
            return true;
        }
        if (i11 == 0) {
            return false;
        }
        if (i11 == -1) {
            synchronized (AbstractC8182a.class) {
                try {
                    if (f25210b == -1) {
                        try {
                            ClassLoader.getSystemClassLoader().loadClass("de.robv.android.xposed.XposedBridge");
                            f25210b = 1;
                        } catch (ClassNotFoundException unused) {
                            f25210b = 0;
                        } catch (Throwable unused2) {
                            f25210b = 0;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f25210b == 1;
    }

    /* renamed from: D */
    public static void m30821D(Context context) {
        Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static int m30822a(Context context, float f11) {
        try {
            f11 *= context.getResources().getDisplayMetrics().density;
        } catch (Exception unused) {
        }
        return (int) (f11 + 0.5f);
    }

    /* renamed from: b */
    public static void m30823b(Context context) {
        InputMethodManager inputMethodManager;
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null) {
            return;
        }
        String[] strArr = {"mCurRootView", "mServedView", "mNextServedView"};
        for (int i11 = 0; i11 < 3; i11++) {
            try {
                Field declaredField = inputMethodManager.getClass().getDeclaredField(strArr[i11]);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Object obj = declaredField.get(inputMethodManager);
                if (obj != null && (obj instanceof View)) {
                    if (((View) obj).getContext() != context) {
                        return;
                    } else {
                        declaredField.set(inputMethodManager, null);
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static long m30824c() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
    }

    /* renamed from: d */
    public static String m30825d(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT < 24) {
            return configuration.locale.getCountry();
        }
        LocaleList locales = configuration.getLocales();
        for (int i11 = 0; i11 < locales.size(); i11++) {
            String country = locales.get(i11).getCountry();
            if (AbstractC17525a.f50641a.contains(country)) {
                return country;
            }
        }
        return locales.get(0).getCountry();
    }

    /* renamed from: e */
    public static String m30826e(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels + "";
    }

    /* renamed from: f */
    public static String m30827f() {
        return Build.MODEL;
    }

    /* renamed from: g */
    public static String m30828g(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels + "";
    }

    /* renamed from: h */
    public static String m30829h() {
        try {
            return TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AndroidUtil", e11, new Object[0]);
            return "";
        }
    }

    /* renamed from: i */
    public static String m30830i(Context context) {
        return context.getResources().getDisplayMetrics().density + "";
    }

    /* renamed from: j */
    public static String m30831j(Context context, int i11) throws Throwable {
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(i11)));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            String string = stringBuffer.toString();
                            try {
                                bufferedReader2.close();
                                return string;
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                                return string;
                            }
                        }
                        stringBuffer.append(line);
                    } catch (Exception e11) {
                        e = e11;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        String string2 = stringBuffer.toString();
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        return string2;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th5) {
                                th5.printStackTrace();
                            }
                        }
                        throw th;
                    }
                }
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* renamed from: k */
    public static String m30832k() {
        return Locale.getDefault().getLanguage();
    }

    /* renamed from: l */
    public static String m30833l(Context context) {
        int type;
        int subtype;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            type = activeNetworkInfo.getType();
            subtype = activeNetworkInfo.getSubtype();
        } catch (Exception unused) {
        }
        if (type == 1) {
            return "WIFI";
        }
        if (type == 0) {
            switch (subtype) {
                case 0:
                case 1:
                case 2:
                    return "2G";
                case 3:
                    return "3G";
                case 4:
                    return "2G";
                case 5:
                case 6:
                    return "3G";
                case 7:
                    return "2G";
                case 8:
                case 9:
                case 10:
                    return "3G";
                case 11:
                    return "2G";
                case 12:
                case 13:
                    return "4G";
                case 14:
                    return "3G";
                case 15:
                    return "4G";
                default:
                    return "2G";
            }
        }
        return "";
    }

    /* renamed from: m */
    public static List m30834m() {
        return Arrays.asList(System.getenv("PATH").split(StringUtils.PROCESS_POSTFIX_DELIMITER));
    }

    /* renamed from: n */
    public static int m30835n(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* renamed from: o */
    public static int m30836o(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: p */
    public static long m30837p() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* renamed from: q */
    public static int m30838q(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Exception unused) {
            AbstractC8190i.m30865c("AndroidUtil", "Cannot find package and its version info.", new Object[0]);
            return -1;
        }
    }

    /* renamed from: r */
    public static String m30839r(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            AbstractC8190i.m30865c("AndroidUtil", "Cannot find package and its version info.", new Object[0]);
            return "no version name";
        }
    }

    /* renamed from: s */
    public static String m30840s(Context context) {
        WifiInfo connectionInfo;
        if (context != null) {
            try {
                WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
                if (wifiManager != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    return connectionInfo.getMacAddress();
                }
            } catch (Exception e11) {
                AbstractC8190i.m30866d("AndroidUtil", e11, new Object[0]);
            }
        }
        return "";
    }

    /* renamed from: t */
    public static void m30841t(Activity activity, View view, boolean z11) {
        if (z11) {
            if (activity != null) {
                try {
                    if (activity.isFinishing()) {
                        return;
                    }
                    ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    return;
                } catch (Exception e11) {
                    AbstractC8190i.m30866d("AndroidUtil", e11, new Object[0]);
                    return;
                }
            }
            return;
        }
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                ((InputMethodManager) activity.getSystemService("input_method")).toggleSoftInput(2, 2);
            } catch (Exception e12) {
                AbstractC8190i.m30866d("AndroidUtil", e12, new Object[0]);
            }
        }
    }

    /* renamed from: u */
    public static boolean m30842u(Context context) {
        return m30844w(context, "com.android.vending");
    }

    /* renamed from: v */
    public static boolean m30843v(Context context) {
        return m30844w(context, "com.alibaba.aliexpress.itao");
    }

    /* renamed from: w */
    public static boolean m30844w(Context context, String str) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(str, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: x */
    public static boolean m30845x() {
        int i11 = f25209a;
        if (i11 != -1) {
            return i11 == 1;
        }
        try {
            Iterator it = m30834m().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str = (String) it.next();
                String str2 = File.separator;
                if (!str.endsWith(str2)) {
                    str = str + str2;
                }
                if (new File(str + "su").exists()) {
                    f25209a = 1;
                    break;
                }
            }
            if (f25209a == 1) {
                return true;
            }
            f25209a = 0;
            return false;
        } catch (Exception e11) {
            AbstractC8190i.m30864b("AndroidUtil", "isRoot error", e11, new Object[0]);
            return false;
        }
    }

    /* renamed from: y */
    public static String m30846y() {
        return m30845x() ? "1" : "0";
    }

    /* renamed from: z */
    public static boolean m30847z() {
        return Environment.getExternalStorageState().equals("mounted");
    }
}
