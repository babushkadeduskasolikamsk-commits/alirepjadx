package com.alipay.alipaysecuritysdk.common.collector;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8266d;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* renamed from: com.alipay.alipaysecuritysdk.common.collector.c */
/* loaded from: classes.dex */
public final class C8259c {

    /* renamed from: a */
    private static C8259c f25397a = new C8259c();

    private C8259c() {
    }

    /* renamed from: a */
    public static String m31095a() {
        return ConstantDeviceInfo.APP_PLATFORM;
    }

    /* renamed from: b */
    public static boolean m31099b() {
        String[] strArr = {"/system/bin/su", "/system/xbin/su", "/system/sbin/su", "/su/bin/su", "/su/xbin/su", "/sbin/su", "/usr/bin/su", "/vendor/bin/su", "/sbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i11 = 0; i11 < 14; i11++) {
            try {
            } catch (Exception e11) {
                C8256b.m31039a("SEC_SDK-tool", e11);
            }
            if (new File(strArr[i11]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public static String m31100c() {
        return Build.BOARD;
    }

    /* renamed from: d */
    public static String m31101d() {
        return Build.BRAND;
    }

    /* renamed from: e */
    public static String m31102e() {
        return Build.DEVICE;
    }

    /* renamed from: f */
    public static String m31103f() {
        return Build.DISPLAY;
    }

    /* renamed from: g */
    public static String m31104g() {
        return Build.VERSION.INCREMENTAL;
    }

    /* renamed from: h */
    public static String m31105h() {
        return Build.MANUFACTURER;
    }

    /* renamed from: i */
    public static String m31106i() {
        return Build.MODEL;
    }

    /* renamed from: j */
    public static String m31107j() {
        return Build.PRODUCT;
    }

    /* renamed from: k */
    public static String m31108k() {
        return Build.VERSION.RELEASE;
    }

    /* renamed from: l */
    public static String m31109l() {
        return Build.VERSION.SDK;
    }

    /* renamed from: m */
    public static String m31110m() {
        return Build.TAGS;
    }

    /* renamed from: n */
    public static String m31111n() {
        return m31096a("ro.kernel.qemu", "0");
    }

    /* renamed from: o */
    public static String m31112o() {
        return m31096a("gsm.sim.state", "");
    }

    /* renamed from: p */
    public static String m31113p() {
        return m31096a("gsm.sim.state.2", "");
    }

    /* renamed from: q */
    public static String m31114q() {
        return m31096a("wifi.interface", "");
    }

    /* renamed from: r */
    public static String m31115r() {
        return m31096a("sys.usb.state", "");
    }

    /* renamed from: s */
    public static String m31116s() {
        String str;
        str = "";
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String[] strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
            str = strArrSplit.length > 1 ? strArrSplit[1] : "";
            fileReader.close();
            bufferedReader.close();
            return str;
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return str;
        }
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: a */
    public static boolean m31097a(Context context) {
        TelephonyManager telephonyManager;
        int length;
        try {
            if (!Build.HARDWARE.contains("goldfish") && !Build.PRODUCT.contains("sdk") && !Build.FINGERPRINT.contains("generic")) {
                if (C8266d.m31127b(context, "android.permission.READ_PHONE_STATE") && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                    String deviceId = telephonyManager.getDeviceId();
                    if (deviceId != null && (length = deviceId.length()) != 0) {
                        for (int i11 = 0; i11 < length; i11++) {
                            if (Character.isWhitespace(deviceId.charAt(i11)) || deviceId.charAt(i11) == '0') {
                            }
                        }
                    }
                    return true;
                }
                return C8267e.m31132c(Settings.Secure.getString(context.getContentResolver(), "android_id"));
            }
            return true;
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return false;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* renamed from: b */
    public static String m31098b(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                String typeName = connectivityManager.getActiveNetworkInfo().getTypeName();
                if (typeName == null ? false : typeName.equalsIgnoreCase("WIFI")) {
                    return "WIFI";
                }
                return connectivityManager.getActiveNetworkInfo().getExtraInfo();
            }
            return "";
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return "";
        }
    }

    /* renamed from: a */
    private static String m31096a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return str2;
        }
    }
}
