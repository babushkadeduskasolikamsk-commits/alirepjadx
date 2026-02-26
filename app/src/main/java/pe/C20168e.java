package pe;

import android.annotation.SuppressLint;
import com.aliexpress.aer.core.analytics.aer.page.AbstractC4750c;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p364kf.C17759a;
import p516qe.C20467d;
import p516qe.C20468e;
import p623te.C21850b;

/* renamed from: pe.e */
/* loaded from: classes.dex */
public final class C20168e extends AbstractC20164a {

    @NotNull
    public static final a Companion = new a(null);

    @SuppressLint({"SimpleDateFormat"})
    @NotNull
    private static final SimpleDateFormat timestampFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZZ");

    @NotNull
    private final String actionType;

    @NotNull
    private final C20165b attributes;

    @Nullable
    private final Map<String, Object> custom;

    @NotNull
    private final Map<String, ? extends Object> page;
    private final int retryCount;

    @NotNull
    private final String timestamp;

    @Nullable
    private final Map<String, Object> trackingInfo;

    @NotNull
    private final C20170g user;

    @NotNull
    private final String uuid;

    @Nullable
    private final C20171h widget;

    /* renamed from: pe.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String formatPageWidgetString(String str, String str2, String str3) {
            Map mapM19817g = AbstractC4750c.m19865a().m19817g();
            return "widgetName: " + str + ", widgetVersion: " + str2 + ", widgetUUID: " + str3 + "; page: " + ((Object) (C20167d.m75819getNameimpl(mapM19817g) + StringUtils.PROCESS_POSTFIX_DELIMITER + C20167d.m75816getChinaNameimpl(mapM19817g) + StringUtils.PROCESS_POSTFIX_DELIMITER + C20167d.m75818getLayoutNameimpl$core_analytics_release(mapM19817g)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        @SuppressLint({"SimpleDateFormat"})
        public final String generateTimestamp() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZZZZZ");
            if (!C17759a.m57875z0()) {
                simpleDateFormat = null;
            }
            if (simpleDateFormat == null) {
                simpleDateFormat = C20168e.timestampFormat;
            }
            String str = simpleDateFormat.format(new Date());
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        @Nullable
        /* renamed from: build-2lxih3k$core_analytics_release, reason: not valid java name */
        public final C20168e m75834build2lxih3k$core_analytics_release(@NotNull Map<String, ? extends Object> params, @Nullable Map<String, ? extends Object> map) {
            String strM60513h;
            Object obj;
            Object obj2;
            Object obj3;
            Intrinsics.checkNotNullParameter(params, "params");
            Object obj4 = params.get("widget");
            Map map2 = obj4 instanceof Map ? (Map) obj4 : null;
            String strM60513h2 = (map2 == null || (obj3 = map2.get(CommonUrlParts.UUID)) == null) ? null : AbstractC18807q.m60513h(obj3);
            String strM60513h3 = (map2 == null || (obj2 = map2.get("frontendName")) == null) ? null : AbstractC18807q.m60513h(obj2);
            String strM60513h4 = (map2 == null || (obj = map2.get("frontendVersion")) == null) ? null : AbstractC18807q.m60513h(obj);
            if (strM60513h2 == null || strM60513h3 == null || strM60513h4 == null) {
                String pageWidgetString = formatPageWidgetString(strM60513h3, strM60513h4, strM60513h2);
                String strJoinToString$default = CollectionsKt.joinToString$default(params.entrySet(), null, null, null, 0, null, null, 63, null);
                C21850b.f64903a.m69829j("Missing widget data: " + pageWidgetString + "; " + strJoinToString$default);
            }
            Object obj5 = params.get("actionType");
            if (obj5 != null && (strM60513h = AbstractC18807q.m60513h(obj5)) != null) {
                Object obj6 = params.get("custom");
                Object objM60518m = obj6 != null ? AbstractC18807q.m60518m(obj6) : null;
                Map map3 = objM60518m instanceof Map ? (Map) objM60518m : null;
                Object obj7 = params.get("trackingInfo");
                Object objM60518m2 = obj7 != null ? AbstractC18807q.m60518m(obj7) : null;
                return new C20168e(strM60513h, map == null ? AbstractC4750c.m19865a().m19817g() : map, new C20171h(strM60513h2, strM60513h3, strM60513h4, null, null), map3, objM60518m2 instanceof Map ? (Map) objM60518m2 : null, null, null, 96, null);
            }
            String pageWidgetString2 = formatPageWidgetString(strM60513h3, strM60513h4, strM60513h2);
            String strJoinToString$default2 = CollectionsKt.joinToString$default(params.entrySet(), null, null, null, 0, null, null, 63, null);
            C21850b.m69822f(C21850b.f64903a, null, "Missing or invalid 'actionType'; " + pageWidgetString2 + "; " + strJoinToString$default2, 1, null);
            return null;
        }

