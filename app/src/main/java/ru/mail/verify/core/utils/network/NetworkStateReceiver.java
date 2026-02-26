package ru.mail.verify.core.utils.network;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import hh0.AbstractC15131a;
import java.util.concurrent.atomic.AtomicReference;
import lf0.AbstractC18921a;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;
import ru.mail.libverify.p587s0.EnumC21238a;
import xg0.C22990a;

/* loaded from: classes6.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static final AtomicReference f63151a = new AtomicReference(C22990a.m72844a());

    /* renamed from: b */
    public static NetworkStateReceiver f63152b = null;

    /* renamed from: a */
    public static Boolean m68397a(Context context) {
        m68398b(context, false);
        return Boolean.valueOf(((C22990a) f63151a.get()).f68266a == EnumC21238a.ROAMING);
    }

    /* renamed from: b */
    public static void m68398b(Context context, boolean z11) {
        C22990a c22990aM72845b;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            AbstractC15131a.m52857f("NetworkStateReceiver", "no available network found (ConnectivityManager is null)");
            c22990aM72845b = C22990a.m72845b(context, EnumC21238a.NONE);
        } else {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                c22990aM72845b = activeNetworkInfo.getType() == 1 ? C22990a.m72845b(context, EnumC21238a.WIFI) : activeNetworkInfo.isRoaming() ? C22990a.m72845b(context, EnumC21238a.ROAMING) : C22990a.m72845b(context, EnumC21238a.CELLULAR);
            } else if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
                AbstractC15131a.m52855d("NetworkStateReceiver", "no available network found (%s)", activeNetworkInfo);
                c22990aM72845b = C22990a.m72845b(context, EnumC21238a.NONE);
            } else {
                c22990aM72845b = C22990a.m72845b(context, EnumC21238a.CONNECTING);
            }
        }
        AtomicReference atomicReference = f63151a;
        AbstractC15131a.m52855d("NetworkStateReceiver", "check network: %s (current: %s, fire event: %s)", c22990aM72845b, atomicReference.get(), Boolean.valueOf(z11));
        if (atomicReference.getAndSet(c22990aM72845b) == c22990aM72845b || !AbstractC18921a.m60825h(context)) {
            return;
        }
        AbstractC15131a.m52863l("NetworkStateReceiver", "state changed to %s on %s", c22990aM72845b.f68266a, c22990aM72845b.f68267b);
        if (z11) {
            try {
                EnumC21234a enumC21234a = EnumC21234a.NETWORK_STATE_CHANGED;
                m68398b(context, false);
                AbstractC18921a.m60820c(context, AbstractC21235e.m68295a(enumC21234a, Boolean.valueOf(m68399c())));
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("NetworkStateReceiver", "failed to process network state change", th2);
            }
        }
    }

    /* renamed from: c */
    public static boolean m68399c() {
        return ((C22990a) f63151a.get()).f68266a != EnumC21238a.NONE;
    }

    /* renamed from: d */
    public static boolean m68400d(Context context) {
        m68398b(context, false);
        return ((C22990a) f63151a.get()).f68266a == EnumC21238a.WIFI;
    }

    /* renamed from: e */
    public static void m68401e(Context context) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) NetworkStateReceiver.class), 2, 1);
            if (Build.VERSION.SDK_INT >= 24) {
                synchronized (NetworkStateReceiver.class) {
                    try {
                        NetworkStateReceiver networkStateReceiver = f63152b;
                        if (networkStateReceiver != null) {
                            context.unregisterReceiver(networkStateReceiver);
                            f63152b = null;
                        }
                    } finally {
                    }
                }
            }
            AbstractC15131a.m52861j("NetworkStateReceiver", "disabled");
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("NetworkStateReceiver", "failed to disable", th2);
        }
    }

    /* renamed from: f */
    public static void m68402f(Context context) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, (Class<?>) NetworkStateReceiver.class), 1, 1);
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 24) {
                synchronized (NetworkStateReceiver.class) {
                    try {
                        if (f63152b == null) {
                            m68398b(context, false);
                            f63152b = new NetworkStateReceiver();
                            IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
                            if (i11 >= 33) {
                                context.registerReceiver(f63152b, intentFilter, 4);
                            } else {
                                context.registerReceiver(f63152b, intentFilter);
                            }
                        }
                    } finally {
                    }
                }
            }
            AbstractC15131a.m52861j("NetworkStateReceiver", "enabled");
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("NetworkStateReceiver", "failed to enable", th2);
        }
    }

    /* renamed from: g */
    public static boolean m68403g(Context context) {
        m68398b(context, false);
        return m68399c();
    }

    /* renamed from: h */
    public static boolean m68404h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            AbstractC15131a.m52857f("NetworkStateReceiver", "no available network found (ConnectivityManager is null)");
            return false;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null) {
                return false;
            }
            return networkCapabilities.hasTransport(4);
        }
        for (NetworkInfo networkInfo : connectivityManager.getAllNetworkInfo()) {
            if (networkInfo.isConnected() && networkInfo.getType() == 17) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public static boolean m68405i(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        return connectivityManager.isActiveNetworkMetered();
    }

    /* renamed from: j */
    public static void m68406j(Context context) {
        m68398b(context, true);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || !"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            return;
        }
        m68398b(context, true);
    }
}
