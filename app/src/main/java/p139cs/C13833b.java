package p139cs;

import android.text.TextUtils;
import com.alibaba.aliexpress.painter.util.AbstractC4102g;
import com.aliexpress.framework.pojo.DnsList;
import com.aliexpress.service.utils.AbstractC8190i;
import gs.C14953b;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import p639u7.InterfaceC22050a;

/* renamed from: cs.b */
/* loaded from: classes.dex */
public class C13833b implements InterfaceC22050a {
    @Override // p639u7.InterfaceC22050a
    /* renamed from: a */
    public List mo49063a(String str) throws UnknownHostException {
        List<DnsList.Dns> list;
        InetAddress inetAddressM17322a;
        C14953b c14953b = new C14953b();
        ArrayList arrayList = new ArrayList();
        try {
            DnsList dnsListRequest = c14953b.request();
            if (dnsListRequest != null && (list = dnsListRequest.ruleList) != null && list.size() > 0) {
                for (DnsList.Dns dns : dnsListRequest.ruleList) {
                    if (!TextUtils.isEmpty(dns.f24513ip) && !TextUtils.isEmpty(dns.pattern) && Pattern.matches("^ae01.alicdn.com$", str) && (inetAddressM17322a = AbstractC4102g.m17322a(str, dns.f24513ip)) != null) {
                        arrayList.add(inetAddressM17322a);
                    }
                }
            }
            AbstractC8190i.m30863a("NSHttpDns", dnsListRequest.toString(), new Object[0]);
            return arrayList;
        } catch (Exception e11) {
            throw new UnknownHostException(e11.getMessage());
        }
    }
}
