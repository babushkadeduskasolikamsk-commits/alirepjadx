package he0;

import androidx.paging.AbstractC2394o;
import fe0.InterfaceC14474a;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import ru.aliexpress.mixer.experimental.data.models.AsyncType;
import ru.aliexpress.mixer.experimental.data.models.WidgetType;

/* renamed from: he0.b */
/* loaded from: classes3.dex */
public final class C15111b implements InterfaceC14474a {

    /* renamed from: m */
    public static final a f44717m = new a(null);

    /* renamed from: n */
    public static final C15111b f44718n = new C15111b("", "", "", AsyncType.Disabled, null, "", null, null, null, false, false, null, 4048, null);

    /* renamed from: a */
    public final String f44719a;

    /* renamed from: b */
    public final String f44720b;

    /* renamed from: c */
    public final String f44721c;

    /* renamed from: d */
    public final AsyncType f44722d;

    /* renamed from: e */
    public final String f44723e;

    /* renamed from: f */
    public final String f44724f;

    /* renamed from: g */
    public final JsonObject f44725g;

    /* renamed from: h */
    public final JsonObject f44726h;

    /* renamed from: i */
    public final JsonObject f44727i;

    /* renamed from: j */
    public final boolean f44728j;

    /* renamed from: k */
    public final boolean f44729k;

    /* renamed from: l */
    public final List f44730l;

