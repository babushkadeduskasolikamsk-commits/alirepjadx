package mtopsdk.xstate.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.text.TextUtils;
import dc0.AbstractC14009a;
import fc0.AbstractC14467a;
import java.util.Locale;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.xstate.NetworkClassEnum;

/* loaded from: classes6.dex */
public class NetworkStateReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public static ConnectivityManager f56292a = null;

    /* renamed from: b */
    public static WifiManager f56293b = null;

    /* renamed from: c */
    public static volatile String f56294c = "";

    /* renamed from: d */
    public static volatile String f56295d = "";

    /* renamed from: e */
    public static volatile String f56296e = "unknown";

    /* renamed from: mtopsdk.xstate.network.NetworkStateReceiver$a */
    public class RunnableC19236a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f56297a;

        public RunnableC19236a(Context context) {
            this.f56297a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NetworkStateReceiver.this.m61717c(this.f56297a);
            } catch (Throwable th2) {
                TBSdkLog.m61549g("mtopsdk.NetworkStateReceiver", "[onReceive] updateNetworkStatus error", th2);
            }
        }
    }

    /* renamed from: a */
    public static String m61715a(int i11) {
        switch (i11) {
            case 0:
                return "MOBILE";
            case 1:
                return "WIFI";
            case 2:
                return "MOBILE_MMS";
            case 3:
                return "MOBILE_SUPL";
            case 4:
                return "MOBILE_DUN";
            case 5:
                return "MOBILE_HIPRI";
            case 6:
                return "WIMAX";
            case 7:
                return "BLUETOOTH";
            case 8:
                return "DUMMY";
            case 9:
                return "ETHERNET";
            case 10:
                return "MOBILE_FOTA";
            case 11:
                return "MOBILE_IMS";
            case 12:
                return "MOBILE_CBS";
            case 13:
                return "WIFI_P2P";
            case 14:
                return "MOBILE_IA";
            case 15:
                return "MOBILE_EMERGENCY";
            case 16:
                return "PROXY";
            case 17:
                return "VPN";
            default:
                return Integer.toString(i11);
        }
    }

    /* renamed from: b */
    public final String m61716b(String str) {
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

    /* renamed from: c */
    public void m61717c(Context context) {
        NetworkInfo activeNetworkInfo;
        if (context == null) {
            return;
        }
        WifiInfo connectionInfo = null;
        try {
            if (f56292a == null) {
                f56292a = (ConnectivityManager) context.getSystemService("connectivity");
            }
            activeNetworkInfo = f56292a.getActiveNetworkInfo();
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.NetworkStateReceiver", "getNetworkInfo error.", th2);
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]no network");
            }
            NetworkClassEnum networkClassEnum = NetworkClassEnum.NET_NO;
            AbstractC14009a.m49583i("nq", networkClassEnum.getNetClass());
            AbstractC14009a.m49583i("netType", networkClassEnum.getNetClass());
            return;
        }
        int type = activeNetworkInfo.getType();
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus] NetworkInfo isConnected=" + activeNetworkInfo.isConnected() + ", isAvailable=" + activeNetworkInfo.isAvailable() + ", type=" + m61715a(type));
        }
        if (type == 0) {
            int subtype = activeNetworkInfo.getSubtype();
            NetworkClassEnum networkClassEnumM50931a = AbstractC14467a.m50931a(subtype);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m61544b("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]Mobile network," + networkClassEnumM50931a.getNetClass());
            }
            f56296e = m61716b(activeNetworkInfo.getExtraInfo());
            AbstractC14009a.m49583i("nq", networkClassEnumM50931a.getNetClass());
            AbstractC14009a.m49583i("netType", AbstractC14467a.m50932b(subtype));
            return;
        }
        if (type != 1) {
            if (type != 9) {
                String strM61715a = m61715a(type);
                AbstractC14009a.m49583i("nq", strM61715a);
                AbstractC14009a.m49583i("netType", strM61715a);
                return;
            } else {
                NetworkClassEnum networkClassEnum2 = NetworkClassEnum.NET_ETHERNET;
                AbstractC14009a.m49583i("nq", networkClassEnum2.getNetClass());
                AbstractC14009a.m49583i("netType", networkClassEnum2.getNetClass());
                return;
            }
        }
        try {
            if (f56293b == null) {
                f56293b = (WifiManager) context.getSystemService("wifi");
            }
            connectionInfo = f56293b.getConnectionInfo();
        } catch (Throwable th3) {
            TBSdkLog.m61549g("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]getWifiInfo error.", th3);
        }
        if (connectionInfo != null) {
            f56295d = connectionInfo.getBSSID();
            f56294c = connectionInfo.getSSID();
        }
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.NetworkStateReceiver", "[updateNetworkStatus]WIFI network.ssid= " + f56294c + ", bssid=" + f56295d);
        }
        NetworkClassEnum networkClassEnum3 = NetworkClassEnum.NET_WIFI;
        AbstractC14009a.m49583i("nq", networkClassEnum3.getNetClass());
        AbstractC14009a.m49583i("netType", networkClassEnum3.getNetClass());
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m61550h("mtopsdk.NetworkStateReceiver", "[onReceive] networkStateReceiver onReceive");
        }
        AbstractC19230d.m61686e(new RunnableC19236a(context));
    }
}
