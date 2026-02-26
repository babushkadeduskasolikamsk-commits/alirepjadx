package com.aliexpress.aer.search.params;

import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.search.params.SearchResultMixerRequest;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.orange.BuildConfig;
import dk.C14059a;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import sn.C21580a;
import sn.C21581b;
import tn.AbstractC21906b;

/* renamed from: com.aliexpress.aer.search.params.a */
/* loaded from: classes4.dex */
public final class C7472a {

    /* renamed from: e */
    public static final a f23218e = new a(null);

    /* renamed from: a */
    public final Set f23219a = SetsKt.setOf((Object[]) new String[]{"style", "keywords", TrackUtil.TM_URL_AFF_KEY, "preload_search", "cateName", "refine_conf", "searchBizScene", "abBucket", "sversion", "navPreMark", "s1", BuildConfig.BUILD_TYPE, Constants.REFERRER, "_state", "deviceLevel", "s", "ttid", "apiversion", "query", "q", "spm", "_city", "_lang", "lang", "shpt_co", "cateId", "cid", "scenario", "clientType", "deviceId", CommonUrlParts.LOCALE, "userMemberSeq", "osf", "searchVariant"});

    /* renamed from: b */
    public final HashMap f23220b = new HashMap();

    /* renamed from: c */
    public final Map f23221c = new LinkedHashMap();

    /* renamed from: d */
    public C21581b f23222d;

    /* renamed from: com.aliexpress.aer.search.params.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: a */
    public final void m28362a(String str, String str2) {
        this.f23221c.put(str, str2);
    }

