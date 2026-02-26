package pe;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: pe.d */
/* loaded from: classes.dex */
public final class C20167d {

    @NotNull
    private static final a Companion = new a(null);

    @NotNull
    private final Map<String, Object> data;

    /* renamed from: pe.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private /* synthetic */ C20167d(Map map) {
        this.data = map;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ C20167d m75808boximpl(Map map) {
        return new C20167d(map);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    private static Map<String, ? extends Object> m75810constructorimpl(Map<String, ? extends Object> map) {
        return map;
    }

    @NotNull
    /* renamed from: copy-rBeSY1c$core_analytics_release, reason: not valid java name */
    public static final Map<String, ? extends Object> m75812copyrBeSY1c$core_analytics_release(Map<String, ? extends Object> map, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull Map<String, ? extends Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
        m75828putIfNotNullimpl(map, mapCreateMapBuilder, TuplesKt.m57998to("name", str), TuplesKt.m57998to("previousName", str2), TuplesKt.m57998to("chinaName", str3), TuplesKt.m57998to("previousChinaName", str4), TuplesKt.m57998to("currentUrl", str5), TuplesKt.m57998to("referralUrl", str6), TuplesKt.m57998to("externalUrl", str7), TuplesKt.m57998to("shortExternalUrl", str8), TuplesKt.m57998to("layoutId", num), TuplesKt.m57998to("layoutName", str9), TuplesKt.m57998to("pageViewId", str10), TuplesKt.m57998to("previousPageViewId", str11), TuplesKt.m57998to("pageId", str12), TuplesKt.m57998to("previousPageId", str13), TuplesKt.m57998to("traceId", str14), TuplesKt.m57998to("eagleeyeTraceId", str15), TuplesKt.m57998to("utPageId", str16), TuplesKt.m57998to("time", str17), TuplesKt.m57998to("isNative", bool), TuplesKt.m57998to("isModal", bool2));
        return m75810constructorimpl(MapsKt.plus(MapsKt.plus(map, MapsKt.build(mapCreateMapBuilder)), extraData));
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m75814equalsimpl(Map<String, ? extends Object> map, Object obj) {
        return (obj instanceof C20167d) && Intrinsics.areEqual(map, ((C20167d) obj).m75830unboximpl());
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m75815equalsimpl0(Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
        return Intrinsics.areEqual(map, map2);
    }

    @Nullable
    /* renamed from: getChinaName-impl, reason: not valid java name */
    public static final String m75816getChinaNameimpl(Map<String, ? extends Object> map) {
        Object obj = map.get("chinaName");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getCurrentUrl-impl$core_analytics_release, reason: not valid java name */
    public static final String m75817getCurrentUrlimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("currentUrl");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getLayoutName-impl$core_analytics_release, reason: not valid java name */
    public static final String m75818getLayoutNameimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("layoutName");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getName-impl, reason: not valid java name */
    public static final String m75819getNameimpl(Map<String, ? extends Object> map) {
        Object obj = map.get("name");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPageEnterId-impl$core_analytics_release, reason: not valid java name */
    public static final String m75820getPageEnterIdimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("pageId");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPageLoadId-impl, reason: not valid java name */
    public static final String m75821getPageLoadIdimpl(Map<String, ? extends Object> map) {
        Object obj = map.get("pageViewId");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPreviousChinaName-impl$core_analytics_release, reason: not valid java name */
    public static final String m75822getPreviousChinaNameimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("previousChinaName");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPreviousName-impl$core_analytics_release, reason: not valid java name */
    public static final String m75823getPreviousNameimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("previousName");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPreviousPageEnterId-impl$core_analytics_release, reason: not valid java name */
    public static final String m75824getPreviousPageEnterIdimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("previousPageId");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getPreviousPageLoadId-impl, reason: not valid java name */
    public static final String m75825getPreviousPageLoadIdimpl(Map<String, ? extends Object> map) {
        Object obj = map.get("previousPageViewId");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    @Nullable
    /* renamed from: getReferralUrl-impl$core_analytics_release, reason: not valid java name */
    public static final String m75826getReferralUrlimpl$core_analytics_release(Map<String, ? extends Object> map) {
        Object obj = map.get("referralUrl");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m75827hashCodeimpl(Map<String, ? extends Object> map) {
        return map.hashCode();
    }

    /* renamed from: putIfNotNull-impl, reason: not valid java name */
    private static final void m75828putIfNotNullimpl(Map<String, ? extends Object> map, Map<String, Object> map2, Pair<String, ? extends Object>... pairArr) {
        for (Pair<String, ? extends Object> pair : pairArr) {
            if (pair.getSecond() != null) {
                map2.put(pair.getFirst(), pair.getSecond());
            }
        }
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m75829toStringimpl(Map<String, ? extends Object> map) {
        return "Page(data=" + map + ")";
    }

    public boolean equals(Object obj) {
        return m75814equalsimpl(this.data, obj);
    }

    public int hashCode() {
        return m75827hashCodeimpl(this.data);
    }

    public String toString() {
        return m75829toStringimpl(this.data);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Map m75830unboximpl() {
        return this.data;
    }

    @NotNull
    /* renamed from: constructor-impl, reason: not valid java name */
    public static Map<String, ? extends Object> m75809constructorimpl(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable Integer num, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull Map<String, ? extends Object> extraData) {
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        return m75810constructorimpl(MapsKt.plus(extraData, MapsKt.mapOf(TuplesKt.m57998to("name", str), TuplesKt.m57998to("previousName", str2), TuplesKt.m57998to("chinaName", str3), TuplesKt.m57998to("previousChinaName", str4), TuplesKt.m57998to("currentUrl", str5), TuplesKt.m57998to("referralUrl", str6), TuplesKt.m57998to("externalUrl", str7), TuplesKt.m57998to("shortExternalUrl", str8), TuplesKt.m57998to("layoutId", num), TuplesKt.m57998to("layoutName", str9), TuplesKt.m57998to("pageViewId", str10), TuplesKt.m57998to("previousPageViewId", str11), TuplesKt.m57998to("pageId", str12), TuplesKt.m57998to("previousPageId", str13), TuplesKt.m57998to("traceId", str14), TuplesKt.m57998to("eagleeyeTraceId", str15), TuplesKt.m57998to("utPageId", str16), TuplesKt.m57998to("time", str17), TuplesKt.m57998to("isNative", bool), TuplesKt.m57998to("isModal", bool2))));
    }
}
