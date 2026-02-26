package com.p118ta.utdid2.android.utils;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.Random;

/* loaded from: classes.dex */
public class PhoneInfoUtils {
    private static String getCheckAndroidID(Context context) {
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            try {
                return (TextUtils.isEmpty(string) || string.equalsIgnoreCase("a5f5faddde9e9f02") || string.equalsIgnoreCase("8e17f7422b35fbea")) ? "" : string.equalsIgnoreCase("0000000000000000") ? "" : string;
            } catch (Throwable unused) {
                return string;
            }
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static String getImei(Context context) throws ClassNotFoundException {
        String checkAndroidID = null;
        if (!BuildCompatUtils.isAtLeastQ() && context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    checkAndroidID = telephonyManager.getDeviceId();
                }
            } catch (Exception unused) {
            }
        }
        if (StringUtils.isEmpty(checkAndroidID)) {
            checkAndroidID = getYunOSUuid();
        }
        if (StringUtils.isEmpty(checkAndroidID)) {
            checkAndroidID = getCheckAndroidID(context);
        }
        return StringUtils.isEmpty(checkAndroidID) ? getUniqueID() : checkAndroidID;
    }

    public static String getImsi(Context context) {
        String subscriberId = null;
        if (context != null) {
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                if (telephonyManager != null) {
                    subscriberId = telephonyManager.getSubscriberId();
                }
            } catch (Exception unused) {
            }
        }
        return StringUtils.isEmpty(subscriberId) ? getUniqueID() : subscriberId;
    }

    public static String getUniqueID() {
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNanoTime = (int) System.nanoTime();
        int iNextInt = new Random().nextInt();
        int iNextInt2 = new Random().nextInt();
        byte[] bytes = IntUtils.getBytes(iCurrentTimeMillis);
        byte[] bytes2 = IntUtils.getBytes(iNanoTime);
        byte[] bytes3 = IntUtils.getBytes(iNextInt);
        byte[] bytes4 = IntUtils.getBytes(iNextInt2);
        byte[] bArr = new byte[16];
        System.arraycopy(bytes, 0, bArr, 0, 4);
        System.arraycopy(bytes2, 0, bArr, 4, 4);
        System.arraycopy(bytes3, 0, bArr, 8, 4);
        System.arraycopy(bytes4, 0, bArr, 12, 4);
        return Base64.encodeToString(bArr, 2);
    }

    private static String getYunOSTVUuid() {
        try {
            return (String) Class.forName("com.yunos.baseservice.clouduuid.CloudUUID").getMethod("getCloudUUID", null).invoke(null, null);
        } catch (Exception unused) {
            return "";
        }
    }

    private static String getYunOSUuid() throws ClassNotFoundException {
        String str = SystemProperties.get("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(str)) {
            str = SystemProperties.get("ro.sys.aliyun.clouduuid", "");
        }
        return TextUtils.isEmpty(str) ? getYunOSTVUuid() : str;
    }
}
