package anet.channel.status;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import p449o5.C19568a;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21435h;

/* renamed from: anet.channel.status.a */
/* loaded from: classes.dex */
public abstract class AbstractC3037a {

    /* renamed from: s */
    public static Method f11090s;

    /* renamed from: a */
    public static String[] f11072a = {"net.dns1", "net.dns2", "net.dns3", "net.dns4"};

    /* renamed from: b */
    public static volatile Context f11073b = null;

    /* renamed from: c */
    public static volatile boolean f11074c = false;

    /* renamed from: d */
    public static volatile NetworkStatusHelper.NetworkStatus f11075d = NetworkStatusHelper.NetworkStatus.NONE;

    /* renamed from: e */
    public static volatile String f11076e = "unknown";

    /* renamed from: f */
    public static volatile String f11077f = "";

    /* renamed from: g */
    public static volatile String f11078g = "";

    /* renamed from: h */
    public static volatile String f11079h = "";

    /* renamed from: i */
    public static volatile String f11080i = "unknown";

    /* renamed from: j */
    public static volatile String f11081j = "";

    /* renamed from: k */
    public static volatile Pair f11082k = null;

    /* renamed from: l */
    public static volatile boolean f11083l = false;

    /* renamed from: m */
    public static volatile List f11084m = Collections.EMPTY_LIST;

    /* renamed from: n */
    public static volatile boolean f11085n = false;

    /* renamed from: o */
    public static ConnectivityManager f11086o = null;

    /* renamed from: p */
    public static TelephonyManager f11087p = null;

    /* renamed from: q */
    public static WifiManager f11088q = null;

    /* renamed from: r */
    public static SubscriptionManager f11089r = null;

    /* renamed from: t */
    public static BroadcastReceiver f11091t = new b();