        @Nullable
        public final Long toTimestamp$core_analytics_release(@Nullable String str) {
            Date date;
            if (str == null || (date = C20168e.timestampFormat.parse(str)) == null) {
                return null;
            }
            return Long.valueOf(date.getTime());
        }

        private a() {
        }
    }

    public /* synthetic */ C20168e(String str, String str2, String str3, C20165b c20165b, C20170g c20170g, Map map, C20171h c20171h, Map map2, Map map3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, c20165b, c20170g, map, c20171h, map2, map3, i11);
    }

    /* renamed from: copy-nKlJzEs$default, reason: not valid java name */
    public static /* synthetic */ C20168e m75831copynKlJzEs$default(C20168e c20168e, String str, String str2, String str3, C20165b c20165b, C20170g c20170g, Map map, C20171h c20171h, Map map2, Map map3, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = c20168e.uuid;
        }
        if ((i12 & 2) != 0) {
            str2 = c20168e.actionType;
        }
        if ((i12 & 4) != 0) {
            str3 = c20168e.timestamp;
        }
        if ((i12 & 8) != 0) {
            c20165b = c20168e.attributes;
        }
        if ((i12 & 16) != 0) {
            c20170g = c20168e.user;
        }
        if ((i12 & 32) != 0) {
            map = c20168e.page;
        }
        if ((i12 & 64) != 0) {
            c20171h = c20168e.widget;
        }
        if ((i12 & 128) != 0) {
            map2 = c20168e.custom;
        }
        if ((i12 & 256) != 0) {
            map3 = c20168e.trackingInfo;
        }
        if ((i12 & 512) != 0) {
            i11 = c20168e.retryCount;
        }
        Map map4 = map3;
        int i13 = i11;
        C20171h c20171h2 = c20171h;
        Map map5 = map2;
        C20170g c20170g2 = c20170g;
        Map map6 = map;
        return c20168e.m75832copynKlJzEs(str, str2, str3, c20165b, c20170g2, map6, c20171h2, map5, map4, i13);
    }

    @NotNull
    /* renamed from: copy-nKlJzEs, reason: not valid java name */
    public final C20168e m75832copynKlJzEs(@NotNull String uuid, @NotNull String actionType, @NotNull String timestamp, @NotNull C20165b attributes, @NotNull C20170g user, @NotNull Map<String, ? extends Object> page, @Nullable C20171h c20171h, @Nullable Map<String, ? extends Object> map, @Nullable Map<String, ? extends Object> map2, int i11) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(page, "page");
        return new C20168e(uuid, actionType, timestamp, attributes, user, page, c20171h, map, map2, i11, null);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20168e)) {
            return false;
        }
        C20168e c20168e = (C20168e) obj;
        return Intrinsics.areEqual(this.uuid, c20168e.uuid) && Intrinsics.areEqual(this.actionType, c20168e.actionType) && Intrinsics.areEqual(this.timestamp, c20168e.timestamp) && Intrinsics.areEqual(this.attributes, c20168e.attributes) && Intrinsics.areEqual(this.user, c20168e.user) && C20167d.m75815equalsimpl0(this.page, c20168e.page) && Intrinsics.areEqual(this.widget, c20168e.widget) && Intrinsics.areEqual(this.custom, c20168e.custom) && Intrinsics.areEqual(this.trackingInfo, c20168e.trackingInfo) && this.retryCount == c20168e.retryCount;
    }

    @NotNull
    public final String getActionType() {
        return this.actionType;
    }

    @NotNull
    /* renamed from: getPage-rSyTqfU, reason: not valid java name */
    public final Map<String, ? extends Object> m75833getPagerSyTqfU() {
        return this.page;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.uuid.hashCode() * 31) + this.actionType.hashCode()) * 31) + this.timestamp.hashCode()) * 31) + this.attributes.hashCode()) * 31) + this.user.hashCode()) * 31) + C20167d.m75827hashCodeimpl(this.page)) * 31;
        C20171h c20171h = this.widget;
        int iHashCode2 = (iHashCode + (c20171h == null ? 0 : c20171h.hashCode())) * 31;
        Map<String, Object> map = this.custom;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.trackingInfo;
        return ((iHashCode3 + (map2 != null ? map2.hashCode() : 0)) * 31) + this.retryCount;
    }

    @NotNull
    public String toString() {
        return "RawAEREvent(uuid=" + this.uuid + ", actionType=" + this.actionType + ", timestamp=" + this.timestamp + ", attributes=" + this.attributes + ", user=" + this.user + ", page=" + C20167d.m75829toStringimpl(this.page) + ", widget=" + this.widget + ", custom=" + this.custom + ", trackingInfo=" + this.trackingInfo + ", retryCount=" + this.retryCount + ")";
    }

    public /* synthetic */ C20168e(String str, Map map, C20171h c20171h, Map map2, Map map3, C20170g c20170g, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (Map<String, ? extends Object>) map, c20171h, (Map<String, ? extends Object>) map2, (Map<String, ? extends Object>) map3, c20170g, str2);
    }

    public /* synthetic */ C20168e(String str, C20171h c20171h, Map map, Map map2, Map map3, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, c20171h, map, map2, map3, str2);
    }

    public /* synthetic */ C20168e(String str, String str2, String str3, C20165b c20165b, C20170g c20170g, Map map, C20171h c20171h, Map map2, Map map3, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, c20165b, c20170g, map, c20171h, map2, map3, (i12 & 512) != 0 ? 0 : i11, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private C20168e(String uuid, String actionType, String timestamp, C20165b attributes, C20170g user, Map<String, ? extends Object> page, C20171h c20171h, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, int i11) {
        super(null);
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(page, "page");
        this.uuid = uuid;
        this.actionType = actionType;
        this.timestamp = timestamp;
        this.attributes = attributes;
        this.user = user;
        this.page = page;
        this.widget = c20171h;
        this.custom = map;
        this.trackingInfo = map2;
        this.retryCount = i11;
    }

    public /* synthetic */ C20168e(String str, Map map, C20171h c20171h, Map map2, Map map3, C20170g c20170g, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, map, c20171h, (i11 & 8) != 0 ? null : map2, (i11 & 16) != 0 ? null : map3, (i11 & 32) != 0 ? null : c20170g, (i11 & 64) != 0 ? null : str2, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private C20168e(String actionType, Map<String, ? extends Object> page, C20171h c20171h, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, C20170g c20170g, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(page, "page");
        if (str == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            str2 = string;
        } else {
            str2 = str;
        }
        this(str2, actionType, Companion.generateTimestamp(), C20467d.f60189a.m65456e(), c20170g == null ? C20468e.f60192a.m65461b() : c20170g, page, c20171h, map, map2, 0, 512, null);
        setEventType$core_analytics_release(actionType);
    }

    public /* synthetic */ C20168e(String str, C20171h c20171h, Map map, Map map2, Map map3, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i11 & 2) != 0 ? null : c20171h, (i11 & 4) != 0 ? null : map, (i11 & 8) != 0 ? null : map2, (i11 & 16) != 0 ? null : map3, (i11 & 32) != 0 ? null : str2, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private C20168e(String actionType, C20171h c20171h, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, String str) {
        this(actionType, map3 == null ? AbstractC4750c.m19865a().m19817g() : map3, c20171h, map, map2, null, str, 32, null);
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        setEventType$core_analytics_release(actionType);
    }
}
