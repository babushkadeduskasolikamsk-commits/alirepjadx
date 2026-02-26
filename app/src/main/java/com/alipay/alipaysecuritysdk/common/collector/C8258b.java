package com.alipay.alipaysecuritysdk.common.collector;

import android.annotation.SuppressLint;
import android.app.KeyguardManager;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.alipay.alipaysecuritysdk.common.p102b.C8253b;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8266d;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import kotlin.UByte;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.alipay.alipaysecuritysdk.common.collector.b */
/* loaded from: classes.dex */
public final class C8258b {

    /* renamed from: a */
    private static C8258b f25395a = new C8258b();

    /* renamed from: b */
    private static long f25396b = 0;

    /* renamed from: com.alipay.alipaysecuritysdk.common.collector.b$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            return Pattern.matches("cpu[0-9]+", file.getName());
        }
    }

    private C8258b() {
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    /* renamed from: a */
    public static String m31046a(Context context) {
        String deviceId = "";
        if (C8266d.m31126a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                deviceId = telephonyManager.getDeviceId();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(deviceId);
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: b */
    public static String m31050b(Context context) {
        String subscriberId = "";
        if (C8266d.m31126a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                subscriberId = telephonyManager.getSubscriberId();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(subscriberId);
    }

    /* renamed from: c */
    public static String m31053c(Context context) {
        int i11 = 0;
        try {
            i11 = Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return i11 == 1 ? "1" : "0";
    }

    /* renamed from: d */
    public static String m31055d(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                int i11 = audioManager.getRingerMode() == 0 ? 1 : 0;
                int streamVolume = audioManager.getStreamVolume(0);
                int streamVolume2 = audioManager.getStreamVolume(1);
                int streamVolume3 = audioManager.getStreamVolume(2);
                int streamVolume4 = audioManager.getStreamVolume(3);
                int streamVolume5 = audioManager.getStreamVolume(4);
                jSONObject.put("ringermode", String.valueOf(i11));
                jSONObject.put("call", String.valueOf(streamVolume));
                jSONObject.put("system", String.valueOf(streamVolume2));
                jSONObject.put("ring", String.valueOf(streamVolume3));
                jSONObject.put("music", String.valueOf(streamVolume4));
                jSONObject.put("alarm", String.valueOf(streamVolume5));
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return jSONObject.toString();
    }

    /* renamed from: e */
    public static String m31057e(Context context) {
        String simOperatorName = null;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                simOperatorName = telephonyManager.getSimOperatorName();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(simOperatorName);
    }

    /* renamed from: f */
    public static String m31059f(Context context) {
        String networkOperatorName = null;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                networkOperatorName = telephonyManager.getNetworkOperatorName();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return (networkOperatorName == null || "null".equals(networkOperatorName)) ? "" : networkOperatorName;
    }

    /* renamed from: g */
    public static String m31061g(Context context) {
        List<Sensor> sensorList;
        String strM31029a = null;
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager != null && (sensorList = sensorManager.getSensorList(-1)) != null && sensorList.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                for (Sensor sensor : sensorList) {
                    sb2.append(sensor.getName());
                    sb2.append(sensor.getVersion());
                    sb2.append(sensor.getVendor());
                }
                strM31029a = C8253b.m31029a(sb2.toString());
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(strM31029a);
    }

    /* renamed from: h */
    public static String m31063h(Context context) {
        List<Sensor> sensorList;
        JSONArray jSONArray = new JSONArray();
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            if (sensorManager != null && (sensorList = sensorManager.getSensorList(-1)) != null && sensorList.size() > 0) {
                for (Sensor sensor : sensorList) {
                    if (sensor != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", sensor.getName());
                        jSONObject.put("version", sensor.getVersion());
                        jSONObject.put("vendor", sensor.getVendor());
                        jSONArray.put(jSONObject);
                    }
                }
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return jSONArray.toString();
    }

    /* renamed from: i */
    public static String m31065i(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return Integer.toString(displayMetrics.widthPixels) + "*" + Integer.toString(displayMetrics.heightPixels);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: j */
    public static String m31067j(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(displayMetrics.widthPixels);
            return sb2.toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: k */
    public static String m31069k(Context context) {
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(displayMetrics.heightPixels);
            return sb2.toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @android.annotation.SuppressLint({"HardwareIds"})
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m31071l(android.content.Context r4) {
        /*
            java.lang.String r0 = "02:00:00:00:00:00"
            java.lang.String r1 = "android.permission.ACCESS_WIFI_STATE"
            boolean r1 = com.alipay.alipaysecuritysdk.common.p105e.C8266d.m31126a(r4, r1)
            java.lang.String r2 = ""
            if (r1 == 0) goto Ld
            return r2
        Ld:
            java.lang.String r1 = "wifi"
            java.lang.Object r4 = r4.getSystemService(r1)     // Catch: java.lang.Throwable -> L45
            android.net.wifi.WifiManager r4 = (android.net.wifi.WifiManager) r4     // Catch: java.lang.Throwable -> L45
            if (r4 == 0) goto L48
            android.net.wifi.WifiInfo r4 = r4.getConnectionInfo()     // Catch: java.lang.Throwable -> L45
            java.lang.String r4 = r4.getMacAddress()     // Catch: java.lang.Throwable -> L45
            boolean r1 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r3 = "wlan0"
            if (r1 != 0) goto L30
            boolean r1 = r0.equals(r4)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L34
            goto L30
        L2e:
            r1 = move-exception
            goto L4a
        L30:
            java.lang.String r4 = m31047a(r3)     // Catch: java.lang.Throwable -> L2e
        L34:
            boolean r1 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r4)     // Catch: java.lang.Throwable -> L2e
            if (r1 != 0) goto L40
            boolean r1 = r0.equals(r4)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L4f
        L40:
            java.lang.String r4 = m31051b(r3)     // Catch: java.lang.Throwable -> L2e
            goto L4f
        L45:
            r1 = move-exception
            r4 = r2
            goto L4a
        L48:
            r4 = r2
            goto L4f
        L4a:
            java.lang.String r3 = "SEC_SDK-tool"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r3, r1)
        L4f:
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L56
            goto L57
        L56:
            r2 = r4
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31071l(android.content.Context):java.lang.String");
    }

    @SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: m */
    public static String m31073m(Context context) {
        String str = "";
        if (C8266d.m31126a(context, "android.permission.READ_PHONE_STATE")) {
            return "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String simSerialNumber = telephonyManager.getSimSerialNumber();
            try {
                return C8267e.m31132c(simSerialNumber) ? "" : simSerialNumber;
            } catch (Throwable th2) {
                th = th2;
                str = simSerialNumber;
                C8256b.m31039a("SEC_SDK-tool", th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: n */
    public static String m31075n(Context context) {
        String string;
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            string = "";
        }
        return C8267e.m31134e(string);
    }

    /* renamed from: o */
    public static String m31077o(Context context) {
        if (C8266d.m31126a(context, "android.permission.BLUETOOTH")) {
            return "";
        }
        String strM31093x = m31093x();
        try {
            if (C8267e.m31132c(strM31093x) || "02:00:00:00:00:00".equals(strM31093x)) {
                strM31093x = Settings.Secure.getString(context.getContentResolver(), "bluetooth_address");
            }
            return strM31093x == null ? "" : strM31093x;
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return strM31093x;
        }
    }

    /* renamed from: p */
    public static String m31079p(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            return telephonyManager != null ? String.valueOf(telephonyManager.getNetworkType()) : "";
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: q */
    public static String m31081q(Context context) {
        String bssid = "";
        if (!C8266d.m31127b(context, "android.permission.ACCESS_FINE_LOCATION") && (!C8266d.m31127b(context, "android.permission.ACCESS_COARSE_LOCATION") || Build.VERSION.SDK_INT <= 27)) {
            return "";
        }
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (wifiManager != null && wifiManager.isWifiEnabled()) {
                bssid = wifiManager.getConnectionInfo().getBSSID();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(bssid);
    }

    @SuppressLint({"HardwareIds"})
    /* renamed from: r */
    public static String m31083r(Context context) {
        String serial = "";
        try {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 < 29) {
                if (i11 < 28) {
                    serial = Build.SERIAL;
                } else if (C8266d.m31127b(context, "android.permission.READ_PHONE_STATE")) {
                    serial = Build.getSerial();
                }
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return C8267e.m31134e(serial);
    }

    /* renamed from: s */
    public static String m31085s(Context context) {
        try {
            String strM31091v = m31091v(context);
            String strM31094y = m31094y();
            if (!C8267e.m31133d(strM31091v) || !C8267e.m31133d(strM31094y)) {
                return "";
            }
            return strM31091v + StringUtils.PROCESS_POSTFIX_DELIMITER + m31094y();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    @SuppressLint({"NewApi"})
    /* renamed from: t */
    public static String m31087t(Context context) {
        long jLastModified;
        try {
            KeyguardManager keyguardManager = (KeyguardManager) context.getSystemService("keyguard");
            if (keyguardManager != null && keyguardManager.isKeyguardSecure()) {
                String[] strArr = {"/data/system/password.key", "/data/system/gesture.key", "/data/system/gatekeeper.password.key", "/data/system/gatekeeper.gesture.key", "/data/system/gatekeeper.pattern.key"};
                long jMax = 0;
                for (int i11 = 0; i11 < 5; i11++) {
                    try {
                        jLastModified = new File(strArr[i11]).lastModified();
                    } catch (Throwable th2) {
                        C8256b.m31039a("SEC_SDK-tool", th2);
                        jLastModified = -1;
                    }
                    jMax = Math.max(jLastModified, jMax);
                }
                return "1:" + jMax;
            }
            return "0:0";
        } catch (Throwable th3) {
            C8256b.m31039a("SEC_SDK-tool", th3);
            return "";
        }
    }

    /* renamed from: u */
    public static String m31089u(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver == null) {
                return "";
            }
            int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
            int intExtra2 = intentRegisterReceiver.getIntExtra("status", -1);
            boolean z11 = intExtra2 == 2 || intExtra2 == 5;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z11 ? "1" : "0");
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(intExtra);
            return sb2.toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: v */
    private static String m31090v() {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        String line;
        try {
            fileReader = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
            } catch (Throwable th3) {
                th2 = th3;
                bufferedReader = null;
            }
            try {
                line = bufferedReader.readLine();
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    C8256b.m31039a("SEC_SDK-tool", th2);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (fileReader == null) {
                        return "";
                    }
                    try {
                        fileReader.close();
                        return "";
                    } catch (Throwable unused2) {
                        return "";
                    }
                } finally {
                }
            }
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
        if (C8267e.m31132c(line)) {
            try {
                bufferedReader.close();
            } catch (Throwable unused3) {
            }
            fileReader.close();
            return "";
        }
        String strTrim = line.trim();
        try {
            bufferedReader.close();
        } catch (Throwable unused4) {
        }
        try {
            fileReader.close();
        } catch (Throwable unused5) {
        }
        return strTrim;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        r1 = r2[1].trim();
     */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m31092w() {
        /*
            java.lang.String r0 = "/proc/cpuinfo"
            java.lang.String r1 = ""
            r2 = 0
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L47
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L47
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L42
            r4 = 8192(0x2000, float:1.148E-41)
            r0.<init>(r3, r4)     // Catch: java.lang.Throwable -> L42
        L11:
            java.lang.String r2 = r0.readLine()     // Catch: java.lang.Throwable -> L39
            if (r2 == 0) goto L3b
            boolean r4 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31132c(r2)     // Catch: java.lang.Throwable -> L39
            if (r4 != 0) goto L11
            java.lang.String r4 = ":"
            java.lang.String[] r2 = r2.split(r4)     // Catch: java.lang.Throwable -> L39
            int r4 = r2.length     // Catch: java.lang.Throwable -> L39
            r5 = 1
            if (r4 <= r5) goto L11
            r4 = 0
            r4 = r2[r4]     // Catch: java.lang.Throwable -> L39
            java.lang.String r6 = "BogoMIPS"
            boolean r4 = r4.contains(r6)     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L11
            r2 = r2[r5]     // Catch: java.lang.Throwable -> L39
            java.lang.String r1 = r2.trim()     // Catch: java.lang.Throwable -> L39
            goto L3b
        L39:
            r2 = move-exception
            goto L4b
        L3b:
            r3.close()     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0.close()     // Catch: java.lang.Throwable -> L5a
            goto L5a
        L42:
            r0 = move-exception
            r7 = r2
            r2 = r0
            r0 = r7
            goto L4b
        L47:
            r0 = move-exception
            r3 = r2
            r2 = r0
            r0 = r3
        L4b:
            java.lang.String r4 = "SEC_SDK-tool"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r4, r2)     // Catch: java.lang.Throwable -> L5b
            if (r3 == 0) goto L57
            r3.close()     // Catch: java.lang.Throwable -> L56
            goto L57
        L56:
        L57:
            if (r0 == 0) goto L5a
            goto L3e
        L5a:
            return r1
        L5b:
            r1 = move-exception
            if (r3 == 0) goto L63
            r3.close()     // Catch: java.lang.Throwable -> L62
            goto L63
        L62:
        L63:
            if (r0 == 0) goto L68
            r0.close()     // Catch: java.lang.Throwable -> L68
        L68:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31092w():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.SuppressLint({"MissingPermission", "HardwareIds"})
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String m31093x() {
        /*
            java.lang.String r0 = "SEC_SDK-tool"
            java.lang.String r1 = ""
            android.bluetooth.BluetoothAdapter r2 = android.bluetooth.BluetoothAdapter.getDefaultAdapter()     // Catch: java.lang.Throwable -> L18
            if (r2 == 0) goto L1d
            boolean r3 = r2.isEnabled()     // Catch: java.lang.Throwable -> L16
            if (r3 != 0) goto L11
            return r1
        L11:
            java.lang.String r1 = r2.getAddress()     // Catch: java.lang.Throwable -> L16
            goto L1d
        L16:
            r3 = move-exception
            goto L1a
        L18:
            r3 = move-exception
            r2 = 0
        L1a:
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r0, r3)
        L1d:
            if (r1 == 0) goto L27
            java.lang.String r3 = "00:00:00:00:00"
            boolean r3 = r1.endsWith(r3)
            if (r3 == 0) goto L30
        L27:
            java.lang.String r1 = m31045a(r2)     // Catch: java.lang.Throwable -> L2c
            goto L30
        L2c:
            r2 = move-exception
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r0, r2)
        L30:
            java.lang.String r0 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31134e(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31093x():java.lang.String");
    }

    /* renamed from: y */
    private static String m31094y() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                        return inetAddressNextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r0 = r6.substring(r6.indexOf(io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER) + 1).trim();
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m31052c() {
        /*
            java.lang.String r0 = "0000000000000000"
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L56
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L56
            java.lang.String r4 = "/proc/cpuinfo"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L56
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L56
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L51
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L51
            java.io.LineNumberReader r4 = new java.io.LineNumberReader     // Catch: java.lang.Throwable -> L4c
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L4c
            r1 = 1
            r5 = 1
        L1b:
            r6 = 100
            if (r5 >= r6) goto L42
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L3d
            if (r6 == 0) goto L42
            java.lang.String r7 = "Serial"
            boolean r7 = r6.contains(r7)     // Catch: java.lang.Throwable -> L3d
            if (r7 == 0) goto L3f
            java.lang.String r5 = ":"
            int r5 = r6.indexOf(r5)     // Catch: java.lang.Throwable -> L3d
            int r5 = r5 + r1
            java.lang.String r1 = r6.substring(r5)     // Catch: java.lang.Throwable -> L3d
            java.lang.String r0 = r1.trim()     // Catch: java.lang.Throwable -> L3d
            goto L42
        L3d:
            r1 = move-exception
            goto L5b
        L3f:
            int r5 = r5 + 1
            goto L1b
        L42:
            r4.close()     // Catch: java.lang.Throwable -> L45
        L45:
            r3.close()     // Catch: java.lang.Throwable -> L48
        L48:
            r2.close()     // Catch: java.lang.Throwable -> L71
            goto L71
        L4c:
            r4 = move-exception
            r8 = r4
            r4 = r1
            r1 = r8
            goto L5b
        L51:
            r3 = move-exception
            r4 = r1
            r1 = r3
            r3 = r4
            goto L5b
        L56:
            r2 = move-exception
            r3 = r1
            r4 = r3
            r1 = r2
            r2 = r4
        L5b:
            java.lang.String r5 = "SEC_SDK-tool"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r5, r1)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L67
            r4.close()     // Catch: java.lang.Throwable -> L66
            goto L67
        L66:
        L67:
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.lang.Throwable -> L6d
            goto L6e
        L6d:
        L6e:
            if (r2 == 0) goto L71
            goto L48
        L71:
            java.lang.String r0 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31134e(r0)
            return r0
        L76:
            r0 = move-exception
            if (r4 == 0) goto L7e
            r4.close()     // Catch: java.lang.Throwable -> L7d
            goto L7e
        L7d:
        L7e:
            if (r3 == 0) goto L85
            r3.close()     // Catch: java.lang.Throwable -> L84
            goto L85
        L84:
        L85:
            if (r2 == 0) goto L8a
            r2.close()     // Catch: java.lang.Throwable -> L8a
        L8a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31052c():java.lang.String");
    }

    /* renamed from: n */
    public static String m31074n() {
        String displayName;
        try {
            displayName = TimeZone.getDefault().getDisplayName(false, 0);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            displayName = "";
        }
        return C8267e.m31134e(displayName);
    }

    /* renamed from: e */
    public static String m31056e() {
        try {
            return String.valueOf(new File("/sys/devices/system/cpu/").listFiles(new a()).length);
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "1";
        }
    }

    /* renamed from: i */
    public static String m31064i() {
        long blockCount;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            blockCount = 0;
        }
        return String.valueOf(blockCount);
    }

    /* renamed from: j */
    public static String m31066j() {
        long blockCount = 0;
        try {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
                blockCount = statFs.getBlockCount() * statFs.getBlockSize();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return String.valueOf(blockCount);
    }

    /* renamed from: k */
    public static String m31068k() {
        String strM31048a;
        try {
            strM31048a = m31048a("gsm.version.baseband", "no message");
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            strM31048a = "";
        }
        return C8267e.m31134e(strM31048a);
    }

    /* renamed from: p */
    public static String m31078p() {
        try {
            StringBuilder sb2 = new StringBuilder();
            String[] strArr = {"/dev/qemu_pipe", "/dev/socket/qemud", "/system/lib/libc_malloc_debug_qemu.so", "/sys/qemu_trace", "/system/bin/qemu-props", "/dev/socket/genyd", "/dev/socket/baseband_genyd"};
            sb2.append("00");
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            for (int i11 = 0; i11 < 7; i11++) {
                if (new File(strArr[i11]).exists()) {
                    sb2.append("1");
                } else {
                    sb2.append("0");
                }
            }
            return sb2.toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: a */
    public static String m31044a() {
        long availableBlocks;
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            availableBlocks = 0;
        }
        return String.valueOf(availableBlocks);
    }

    /* renamed from: b */
    public static String m31049b() {
        File externalStorageDirectory;
        long availableBlocks = 0;
        try {
            if ("mounted".equals(Environment.getExternalStorageState()) && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
                StatFs statFs = new StatFs(externalStorageDirectory.getPath());
                availableBlocks = statFs.getAvailableBlocks() * statFs.getBlockSize();
            }
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
        }
        return String.valueOf(availableBlocks);
    }

    /* renamed from: f */
    public static String m31058f() {
        String strM31090v = m31090v();
        return !C8267e.m31132c(strM31090v) ? strM31090v : m31092w();
    }

    /* renamed from: m */
    public static String m31072m() {
        String string;
        try {
            string = Locale.getDefault().toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            string = "";
        }
        return string == null ? "" : string;
    }

    /* renamed from: o */
    public static String m31076o() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(SystemClock.elapsedRealtime());
            return sb2.toString();
        } catch (Throwable th2) {
            C8256b.m31039a("SEC_SDK-tool", th2);
            return "";
        }
    }

    /* renamed from: s */
    public static String m31084s() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("00");
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("BRAND", "generic");
        linkedHashMap.put("BOARD", "unknown");
        linkedHashMap.put("DEVICE", "generic");
        linkedHashMap.put("HARDWARE", "goldfish");
        linkedHashMap.put("PRODUCT", "sdk");
        linkedHashMap.put("MODEL", "sdk");
        for (String str : linkedHashMap.keySet()) {
            char c11 = '0';
            try {
                String str2 = (String) Build.class.getField(str).get(null);
                String str3 = (String) linkedHashMap.get(str);
                String lowerCase = str2 != null ? str2.toLowerCase() : null;
                if (lowerCase != null && lowerCase.contains(str3)) {
                    c11 = '1';
                }
            } finally {
                try {
                } finally {
                }
            }
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public static long m31088u() {
        try {
            if (f25396b == 0) {
                f25396b = System.currentTimeMillis() - SystemClock.elapsedRealtime();
            }
        } catch (Throwable unused) {
        }
        return f25396b;
    }

    /* renamed from: r */
    public static String m31082r() {
        LineNumberReader lineNumberReader;
        StringBuilder sb2 = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("/system/build.prop", "ro.product.name=sdk");
        linkedHashMap.put("/proc/tty/drivers", "goldfish");
        linkedHashMap.put("/proc/cpuinfo", "goldfish");
        sb2.append("00");
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        for (String str : linkedHashMap.keySet()) {
            char c11 = '0';
            try {
                lineNumberReader = new LineNumberReader(new InputStreamReader(new FileInputStream(str)));
                while (true) {
                    try {
                        String line = lineNumberReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (line.toLowerCase().contains((CharSequence) linkedHashMap.get(str))) {
                            c11 = '1';
                            break;
                        }
                    } catch (Throwable unused) {
                        sb2.append('0');
                        if (lineNumberReader != null) {
                            lineNumberReader.close();
                        }
                    }
                }
                sb2.append(c11);
            } catch (Throwable unused2) {
                lineNumberReader = null;
            }
            try {
                lineNumberReader.close();
            } catch (Throwable unused3) {
            }
        }
        return sb2.toString();
    }

    /* renamed from: q */
    public static String m31080q() {
        String[] strArr = {"dalvik.system.Taint"};
        StringBuilder sb2 = new StringBuilder();
        sb2.append("00");
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        for (int i11 = 0; i11 <= 0; i11++) {
            try {
                Class.forName(strArr[0]);
                sb2.append("1");
            } catch (Throwable unused) {
                sb2.append("0");
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:36|6|(1:8)(0))|38) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #5 {all -> 0x005a, blocks: (B:18:0x0038, B:20:0x0042), top: B:42:0x0038 }] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m31070l() {
        /*
            java.lang.String r0 = "SEC_SDK-tool"
            java.lang.String r1 = ""
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L6b
            java.lang.String r4 = "/proc/version"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L6b
            r4 = 0
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L30
            java.io.InputStreamReader r6 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L30
            r6.<init>(r3)     // Catch: java.lang.Throwable -> L30
            r7 = 8192(0x2000, float:1.148E-41)
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> L30
        L1d:
            java.lang.String r4 = r5.readLine()     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L29
            r2.append(r4)     // Catch: java.lang.Throwable -> L27
            goto L1d
        L27:
            r4 = move-exception
            goto L34
        L29:
            r5.close()     // Catch: java.lang.Throwable -> L38
            r3.close()     // Catch: java.lang.Throwable -> L38
            goto L38
        L30:
            r5 = move-exception
            r8 = r5
            r5 = r4
            r4 = r8
        L34:
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r0, r4)     // Catch: java.lang.Throwable -> L63
            goto L29
        L38:
            java.lang.String r3 = r2.toString()     // Catch: java.lang.Throwable -> L5a
            boolean r3 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31133d(r3)     // Catch: java.lang.Throwable -> L5a
            if (r3 == 0) goto L5e
            java.lang.String r3 = "version "
            int r3 = r2.indexOf(r3)     // Catch: java.lang.Throwable -> L5a
            int r3 = r3 + 8
            java.lang.String r2 = r2.substring(r3)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r3 = " "
            int r3 = r2.indexOf(r3)     // Catch: java.lang.Throwable -> L5a
            r4 = 0
            java.lang.String r1 = r2.substring(r4, r3)     // Catch: java.lang.Throwable -> L5a
            goto L5e
        L5a:
            r2 = move-exception
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r0, r2)
        L5e:
            java.lang.String r0 = com.alipay.alipaysecuritysdk.common.p105e.C8267e.m31134e(r1)
            return r0
        L63:
            r0 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L6a
            r3.close()     // Catch: java.lang.Throwable -> L6a
        L6a:
            throw r0
        L6b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31070l():java.lang.String");
    }

    /* renamed from: a */
    private static String m31047a(String str) throws SocketException {
        String str2 = "";
        try {
            while (true) {
                String string = "";
                for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                    try {
                        if (networkInterface != null && networkInterface.getName() != null && str.equalsIgnoreCase(networkInterface.getName())) {
                            byte[] hardwareAddress = networkInterface.getHardwareAddress();
                            if (hardwareAddress == null) {
                                break;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b11 : hardwareAddress) {
                                sb2.append(String.format("%02X:", Integer.valueOf(b11 & UByte.MAX_VALUE)));
                            }
                            if (sb2.length() > 0) {
                                sb2.deleteCharAt(sb2.length() - 1);
                            }
                            string = sb2.toString();
                        }
                    } catch (Exception e11) {
                        e = e11;
                        str2 = string;
                        C8256b.m31039a("SEC_SDK-tool", e);
                        return str2;
                    }
                }
                return string;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: g */
    public static String m31060g() {
        BufferedReader bufferedReader;
        Throwable th2;
        FileReader fileReader;
        String[] strArrSplit;
        try {
            fileReader = new FileReader("/proc/cpuinfo");
            try {
                bufferedReader = new BufferedReader(fileReader);
            } catch (Throwable th3) {
                bufferedReader = null;
                th2 = th3;
            }
            try {
                strArrSplit = bufferedReader.readLine().split(":\\s+", 2);
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    C8256b.m31039a("SEC_SDK-tool", th2);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused) {
                        }
                    }
                    if (bufferedReader == null) {
                        return "";
                    }
                    try {
                        bufferedReader.close();
                        return "";
                    } catch (Throwable unused2) {
                        return "";
                    }
                } finally {
                }
            }
        } catch (Throwable th5) {
            bufferedReader = null;
            th2 = th5;
            fileReader = null;
        }
        if (strArrSplit.length > 1) {
            String str = strArrSplit[1];
            try {
                fileReader.close();
            } catch (Throwable unused3) {
            }
            try {
                bufferedReader.close();
            } catch (Throwable unused4) {
            }
            return str;
        }
        try {
            fileReader.close();
        } catch (Throwable unused5) {
        }
        bufferedReader.close();
        return "";
    }

    /* renamed from: h */
    public static String m31062h() {
        FileReader fileReader;
        Throwable th2;
        BufferedReader bufferedReader;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 8192);
            } catch (Throwable th3) {
                th2 = th3;
                bufferedReader = null;
            }
            try {
                j = bufferedReader.readLine() != null ? Integer.parseInt(r3.split("\\s+")[1]) : 0L;
                try {
                    fileReader.close();
                } catch (Throwable unused) {
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    C8256b.m31039a("SEC_SDK-tool", th2);
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused2) {
                        }
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return String.valueOf(j);
                } finally {
                }
            }
        } catch (Throwable th5) {
            fileReader = null;
            th2 = th5;
            bufferedReader = null;
        }
        try {
            bufferedReader.close();
        } catch (Throwable unused3) {
        }
        return String.valueOf(j);
    }

    /* renamed from: t */
    public static String m31086t() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("00");
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ro.hardware", "goldfish");
        linkedHashMap.put("ro.kernel.qemu", "1");
        linkedHashMap.put("ro.product.device", "generic");
        linkedHashMap.put("ro.product.model", "sdk");
        linkedHashMap.put("ro.product.brand", "generic");
        linkedHashMap.put("ro.product.name", "sdk");
        linkedHashMap.put("ro.build.fingerprint", "test-keys");
        linkedHashMap.put("ro.product.manufacturer", "unknow");
        for (String str : linkedHashMap.keySet()) {
            String str2 = (String) linkedHashMap.get(str);
            String strM31048a = m31048a(str, "");
            sb2.append((strM31048a == null || !strM31048a.contains(str2)) ? '0' : '1');
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private static String m31051b(String str) throws IOException {
        Exception e11;
        String str2;
        try {
            File file = new File("/sys/class/net/" + str, "address");
            if (!file.exists() || !file.isFile() || !file.canRead()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            int iAvailable = fileInputStream.available();
            byte[] bArr = new byte[iAvailable];
            fileInputStream.read(bArr, 0, iAvailable);
            str2 = new String(bArr);
            try {
                str2 = str2.substring(0, 17).toUpperCase();
                if (!Pattern.matches("[0-9a-fA-F]{2}(:[0-9a-fA-F]{2}){5}", str2)) {
                    if (!Pattern.matches("[0-9a-fA-F]{2}(-[0-9a-fA-F]{2}){5}", str2)) {
                        return "";
                    }
                }
                return str2;
            } catch (Exception e12) {
                e11 = e12;
                C8256b.m31039a("SEC_SDK-tool", e11);
                return str2;
            }
        } catch (Exception e13) {
            e11 = e13;
            str2 = "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        r0 = r6.substring(r6.indexOf(io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER) + 1, r6.length()).trim();
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m31054d() {
        /*
            java.lang.String r0 = "-1"
            r1 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5a
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L5a
            java.lang.String r4 = "/proc/cpuinfo"
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L5a
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L5a
            java.io.InputStreamReader r3 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L55
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L55
            java.io.LineNumberReader r4 = new java.io.LineNumberReader     // Catch: java.lang.Throwable -> L50
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L50
            r1 = 1
            r5 = 1
        L1b:
            r6 = 100
            if (r5 >= r6) goto L46
            java.lang.String r6 = r4.readLine()     // Catch: java.lang.Throwable -> L41
            if (r6 == 0) goto L46
            java.lang.String r7 = "Hardware"
            boolean r7 = r6.contains(r7)     // Catch: java.lang.Throwable -> L41
            if (r7 == 0) goto L43
            java.lang.String r5 = ":"
            int r5 = r6.indexOf(r5)     // Catch: java.lang.Throwable -> L41
            int r5 = r5 + r1
            int r1 = r6.length()     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = r6.substring(r5, r1)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r1.trim()     // Catch: java.lang.Throwable -> L41
            goto L46
        L41:
            r1 = move-exception
            goto L5f
        L43:
            int r5 = r5 + 1
            goto L1b
        L46:
            r4.close()     // Catch: java.lang.Throwable -> L49
        L49:
            r3.close()     // Catch: java.lang.Throwable -> L4c
        L4c:
            r2.close()     // Catch: java.lang.Throwable -> L75
            goto L75
        L50:
            r4 = move-exception
            r8 = r4
            r4 = r1
            r1 = r8
            goto L5f
        L55:
            r3 = move-exception
            r4 = r1
            r1 = r3
            r3 = r4
            goto L5f
        L5a:
            r2 = move-exception
            r3 = r1
            r4 = r3
            r1 = r2
            r2 = r4
        L5f:
            java.lang.String r5 = "SEC_SDK-tool"
            com.alipay.alipaysecuritysdk.common.p103c.C8256b.m31039a(r5, r1)     // Catch: java.lang.Throwable -> L76
            if (r4 == 0) goto L6b
            r4.close()     // Catch: java.lang.Throwable -> L6a
            goto L6b
        L6a:
        L6b:
            if (r3 == 0) goto L72
            r3.close()     // Catch: java.lang.Throwable -> L71
            goto L72
        L71:
        L72:
            if (r2 == 0) goto L75
            goto L4c
        L75:
            return r0
        L76:
            r0 = move-exception
            if (r4 == 0) goto L7e
            r4.close()     // Catch: java.lang.Throwable -> L7d
            goto L7e
        L7d:
        L7e:
            if (r3 == 0) goto L85
            r3.close()     // Catch: java.lang.Throwable -> L84
            goto L85
        L84:
        L85:
            if (r2 == 0) goto L8a
            r2.close()     // Catch: java.lang.Throwable -> L8a
        L8a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.alipaysecuritysdk.common.collector.C8258b.m31054d():java.lang.String");
    }

    /* renamed from: v */
    private static String m31091v(Context context) {
        if (!C8266d.m31126a(context, "android.permission.ACCESS_NETWORK_STATE")) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                NetworkInfo activeNetworkInfo = connectivityManager == null ? null : connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    return null;
                }
                if (activeNetworkInfo.getType() == 1) {
                    return "WIFI";
                }
                if (activeNetworkInfo.getType() == 0) {
                    int subtype = activeNetworkInfo.getSubtype();
                    if (subtype != 4 && subtype != 1 && subtype != 2 && subtype != 7 && subtype != 11) {
                        if (subtype != 3 && subtype != 5 && subtype != 6 && subtype != 8 && subtype != 9 && subtype != 10 && subtype != 12 && subtype != 14 && subtype != 15) {
                            if (subtype == 13) {
                                return "4G";
                            }
                            return "UNKNOW";
                        }
                        return "3G";
                    }
                    return "2G";
                }
            } catch (Throwable th2) {
                C8256b.m31039a("SEC_SDK-tool", th2);
                return "";
            }
        }
        return "";
    }

    /* renamed from: a */
    private static String m31045a(BluetoothAdapter bluetoothAdapter) {
        Object obj;
        try {
            Field declaredField = BluetoothAdapter.class.getDeclaredField("mService");
            declaredField.setAccessible(true);
            obj = declaredField.get(bluetoothAdapter);
        } catch (Throwable th2) {
            th2.getMessage();
        }
        if (obj == null) {
            return null;
        }
        Method declaredMethod = obj.getClass().getDeclaredMethod("getAddress", null);
        declaredMethod.setAccessible(true);
        Object objInvoke = declaredMethod.invoke(obj, null);
        if (objInvoke instanceof String) {
            return (String) objInvoke;
        }
        return null;
    }

    /* renamed from: a */
    private static String m31048a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return str2;
        }
    }
}
