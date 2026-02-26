package com.alipay.alipaysecuritysdk.apdid.bridge;

import android.content.Context;
import android.os.Process;
import com.alipay.alipaysecuritysdk.apdid.attack.ScanAttack;
import com.alipay.alipaysecuritysdk.common.p103c.C8255a;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;

/* loaded from: classes.dex */
public class JNIBridge {
    private static final String SO_NAME = "APSE_";
    private static final String SO_VERSION = "5.0.6";

    static {
        try {
            System.loadLibrary("APSE_5.0.6");
            C8255a.m31033a("library_load", "success", "");
        } catch (Throwable th2) {
            C8256b.m31038a("SEC_SDK-apdid", "load libAPSE_5.0.6.so failed", th2);
            C8255a.m31033a("library_load", "failed", th2.getMessage());
        }
    }

    public static native String aesEncrypt(String str);

    private static native String getAA13(Context context);

    private static native String getAD102();

    private static native String[] getAD104(Context context, int i11, int i12, int i13, int i14, int i15, String str);

    private static native long getAD107(Object obj);

    private static native String getAD108();

    private static native boolean getAE20();

    private static native String getDynData(Context context, int i11);

    public static String getNativeProp(Context context, String str, String str2) {
        try {
            switch (str.hashCode()) {
                case 2000450:
                    return str.equals("AA13") ? getAA13(context) : "";
                case 2004322:
                    if (!str.equals("AE20")) {
                        return "";
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(getAE20());
                    return sb2.toString();
                case 62103280:
                    return str.equals("AD102") ? getAD102() : "";
                case 62103282:
                    if (!str.equals("AD104")) {
                        return "";
                    }
                    String[] ad104 = getAD104(context, ScanAttack.MODE_DETAIL, Process.myUid(), ScanAttack.CHECK_ALL, 0, 5, str2);
                    if (ad104 == null || ad104.length != 2) {
                        return "";
                    }
                    String str3 = ad104[0];
                    return C8267e.m31133d(ad104[1]) ? ad104[1] : "";
                case 62103285:
                    if (!str.equals("AD107")) {
                        return "";
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(getAD107(context));
                    return sb3.toString();
                case 62103286:
                    return str.equals("AD108") ? getAD108() : "";
                case 2123892163:
                    return str.equals("dynData") ? getDynData(context, C8267e.m31128a(str2, 0)) : "";
                default:
                    return "";
            }
        } catch (Throwable th2) {
            C8256b.m31038a("SEC_SDK-apdid", th2.getMessage(), th2);
            return "";
        }
    }

    public static native byte[] zipAndEncryptData(Object obj, String str);
}
