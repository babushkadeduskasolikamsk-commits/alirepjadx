package com.aliexpress.service.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Looper;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;

/* loaded from: classes.dex */
public abstract class NetWorkUtil {

    /* renamed from: a */
    public static boolean f25196a = false;

    /* renamed from: b */
    public static int f25197b = -1;

    /* renamed from: d */
    public static BroadcastReceiver f25199d;

    /* renamed from: f */
    public static PhoneStateListener f25201f;

    /* renamed from: h */
    public static String f25203h;

    /* renamed from: c */
    public static List f25198c = new ArrayList();

    /* renamed from: e */
    public static ConnectType f25200e = ConnectType.CONNECT_TYPE_WIFI;

    /* renamed from: g */
    public static MobileNetworkType f25202g = MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;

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

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$a */
    public class C8175a extends AbstractC8179e {
        public C8175a(Context context) {
            super(context);
        }
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$b */
    public class C8176b extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null || !action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                return;
            }
            NetWorkUtil.m30812q(context);
        }
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$c */
    public class C8177c implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8180f f25204a;

        public C8177c(InterfaceC8180f interfaceC8180f) {
            this.f25204a = interfaceC8180f;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public Integer mo552a(AbstractC20524f.b bVar) {
            NetWorkUtil.m30813r(NetWorkUtil.m30807l(), this.f25204a);
            return null;
        }
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$d */
    public class RunnableC8178d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC8180f f25205a;

        /* renamed from: b */
        public final /* synthetic */ int f25206b;

        public RunnableC8178d(InterfaceC8180f interfaceC8180f, int i11) {
            this.f25205a = interfaceC8180f;
            this.f25206b = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f25205a.mo29416a(this.f25206b);
        }
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$e */
    public static abstract class AbstractC8179e extends PhoneStateListener {

        /* renamed from: a */
        public Context f25207a;

        public AbstractC8179e(Context context) {
            this.f25207a = context;
        }

        @Override // android.telephony.PhoneStateListener
        public void onDataConnectionStateChanged(int i11, int i12) {
            NetWorkUtil.m30812q(this.f25207a);
        }
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$f */
    public interface InterfaceC8180f {
        /* renamed from: a */
        void mo29416a(int i11);
    }

    /* renamed from: com.aliexpress.service.utils.NetWorkUtil$g */
    public interface InterfaceC8181g {
        /* renamed from: a */
        void mo30816a(ConnectType connectType, MobileNetworkType mobileNetworkType);
    }

    /* renamed from: c */
    public static void m30798c(InterfaceC8181g interfaceC8181g) {
        if (interfaceC8181g == null || f25198c.contains(interfaceC8181g)) {
            return;
        }
        f25198c.add(interfaceC8181g);
        interfaceC8181g.mo30816a(f25200e, f25202g);
    }

    /* renamed from: d */
    public static ConnectType m30799d(Context context) {
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    return ConnectType.CONNECT_TYPE_WIFI;
                }
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    f25203h = null;
                    return ConnectType.CONNECT_TYPE_DISCONNECT;
                }
                int type = activeNetworkInfo.getType();
                if (type == 0) {
                    f25203h = m30802g(context);
                    return ConnectType.CONNECT_TYPE_MOBILE;
                }
                if (type != 1) {
                    f25203h = UUID.randomUUID().toString();
                    return ConnectType.CONNECT_TYPE_OTHER;
                }
                f25203h = m30809n(context);
                return ConnectType.CONNECT_TYPE_WIFI;
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
        return ConnectType.CONNECT_TYPE_WIFI;
    }

    /* renamed from: e */
    public static String m30800e() {
        int iOrdinal = f25200e.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 3 ? "unknown" : "disconnect" : m30801f() : "wifi";
    }

    /* renamed from: f */
    public static String m30801f() {
        MobileNetworkType mobileNetworkType = f25202g;
        if (mobileNetworkType == null) {
            return "unknown";
        }
        int iOrdinal = mobileNetworkType.ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? "unknown" : "4G" : "3G" : "2G";
    }

    /* renamed from: g */
    public static String m30802g(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
        } catch (Exception unused) {
            return "null";
        }
    }

    /* renamed from: h */
    public static MobileNetworkType m30803h(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", context.getPackageName()) != 0) {
                    return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
                }
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getType() == 0 && activeNetworkInfo.isConnected()) {
                    return m30804i(activeNetworkInfo.getSubtype());
                }
            } catch (Throwable unused) {
            }
        }
        return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
    }

    /* renamed from: i */
    public static MobileNetworkType m30804i(int i11) {
        switch (i11) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return MobileNetworkType.MOBILE_NETWORK_TYPE_2G;
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return MobileNetworkType.MOBILE_NETWORK_TYPE_3G;
            case 13:
                return MobileNetworkType.MOBILE_NETWORK_TYPE_4G;
            default:
                return MobileNetworkType.MOBILE_NETWORK_TYPE_UNKNOWN;
        }
    }

    /* renamed from: j */
    public static PhoneStateListener m30805j(Context context) {
        if (f25201f == null) {
            f25201f = new C8175a(context);
        }
        return f25201f;
    }

    /* renamed from: k */
    public static BroadcastReceiver m30806k(Context context) {
        if (f25199d == null) {
            f25199d = new C8176b();
        }
        return f25199d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m30807l() throws java.lang.Throwable {
        /*
            int r0 = com.aliexpress.service.utils.NetWorkUtil.f25197b
            if (r0 <= 0) goto L5
            return r0
        L5:
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L25
            java.lang.String r2 = "/proc/meminfo"
            java.lang.String r3 = "r"
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L25
            java.lang.String r0 = r1.readLine()     // Catch: java.lang.Throwable -> L1c java.io.IOException -> L1e
        L13:
            r1.close()     // Catch: java.io.IOException -> L17
            goto L2d
        L17:
            r1 = move-exception
            r1.printStackTrace()
            goto L2d
        L1c:
            r0 = move-exception
            goto L59
        L1e:
            r2 = move-exception
            goto L27
        L20:
            r1 = move-exception
            r4 = r1
            r1 = r0
            r0 = r4
            goto L59
        L25:
            r2 = move-exception
            r1 = r0
        L27:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L1c
            if (r1 == 0) goto L2d
            goto L13
        L2d:
            if (r0 == 0) goto L4e
            java.lang.String r1 = "kB"
            java.lang.String r2 = ""
            java.lang.String r0 = r0.replace(r1, r2)
            java.lang.String r1 = "MemTotal:"
            java.lang.String r0 = r0.replace(r1, r2)
            java.lang.String r0 = r0.trim()     // Catch: java.lang.NumberFormatException -> L4a
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.NumberFormatException -> L4a
            int r0 = r0 / 1000
            com.aliexpress.service.utils.NetWorkUtil.f25197b = r0     // Catch: java.lang.NumberFormatException -> L4a
            goto L4e
        L4a:
            r0 = move-exception
            r0.printStackTrace()
        L4e:
            int r0 = com.aliexpress.service.utils.NetWorkUtil.f25197b
            if (r0 >= 0) goto L56
            r0 = 1024(0x400, float:1.435E-42)
            com.aliexpress.service.utils.NetWorkUtil.f25197b = r0
        L56:
            int r0 = com.aliexpress.service.utils.NetWorkUtil.f25197b
            return r0
        L59:
            if (r1 == 0) goto L63
            r1.close()     // Catch: java.io.IOException -> L5f
            goto L63
        L5f:
            r1 = move-exception
            r1.printStackTrace()
        L63:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.service.utils.NetWorkUtil.m30807l():int");
    }

    /* renamed from: m */
    public static void m30808m(InterfaceC8180f interfaceC8180f) {
        if (interfaceC8180f != null) {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                AbstractC20523e.m65574b().m65568c(new C8177c(interfaceC8180f));
            } else {
                m30813r(m30807l(), interfaceC8180f);
            }
        }
    }

    /* renamed from: n */
    public static String m30809n(Context context) {
        WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
        if (connectionInfo != null) {
            return connectionInfo.getBSSID();
        }
        return null;
    }

    /* renamed from: o */
    public static boolean m30810o(Context context) {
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

    /* renamed from: p */
    public static void m30811p(Context context) {
        if (f25198c.size() == 0) {
            return;
        }
        Iterator it = f25198c.iterator();
        while (it.hasNext()) {
            ((InterfaceC8181g) it.next()).mo30816a(f25200e, f25202g);
        }
    }

    /* renamed from: q */
    public static void m30812q(Context context) {
        ConnectType connectTypeM30799d;
        MobileNetworkType mobileNetworkTypeM30803h;
        try {
            connectTypeM30799d = m30799d(context);
        } catch (Exception e11) {
            Log.e("NetWorkUtil", e11.getMessage(), e11);
            connectTypeM30799d = ConnectType.CONNECT_TYPE_OTHER;
        }
        if (connectTypeM30799d == null) {
            return;
        }
        if (connectTypeM30799d != f25200e) {
            f25200e = connectTypeM30799d;
            if (connectTypeM30799d == ConnectType.CONNECT_TYPE_MOBILE) {
                f25202g = m30803h(context);
            } else {
                f25202g = null;
            }
            m30811p(context);
            return;
        }
        if (connectTypeM30799d != ConnectType.CONNECT_TYPE_MOBILE || (mobileNetworkTypeM30803h = m30803h(context)) == f25202g) {
            return;
        }
        f25202g = mobileNetworkTypeM30803h;
        m30811p(context);
    }

    /* renamed from: r */
    public static void m30813r(int i11, InterfaceC8180f interfaceC8180f) {
        if (interfaceC8180f == null) {
            return;
        }
        new Handler(Looper.getMainLooper()).post(new RunnableC8178d(interfaceC8180f, i11));
    }

    /* renamed from: s */
    public static void m30814s(Context context) {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            context.getApplicationContext().registerReceiver(m30806k(context), intentFilter);
            f25201f = m30805j(context);
            ((TelephonyManager) context.getSystemService("phone")).listen(f25201f, 64);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        m30812q(context);
        f25196a = true;
    }
}
