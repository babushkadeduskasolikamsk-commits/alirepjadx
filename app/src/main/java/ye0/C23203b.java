package ye0;

import android.content.Context;
import com.alibaba.aliexpress.gundam.ocean.netscene.C4080h;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p745xh.C22991a;
import p791yr.C23257b;
import ye0.C23205d;

/* renamed from: ye0.b */
/* loaded from: classes3.dex */
public final class C23203b {

    /* renamed from: a */
    public static final C23203b f69147a = new C23203b();

    /* renamed from: b */
    public static Map f69148b;

    /* renamed from: c */
    public static String f69149c;

    /* renamed from: a */
    public final C23205d m73527a(String str) {
        JSONObject jSONObjectM72853l;
        String string;
        String str2 = f69149c;
        if (str2 == null || (jSONObjectM72853l = C22991a.f68269m.m72853l(str2)) == null || (string = jSONObjectM72853l.getString(str)) == null) {
            return null;
        }
        return C23205d.f69151d.m73539a(string, '/');
    }

    /* renamed from: b */
    public final C23205d m73528b(String apiName, String apiVersion) {
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(apiVersion, "apiVersion");
        String strM73531e = m73531e(apiName, apiVersion);
        C23205d c23205dM73527a = m73527a(strM73531e);
        if (c23205dM73527a != null) {
            return c23205dM73527a;
        }
        Map map = f69148b;
        if (map != null) {
            return (C23205d) map.get(strM73531e);
        }
        return null;
    }

    /* renamed from: c */
    public final void m73529c(Context context) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        f69149c = "mtop_routing";
        m73530d(context);
        C23257b.m73621a(context);
        C4080h.m17142e().m17143d(new C23202a());
    }

    /* renamed from: d */
    public final boolean m73530d(Context context) throws Throwable {
        Map mapM73533g = m73533g(context);
        f69148b = mapM73533g;
        return mapM73533g != null;
    }

    /* renamed from: e */
    public final String m73531e(String str, String str2) {
        return str + "/" + str2;
    }

    /* renamed from: f */
    public final Map m73532f(Properties properties) {
        Set<Map.Entry> setEntrySet = properties.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntrySet) {
            Object key = entry.getKey();
            Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
            String str = (String) key;
            C23205d.a aVar = C23205d.f69151d;
            Object value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
            C23205d c23205dM73539a = aVar.m73539a((String) value, '/');
            Pair pairM57998to = c23205dM73539a != null ? TuplesKt.m57998to(str, c23205dM73539a) : null;
            if (pairM57998to != null) {
                arrayList.add(pairM57998to);
            }
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f A[PHI: r7
  0x005f: PHI (r7v8 ??) = (r7v7 ??), (r7v9 ??) binds: [B:28:0x005d, B:37:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ye0.b] */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.content.res.AssetManager, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map m73533g(android.content.Context r7) throws java.lang.Throwable {
        /*
            r6 = this;
            android.content.res.AssetManager r7 = r7.getAssets()
            java.lang.String r0 = "getAssets(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            r0 = 0
            java.lang.String r1 = "default_routing.properties"
            java.io.InputStream r7 = r7.open(r1)     // Catch: java.lang.Throwable -> L3f java.io.IOException -> L44 java.io.FileNotFoundException -> L48
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39 java.io.FileNotFoundException -> L3c
            java.nio.charset.Charset r2 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39 java.io.FileNotFoundException -> L3c
            r1.<init>(r7, r2)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L39 java.io.FileNotFoundException -> L3c
            java.util.Properties r2 = new java.util.Properties     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.io.FileNotFoundException -> L32
            r2.<init>()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.io.FileNotFoundException -> L32
            r2.load(r1)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.io.FileNotFoundException -> L32
            java.util.Map r0 = r6.m73532f(r2)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L30 java.io.FileNotFoundException -> L32
            r1.close()
            if (r7 == 0) goto L2d
            r7.close()
        L2d:
            return r0
        L2e:
            r0 = move-exception
            goto L63
        L30:
            r2 = move-exception
            goto L4c
        L32:
            goto L6e
        L34:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L63
        L39:
            r2 = move-exception
            r1 = r0
            goto L4c
        L3c:
            r1 = r0
            goto L6e
        L3f:
            r7 = move-exception
            r1 = r0
            r0 = r7
            r7 = r1
            goto L63
        L44:
            r2 = move-exception
            r7 = r0
            r1 = r7
            goto L4c
        L48:
            r7 = r0
            r1 = r7
            goto L6e
        L4c:
            java.lang.String r3 = "AERRoutingConfigurator"
            java.lang.String r2 = r2.getMessage()     // Catch: java.lang.Throwable -> L2e
            r4 = 0
            java.lang.Object[] r4 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L2e
            com.aliexpress.service.utils.AbstractC8190i.m30865c(r3, r2, r4)     // Catch: java.lang.Throwable -> L2e
            if (r1 == 0) goto L5d
            r1.close()
        L5d:
            if (r7 == 0) goto L76
        L5f:
            r7.close()
            goto L76
        L63:
            if (r1 == 0) goto L68
            r1.close()
        L68:
            if (r7 == 0) goto L6d
            r7.close()
        L6d:
            throw r0
        L6e:
            if (r1 == 0) goto L73
            r1.close()
        L73:
            if (r7 == 0) goto L76
            goto L5f
        L76:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ye0.C23203b.m73533g(android.content.Context):java.util.Map");
    }
}
