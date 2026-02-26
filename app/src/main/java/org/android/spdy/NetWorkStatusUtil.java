package org.android.spdy;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import anet.channel.status.NetworkStatusHelper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.android.netutil.UtilTool;
import uc0.AbstractC22202a;
import uc0.AbstractC22204c;

/* loaded from: classes3.dex */
public abstract class NetWorkStatusUtil {

    /* renamed from: a */
    public static volatile Network f58600a;

    /* renamed from: b */
    public static volatile Network f58601b;

    /* renamed from: c */
    public static ConnectivityManager f58602c;

    /* renamed from: d */
    public static volatile InterfaceStatus f58603d = InterfaceStatus.ACTIVE_INTERFACE_NONE;

    /* renamed from: e */
    public static CopyOnWriteArraySet f58604e = new CopyOnWriteArraySet();

    public enum InterfaceStatus {
        ACTIVE_INTERFACE_NONE(0),
        ACTIVE_INTERFACE_CELLULAR(1),
        ACTIVE_INTERFACE_WIFI(2),
        ACTIVE_INTERFACE_MULTI(3);

        private int interfaceStatus;

        InterfaceStatus(int i11) {
            this.interfaceStatus = i11;
        }

        public int getInterfaceStatus() {
            return this.interfaceStatus;
        }

        public void setInterfaceStatus(int i11) {
            this.interfaceStatus = i11;
        }
    }

    /* renamed from: org.android.spdy.NetWorkStatusUtil$a */
    public static class C19859a extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.f58600a = network;
            NetWorkStatusUtil.m64100m(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onAvailable", "cellularNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.f58600a = null;
            NetWorkStatusUtil.m64100m(InterfaceStatus.ACTIVE_INTERFACE_CELLULAR, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_CELLULAR onLost", "cellularNetwork", network);
        }
    }

    /* renamed from: org.android.spdy.NetWorkStatusUtil$b */
    public static class C19860b extends ConnectivityManager.NetworkCallback {
        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onAvailable(Network network) {
            super.onAvailable(network);
            NetWorkStatusUtil.f58601b = network;
            NetWorkStatusUtil.m64100m(InterfaceStatus.ACTIVE_INTERFACE_WIFI, true);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onAvailable", "wifiNetwork", network);
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(Network network) {
            super.onLost(network);
            NetWorkStatusUtil.f58601b = null;
            NetWorkStatusUtil.m64100m(InterfaceStatus.ACTIVE_INTERFACE_WIFI, false);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "TRANSPORT_WIFI onLost", "wifiNetwork", network);
        }
    }

    /* renamed from: org.android.spdy.NetWorkStatusUtil$c */
    /* loaded from: classes6.dex */
    public interface InterfaceC19861c {
        /* renamed from: a */
        void mo64101a(InterfaceStatus interfaceStatus, boolean z11);
    }

    /* renamed from: a */
    public static void m64088a(InterfaceC19861c interfaceC19861c) {
        try {
            f58604e.add(interfaceC19861c);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "addInterfaceStatusChangeListener", interfaceC19861c);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static int m64089b(int i11) {
        try {
            if (f58600a != null && Build.VERSION.SDK_INT >= 23 && (!AbstractC22202a.m70734d() || !AbstractC22204c.m70817r())) {
                f58600a.bindSocket(ParcelFileDescriptor.fromFd(i11).getFileDescriptor());
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind cellular succ", "fd", Integer.valueOf(i11), "cellularNetwork", f58600a);
                return 0;
            }
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Cellular Fail", "cellular", f58600a, "isEnterBgLong", Boolean.valueOf(AbstractC22202a.m70734d()), "isBrandBlock", Boolean.valueOf(AbstractC22204c.m70817r()));
            return -1;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind cellular fail", "e", th2);
            return -1;
        }
    }

    /* renamed from: c */
    public static int m64090c(int i11) {
        if (f58601b == null || Build.VERSION.SDK_INT < 23 || i11 <= 0) {
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi Fail", "wifi", f58601b, "fd", Integer.valueOf(i11));
            return -1;
        }
        try {
            f58601b.bindSocket(ParcelFileDescriptor.fromFd(i11).getFileDescriptor());
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi succ", "fd", Integer.valueOf(i11), "cellularNetwork", f58600a);
            return 0;
        } catch (Throwable th2) {
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "bind Wifi fail", "e", th2);
            return -1;
        }
    }

