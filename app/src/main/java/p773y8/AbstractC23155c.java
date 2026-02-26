package p773y8;

import android.text.TextUtils;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.sync.C4242a;
import java.util.Map;
import org.android.agoo.message.MessageService;
import p182e9.C14190e;
import p262h9.C15069d;
import p326j9.AbstractC17461k;
import p808z8.C23363n;

/* renamed from: y8.c */
/* loaded from: classes4.dex */
public abstract class AbstractC23155c {
    /* renamed from: a */
    public static void m73325a(Map map) {
        boolean z11;
        AbstractC17461k.m57047d();
        if (map != null) {
            String str = (String) map.get(LogField.EVENTID.toString());
            if (!map.containsKey("_priority")) {
                if ("2201".equalsIgnoreCase(str)) {
                    map.put("_priority", MessageService.MSG_ACCS_READY_REPORT);
                }
                if ("2202".equalsIgnoreCase(str)) {
                    map.put("_priority", "6");
                }
            }
            String str2 = map.containsKey("_priority") ? (String) map.remove("_priority") : "3";
            String strM50185b = C14190e.m50184c().m50185b(str);
            if (!TextUtils.isEmpty(strM50185b)) {
                str2 = strM50185b;
            }
            if (map.containsKey("_sls")) {
                map.remove("_sls");
                z11 = true;
            } else {
                z11 = false;
            }
            int iM73957i = C23363n.m73954g().m73959k() ? C23363n.m73954g().m73957i(map) : 0;
            Log log = new Log(str2, null, str, map);
            if (iM73957i > 0) {
                AbstractC17461k.m57049f("", "topicId", Integer.valueOf(iM73957i));
                log.setTopicId(iM73957i);
                C4242a.m17866g().m17867e(log);
            }
            if (z11) {
                C15069d.m52635o().m52637g(log);
            } else {
                C15069d.m52635o().m52636f(log);
            }
        }
    }
}