    /* renamed from: b */
    public final void m28363b(String filterKey, String filterValue) {
        Intrinsics.checkNotNullParameter(filterKey, "filterKey");
        Intrinsics.checkNotNullParameter(filterValue, "filterValue");
        String str = (String) this.f23221c.get(filterKey);
        if (str == null || str.length() == 0) {
            m28362a(filterKey, filterValue);
            return;
        }
        this.f23221c.put(filterKey, str + "," + filterValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final String m28364c(String str, String str2) {
        String strM74317constructorimpl;
        if (!Intrinsics.areEqual(str, "q")) {
            return str2;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            strM74317constructorimpl = Result.m74317constructorimpl(URLDecoder.decode(str2, Constants.ENCODING));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            strM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74320exceptionOrNullimpl(strM74317constructorimpl) == null) {
            str2 = strM74317constructorimpl;
        }
        return str2;
    }

    /* renamed from: d */
    public final SearchResultMixerRequest m28365d() {
        C21581b c21581b = this.f23222d;
        String strM69222a = c21581b != null ? c21581b.m69222a() : null;
        C21581b c21581b2 = this.f23222d;
        SearchResultMixerRequest.Query query = new SearchResultMixerRequest.Query(strM69222a, null, false, c21581b2 != null ? c21581b2.m69223b() : null, null);
        String strM28368g = m28368g();
        Integer intOrNull = strM28368g != null ? StringsKt.toIntOrNull(strM28368g) : null;
        SearchResultMixerRequest.Filter.PriceRange priceRangeM28370i = m28370i();
        List listM28374m = m28374m();
        List listM28367f = m28367f();
        List listM28366e = m28366e();
        String strM28371j = m28371j();
        C7940a c7940a = C7940a.f24493a;
        String isoCode = c7940a.mo29931b().getCountry().getIsoCode();
        Region region = c7940a.mo29931b().getRegion();
        String code = region != null ? region.getCode() : null;
        City city = c7940a.mo29931b().getCity();
        SearchResultMixerRequest.Filter filter = new SearchResultMixerRequest.Filter(intOrNull, priceRangeM28370i, listM28374m, listM28367f, listM28366e, strM28371j, isoCode, code, city != null ? city.getCode() : null);
        SearchResultMixerRequest.Sort sort = new SearchResultMixerRequest.Sort(m28373l(), m28372k());
        SearchResultMixerRequest.Pagination pagination = new SearchResultMixerRequest.Pagination(1, 20, 0);
        String strM28369h = m28369h();
        SearchResultMixerRequest.Style styleM28375n = m28375n();
        HashMap map = this.f23220b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!this.f23219a.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new SearchResultMixerRequest(query, filter, sort, pagination, strM28369h, styleM28375n, linkedHashMap);
    }

    /* renamed from: e */
    public final List m28366e() {
        Integer intOrNull;
        String str = (String) this.f23221c.get("attr");
        if (str == null) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.split$default((CharSequence) it.next(), new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null));
        }
        List listFlatten = CollectionsKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listFlatten.iterator();
        while (it2.hasNext()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) it2.next(), new String[]{"-"}, false, 0, 6, (Object) null);
            SearchResultMixerRequest.Filter.ProductAttributes productAttributes = null;
            if (listSplit$default2.size() == 2 && (intOrNull = StringsKt.toIntOrNull((String) listSplit$default2.get(0))) != null) {
                int iIntValue = intOrNull.intValue();
                Integer intOrNull2 = StringsKt.toIntOrNull((String) listSplit$default2.get(1));
                if (intOrNull2 != null) {
                    productAttributes = new SearchResultMixerRequest.Filter.ProductAttributes(iIntValue, intOrNull2.intValue());
                }
            }
            if (productAttributes != null) {
                arrayList2.add(productAttributes);
            }
        }
        return arrayList2;
    }

    /* renamed from: f */
    public final List m28367f() {
        ArrayList arrayList;
        List listSplit$default;
        String str = (String) this.f23221c.get("bids");
        if (str == null) {
            str = (String) this.f23220b.get("bids");
        }
        String str2 = str;
        if (str2 == null || (listSplit$default = StringsKt.split$default((CharSequence) str2, new String[]{","}, false, 0, 6, (Object) null)) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull((String) it.next());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* renamed from: g */
    public final String m28368g() {
        String str = (String) this.f23221c.get("cid");
        return str == null ? (String) this.f23220b.get("cid") : str;
    }

    /* renamed from: h */
    public final String m28369h() {
        return (String) this.f23220b.get("osf");
    }

    /* renamed from: i */
    public final SearchResultMixerRequest.Filter.PriceRange m28370i() {
        String str = (String) this.f23221c.get("pr");
        if (str == null) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{"-"}, false, 0, 6, (Object) null);
        if (listSplit$default.size() != 2) {
            return null;
        }
        return new SearchResultMixerRequest.Filter.PriceRange((String) listSplit$default.get(0), (String) listSplit$default.get(1));
    }

    /* renamed from: j */
    public final String m28371j() {
        return (String) this.f23221c.get("shpf_co");
    }

    /* renamed from: k */
    public final String m28372k() {
        return (String) this.f23220b.get("sortOrder");
    }

    /* renamed from: l */
    public final String m28373l() {
        return (String) this.f23220b.get("sortType");
    }

    /* renamed from: m */
    public final List m28374m() {
        List listSplit$default;
        String str = (String) this.f23221c.get("selectedSwitches");
        List listDistinct = (str == null || (listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null)) == null) ? null : CollectionsKt.distinct(listSplit$default);
        return listDistinct == null ? CollectionsKt.emptyList() : listDistinct;
    }

    /* renamed from: n */
    public final SearchResultMixerRequest.Style m28375n() {
        SearchResultMixerRequest.Style style;
        Boolean boolM49711h = C14059a.m49704b().m49711h();
        if (Intrinsics.areEqual(boolM49711h, Boolean.TRUE)) {
            style = SearchResultMixerRequest.Style.GRID;
        } else if (Intrinsics.areEqual(boolM49711h, Boolean.FALSE)) {
            style = SearchResultMixerRequest.Style.LIST;
        } else {
            if (boolM49711h != null) {
                throw new NoWhenBranchMatchedException();
            }
            style = null;
        }
        SearchResultMixerRequest.Style.Companion companion = SearchResultMixerRequest.Style.INSTANCE;
        String str = (String) this.f23220b.get("style");
        if (str == null) {
            str = (String) this.f23221c.get("viewStyle");
        }
        return companion.m28361a(str, style);
    }

    /* renamed from: o */
    public final void m28376o(Bundle arguments, C21581b staticSearchRequestParams) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(staticSearchRequestParams, "staticSearchRequestParams");
        this.f23222d = staticSearchRequestParams;
        m28378q(arguments);
        this.f23220b.remove("style");
    }

    /* renamed from: p */
    public final void m28377p(Map arguments, C21581b staticSearchRequestParams) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(staticSearchRequestParams, "staticSearchRequestParams");
        this.f23222d = staticSearchRequestParams;
        m28379r(arguments);
        this.f23220b.remove("style");
    }

    /* renamed from: q */
    public final void m28378q(Bundle bundle) {
        String str;
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet != null) {
            for (String str2 : setKeySet) {
                String string = bundle.getString(str2);
                if (string != null) {
                    HashMap map = this.f23220b;
                    Intrinsics.checkNotNull(str2);
                    map.put(str2, m28364c(str2, string));
                    String str3 = (String) C21580a.f63920a.m69221a().get(str2);
                    if (str3 != null) {
                        this.f23220b.put(str3, m28364c(str3, string));
                    }
                }
            }
        }
        String string2 = bundle.getString("cateId");
        if (string2 == null) {
            string2 = bundle.getString("CATEGORY_ID");
        }
        if (string2 != null) {
            if (StringsKt.isBlank(string2)) {
                string2 = null;
            }
            if (string2 != null) {
                this.f23220b.put("cid", string2);
            }
        }
        String string3 = bundle.getString("CAT_BRAND_ID");
        if (string3 == null) {
            string3 = bundle.getString("bids");
        }
        if (string3 != null) {
            if (StringsKt.isBlank(string3)) {
                string3 = null;
            }
            if (string3 != null) {
                this.f23220b.put("bids", string3);
            }
        }
        String string4 = bundle.getString("STORE_GROUP_ID");
        String str4 = string4 == null || StringsKt.isBlank(string4) ? null : string4;
        if (str4 != null) {
            this.f23220b.put("groupIds", str4);
        }
        Map<String, String> affMap = TrackUtil.getAffMap();
        if (affMap == null || (str = affMap.get(TrackUtil.TM_URL_AFF_KEY)) == null) {
            return;
        }
        this.f23220b.put(TrackUtil.TM_URL_AFF_KEY, str);
    }

    /* renamed from: r */
    public final void m28379r(Map map) {
        String str;
        for (String str2 : map.keySet()) {
            String strM69960a = AbstractC21906b.m69960a(map, str2);
            if (strM69960a != null) {
                this.f23220b.put(str2, m28364c(str2, strM69960a));
                String str3 = (String) C21580a.f63920a.m69221a().get(str2);
                if (str3 != null) {
                    this.f23220b.put(str3, m28364c(str3, strM69960a));
                }
            }
        }
        String strM69960a2 = AbstractC21906b.m69960a(map, "cateId");
        if (strM69960a2 == null) {
            strM69960a2 = AbstractC21906b.m69960a(map, "CATEGORY_ID");
        }
        if (strM69960a2 != null) {
            if (StringsKt.isBlank(strM69960a2)) {
                strM69960a2 = null;
            }
            if (strM69960a2 != null) {
                this.f23220b.put("cid", strM69960a2);
            }
        }
        String strM69960a3 = AbstractC21906b.m69960a(map, "CAT_BRAND_ID");
        if (strM69960a3 == null) {
            strM69960a3 = AbstractC21906b.m69960a(map, "bids");
        }
        if (strM69960a3 != null) {
            if (StringsKt.isBlank(strM69960a3)) {
                strM69960a3 = null;
            }
            if (strM69960a3 != null) {
                this.f23220b.put("bids", strM69960a3);
            }
        }
        String strM69960a4 = AbstractC21906b.m69960a(map, "STORE_GROUP_ID");
        String str4 = strM69960a4 == null || StringsKt.isBlank(strM69960a4) ? null : strM69960a4;
        if (str4 != null) {
            this.f23220b.put("groupIds", str4);
        }
        Map<String, String> affMap = TrackUtil.getAffMap();
        if (affMap == null || (str = affMap.get(TrackUtil.TM_URL_AFF_KEY)) == null) {
            return;
        }
        this.f23220b.put(TrackUtil.TM_URL_AFF_KEY, str);
    }
}
