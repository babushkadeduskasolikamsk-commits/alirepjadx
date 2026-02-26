package com.alibaba.aliexpress.painter.cache.dns;

import android.content.SharedPreferences;
import android.os.NetworkOnMainThreadException;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.alibaba.aliexpress.painter.cache.dns.AddressCache;
import com.alibaba.aliexpress.painter.util.AbstractC4105j;
import com.alibaba.aliexpress.painter.util.ImageRateUtil;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.common.Constants;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p639u7.InterfaceC22050a;
import p670v7.C22424e;
import p670v7.InterfaceC22420a;

/* renamed from: com.alibaba.aliexpress.painter.cache.dns.a */
/* loaded from: classes.dex */
public class C4093a {

    /* renamed from: j */
    public static C4093a f13916j = new C4093a();

    /* renamed from: k */
    public static final Object f13917k = new Object();

    /* renamed from: f */
    public InterfaceC22050a f13923f;

    /* renamed from: a */
    public volatile boolean f13918a = false;

    /* renamed from: b */
    public volatile boolean f13919b = false;

    /* renamed from: c */
    public volatile boolean f13920c = false;

    /* renamed from: d */
    public AddressCache f13921d = new AddressCache(900000);

    /* renamed from: e */
    public ScheduledThreadPoolExecutor f13922e = null;

    /* renamed from: g */
    public final String f13924g = "DnsCacheManager";

    /* renamed from: h */
    public volatile boolean f13925h = false;

    /* renamed from: i */
    public volatile boolean f13926i = false;

