package p808z8;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p326j9.AbstractC17472v;

/* renamed from: z8.i */
/* loaded from: classes4.dex */
public abstract class AbstractC23358i {
    /* renamed from: a */
    public static final Map m73936a(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                String string = jSONObject.getString(next);
                if (next != null && string != null) {
                    map.put(next, string);
                }
            }
            return map;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    /* renamed from: b */
    public static final C23359j m73937b(String str, Map map, long j11) {
        C23359j c23359j = new C23359j();
        c23359j.m73944h(AbstractC17472v.m57100h(map));
        c23359j.m73946l(str);
        c23359j.m73945j(j11);
        return c23359j;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x000c A[SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List m73938c(org.json.JSONObject r8) throws org.json.JSONException {
        /*
            r0 = 0
            if (r8 == 0) goto L82
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            java.util.Iterator r2 = r8.keys()
        Lc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L81
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "B02N"
            boolean r4 = r3.startsWith(r4)
            if (r4 == 0) goto Lc
            org.json.JSONObject r4 = r8.getJSONObject(r3)     // Catch: org.json.JSONException -> L25
            goto L2a
        L25:
            r4 = move-exception
            r4.printStackTrace()
            r4 = r0
        L2a:
            int r5 = r3.length()
            r6 = 5
            if (r5 <= r6) goto L35
            java.lang.String r3 = r3.substring(r6)
        L35:
            if (r4 == 0) goto Lc
            java.lang.String r5 = "content"
            java.lang.String r6 = r4.optString(r5)
            if (r6 == 0) goto L56
            java.lang.String r7 = "gc_304"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L56
            z8.j r4 = new z8.j
            r4.<init>()
            r4.m73946l(r3)
            r4.m73943f()
            r1.add(r4)
            goto Lc
        L56:
            org.json.JSONObject r5 = r4.getJSONObject(r5)     // Catch: org.json.JSONException -> L5b
            goto L60
        L5b:
            r5 = move-exception
            r5.printStackTrace()
            r5 = r0
        L60:
            java.lang.String r6 = "t"
            boolean r7 = r4.has(r6)
            if (r7 == 0) goto L71
            long r6 = r4.getLong(r6)     // Catch: org.json.JSONException -> L6d
            goto L73
        L6d:
            r4 = move-exception
            r4.printStackTrace()
        L71:
            r6 = 0
        L73:
            if (r5 == 0) goto Lc
            java.util.Map r4 = m73936a(r5)
            z8.j r3 = m73937b(r3, r4, r6)
            r1.add(r3)
            goto Lc
        L81:
            return r1
        L82:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p808z8.AbstractC23358i.m73938c(org.json.JSONObject):java.util.List");
    }
}