    /* renamed from: anet.channel.status.a$a */
    public static class a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            ALog.m14360f("awcn.NetworkStatusMonitor", "network onAvailable", null, new Object[0]);
            AbstractC3037a.f11074c = true;
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
            super.onLinkPropertiesChanged(network, linkProperties);
            AbstractC3037a.f11084m = new ArrayList(linkProperties.getDnsServers());
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            ALog.m14360f("awcn.NetworkStatusMonitor", "network onLost", null, new Object[0]);
            AbstractC3037a.f11074c = false;
        }
    }

    /* renamed from: anet.channel.status.a$b */
    public static class b extends BroadcastReceiver {

        /* renamed from: anet.channel.status.a$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC3037a.m14295a();
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (ALog.m14361g(1)) {
                ALog.m14357c("awcn.NetworkStatusMonitor", "receiver:" + intent.getAction(), null, new Object[0]);
            }
            AbstractC20664b.m66111g(new a());
        }
    }

    /* renamed from: a */
    public static void m14295a() {
        NetworkInfo networkInfoM14296b;
        boolean z11;
        ALog.m14357c("awcn.NetworkStatusMonitor", "[checkNetworkStatus]", null, new Object[0]);
        NetworkStatusHelper.NetworkStatus networkStatus = f11075d;
        String str = f11077f;
        String str2 = f11078g;
        try {
            try {
                networkInfoM14296b = m14296b();
                z11 = false;
            } catch (Exception e11) {
                ALog.m14358d("awcn.NetworkStatusMonitor", "getNetworkInfo exception", null, e11, new Object[0]);
                m14305k(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                networkInfoM14296b = null;
                z11 = true;
            }
            if (!z11) {
                if (networkInfoM14296b == null || !networkInfoM14296b.isConnected()) {
                    m14305k(NetworkStatusHelper.NetworkStatus.NO, "no network");
                    ALog.m14360f("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "no network");
                } else {
                    ALog.m14360f("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, "info.isConnected", Boolean.valueOf(networkInfoM14296b.isConnected()), "info.isAvailable", Boolean.valueOf(networkInfoM14296b.isAvailable()), "info.getType", Integer.valueOf(networkInfoM14296b.getType()));
                    if (networkInfoM14296b.getType() == 0) {
                        String subtypeName = networkInfoM14296b.getSubtypeName();
                        String strReplace = TextUtils.isEmpty(subtypeName) ? "" : subtypeName.replace(" ", "");
                        m14305k(m14301g(networkInfoM14296b.getSubtype(), strReplace), strReplace);
                        f11077f = m14300f(networkInfoM14296b.getExtraInfo());
                        m14299e();
                    } else if (networkInfoM14296b.getType() == 1) {
                        m14305k(NetworkStatusHelper.NetworkStatus.WIFI, "wifi");
                        WifiInfo wifiInfoM14298d = m14298d();
                        if (wifiInfoM14298d != null) {
                            f11079h = wifiInfoM14298d.getBSSID();
                            f11078g = wifiInfoM14298d.getSSID();
                        }
                        f11080i = "wifi";
                        f11081j = "wifi";
                        f11082k = m14302h();
                    } else {
                        m14305k(NetworkStatusHelper.NetworkStatus.NONE, "unknown");
                    }
                    f11083l = networkInfoM14296b.isRoaming();
                    AbstractC21435h.m68845o();
                }
            }
            if (f11075d == networkStatus && f11077f.equalsIgnoreCase(str) && f11078g.equalsIgnoreCase(str2)) {
                return;
            }
            if (ALog.m14361g(2)) {
                NetworkStatusHelper.m14292q();
            }
            NetworkStatusHelper.m14291p(f11075d);
        } catch (Exception e12) {
            ALog.m14358d("awcn.NetworkStatusMonitor", "checkNetworkStatus", null, e12, new Object[0]);
        }
    }

    /* renamed from: b */
    public static NetworkInfo m14296b() {
        if (f11086o == null) {
            f11086o = (ConnectivityManager) f11073b.getSystemService("connectivity");
        }
        return f11086o.getActiveNetworkInfo();
    }

    /* renamed from: c */
    public static int m14297c() {
        ConnectivityManager connectivityManager = f11086o;
        if (connectivityManager == null) {
            return -1;
        }
        return connectivityManager.getRestrictBackgroundStatus();
    }

    /* renamed from: d */
    public static WifiInfo m14298d() {
        try {
            if (f11088q == null) {
                f11088q = (WifiManager) f11073b.getSystemService("wifi");
            }
            return f11088q.getConnectionInfo();
        } catch (Throwable th2) {
            ALog.m14358d("awcn.NetworkStatusMonitor", "getWifiInfo", null, th2, new Object[0]);
            return null;
        }
    }

    /* renamed from: e */
    public static void m14299e() {
        try {
            if (f11087p == null) {
                f11087p = (TelephonyManager) f11073b.getSystemService("phone");
            }
            f11081j = f11087p.getSimOperator();
            if (Build.VERSION.SDK_INT >= 22) {
                if (f11089r == null) {
                    SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(f11073b);
                    f11089r = subscriptionManagerFrom;
                    f11090s = subscriptionManagerFrom.getClass().getDeclaredMethod("getDefaultDataSubscriptionInfo", null);
                }
                Method method = f11090s;
                if (method != null) {
                    f11080i = C19568a.m62596a(method.invoke(f11089r, null)).getCarrierName().toString();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: f */
    public static String m14300f(String str) {
        if (!TextUtils.isEmpty(str)) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.contains("cmwap")) {
                return "cmwap";
            }
            if (lowerCase.contains("uniwap")) {
                return "uniwap";
            }
            if (lowerCase.contains("3gwap")) {
                return "3gwap";
            }
            if (lowerCase.contains("ctwap")) {
                return "ctwap";
            }
            if (lowerCase.contains("cmnet")) {
                return "cmnet";
            }
            if (lowerCase.contains("uninet")) {
                return "uninet";
            }
            if (lowerCase.contains("3gnet")) {
                return "3gnet";
            }
            if (lowerCase.contains("ctnet")) {
                return "ctnet";
            }
        }
        return "unknown";
    }

    /* renamed from: g */
    public static NetworkStatusHelper.NetworkStatus m14301g(int i11, String str) {
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return NetworkStatusHelper.NetworkStatus.G2;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return NetworkStatusHelper.NetworkStatus.G3;
            case 13:
            case 18:
            case 19:
                return NetworkStatusHelper.NetworkStatus.G4;
            default:
                return (str.equalsIgnoreCase("TD-SCDMA") || str.equalsIgnoreCase("WCDMA") || str.equalsIgnoreCase("CDMA2000")) ? NetworkStatusHelper.NetworkStatus.G3 : NetworkStatusHelper.NetworkStatus.NONE;
        }
    }

    /* renamed from: h */
    public static Pair m14302h() {
        try {
            String property = System.getProperty("http.proxyHost");
            if (TextUtils.isEmpty(property)) {
                return null;
            }
            return Pair.create(property, Integer.valueOf(Integer.parseInt(System.getProperty("http.proxyPort"))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public static void m14303i() {
        if (Build.VERSION.SDK_INT >= 24) {
            NetworkInfo networkInfoM14296b = m14296b();
            f11074c = networkInfoM14296b != null && networkInfoM14296b.isConnected();
            f11086o.registerDefaultNetworkCallback(new a());
        }
    }

    /* renamed from: j */
    public static void m14304j() {
        if (f11085n || f11073b == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        try {
            f11073b.registerReceiver(f11091t, intentFilter);
        } catch (Exception unused) {
            ALog.m14359e("awcn.NetworkStatusMonitor", "registerReceiver failed", null, new Object[0]);
        }
        m14295a();
        f11085n = true;
    }

    /* renamed from: k */
    public static void m14305k(NetworkStatusHelper.NetworkStatus networkStatus, String str) {
        f11075d = networkStatus;
        f11076e = str;
        f11077f = "";
        f11078g = "";
        f11079h = "";
        f11082k = null;
        f11080i = "";
        f11081j = "";
    }
}
