package cr;

import com.alibaba.aliexpress.gundam.ocean.C4061c;
import com.alibaba.aliexpress.gundam.ocean.GdmDnsDispatcher;
import com.aliexpress.framework.pojo.DnsList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cr.a */
/* loaded from: classes4.dex */
public abstract class AbstractC13831a {
    /* renamed from: a */
    public static void m49053a(List list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DnsList.Dns dns = (DnsList.Dns) it.next();
                if ("accs".equals(dns.netType)) {
                    GdmDnsDispatcher.m17037d().m17043g(dns.f24513ip);
                }
                arrayList.add(new C4061c(dns.f24513ip, dns.pattern, dns.priority, dns.netType));
            }
            GdmDnsDispatcher.m17037d().m17038a(arrayList);
        }
    }
}