    /* renamed from: d */
    public static boolean m64091d() {
        return !UtilTool.isHarmonyOS() || AbstractC22204c.m70827w(UtilTool.getHarmonyVersion());
    }

    /* renamed from: e */
    public static boolean m64092e() {
        try {
            return NetworkStatusHelper.m14283h().isMobile();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: f */
    public static boolean m64093f() {
        return f58603d == InterfaceStatus.ACTIVE_INTERFACE_MULTI;
    }

    /* renamed from: g */
    public static boolean m64094g() {
        return AbstractC22204c.m70756C() && m64091d();
    }

    /* renamed from: h */
    public static boolean m64095h() {
        try {
            return NetworkStatusHelper.m14283h().isWifi();
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: i */
    public static void m64096i(Context context) {
        if (f58602c == null) {
            f58602c = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(0).addCapability(12);
        f58602c.requestNetwork(builder.build(), new C19859a());
    }

    /* renamed from: j */
    public static void m64097j(Context context) {
        if (context == null) {
            return;
        }
        try {
            if (!m64094g()) {
                spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "registerNetwork fail", "isMultiNetworkEnable", Boolean.valueOf(AbstractC22204c.m70756C()), "brandWhite", Boolean.valueOf(m64091d()));
                return;
            }
            m64096i(context);
            m64098k(context);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "Network Listen register success", new Object[0]);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: k */
    public static void m64098k(Context context) {
        if (f58602c == null) {
            f58602c = (ConnectivityManager) context.getSystemService("connectivity");
        }
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        builder.addTransportType(1).addCapability(12);
        f58602c.requestNetwork(builder.build(), new C19860b());
    }

    /* renamed from: l */
    public static void m64099l(InterfaceC19861c interfaceC19861c) {
        try {
            f58604e.remove(interfaceC19861c);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "removeInterfaceStatusChangeListener", interfaceC19861c, interfaceC19861c.toString());
        } catch (Throwable unused) {
        }
    }

    /* renamed from: m */
    public static void m64100m(InterfaceStatus interfaceStatus, boolean z11) {
        int interfaceStatus2;
        int interfaceStatus3;
        int interfaceStatus4 = f58603d.getInterfaceStatus();
        InterfaceStatus interfaceStatus5 = InterfaceStatus.ACTIVE_INTERFACE_WIFI;
        if (interfaceStatus != interfaceStatus5) {
            InterfaceStatus interfaceStatus6 = InterfaceStatus.ACTIVE_INTERFACE_CELLULAR;
            if (interfaceStatus == interfaceStatus6) {
                if (z11) {
                    interfaceStatus3 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 |= interfaceStatus3;
                } else {
                    interfaceStatus2 = interfaceStatus6.getInterfaceStatus();
                    interfaceStatus4 &= ~interfaceStatus2;
                }
            }
        } else if (z11) {
            interfaceStatus3 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 |= interfaceStatus3;
        } else {
            interfaceStatus2 = interfaceStatus5.getInterfaceStatus();
            interfaceStatus4 &= ~interfaceStatus2;
        }
        if (f58603d.getInterfaceStatus() != interfaceStatus4) {
            f58603d.setInterfaceStatus(interfaceStatus4);
        }
        Iterator it = f58604e.iterator();
        while (it.hasNext()) {
            ((InterfaceC19861c) it.next()).mo64101a(interfaceStatus, z11);
            spduLog.Tloge("tnetsdk.NetWorkStatusUtil", "", "onNetworkStatusChanged", "updataType", interfaceStatus, "isAvaiable", Boolean.valueOf(z11));
        }
    }
}
