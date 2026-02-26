package p222fn;

import cf.C3675a;
import com.aliexpress.aer.reviews.product.data.pojo.AnalyticsEventDto;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p645ue.AbstractC22210a;

/* renamed from: fn.a */
/* loaded from: classes4.dex */
public abstract class AbstractC14512a {
    /* renamed from: a */
    public static final Map m51066a(Map map, String subMap, Pair... params) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(subMap, "subMap");
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = map.get(subMap);
        Map mapEmptyMap = obj instanceof Map ? (Map) obj : null;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map mutableMap = MapsKt.toMutableMap(map);
        mutableMap.put(subMap, MapsKt.plus(mapEmptyMap, params));
        return mutableMap;
    }

    /* renamed from: b */
    public static final void m51067b(Map map, String flag, Function0 action) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(flag, "flag");
        Intrinsics.checkNotNullParameter(action, "action");
        Boolean bool = (Boolean) map.get(flag);
        if (bool != null ? bool.booleanValue() : false) {
            return;
        }
        map.put(flag, Boolean.TRUE);
        action.invoke();
    }

    /* renamed from: c */
    public static final void m51068c(AnalyticsEventDto analyticsEventDto) {
        Intrinsics.checkNotNullParameter(analyticsEventDto, "<this>");
        C3675a c3675aM15901a = C3675a.f12542e.m15901a(analyticsEventDto.getName(), analyticsEventDto.getSpmC(), analyticsEventDto.getSpmD(), analyticsEventDto.getParams());
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    /* renamed from: d */
    public static final void m51069d(AnalyticsEventDto analyticsEventDto, Pair param) {
        Intrinsics.checkNotNullParameter(analyticsEventDto, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        C3675a c3675aM15901a = C3675a.f12542e.m15901a(analyticsEventDto.getName(), analyticsEventDto.getSpmC(), analyticsEventDto.getSpmD(), m51066a(analyticsEventDto.getParams(), "ae_click_behavior", param));
        if (c3675aM15901a != null) {
            AbstractC22210a.m70841a(c3675aM15901a);
        }
    }

    /* renamed from: e */
    public static final void m51070e(AnalyticsEventDto analyticsEventDto) {
        Intrinsics.checkNotNullParameter(analyticsEventDto, "<this>");
        C3675a c3675aM15903d = C3675a.f12542e.m15903d(analyticsEventDto.getName(), analyticsEventDto.getSpmC(), analyticsEventDto.getSpmD(), analyticsEventDto.getParams());
        if (c3675aM15903d != null) {
            AbstractC22210a.m70841a(c3675aM15903d);
        }
    }

    /* renamed from: f */
    public static final void m51071f(AnalyticsEventDto analyticsEventDto, Pair... param) {
        Intrinsics.checkNotNullParameter(analyticsEventDto, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        C3675a c3675aM15903d = C3675a.f12542e.m15903d(analyticsEventDto.getName(), analyticsEventDto.getSpmC(), analyticsEventDto.getSpmD(), m51066a(analyticsEventDto.getParams(), "exp_attribute", (Pair[]) Arrays.copyOf(param, param.length)));
        if (c3675aM15903d != null) {
            AbstractC22210a.m70841a(c3675aM15903d);
        }
    }
}
