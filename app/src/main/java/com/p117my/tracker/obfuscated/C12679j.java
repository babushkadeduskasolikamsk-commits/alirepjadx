package com.p117my.tracker.obfuscated;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import com.google.firebase.messaging.Constants;
import java.io.File;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.my.tracker.obfuscated.j */
/* loaded from: classes5.dex */
public final class C12679j {

    /* renamed from: a */
    private boolean f38022a = false;

    /* renamed from: b */
    private String f38023b = "";

    /* renamed from: c */
    private String f38024c = "";

    /* renamed from: d */
    private String f38025d = "";

    /* renamed from: e */
    private String f38026e = "";

    /* renamed from: f */
    private String f38027f = "";

    /* renamed from: g */
    private String f38028g = "";

    /* renamed from: h */
    private String f38029h = "";

    /* renamed from: i */
    private String f38030i = "";

    /* renamed from: j */
    private String f38031j = "";

    /* renamed from: k */
    private String f38032k = "";

    /* renamed from: l */
    private String f38033l = "";

    /* renamed from: m */
    private String f38034m = "";

    /* renamed from: n */
    private String f38035n = "";

    /* renamed from: o */
    private String f38036o = "";

    /* renamed from: p */
    private String f38037p = "";

    /* renamed from: q */
    private int f38038q = -1;

    /* renamed from: r */
    private int f38039r = -1;

    /* renamed from: s */
    private int f38040s = -1;

    /* renamed from: t */
    private float f38041t = Float.NaN;

    /* renamed from: u */
    private float f38042u = Float.NaN;

    /* renamed from: v */
    private float f38043v = Float.NaN;

    /* renamed from: w */
    private int f38044w = -1;

    /* renamed from: x */
    private long f38045x = -1;

    /* renamed from: y */
    private long f38046y = -1;

    /* renamed from: z */
    private int f38047z = -1;

    /* renamed from: A */
    private int f38021A = -1;

    /* renamed from: com.my.tracker.obfuscated.j$a */
    public static final class a {

        /* renamed from: a */
        static final int f38048a = m46064a() ? 1 : 0;

