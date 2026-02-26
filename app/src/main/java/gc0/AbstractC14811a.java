package gc0;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import mtopsdk.common.util.C19212b;
import mtopsdk.common.util.TBSdkLog;

/* renamed from: gc0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC14811a {

    /* renamed from: a */
    public static C19212b f43796a = C19212b.m61565b();

    /* renamed from: a */
    public static String m52014a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.PhoneInfo", "[getAndroidId]error ---" + th2.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static String m52015b(Context context) {
        String deviceId = null;
        if (context == null) {
            return null;
        }
        try {
            deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return deviceId != null ? deviceId.trim() : deviceId;
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.PhoneInfo", "[getOriginalImei]error ---" + th2.toString());
            return deviceId;
        }
    }

    /* renamed from: c */
    public static String m52016c(Context context) {
        String subscriberId = null;
        if (context == null) {
            return null;
        }
        try {
            subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
            return subscriberId != null ? subscriberId.trim() : subscriberId;
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.PhoneInfo", "[getOriginalImsi]error ---" + th2.toString());
            return subscriberId;
        }
    }

    /* renamed from: d */
    public static String m52017d(Context context) {
        try {
            String str = Build.VERSION.RELEASE;
            String str2 = Build.MANUFACTURER;
            String str3 = Build.MODEL;
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append("MTOPSDK/");
            sb2.append("3.1.1.7");
            sb2.append(" (");
            sb2.append("Android");
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sb2.append(str);
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sb2.append(str2);
            sb2.append(FixedSizeBlockingDeque.SEPERATOR_1);
            sb2.append(str3);
            sb2.append(")");
            return sb2.toString();
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.PhoneInfo", "[getPhoneBaseInfo] error ---" + th2.toString());
            return "";
        }
    }

    /* renamed from: e */
    public static String m52018e() {
        if (Build.VERSION.SDK_INT > 27) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.serialno", "unknown");
        } catch (Throwable th2) {
            TBSdkLog.m61546d("mtopsdk.PhoneInfo", "[getSerialNum]error ---" + th2.toString());
            return null;
        }
    }
}
