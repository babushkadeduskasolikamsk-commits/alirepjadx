package p151d9;

import android.content.Context;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import p212f9.AbstractC14458c;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: d9.b */
/* loaded from: classes4.dex */
public abstract class AbstractC13987b {

    /* renamed from: a */
    public static int f41486a = -1;

    /* renamed from: a */
    public static synchronized int m49526a() {
        int i11 = f41486a;
        if (i11 >= 0) {
            return i11;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        f41486a = 0;
        try {
            f41486a = m49528c();
        } catch (Exception unused) {
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        AbstractC13988c.m49532d(f41486a);
        AbstractC13988c.m49529a(jCurrentTimeMillis2);
        AbstractC17461k.m57056m("Inet64Util", "detectIpStack status", Integer.valueOf(f41486a));
        return f41486a;
    }

    /* renamed from: b */
    public static boolean m49527b(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* renamed from: c */
    public static int m49528c() {
        int iIntValue;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                AbstractC17461k.m57049f("Inet64Util", "find NetworkInterface", displayName);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!m49527b(inet6Address)) {
                            AbstractC17461k.m57056m("Inet64Util", "Found IPv6 address", inet6Address.toString());
                            i11 |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!m49527b(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            AbstractC17461k.m57049f("Inet64Util", "Found IPv4 address", inet4Address.toString());
                            i11 |= 1;
                        }
                    }
                }
                if (i11 != 0) {
                    treeMap.put(displayName.toLowerCase(), Integer.valueOf(i11));
                }
            }
        }
        if (treeMap.isEmpty()) {
            return 0;
        }
        if (treeMap.size() == 1) {
            return ((Integer) treeMap.firstEntry().getValue()).intValue();
        }
        Context contextM73373k = C23156d.m73331o().m73373k();
        String str = AbstractC14458c.m50916p(contextM73373k) ? "wlan" : AbstractC14458c.m50915o(contextM73373k) ? "rmnet" : null;
        if (str != null) {
            Iterator it3 = treeMap.entrySet().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it3.next();
                if (((String) entry.getKey()).startsWith(str)) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    break;
                }
            }
        }
        if (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) {
            return 3;
        }
        return iIntValue;
    }
}
