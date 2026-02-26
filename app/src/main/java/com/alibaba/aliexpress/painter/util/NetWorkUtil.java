package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class NetWorkUtil {

    /* renamed from: a */
    public static List f13966a = new ArrayList();

    /* renamed from: b */
    public static ConnectType f13967b = ConnectType.CONNECT_TYPE_WIFI;

    /* renamed from: c */
    public static MobileNetworkType f13968c = MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;

    /* renamed from: d */
    public static NetworkSpeed f13969d = NetworkSpeed.GOOD;

    public enum ConnectType {
        CONNECT_TYPE_WIFI,
        CONNECT_TYPE_MOBILE,
        CONNECT_TYPE_OTHER,
        CONNECT_TYPE_DISCONNECT
    }

    public enum MobileNetworkType {
        MOBILE_NETWORK_TYPE_2G,
        MOBILE_NETWORK_TYPE_3G,
        MOBILE_NETWORK_TYPE_4G,
        MOBILE_NETWORK_TYPE_UNKNOWN
    }

    /* renamed from: com.alibaba.aliexpress.painter.util.NetWorkUtil$a */
    public interface InterfaceC4095a {
        /* renamed from: a */
        void mo17280a(ConnectType connectType, MobileNetworkType mobileNetworkType);
    }

    /* renamed from: a */
    public static void m17275a(InterfaceC4095a interfaceC4095a) {
        if (interfaceC4095a == null || f13966a.contains(interfaceC4095a)) {
            return;
        }
        f13966a.add(interfaceC4095a);
        interfaceC4095a.mo17280a(f13967b, f13968c);
    }

    /* renamed from: b */
    public static String m17276b() {
        int iOrdinal = f13967b.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 3 ? "unknown" : "disconnect" : m17277c() : "wifi";
    }

    /* renamed from: c */
    public static String m17277c() {
        MobileNetworkType mobileNetworkType = f13968c;
        if (mobileNetworkType == null) {
            return "unknown";
        }
        int iOrdinal = mobileNetworkType.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "unknown" : "4G" : "3G" : "2G";
    }

    /* renamed from: d */
    public static NetworkSpeed m17278d() {
        return f13969d;
    }

    /* renamed from: e */
    public static boolean m17279e(Context context) {
        ConnectivityManager connectivityManager;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        return activeNetworkInfo.isConnected();
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }
}
