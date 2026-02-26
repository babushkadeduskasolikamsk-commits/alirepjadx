package com.alipay.alipaysecuritysdk.common.collector;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.util.Base64;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8266d;

/* renamed from: com.alipay.alipaysecuritysdk.common.collector.d */
/* loaded from: classes4.dex */
public final class C8260d {

    /* renamed from: a */
    public String f25398a;

    /* renamed from: b */
    public String f25399b;

    /* renamed from: c */
    public String f25400c;

    /* renamed from: d */
    public String f25401d;

    /* renamed from: e */
    public String f25402e;

    /* renamed from: f */
    public String f25403f;

    /* renamed from: g */
    public String f25404g;

    /* renamed from: h */
    public String f25405h;

    /* renamed from: i */
    public String f25406i;

    /* renamed from: j */
    public String f25407j;

    /* renamed from: k */
    private Context f25408k;

    /* renamed from: l */
    private volatile int f25409l = 0;

    private C8260d() {
    }

    /* renamed from: a */
    public static C8260d m31117a(Context context) {
        WifiManager wifiManager;
        C8260d c8260d = new C8260d();
        c8260d.f25408k = context;
        try {
            if (C8266d.m31127b(context, "android.permission.ACCESS_NETWORK_STATE")) {
                NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(networkInfo.isConnected());
                c8260d.f25402e = sb2.toString();
            }
            if (C8266d.m31127b(context, "android.permission.ACCESS_WIFI_STATE") && (wifiManager = (WifiManager) context.getSystemService("wifi")) != null && wifiManager.isWifiEnabled()) {
                WifiInfo connectionInfo = wifiManager.getConnectionInfo();
                c8260d.f25400c = connectionInfo.getBSSID();
                c8260d.f25401d = Base64.encodeToString(connectionInfo.getSSID().getBytes(), 8);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(connectionInfo.getRssi());
                c8260d.f25403f = sb3.toString();
            }
            return c8260d;
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-tool", e11);
            return c8260d;
        }
    }
}
