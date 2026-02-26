package p497pq;

import android.net.Uri;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.orange.OConstant;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import p745xh.C22991a;

/* renamed from: pq.n */
/* loaded from: classes4.dex */
public final class C20277n {

    /* renamed from: a */
    public static final C20277n f59646a = new C20277n();

    /* renamed from: b */
    public static final Map f59647b = MapsKt.mapOf(TuplesKt.m57998to("aliclick.shop", 0), TuplesKt.m57998to("sl.aliexpress.ru", 1), TuplesKt.m57998to("ali.click", 1), TuplesKt.m57998to("s.click.aliexpress.com", 2), TuplesKt.m57998to("abuy.me", 2), TuplesKt.m57998to("alijump.ru", 2), TuplesKt.m57998to("aliexprus.ru", 2));

    /* renamed from: c */
    public static final Map f59648c = MapsKt.mapOf(TuplesKt.m57998to("aliexpress.ru/aer-api/proxy/api/v1/push/move-to-open-state", 0), TuplesKt.m57998to("mixer-dev.aliexpress.ru/aer-api/proxy/api/v1/push/move-to-open-state", 0), TuplesKt.m57998to("aliexpress.ru/np-api-push-tracker/api/v1/push/move-to-open-state", 0), TuplesKt.m57998to("pre-wapi.aliexpress.ru/np-api-push-tracker/api/v1/push/move-to-open-state", 0));

    /* renamed from: d */
    public static final Lazy f59649d = LazyKt.lazy(new Function0() { // from class: pq.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20277n.m64881j();
        }
    });

    /* renamed from: e */
    public static final Lazy f59650e = LazyKt.lazy(new Function0() { // from class: pq.m
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C20277n.m64880i();
        }
    });

    /* renamed from: c */
    public static final boolean m64878c(String str) {
        C20277n c20277n;
        Uri uriM64885h;
        if (str == null || (uriM64885h = (c20277n = f59646a).m64885h(str)) == null) {
            return false;
        }
        Map mapM64883f = c20277n.m64883f();
        String host = uriM64885h.getHost();
        String path = uriM64885h.getPath();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(host);
        sb2.append(path);
        return mapM64883f.containsKey(sb2.toString()) || c20277n.m64884g().containsKey(uriM64885h.getHost());
    }

    /* renamed from: e */
    public static final int m64879e(String str) {
        C20277n c20277n;
        Uri uriM64885h;
        if (str != null && (uriM64885h = (c20277n = f59646a).m64885h(str)) != null) {
            Integer num = (Integer) c20277n.m64883f().get(uriM64885h.getHost() + uriM64885h.getPath());
            if (num != null) {
                return num.intValue();
            }
            Integer num2 = (Integer) c20277n.m64884g().get(uriM64885h.getHost());
            if (num2 != null) {
                return num2.intValue();
            }
        }
        return 0;
    }

    /* renamed from: i */
    public static final Map m64880i() {
        Map mapM64882d = f59646a.m64882d("hierarchicals");
        return mapM64882d == null ? f59648c : mapM64882d;
    }

    /* renamed from: j */
    public static final Map m64881j() {
        Map mapM64882d = f59646a.m64882d(OConstant.SYSKEY_PROBE_HOSTS);
        return mapM64882d == null ? f59647b : mapM64882d;
    }

    /* renamed from: d */
    public final Map m64882d(String str) {
        JSONArray jSONArray;
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("url_redirects");
        if (jSONObjectM72853l == null || (jSONArray = jSONObjectM72853l.getJSONArray(str)) == null) {
            return null;
        }
        IntRange indices = CollectionsKt.getIndices(jSONArray);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(indices, 10)), 16));
        Iterator<Integer> it = indices.iterator();
        while (it.hasNext()) {
            JSONObject jSONObject = jSONArray.getJSONObject(((IntIterator) it).nextInt());
            Intrinsics.checkNotNull(jSONObject);
            Pair pairM57998to = TuplesKt.m57998to(jSONObject.getString("value"), Integer.valueOf(jSONObject.getIntValue("count")));
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    public final Map m64883f() {
        return (Map) f59650e.getValue();
    }

    /* renamed from: g */
    public final Map m64884g() {
        return (Map) f59649d.getValue();
    }

    /* renamed from: h */
    public final Uri m64885h(String str) {
        try {
            return Uri.parse(str);
        } catch (Exception unused) {
            return null;
        }
    }
}