        /* JADX WARN: Code restructure failed: missing block: B:42:0x00a2, code lost:
        
            r3 = new java.io.BufferedReader(new java.io.InputStreamReader(new java.io.FileInputStream(java.lang.String.format(java.util.Locale.US, "/proc/%d/mounts", java.lang.Integer.valueOf(android.os.Process.myPid())))));
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00c5, code lost:
        
            r0 = new java.lang.String[]{"/sbin/.magisk/", "/sbin/.core/mirror", "/sbin/.core/img", "/sbin/.core/db-0/magisk.db"};
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d1, code lost:
        
            r4 = r3.readLine();
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
        
            if (r4 == null) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00d7, code lost:
        
            r5 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00d9, code lost:
        
            if (r5 >= 4) goto L110;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00e1, code lost:
        
            if (r4.contains(r0[r5]) == false) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x00e3, code lost:
        
            r3.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00e7, code lost:
        
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
        
            r0 = th;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00ee, code lost:
        
            r3.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00f2, code lost:
        
            r5 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00f4, code lost:
        
            r5 = r3;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00fa, code lost:
        
            if (r5 != null) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00fc, code lost:
        
            r5.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00ff, code lost:
        
            throw r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x0100, code lost:
        
            if (r5 != null) goto L68;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x0102, code lost:
        
            r5.close();
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0105, code lost:
        
            return false;
         */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean m46064a() throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.p117my.tracker.obfuscated.C12679j.a.m46064a():boolean");
        }
    }

    /* renamed from: b */
    private void m46059b(Context context) {
        File filesDir = context.getFilesDir();
        if (filesDir == null) {
            return;
        }
        this.f38045x = filesDir.getTotalSpace();
        this.f38046y = filesDir.getFreeSpace();
    }

    /* renamed from: c */
    private void m46060c(Context context) {
        Display display;
        DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
        if (displayManager == null || (display = displayManager.getDisplay(0)) == null) {
            return;
        }
        Point point = new Point();
        display.getRealSize(point);
        this.f38038q = point.x;
        this.f38039r = point.y;
    }

    /* renamed from: a */
    public void m46061a(Context context) {
        if (this.f38022a) {
            return;
        }
        C12728v0.m46439a("DeviceParamsDataProvider: collect application info...");
        this.f38024c = Build.DEVICE;
        this.f38029h = Build.MANUFACTURER;
        this.f38030i = Build.MODEL;
        this.f38025d = Build.VERSION.RELEASE;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                this.f38035n = telephonyManager.getNetworkOperatorName();
                String networkOperator = telephonyManager.getNetworkOperator();
                if (TextUtils.isEmpty(networkOperator) || networkOperator.length() <= 3) {
                    this.f38034m = networkOperator;
                } else {
                    this.f38034m = networkOperator.substring(3);
                    this.f38033l = networkOperator.substring(0, 3);
                }
                if (telephonyManager.getSimState() == 5) {
                    this.f38036o = telephonyManager.getSimOperator();
                }
            }
        } catch (Throwable th2) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting telephony exception: ", th2);
        }
        try {
            this.f38026e = context.getPackageName();
        } catch (Throwable th3) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting packageName exception: ", th3);
        }
        try {
            this.f38032k = context.getResources().getConfiguration().locale.getLanguage();
        } catch (Throwable th4) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting app lang exception: ", th4);
        }
        try {
            PackageInfo packageInfoM46051a = AbstractC12670h.m46051a(context);
            if (packageInfoM46051a != null) {
                this.f38028g = packageInfoM46051a.versionName;
                this.f38027f = Long.toString(Build.VERSION.SDK_INT < 28 ? packageInfoM46051a.versionCode : packageInfoM46051a.getLongVersionCode());
            }
        } catch (Throwable th5) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting app package info exception: ", th5);
        }
        try {
            m46060c(context);
        } catch (Throwable th6) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting screen size exception: ", th6);
        }
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            if (displayMetrics != null) {
                this.f38040s = displayMetrics.densityDpi;
                this.f38041t = displayMetrics.density;
                this.f38042u = displayMetrics.xdpi;
                this.f38043v = displayMetrics.ydpi;
            }
        } catch (Throwable th7) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting display metrics exception: ", th7);
        }
        try {
            TimeZone timeZone = TimeZone.getDefault();
            this.f38037p = timeZone.getDisplayName(false, 0) + " " + timeZone.getID();
        } catch (Throwable th8) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting timezone exception: ", th8);
        }
        try {
            this.f38044w = a.f38048a;
        } catch (Throwable th9) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting isRooted exception: ", th9);
        }
        try {
            m46059b(context);
        } catch (Throwable th10) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting disk info exception: ", th10);
        }
        try {
            this.f38031j = Locale.getDefault().getLanguage();
        } catch (Throwable th11) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting lang exception: ", th11);
        }
        try {
            this.f38047z = context.getPackageManager().hasSystemFeature("android.hardware.touchscreen") ? 1 : 0;
        } catch (Throwable th12) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting touchscreen info exception: ", th12);
        }
        try {
            this.f38021A = ((UiModeManager) context.getSystemService("uimode")).getCurrentModeType();
        } catch (Throwable th13) {
            C12728v0.m46440a("DeviceParamsDataProvider: collecting ui mode info exception: ", th13);
        }
        this.f38023b = C12736x0.m46496a(context);
        this.f38022a = true;
        C12728v0.m46439a("DeviceParamsDataProvider: collected");
    }

    /* renamed from: d */
    public void m46063d(Context context) {
    }

    /* renamed from: a */
    public void m46062a(C12696n0 c12696n0, Context context) {
        if (!TextUtils.isEmpty(this.f38024c)) {
            c12696n0.m46303g(this.f38024c);
        }
        if (!TextUtils.isEmpty(this.f38029h)) {
            c12696n0.m46319l(this.f38029h);
        }
        if (!TextUtils.isEmpty(this.f38025d)) {
            c12696n0.m46328q(this.f38025d);
        }
        if (!TextUtils.isEmpty(this.f38031j)) {
            c12696n0.m46327p(this.f38031j);
        }
        if (!TextUtils.isEmpty(this.f38033l)) {
            c12696n0.m46331t(this.f38033l);
        }
        if (!TextUtils.isEmpty(this.f38030i)) {
            c12696n0.m46307h(this.f38030i);
        }
        if (!TextUtils.isEmpty(this.f38034m)) {
            c12696n0.m46329r(this.f38034m);
        }
        if (!TextUtils.isEmpty(this.f38035n)) {
            c12696n0.m46330s(this.f38035n);
        }
        if (!TextUtils.isEmpty(this.f38036o)) {
            c12696n0.m46332u(this.f38036o);
        }
        if (!TextUtils.isEmpty(this.f38037p)) {
            c12696n0.m46333v(this.f38037p);
        }
        if (!TextUtils.isEmpty(this.f38026e)) {
            c12696n0.m46295e(this.f38026e);
        }
        if (!TextUtils.isEmpty(this.f38028g)) {
            c12696n0.m46299f(this.f38028g);
        }
        if (!TextUtils.isEmpty(this.f38027f)) {
            c12696n0.m46276b(this.f38027f);
        }
        if (!TextUtils.isEmpty(this.f38032k)) {
            c12696n0.m46291d(this.f38032k);
        }
        if (!TextUtils.isEmpty(this.f38023b)) {
            c12696n0.m46313j(this.f38023b);
        }
        c12696n0.m46318l(3);
        c12696n0.m46326p(this.f38038q);
        c12696n0.m46315k(this.f38039r);
        c12696n0.m46309i(this.f38040s);
        c12696n0.m46253a(this.f38041t);
        c12696n0.m46273b(this.f38042u);
        c12696n0.m46283c(this.f38043v);
        c12696n0.m46320m(this.f38044w);
        c12696n0.m46275b(this.f38045x);
        c12696n0.m46257a(this.f38046y);
        c12696n0.m46322n(this.f38047z);
        c12696n0.m46324o(this.f38021A);
    }
}
