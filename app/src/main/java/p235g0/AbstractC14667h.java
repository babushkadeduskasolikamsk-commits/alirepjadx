package p235g0;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.apache.http.HttpHost;
import p202f.C14319a;

/* renamed from: g0.h */
/* loaded from: classes.dex */
public abstract class AbstractC14667h {
    /* renamed from: a */
    public static HttpHost m51707a(Context context) {
        String property = System.getProperty("https.proxyHost");
        String property2 = System.getProperty("https.proxyPort");
        if (TextUtils.isEmpty(property)) {
            return null;
        }
        return new HttpHost(property, Integer.parseInt(property2));
    }

    /* renamed from: b */
    public static Map m51708b(Context context) {
        String message;
        NetworkInfo activeNetworkInfo;
        HashMap map = new HashMap(2);
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            message = "";
        } catch (Throwable th2) {
            message = th2.getMessage();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            map.put("message", message);
            map.put("type", "NONE");
            return map;
        }
        if (activeNetworkInfo.getType() == 1) {
            map.put("message", message);
            map.put("type", "WIFI");
            return map;
        }
        String str = "2G";
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
                message = "GPRS";
                break;
            case 2:
                message = "EDGE";
                break;
            case 3:
                message = "UMTS";
                str = "3G";
                break;
            case 4:
                message = "CDMA";
                break;
            case 5:
                message = "EVDO_0";
                str = "3G";
                break;
            case 6:
                message = "EVDO_A";
                str = "3G";
                break;
            case 7:
                message = "1xRTT";
                break;
            case 8:
                message = "HSDPA";
                str = "3G";
                break;
            case 9:
                message = "HSUPA";
                str = "3G";
                break;
            case 10:
                message = "HSPA";
                str = "3G";
                break;
            case 11:
                message = "IDEN";
                break;
            case 12:
                message = "EVDO_B";
                str = "3G";
                break;
            case 13:
                message = "LTE";
                str = "4G";
                break;
            case 14:
                message = "EHRPD";
                str = "3G";
                break;
            case 15:
                message = "HSPAP";
                str = "3G";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        map.put("message", message);
        map.put("type", str);
        return map;
    }

    /* renamed from: c */
    public static int m51709c(Context context) {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            return -9;
        }
        return activeNetworkInfo.getType();
    }

    /* renamed from: d */
    public static boolean m51710d() {
        return m51712f() || m51711e(C14319a.f42267y);
    }

    /* renamed from: e */
    public static boolean m51711e(Context context) {
        if (context == null) {
            return false;
        }
        return m51709c(context) == 9;
    }

    /* renamed from: f */
    public static boolean m51712f() {
        return m51713g(C14319a.f42267y);
    }

    /* renamed from: g */
    public static boolean m51713g(Context context) {
        if (context == null) {
            return false;
        }
        return m51709c(context) == 1;
    }
}
