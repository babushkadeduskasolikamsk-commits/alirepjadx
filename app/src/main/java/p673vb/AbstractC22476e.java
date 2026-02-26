package p673vb;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import java.util.Map;
import okhttp3.C19728r;
import okhttp3.C19770y;

/* renamed from: vb.e */
/* loaded from: classes4.dex */
public abstract class AbstractC22476e {
    /* renamed from: a */
    public static C19770y m71753a(String str, Map map) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(WVUtils.URL_DATA_CHAR);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                sb2.append((String) entry.getKey());
                sb2.append("=");
                sb2.append((String) entry.getValue());
                sb2.append("&");
            }
        }
        return new C19770y.a().m63678l(sb2.substring(0, sb2.length() - 1)).m63670d().m63668b();
    }

    /* renamed from: b */
    public static C19770y m71754b(String str, Map map) {
        C19728r.a aVar = new C19728r.a();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                aVar.m63258a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return new C19770y.a().m63678l(str).m63674h(aVar.m63260c()).m63668b();
    }
}