    /* renamed from: he0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C15111b m52820a() {
            return C15111b.f44718n;
        }

        public a() {
        }
    }

    public C15111b(String widgetId, String name, String version, AsyncType asyncType, String str, String moleculeUrl, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, boolean z11, boolean z12, List children) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(asyncType, "asyncType");
        Intrinsics.checkNotNullParameter(moleculeUrl, "moleculeUrl");
        Intrinsics.checkNotNullParameter(children, "children");
        this.f44719a = widgetId;
        this.f44720b = name;
        this.f44721c = version;
        this.f44722d = asyncType;
        this.f44723e = str;
        this.f44724f = moleculeUrl;
        this.f44725g = jsonObject;
        this.f44726h = jsonObject2;
        this.f44727i = jsonObject3;
        this.f44728j = z11;
        this.f44729k = z12;
        this.f44730l = children;
    }

    /* renamed from: e */
    public static /* synthetic */ C15111b m52809e(C15111b c15111b, String str, String str2, String str3, AsyncType asyncType, String str4, String str5, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, boolean z11, boolean z12, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = c15111b.f44719a;
        }
        if ((i11 & 2) != 0) {
            str2 = c15111b.f44720b;
        }
        if ((i11 & 4) != 0) {
            str3 = c15111b.f44721c;
        }
        if ((i11 & 8) != 0) {
            asyncType = c15111b.f44722d;
        }
        if ((i11 & 16) != 0) {
            str4 = c15111b.f44723e;
        }
        if ((i11 & 32) != 0) {
            str5 = c15111b.f44724f;
        }
        if ((i11 & 64) != 0) {
            jsonObject = c15111b.f44725g;
        }
        if ((i11 & 128) != 0) {
            jsonObject2 = c15111b.f44726h;
        }
        if ((i11 & 256) != 0) {
            jsonObject3 = c15111b.f44727i;
        }
        if ((i11 & 512) != 0) {
            z11 = c15111b.f44728j;
        }
        if ((i11 & 1024) != 0) {
            z12 = c15111b.f44729k;
        }
        if ((i11 & 2048) != 0) {
            list = c15111b.f44730l;
        }
        boolean z13 = z12;
        List list2 = list;
        JsonObject jsonObject4 = jsonObject3;
        boolean z14 = z11;
        JsonObject jsonObject5 = jsonObject;
        JsonObject jsonObject6 = jsonObject2;
        String str6 = str4;
        String str7 = str5;
        return c15111b.m52810d(str, str2, str3, asyncType, str6, str7, jsonObject5, jsonObject6, jsonObject4, z14, z13, list2);
    }

    @Override // fe0.InterfaceC14474a
    /* renamed from: a */
    public WidgetType mo50956a() {
        return WidgetType.FUSION;
    }

    @Override // fe0.InterfaceC14474a
    /* renamed from: b */
    public String mo50957b() {
        return this.f44719a;
    }

    /* renamed from: d */
    public final C15111b m52810d(String widgetId, String name, String version, AsyncType asyncType, String str, String moleculeUrl, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, boolean z11, boolean z12, List children) {
        Intrinsics.checkNotNullParameter(widgetId, "widgetId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(asyncType, "asyncType");
        Intrinsics.checkNotNullParameter(moleculeUrl, "moleculeUrl");
        Intrinsics.checkNotNullParameter(children, "children");
        return new C15111b(widgetId, name, version, asyncType, str, moleculeUrl, jsonObject, jsonObject2, jsonObject3, z11, z12, children);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15111b)) {
            return false;
        }
        C15111b c15111b = (C15111b) obj;
        return Intrinsics.areEqual(this.f44719a, c15111b.f44719a) && Intrinsics.areEqual(this.f44720b, c15111b.f44720b) && Intrinsics.areEqual(this.f44721c, c15111b.f44721c) && this.f44722d == c15111b.f44722d && Intrinsics.areEqual(this.f44723e, c15111b.f44723e) && Intrinsics.areEqual(this.f44724f, c15111b.f44724f) && Intrinsics.areEqual(this.f44725g, c15111b.f44725g) && Intrinsics.areEqual(this.f44726h, c15111b.f44726h) && Intrinsics.areEqual(this.f44727i, c15111b.f44727i) && this.f44728j == c15111b.f44728j && this.f44729k == c15111b.f44729k && Intrinsics.areEqual(this.f44730l, c15111b.f44730l);
    }

    /* renamed from: f */
    public final AsyncType m52811f() {
        return this.f44722d;
    }

    /* renamed from: g */
    public final List m52812g() {
        return this.f44730l;
    }

    @Override // fe0.InterfaceC14474a
    public String getName() {
        return this.f44720b;
    }

    /* renamed from: h */
    public final String m52813h() {
        return this.f44723e;
    }

    public int hashCode() {
        int iHashCode = ((((((this.f44719a.hashCode() * 31) + this.f44720b.hashCode()) * 31) + this.f44721c.hashCode()) * 31) + this.f44722d.hashCode()) * 31;
        String str = this.f44723e;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f44724f.hashCode()) * 31;
        JsonObject jsonObject = this.f44725g;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.f44726h;
        int iHashCode4 = (iHashCode3 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        JsonObject jsonObject3 = this.f44727i;
        return ((((((iHashCode4 + (jsonObject3 != null ? jsonObject3.hashCode() : 0)) * 31) + AbstractC2394o.m11299a(this.f44728j)) * 31) + AbstractC2394o.m11299a(this.f44729k)) * 31) + this.f44730l.hashCode();
    }

    /* renamed from: i */
    public final String m52814i() {
        return this.f44724f;
    }

    /* renamed from: j */
    public final JsonObject m52815j() {
        return this.f44726h;
    }

    /* renamed from: k */
    public final JsonObject m52816k() {
        return this.f44725g;
    }

    /* renamed from: l */
    public final JsonObject m52817l() {
        return this.f44727i;
    }

    /* renamed from: m */
    public final String m52818m() {
        return this.f44721c;
    }

    /* renamed from: n */
    public final boolean m52819n() {
        return this.f44722d == AsyncType.Disabled;
    }

    public String toString() {
        return "FusionWidget(widgetId=" + this.f44719a + ", name=" + this.f44720b + ", version=" + this.f44721c + ", asyncType=" + this.f44722d + ", error=" + this.f44723e + ", moleculeUrl=" + this.f44724f + ", props=" + this.f44725g + ", params=" + this.f44726h + ", state=" + this.f44727i + ", includeInMetaTemplate=" + this.f44728j + ", isHidden=" + this.f44729k + ", children=" + this.f44730l + ")";
    }

    public /* synthetic */ C15111b(String str, String str2, String str3, AsyncType asyncType, String str4, String str5, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3, boolean z11, boolean z12, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, asyncType, (i11 & 16) != 0 ? null : str4, str5, (i11 & 64) != 0 ? null : jsonObject, (i11 & 128) != 0 ? null : jsonObject2, (i11 & 256) != 0 ? null : jsonObject3, (i11 & 512) != 0 ? false : z11, (i11 & 1024) != 0 ? false : z12, (i11 & 2048) != 0 ? CollectionsKt.emptyList() : list);
    }
}
