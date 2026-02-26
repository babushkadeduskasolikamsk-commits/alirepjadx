package n00;

import java.util.HashMap;

/* renamed from: n00.n */
/* loaded from: classes5.dex */
public abstract class AbstractC19280n {
    /* renamed from: a */
    public static void m61931a(StringBuilder sb2, HashMap map) {
        sb2.append("{");
        boolean z11 = true;
        for (String str : map.keySet()) {
            if (!z11) {
                sb2.append(",");
            }
            String str2 = (String) map.get(str);
            sb2.append("\"");
            sb2.append(str);
            sb2.append("\":");
            if (str2 == null) {
                sb2.append("null");
            } else {
                sb2.append("\"");
                sb2.append(str2);
                sb2.append("\"");
            }
            z11 = false;
        }
        sb2.append("}");
    }
}
