package sh;

import com.alibaba.fastjson.JSONObject;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import p745xh.C22991a;

/* renamed from: sh.a */
/* loaded from: classes.dex */
public final class C21545a {

    /* renamed from: a */
    public static final C21545a f63838a = new C21545a();

    /* renamed from: b */
    public static final Map f63839b = MapsKt.mapOf(new Pair("apiLocalRU", "aer.acs.aliexpress.ru"), new Pair("apiLocalRUOld", "api.aliexpress.ru"), new Pair("apiLocalRUOldDev", "api-dev.aliexpress.ru"), new Pair("mainLocal", "aliexpress.ru"), new Pair("mainGlobal", "aliexpress.com"), new Pair("mainMsiteLocal", "m.aliexpress.ru"), new Pair("mainMsiteGlobal", "m.aliexpress.com"), new Pair("aerWapi", "wapi.aliexpress.ru"), new Pair("aerWapiStg", "wapi-stg.aliexpress.ru"), new Pair("aerWapiDev", "wapi-dev.aliexpress.ru"), new Pair("liveFeed", "live-feed.aliexpress.ru"), new Pair("mixerDev", "mixer-dev.aliexpress.ru"), new Pair("mixerPre", "mixer-pre.aliexpress.ru"), new Pair("mixerStg", "wapi.mixer-stg.aliexpress.ru"), new Pair("mixerLiveFeed", "mixer-prod.aliexpress.ru"), new Pair("aeMetrics", "https://aemetrics.aliexpress.ru"), new Pair("trackerDev", "https://bx-tracker-listener.dev.aliexpress.ru"), new Pair("trackerStg", "https://bx-tracker-listener.stg.aliexpress.ru"));

    /* renamed from: c */
    public static final Map f63840c = MapsKt.mapOf(TuplesKt.m57998to("mtop", "apiLocalRU"), TuplesKt.m57998to("mainDomain", "mainLocal"), TuplesKt.m57998to("ruMobileState", "apiLocalRUOld"), TuplesKt.m57998to("ruMobileStateDev", "apiLocalRUOldDev"), TuplesKt.m57998to("newMobileState", "aerWapi"), TuplesKt.m57998to("newMobileStateStg", "aerWapiStg"), TuplesKt.m57998to("newMobileStateDev", "aerWapiDev"), TuplesKt.m57998to("ssr", "mainLocal"), TuplesKt.m57998to("sale", "mainLocal"), TuplesKt.m57998to("amdc", "mainGlobal"), TuplesKt.m57998to("liveFeed", "liveFeed"), TuplesKt.m57998to("webview", "mainMsiteLocal"), TuplesKt.m57998to("mixer", "aerWapi"), TuplesKt.m57998to("mixerDev", "mixerDev"), TuplesKt.m57998to("mixerPre", "mixerPre"), TuplesKt.m57998to("mixerStg", "mixerStg"), TuplesKt.m57998to("mixerLiveFeed", "mixerLiveFeed"), TuplesKt.m57998to("payment", "aerWapi"), TuplesKt.m57998to("paymentDev", "apiLocalRUOldDev"), TuplesKt.m57998to("aeMetrics", "aeMetrics"), TuplesKt.m57998to("trackerDev", "trackerDev"), TuplesKt.m57998to("trackerStg", "trackerStg"));

    /* renamed from: d */
    public static final String f63841d;

    /* renamed from: e */
    public static final String f63842e;

    /* renamed from: f */
    public static final String f63843f;

    /* renamed from: g */
    public static final String f63844g;

    /* renamed from: h */
    public static final String f63845h;

    /* renamed from: i */
    public static final String f63846i;

    /* renamed from: j */
    public static final String f63847j;

    /* renamed from: k */
    public static final String f63848k;

    /* renamed from: l */
    public static final String f63849l;

    /* renamed from: m */
    public static final String f63850m;

    static {
        String strM69153a = m69153a("mixer");
        f63841d = strM69153a;
        f63842e = "https://" + strM69153a;
        String strM69153a2 = m69153a("mixerDev");
        f63843f = strM69153a2;
        f63844g = "https://" + strM69153a2;
        String strM69153a3 = m69153a("mixerDev");
        f63845h = strM69153a3;
        f63846i = "https://" + strM69153a3;
        String strM69153a4 = m69153a("mixerPre");
        f63847j = strM69153a4;
        f63848k = "https://" + strM69153a4;
        String strM69153a5 = m69153a("mixerStg");
        f63849l = strM69153a5;
        f63850m = "https://" + strM69153a5;
    }

    /* renamed from: a */
    public static final String m69153a(String key) {
        String string;
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObjectM72853l = C22991a.f68269m.m72853l("endpoints");
        if (jSONObjectM72853l == null || (string = jSONObjectM72853l.getString(key)) == null) {
            string = (String) f63840c.get(key);
        }
        return (string == null || (str = (String) f63839b.get(string)) == null) ? "aer.acs.aliexpress.ru" : str;
    }
}
