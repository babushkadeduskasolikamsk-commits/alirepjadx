package p601s5;

import android.text.TextUtils;
import anet.channel.AbstractC3018e;
import anet.channel.statist.NetTypeStat;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.ALog;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.UnknownHostException;
import java.security.InvalidParameterException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import p009a5.AbstractC0115a;
import p315j$.util.concurrent.ConcurrentHashMap;
import p544r5.AbstractC20664b;

/* renamed from: s5.h */
/* loaded from: classes.dex */
public abstract class AbstractC21435h {

    /* renamed from: b */
    public static volatile String f63465b;

    /* renamed from: c */
    public static C21436i f63466c;

    /* renamed from: a */
    public static final byte[][] f63464a = {new byte[]{-64, 0, 0, -86}, new byte[]{-64, 0, 0, -85}};

    /* renamed from: d */
    public static ConcurrentHashMap f63467d = new ConcurrentHashMap();

    /* renamed from: e */
    public static ConcurrentHashMap f63468e = new ConcurrentHashMap();

    /* renamed from: s5.h$a */
    public static class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f63469a;

        /* renamed from: b */
        public final /* synthetic */ NetTypeStat f63470b;

        /* renamed from: s5.h$a$a, reason: collision with other inner class name */
        public class RunnableC23828a implements Runnable {
            public RunnableC23828a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C21436i c21436iM68837g;
                try {
                    if (a.this.f63469a.equals(AbstractC21435h.m68839i(NetworkStatusHelper.m14283h()))) {
                        ALog.m14359e("awcn.Inet64Util", "startIpStackDetect double check", null, new Object[0]);
                        int iM68836f = AbstractC21435h.m68836f();
                        a aVar = a.this;
                        if (aVar.f63470b.ipStackType != iM68836f) {
                            AbstractC21435h.f63468e.put(aVar.f63469a, Integer.valueOf(iM68836f));
                            NetTypeStat netTypeStat = a.this.f63470b;
                            netTypeStat.lastIpStackType = netTypeStat.ipStackType;
                            netTypeStat.ipStackType = iM68836f;
                        }
                        if ((iM68836f == 2 || iM68836f == 3) && (c21436iM68837g = AbstractC21435h.m68837g()) != null) {
                            AbstractC21435h.f63467d.put(a.this.f63469a, c21436iM68837g);
                            a.this.f63470b.nat64Prefix = c21436iM68837g.toString();
                        }
                        if (AbstractC3018e.m14186j()) {
                            AbstractC0115a.m388b().mo392c(a.this.f63470b);
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        public a(String str, NetTypeStat netTypeStat) {
            this.f63469a = str;
            this.f63470b = netTypeStat;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC20664b.m66110f(new RunnableC23828a(), AbstractC20664b.c.f60847c);
        }
    }

    static {
        f63465b = null;
        f63466c = null;
        try {
            f63466c = new C21436i((Inet6Address) InetAddress.getAllByName("64:ff9b::")[0], 96);
            f63465b = m68839i(NetworkStatusHelper.m14283h());
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static String m68834d(Inet4Address inet4Address) throws Exception {
        if (inet4Address == null) {
            throw new InvalidParameterException("address in null");
        }
        C21436i c21436iM68841k = m68841k();
        if (c21436iM68841k == null) {
            throw new Exception("cannot get nat64 prefix");
        }
        byte[] address = inet4Address.getAddress();
        byte[] address2 = c21436iM68841k.f63473b.getAddress();
        int i11 = c21436iM68841k.f63472a / 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int i14 = i12 + i11;
            if (i14 > 15 || i13 >= 4) {
                break;
            }
            if (i14 != 8) {
                address2[i14] = (byte) (address[i13] | address2[i14]);
                i13++;
            }
            i12++;
        }
        return InetAddress.getByAddress(address2).getHostAddress();
    }

    /* renamed from: e */
    public static String m68835e(String str) {
        return m68834d((Inet4Address) InetAddress.getByName(str));
    }

    /* renamed from: f */
    public static int m68836f() {
        int iM68840j;
        try {
            iM68840j = m68840j();
        } catch (Exception unused) {
            iM68840j = 0;
        }
        ALog.m14359e("awcn.Inet64Util", "startIpStackDetect", null, "ip stack", Integer.valueOf(iM68840j));
        return iM68840j;
    }

    /* renamed from: g */
    public static C21436i m68837g() throws UnknownHostException {
        InetAddress byName;
        byte b11;
        try {
            byName = InetAddress.getByName("ipv4only.arpa");
        } catch (Exception unused) {
            byName = null;
        }
        if (byName instanceof Inet6Address) {
            ALog.m14360f("awcn.Inet64Util", "Resolved AAAA: " + byName.toString(), null, new Object[0]);
            byte[] address = byName.getAddress();
            if (address.length != 16) {
                return null;
            }
            for (int i11 = 12; i11 >= 0; i11--) {
                byte b12 = address[i11];
                byte[][] bArr = f63464a;
                byte[] bArr2 = bArr[0];
                if ((b12 & bArr2[0]) != 0 && address[i11 + 1] == 0 && address[i11 + 2] == 0 && ((b11 = address[i11 + 3]) == bArr2[3] || b11 == bArr[1][3])) {
                    address[i11 + 3] = 0;
                    address[i11 + 2] = 0;
                    address[i11 + 1] = 0;
                    address[i11] = 0;
                    return new C21436i(Inet6Address.getByAddress("ipv4only.arpa", address, 0), i11 * 8);
                }
            }
        } else if (byName instanceof Inet4Address) {
            ALog.m14360f("awcn.Inet64Util", "Resolved A: " + byName.toString(), null, new Object[0]);
        }
        return null;
    }

    /* renamed from: h */
    public static boolean m68838h(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* renamed from: i */
    public static String m68839i(NetworkStatusHelper.NetworkStatus networkStatus) {
        if (networkStatus.isWifi()) {
            String strM14285j = NetworkStatusHelper.m14285j();
            if (TextUtils.isEmpty(strM14285j)) {
                strM14285j = "";
            }
            return "WIFI$" + strM14285j;
        }
        if (!networkStatus.isMobile()) {
            return "UnknownNetwork";
        }
        return networkStatus.getType() + "$" + NetworkStatusHelper.m14277b();
    }

    /* renamed from: j */
    public static int m68840j() {
        String str;
        int iIntValue;
        TreeMap treeMap = new TreeMap();
        Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
        while (true) {
            str = null;
            iIntValue = 0;
            if (!it.hasNext()) {
                break;
            }
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                String displayName = networkInterface.getDisplayName();
                ALog.m14360f("awcn.Inet64Util", "find NetworkInterface:" + displayName, null, new Object[0]);
                Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    InetAddress address = it2.next().getAddress();
                    if (address instanceof Inet6Address) {
                        Inet6Address inet6Address = (Inet6Address) address;
                        if (!m68838h(inet6Address)) {
                            ALog.m14359e("awcn.Inet64Util", "Found IPv6 address:" + inet6Address.toString(), null, new Object[0]);
                            i11 |= 2;
                        }
                    } else if (address instanceof Inet4Address) {
                        Inet4Address inet4Address = (Inet4Address) address;
                        if (!m68838h(inet4Address) && !inet4Address.getHostAddress().startsWith("192.168.43.")) {
                            ALog.m14359e("awcn.Inet64Util", "Found IPv4 address:" + inet4Address.toString(), null, new Object[0]);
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
        if (NetworkStatusHelper.m14283h().isWifi()) {
            str = "wlan";
        } else if (NetworkStatusHelper.m14283h().isMobile()) {
            str = "rmnet";
        }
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
        return (iIntValue == 2 && treeMap.containsKey("v4-wlan0")) ? ((Integer) treeMap.remove("v4-wlan0")).intValue() | iIntValue : iIntValue;
    }

    /* renamed from: k */
    public static C21436i m68841k() {
        C21436i c21436i = (C21436i) f63467d.get(f63465b);
        return c21436i == null ? f63466c : c21436i;
    }

    /* renamed from: l */
    public static int m68842l() {
        Integer num = (Integer) f63468e.get(f63465b);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: m */
    public static boolean m68843m() {
        Integer num = (Integer) f63468e.get(f63465b);
        return num != null && num.intValue() == 1;
    }

    /* renamed from: n */
    public static boolean m68844n() {
        return false;
    }

    /* renamed from: o */
    public static void m68845o() {
        f63465b = m68839i(NetworkStatusHelper.m14283h());
        if (f63468e.putIfAbsent(f63465b, 0) != null) {
            return;
        }
        int iM68836f = m68836f();
        f63468e.put(f63465b, Integer.valueOf(iM68836f));
        NetTypeStat netTypeStat = new NetTypeStat();
        netTypeStat.ipStackType = iM68836f;
        String str = f63465b;
        if (iM68836f == 2 || iM68836f == 3) {
            AbstractC20664b.m66112h(new a(str, netTypeStat), 1500L, TimeUnit.MILLISECONDS);
        } else if (AbstractC3018e.m14186j()) {
            AbstractC0115a.m388b().mo392c(netTypeStat);
        }
    }
}