    /* renamed from: com.alibaba.aliexpress.painter.cache.dns.a$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4093a.this.m17200g();
        }
    }

    /* renamed from: com.alibaba.aliexpress.painter.cache.dns.a$b */
    public class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() throws UnknownHostException {
            InterfaceC22420a interfaceC22420aM71584q;
            if (C4093a.m17195n().f13919b && C4093a.m17195n().f13918a) {
                InetAddress[] inetAddressArrM17203j = C4093a.m17195n().m17203j("ae01.alicdn.com");
                if (inetAddressArrM17203j == null || inetAddressArrM17203j.length <= 0 || C22424e.m71564s().m71584q() == null) {
                    return;
                }
                synchronized (C4093a.m17195n()) {
                    C4093a.m17195n().f13920c = true;
                }
                C4093a.m17195n().m17208p();
                return;
            }
            InetAddress[] inetAddressArrM17205l = C4093a.m17195n().m17205l("ae01.alicdn.com");
            if (inetAddressArrM17205l == null || inetAddressArrM17205l.length <= 0 || (interfaceC22420aM71584q = C22424e.m71564s().m71584q()) == null) {
                return;
            }
            synchronized (C4093a.m17195n()) {
                C4093a.m17195n().f13920c = false;
            }
            interfaceC22420aM71584q.mo29857b();
        }
    }

    /* renamed from: n */
    public static C4093a m17195n() {
        return f13916j;
    }

    /* renamed from: q */
    public static void m17196q(String str, boolean z11) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C22424e.m71564s().f66629c).edit();
        editorEdit.putBoolean(str, z11);
        editorEdit.apply();
    }

    /* renamed from: s */
    public static void m17197s(boolean z11) {
        if (m17195n().f13918a != z11) {
            m17196q("httpdnsIsAvailable", z11);
            synchronized (m17195n()) {
                m17195n().f13918a = z11;
            }
            m17198t(m17195n().f13919b, true);
        }
    }

    /* renamed from: t */
    public static void m17198t(boolean z11, boolean z12) {
        if (m17195n().f13919b != z11 || z12) {
            m17196q("preferHttpdns", z11);
            synchronized (m17195n()) {
                m17195n().f13919b = z11;
            }
            m17195n().m17202i().schedule(new b(), 0L, TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: f */
    public void m17199f() {
        this.f13921d.m17187a();
        AbstractC8190i.m30863a("DnsCacheManager", "clear", new Object[0]);
    }

    /* renamed from: g */
    public void m17200g() {
        InterfaceC22420a interfaceC22420aM71584q = C22424e.m71564s().m71584q();
        if (interfaceC22420aM71584q != null) {
            interfaceC22420aM71584q.mo29857b();
        }
    }

    /* renamed from: h */
    public InetAddress[] m17201h(String str) throws UnknownHostException {
        if (AbstractC4105j.m17327a()) {
            throw new NetworkOnMainThreadException();
        }
        if (!"ae01.alicdn.com".equals(str)) {
            return m17205l(str);
        }
        if (this.f13920c && this.f13918a) {
            InetAddress[] inetAddressArrM17188b = this.f13921d.m17188b(str, AddressCache.From.httpdns);
            if (inetAddressArrM17188b != null && inetAddressArrM17188b.length != 0) {
                AbstractC8190i.m30863a("DnsCacheManager", "dns use httpdns result", new Object[0]);
                return inetAddressArrM17188b;
            }
            synchronized (this) {
                this.f13920c = false;
            }
            m17198t(true, true);
        }
        InetAddress[] inetAddressArrM17205l = m17205l(str);
        if ((inetAddressArrM17205l == null || inetAddressArrM17205l.length == 0) && this.f13918a) {
            AbstractC8190i.m30863a("DnsCacheManager", "dns use httpdns, lookup is  wrong!!", new Object[0]);
            inetAddressArrM17205l = m17203j(str);
            synchronized (this) {
                this.f13919b = true;
                this.f13920c = true;
            }
        }
        AbstractC8190i.m30863a("DnsCacheManager", "dns use lookup result", new Object[0]);
        return inetAddressArrM17205l;
    }

    /* renamed from: i */
    public final ScheduledThreadPoolExecutor m17202i() {
        if (this.f13922e == null) {
            synchronized (C4093a.class) {
                try {
                    if (this.f13922e == null) {
                        this.f13922e = new ScheduledThreadPoolExecutor(2);
                    }
                } finally {
                }
            }
        }
        return this.f13922e;
    }

    /* renamed from: j */
    public final InetAddress[] m17203j(String str) {
        if (!"ae01.alicdn.com".equals(str)) {
            return null;
        }
        InetAddress[] inetAddressArrM17188b = this.f13921d.m17188b(str, AddressCache.From.httpdns);
        if (inetAddressArrM17188b != null && inetAddressArrM17188b.length > 0) {
            return inetAddressArrM17188b;
        }
        InetAddress[] inetAddressArrM17204k = m17204k(str);
        if (inetAddressArrM17204k == null || inetAddressArrM17204k.length <= 0) {
            return null;
        }
        return inetAddressArrM17204k;
    }

    /* renamed from: k */
    public final InetAddress[] m17204k(String str) {
        if ("ae01.alicdn.com".equals(str) && this.f13918a) {
            AbstractC8190i.m30863a("DnsCacheManager", "getInetAddressFromHttpDnsRemote host:" + str, new Object[0]);
            try {
                List listMo49063a = this.f13923f.mo49063a(str);
                if (listMo49063a == null || listMo49063a.size() <= 0 || listMo49063a.size() <= 0 || listMo49063a.size() <= 0) {
                    return null;
                }
                InetAddress[] inetAddressArr = (InetAddress[]) listMo49063a.toArray(new InetAddress[listMo49063a.size()]);
                AddressCache addressCache = this.f13921d;
                AddressCache.From from = AddressCache.From.httpdns;
                addressCache.m17189c(str, from, inetAddressArr);
                m17211v(str, inetAddressArr, from);
                return inetAddressArr;
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: l */
    public final InetAddress[] m17205l(String str) throws UnknownHostException {
        InetAddress[] inetAddressArrM17188b = this.f13921d.m17188b(str, AddressCache.From.lookup);
        if (inetAddressArrM17188b != null && inetAddressArrM17188b.length > 0) {
            return inetAddressArrM17188b;
        }
        InetAddress[] inetAddressArrM17206m = m17206m(str);
        if (inetAddressArrM17206m == null || inetAddressArrM17206m.length <= 0) {
            return null;
        }
        return inetAddressArrM17206m;
    }

    /* renamed from: m */
    public final InetAddress[] m17206m(String str) throws UnknownHostException {
        InetAddress[] allByName;
        AbstractC8190i.m30863a("DnsCacheManager", "getInetAddressFromLookupRemote host:" + str, new Object[0]);
        try {
            allByName = InetAddress.getAllByName(str);
            if (allByName != null) {
                try {
                    if (allByName.length > 0) {
                        AddressCache addressCache = this.f13921d;
                        AddressCache.From from = AddressCache.From.lookup;
                        addressCache.m17189c(str, from, allByName);
                        m17211v(str, allByName, from);
                        return allByName;
                    }
                } catch (UnknownHostException e11) {
                    e = e11;
                    e.printStackTrace();
                    return allByName;
                }
            }
            return allByName;
        } catch (UnknownHostException e12) {
            e = e12;
            allByName = null;
        }
    }

    /* renamed from: o */
    public boolean m17207o() {
        return this.f13920c;
    }

    /* renamed from: p */
    public void m17208p() {
        if (AbstractC4105j.m17327a()) {
            m17195n().m17202i().schedule(new a(), 0L, TimeUnit.MILLISECONDS);
        } else {
            m17200g();
        }
    }

    /* renamed from: r */
    public void m17209r(InterfaceC22050a interfaceC22050a) {
        this.f13923f = interfaceC22050a;
    }

    /* renamed from: u */
    public void m17210u() {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f13922e;
        if (scheduledThreadPoolExecutor == null || scheduledThreadPoolExecutor.isShutdown()) {
            return;
        }
        this.f13922e.shutdown();
        this.f13922e = null;
        synchronized (f13917k) {
            this.f13926i = false;
        }
    }

    /* renamed from: v */
    public void m17211v(String str, InetAddress[] inetAddressArr, AddressCache.From from) {
        if (TextUtils.isEmpty(str) || !"ae01.alicdn.com".equals(str) || inetAddressArr == null || inetAddressArr.length <= 0 || !ImageRateUtil.m17274a(ImageRateUtil.Rate.RATE_100)) {
            return;
        }
        HashMap map = new HashMap();
        map.put(Constants.KEY_HOST, str);
        map.put("from", from == AddressCache.From.httpdns ? "httpdns" : "lookup");
        String str2 = "";
        for (int i11 = 0; i11 < inetAddressArr.length; i11++) {
            InetAddress inetAddress = inetAddressArr[i11];
            if (inetAddress != null) {
                String hostAddress = inetAddress.getHostAddress();
                if (!TextUtils.isEmpty(hostAddress)) {
                    str2 = i11 == 0 ? str2 + hostAddress : str2 + "," + hostAddress;
                }
            }
        }
    }
}
