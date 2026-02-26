package p212f9;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.NetworkInterface;
import java.net.SocketException;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17476z;
import p326j9.C17475y;
import p773y8.C23156d;

/* renamed from: f9.c */
/* loaded from: classes4.dex */
public abstract class AbstractC14458c {

    /* renamed from: a */
    public static String[] f42793a = {"Unknown", "Unknown"};

    /* renamed from: b */
    public static boolean f42794b = false;

    /* renamed from: c */
    public static boolean f42795c = false;

    /* renamed from: d */
    public static boolean f42796d = false;

    /* renamed from: e */
    public static c f42797e;

    /* renamed from: f */
    public static b f42798f;

    /* renamed from: f9.c$b */
    public static class b implements Runnable {

        /* renamed from: a */
        public Context f42799a;

        public b() {
        }

        /* renamed from: a */
        public b m50920a(Context context) {
            this.f42799a = context;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f42799a;
            if (context == null) {
                return;
            }
            AbstractC14458c.m50907g(context);
            AbstractC14457b.m50899f(this.f42799a);
            AbstractC17476z.m57121k(this.f42799a);
        }
    }

    /* renamed from: f9.c$c */
    public static class c extends BroadcastReceiver {
        public c() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C17475y.m57107c().m57110f(AbstractC14458c.f42798f.m50920a(context));
        }
    }

    static {
        f42797e = new c();
        f42798f = new b();
    }

    /* renamed from: c */
    public static String m50903c(Context context) {
        try {
            return m50906f(context)[0];
        } catch (Exception unused) {
            return "Unknown";
        }
    }

    /* renamed from: d */
    public static String m50904d(Context context) {
        String[] strArrM50906f;
        try {
            strArrM50906f = m50906f(context);
        } catch (Exception unused) {
        }
        return strArrM50906f[0].equals("2G/3G") ? strArrM50906f[1] : strArrM50906f[1].equals("5G") ? "5G" : "Unknown";
    }

    /* renamed from: e */
    public static String m50905e(int i11) {
        if (i11 == 20) {
            return "4G";
        }
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
                return "4G";
            default:
                return "Unknown";
        }
    }

    /* renamed from: f */
    public static String[] m50906f(Context context) {
        if (!f42794b) {
            m50907g(context);
        }
        return f42793a;
    }

    /* renamed from: g */
    public static synchronized void m50907g(Context context) {
        if (context == null) {
            return;
        }
        try {
        } catch (Exception e11) {
            AbstractC17461k.m57049f("NetworkUtil", e11);
        }
        if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
            String[] strArr = f42793a;
            strArr[0] = "Unknown";
            strArr[1] = "Unknown";
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            String[] strArr2 = f42793a;
            strArr2[0] = "Unknown";
            strArr2[1] = "Unknown";
            return;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            String[] strArr3 = f42793a;
            strArr3[0] = "Unknown";
            strArr3[1] = "Unknown";
        } else if (1 == activeNetworkInfo.getType()) {
            f42793a[0] = "Wi-Fi";
            if (m50917q(context)) {
                f42793a[1] = "5G";
            } else {
                f42793a[1] = "Unknown";
            }
        } else if (activeNetworkInfo.getType() == 0) {
            String[] strArr4 = f42793a;
            strArr4[0] = "2G/3G";
            strArr4[1] = activeNetworkInfo.getSubtypeName();
        }
        if (!f42794b) {
            f42794b = true;
        }
    }

    /* renamed from: h */
    public static String m50908h() {
        NetworkInfo activeNetworkInfo;
        Context contextM73373k = C23156d.m73331o().m73373k();
        if (contextM73373k == null) {
            return "Unknown";
        }
        try {
            if (contextM73373k.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", contextM73373k.getPackageName()) == 0 && (activeNetworkInfo = ((ConnectivityManager) contextM73373k.getSystemService("connectivity")).getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 1) {
                    return "Wi-Fi";
                }
                if (activeNetworkInfo.getType() == 0) {
                    return m50905e(activeNetworkInfo.getSubtype());
                }
            }
        } catch (Throwable unused) {
        }
        return "Unknown";
    }

    /* renamed from: i */
    public static String m50909i(Context context) {
        return Build.VERSION.SDK_INT >= 23 ? m50911k() : m50910j(context);
    }

    /* renamed from: j */
    public static String m50910j(Context context) {
        if (context != null) {
            try {
                WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
                if (connectionInfo != null) {
                    String macAddress = connectionInfo.getMacAddress();
                    return TextUtils.isEmpty(macAddress) ? "00:00:00:00:00:00" : macAddress;
                }
            } catch (Throwable unused) {
            }
        }
        return "00:00:00:00:00:00";
    }

    /* renamed from: k */
    public static String m50911k() throws SocketException {
        try {
            byte[] hardwareAddress = NetworkInterface.getByName("wlan0").getHardwareAddress();
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            while (i11 < hardwareAddress.length) {
                sb2.append(String.format("%02X%s", Byte.valueOf(hardwareAddress[i11]), i11 < hardwareAddress.length - 1 ? StringUtils.PROCESS_POSTFIX_DELIMITER : ""));
                i11++;
            }
            return sb2.toString();
        } catch (Exception unused) {
            return "00:00:00:00:00:00";
        }
    }

    /* renamed from: l */
    public static boolean m50912l(int i11) {
        return i11 > 4900 && i11 < 5900;
    }

    /* renamed from: m */
    public static boolean m50913m(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                return true;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: n */
    public static boolean m50914n(Context context) {
        if (f42795c) {
            return f42796d;
        }
        try {
            try {
                boolean zIs5GHzBandSupported = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).is5GHzBandSupported();
                f42796d = zIs5GHzBandSupported;
                return zIs5GHzBandSupported;
            } catch (Throwable unused) {
                return f42796d;
            }
        } finally {
            f42795c = true;
        }
    }

    /* renamed from: o */
    public static boolean m50915o(Context context) {
        if (context != null) {
            try {
                String str = m50906f(context)[0];
                if (str.equals("2G") || str.equals("3G") || str.equals("4G")) {
                    AbstractC17461k.m57049f("NetworkUtil", "isMobile");
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m50916p(Context context) {
        if (context != null) {
            try {
                if (m50906f(context)[0].equals("Wi-Fi")) {
                    AbstractC17461k.m57049f("NetworkUtil", "isWifi");
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* renamed from: q */
    public static boolean m50917q(Context context) {
        WifiInfo connectionInfo;
        if (context == null || (connectionInfo = ((WifiManager) context.getApplicationContext().getSystemService("wifi")).getConnectionInfo()) == null) {
            return false;
        }
        return m50912l(connectionInfo.getFrequency());
    }

    /* renamed from: r */
    public static void m50918r(Context context) {
        if (context == null) {
            return;
        }
        context.registerReceiver(f42797e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        try {
            AbstractC14457b.m50898e(context);
        } catch (Exception unused) {
        }
        C17475y.m57107c().m57110f(f42798f.m50920a(context));
    }

    /* renamed from: s */
    public static void m50919s(Context context) {
        c cVar;
        if (context == null || (cVar = f42797e) == null) {
            return;
        }
        context.unregisterReceiver(cVar);
    }
}
