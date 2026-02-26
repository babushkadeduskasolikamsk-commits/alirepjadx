package anet.channel.status;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.util.ALog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import p544r5.AbstractC20664b;
import p601s5.AbstractC21437j;
import p601s5.AbstractC21441n;

/* loaded from: classes.dex */
public abstract class NetworkStatusHelper {

    /* renamed from: a */
    public static CopyOnWriteArraySet f11066a = new CopyOnWriteArraySet();

    public enum NetworkStatus {
        NONE,
        NO,
        G2,
        G3,
        G4,
        WIFI;

        public String getType() {
            return this == G2 ? "2G" : this == G3 ? "3G" : this == G4 ? "4G" : toString();
        }

        public boolean isMobile() {
            return this == G2 || this == G3 || this == G4;
        }

        public boolean isWifi() {
            return this == WIFI;
        }
    }

    /* renamed from: anet.channel.status.NetworkStatusHelper$a */
    public static class RunnableC3035a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ NetworkStatus f11071a;

        public RunnableC3035a(NetworkStatus networkStatus) {
            this.f11071a = networkStatus;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Iterator it = NetworkStatusHelper.f11066a.iterator();
                while (it.hasNext()) {
                    InterfaceC3036b interfaceC3036b = (InterfaceC3036b) it.next();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    interfaceC3036b.mo14090d(this.f11071a);
                    if (System.currentTimeMillis() - jCurrentTimeMillis > 500) {
                        ALog.m14359e("awcn.NetworkStatusHelper", "call back cost too much time", null, "listener", interfaceC3036b);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: anet.channel.status.NetworkStatusHelper$b */
    public interface InterfaceC3036b {
        /* renamed from: d */
        void mo14090d(NetworkStatus networkStatus);
    }

    /* renamed from: a */
    public static void m14276a(InterfaceC3036b interfaceC3036b) {
        f11066a.add(interfaceC3036b);
    }

    /* renamed from: b */
    public static String m14277b() {
        return AbstractC3037a.f11077f;
    }

    /* renamed from: c */
    public static String m14278c() {
        return AbstractC3037a.f11080i;
    }

    /* renamed from: d */
    public static String m14279d() {
        return AbstractC3037a.f11076e;
    }

    /* renamed from: e */
    public static String m14280e() {
        NetworkStatus networkStatus = AbstractC3037a.f11075d;
        if (networkStatus == NetworkStatus.WIFI && m14286k() != null) {
            return "proxy";
        }
        if (networkStatus.isMobile() && AbstractC3037a.f11077f.contains("wap")) {
            return "wap";
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        AbstractC21437j.m68846a();
        return "";
    }

    /* renamed from: f */
    public static int m14281f() {
        return AbstractC3037a.m14297c();
    }

    /* renamed from: g */
    public static String m14282g() {
        return AbstractC3037a.f11081j;
    }

    /* renamed from: h */
    public static NetworkStatus m14283h() {
        return AbstractC3037a.f11075d;
    }

    /* renamed from: i */
    public static String m14284i(NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            String strM68859h = AbstractC21441n.m68859h(m14285j());
            return "WIFI$" + (TextUtils.isEmpty(strM68859h) ? "" : strM68859h);
        }
        if (!networkStatus.isMobile()) {
            return "";
        }
        return networkStatus.getType() + "$" + m14277b();
    }

    /* renamed from: j */
    public static String m14285j() {
        return AbstractC3037a.f11079h;
    }

    /* renamed from: k */
    public static Pair m14286k() {
        if (AbstractC3037a.f11075d != NetworkStatus.WIFI) {
            return null;
        }
        return AbstractC3037a.f11082k;
    }

    /* renamed from: l */
    public static String m14287l() {
        return AbstractC3037a.f11078g;
    }

    /* renamed from: m */
    public static boolean m14288m() {
        if (Build.VERSION.SDK_INT >= 24) {
            if (AbstractC3037a.f11074c) {
                return true;
            }
        } else if (AbstractC3037a.f11075d != NetworkStatus.NO) {
            return true;
        }
        try {
            NetworkInfo networkInfoM14296b = AbstractC3037a.m14296b();
            if (networkInfoM14296b != null) {
                return networkInfoM14296b.isConnected();
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    /* renamed from: n */
    public static boolean m14289n() {
        NetworkStatus networkStatus = AbstractC3037a.f11075d;
        String str = AbstractC3037a.f11077f;
        if (networkStatus == NetworkStatus.WIFI && m14286k() != null) {
            return true;
        }
        if (!networkStatus.isMobile()) {
            return false;
        }
        if (str.contains("wap")) {
            return true;
        }
        AbstractC21437j.m68846a();
        return false;
    }

    /* renamed from: o */
    public static boolean m14290o() {
        return AbstractC3037a.f11083l;
    }

    /* renamed from: p */
    public static void m14291p(NetworkStatus networkStatus) {
        AbstractC20664b.m66111g(new RunnableC3035a(networkStatus));
    }

    /* renamed from: q */
    public static void m14292q() {
        try {
            NetworkStatus networkStatusM14283h = m14283h();
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("\nNetwork detail*******************************\n");
            sb2.append("Status: ");
            sb2.append(networkStatusM14283h.getType());
            sb2.append('\n');
            sb2.append("Subtype: ");
            sb2.append(m14279d());
            sb2.append('\n');
            if (networkStatusM14283h != NetworkStatus.NO) {
                if (networkStatusM14283h.isMobile()) {
                    sb2.append("Apn: ");
                    sb2.append(m14277b());
                    sb2.append('\n');
                    sb2.append("Carrier: ");
                    sb2.append(m14278c());
                    sb2.append('\n');
                } else {
                    sb2.append("BSSID: ");
                    sb2.append(m14285j());
                    sb2.append('\n');
                    sb2.append("SSID: ");
                    sb2.append(m14287l());
                    sb2.append('\n');
                }
            }
            if (m14289n()) {
                sb2.append("Proxy: ");
                sb2.append(m14280e());
                sb2.append('\n');
                Pair pairM14286k = m14286k();
                if (pairM14286k != null) {
                    sb2.append("ProxyHost: ");
                    sb2.append((String) pairM14286k.first);
                    sb2.append('\n');
                    sb2.append("ProxyPort: ");
                    sb2.append(pairM14286k.second);
                    sb2.append('\n');
                }
            }
            sb2.append("*********************************************");
            ALog.m14360f("awcn.NetworkStatusHelper", sb2.toString(), null, new Object[0]);
        } catch (Exception unused) {
        }
    }

    /* renamed from: r */
    public static void m14293r(InterfaceC3036b interfaceC3036b) {
        f11066a.remove(interfaceC3036b);
    }

    /* renamed from: s */
    public static synchronized void m14294s(Context context) {
        if (context == null) {
            throw new NullPointerException("context is null");
        }
        AbstractC3037a.f11073b = context;
        AbstractC3037a.m14304j();
        AbstractC3037a.m14303i();
    }
}
