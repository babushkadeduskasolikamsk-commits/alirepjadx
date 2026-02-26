package p139cs;

import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.alibaba.aliexpress.painter.util.AbstractC4101f;
import com.alibaba.aliexpress.painter.util.C4099d;
import com.aliexpress.common.util.AbstractC7865g;
import com.aliexpress.framework.pojo.ABTestConfig;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.utils.AbstractC8190i;
import cr.AbstractC13831a;
import gr.C14950a;
import gr.InterfaceC14951b;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p035b7.AbstractC3313d;
import p164dr.C14075a;
import p225fs.InterfaceC14537a;
import p277hs.C15199c;
import p426n7.AbstractC19397a;
import p548r9.C20695d;
import p670v7.C22424e;
import pr.AbstractC20282b;

/* renamed from: cs.a */
/* loaded from: classes.dex */
public class C13832a implements InterfaceC14951b {

    /* renamed from: a */
    public static boolean f41133a;

    /* renamed from: b */
    public static final Object f41134b = new Object();

    /* renamed from: c */
    public static C13832a f41135c;

    /* renamed from: cs.a$a */
    public class a implements InterfaceC14537a {
        @Override // p225fs.InterfaceC14537a
        /* renamed from: a */
        public void mo49062a(ABTestConfig aBTestConfig) {
            C13832a.m49056c(aBTestConfig);
        }
    }

    /* renamed from: cs.a$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ABTestConfig f41136a;

        public b(ABTestConfig aBTestConfig) {
            this.f41136a = aBTestConfig;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                AbstractC7865g.m29450d(this.f41136a.getValue("trRule", (String) null));
            } catch (Throwable th2) {
                AbstractC8190i.m30866d("", th2, new Object[0]);
            }
        }
    }

    public C13832a() {
        C14950a.m52328a().m52329b(this);
    }

    /* renamed from: b */
    public static C13832a m49055b() {
        if (f41135c == null) {
            synchronized (C13832a.class) {
                try {
                    if (f41135c == null) {
                        f41135c = new C13832a();
                    }
                } finally {
                }
            }
        }
        return f41135c;
    }

    /* renamed from: c */
    public static void m49056c(ABTestConfig aBTestConfig) {
        ABTestConfig aBTestConfigM49736a = C14075a.m49735b().m49736a();
        if (aBTestConfigM49736a == null) {
            return;
        }
        try {
            AbstractC3313d.m14994b().m15768j(aBTestConfigM49736a.getValue("DirectIp", true));
            AbstractC4101f.m17320l(aBTestConfigM49736a.getValue("WebpDecodeBySys", true));
            C4099d.m17295j(aBTestConfigM49736a.getValue("ImageUrlStrategyEnable", false));
            C22424e.m71564s().m71575K(aBTestConfigM49736a.getValue("skipImageStrategy", false));
            C4093a.m17197s(aBTestConfigM49736a.getValue("httpdnsIsAvailable", true));
            C4093a.m17198t(aBTestConfigM49736a.getValue("preferHttpdns", false), false);
            C22424e.m71564s().m71574J(aBTestConfigM49736a.getValue("preload", false));
            C22424e.m71564s().m71570F(aBTestConfigM49736a.getValue("domainSharing", false));
            C22424e.m71564s().m71569E(aBTestConfigM49736a.getValue("autoRelease", false));
            C22424e.m71564s().m71572H(aBTestConfigM49736a.getValue("ImagePauseLoadNoConnection", true));
            C22424e.m71564s().m71571G(aBTestConfigM49736a.getValue("ImageMemoryMode", 0));
            C4099d.m17294i(aBTestConfigM49736a.getValue("ImagePngWebpSupport", true));
            AbstractC20282b.m64892a(aBTestConfigM49736a.getValue("whiteUrlList", ""));
            AbstractC7865g.m29450d(aBTestConfigM49736a.getValue("trRule", (String) null));
            m49061h(aBTestConfigM49736a.getValue("rippeUpdateMap", "{}"));
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("", th2, new Object[0]);
        }
    }

    /* renamed from: d */
    public static void m49057d() {
        ABTestConfig aBTestConfigM49736a = C14075a.m49735b().m49736a();
        if (aBTestConfigM49736a == null) {
            return;
        }
        try {
            AbstractC3313d.m14994b().m15768j(aBTestConfigM49736a.getValue("DirectIp", true));
            AbstractC4101f.m17320l(aBTestConfigM49736a.getValue("WebpDecodeBySys", true));
            C4099d.m17295j(aBTestConfigM49736a.getValue("ImageUrlStrategyEnable", false));
            C22424e.m71564s().m71575K(aBTestConfigM49736a.getValue("skipImageStrategy", false));
            C4093a.m17197s(aBTestConfigM49736a.getValue("httpdnsIsAvailable", true));
            C4093a.m17198t(aBTestConfigM49736a.getValue("preferHttpdns", false), false);
            C22424e.m71564s().m71574J(aBTestConfigM49736a.getValue("preload", false));
            C22424e.m71564s().m71570F(aBTestConfigM49736a.getValue("domainSharing", false));
            C22424e.m71564s().m71569E(aBTestConfigM49736a.getValue("autoRelease", false));
            C22424e.m71564s().m71572H(aBTestConfigM49736a.getValue("ImagePauseLoadNoConnection", true));
            C22424e.m71564s().m71571G(aBTestConfigM49736a.getValue("ImageMemoryMode", 0));
            C4099d.m17294i(aBTestConfigM49736a.getValue("ImagePngWebpSupport", true));
            m49058e(new b(aBTestConfigM49736a));
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("", th2, new Object[0]);
        }
    }

    /* renamed from: e */
    public static void m49058e(Runnable runnable) {
        try {
            Thread thread = new Thread(runnable);
            thread.setName("thread_config");
            thread.start();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: f */
    public static void m49059f() {
        if (f41133a) {
            return;
        }
        synchronized (f41134b) {
            try {
                if (!f41133a) {
                    m49060g();
                    m49055b();
                    f41133a = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public static void m49060g() {
        List<DnsList.Dns> list;
        try {
            C15199c.m53017o().m53024q(new a());
            AbstractC8190i.m30868f("Network.AppConfigManager", " dnslookup from cache:" + C14075a.m49735b().m49737c(), new Object[0]);
            DnsList dnsListM49738d = C14075a.m49735b().m49738d();
            if (dnsListM49738d != null && (list = dnsListM49738d.ruleList) != null && list.size() > 0) {
                AbstractC13831a.m49053a(dnsListM49738d.ruleList);
            }
            m49057d();
        } catch (Exception unused) {
        }
    }

    /* renamed from: h */
    public static void m49061h(String str) {
        Map map = (Map) AbstractC19397a.m62158b(str, HashMap.class);
        if (map == null || map.keySet().isEmpty()) {
            return;
        }
        for (String str2 : map.keySet()) {
            C20695d.m66199l(str2, (String) map.get(str2));
        }
    }
}
